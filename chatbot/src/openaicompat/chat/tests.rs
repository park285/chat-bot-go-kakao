use serde_json::json;

use super::{ChatStream, body, estimate_input_tokens, schema_messages};
use crate::ai::llm::OutputError;
use crate::ai::{CompletionRequest, Message, ResponseFormat, Role};
use crate::openaicompat::error::Error;
use crate::openaicompat::meter::Receipt;
use crate::openaicompat::{Preset, Provider};

fn preset() -> Preset {
    Preset {
        provider: Provider::DeepSeekChatCompletions,
        model: "deepseek-chat".to_owned(),
        reasoning_effort: "high".to_owned(),
    }
}

fn format() -> ResponseFormat {
    ResponseFormat {
        name: "answer".to_owned(),
        schema: json!({"type": "object", "properties": {"b": {"type": "string"}, "a": {"type": "number"}}})
            .as_object()
            .cloned()
            .expect("schema"),
        strict: true,
    }
}

#[test]
fn schema_instruction_is_deterministic_and_appended_to_last_system() {
    let messages = vec![
        Message::new(Role::System, "first"),
        Message::new(Role::User, "q"),
        Message::new(Role::System, "second\n"),
    ];
    let adapted = schema_messages(messages, Some(&format()));
    let text = &adapted[2].content;
    assert!(text.starts_with("second\n\n응답은 반드시 아래 JSON Schema를 만족하는"));
    assert!(text.ends_with("JSON Schema (answer):\n{\"properties\":{\"a\":{\"type\":\"number\"},\"b\":{\"type\":\"string\"}},\"type\":\"object\"}"));
    assert_eq!(adapted[0].content, "first");
    let inserted = schema_messages(vec![Message::new(Role::User, "q")], Some(&format()));
    assert_eq!(inserted[0].role, Role::System);
}

#[test]
fn body_uses_string_content_and_json_object_format() {
    let request = CompletionRequest {
        messages: vec![
            Message::new(Role::System, "sys"),
            Message::new(Role::User, " hi "),
        ],
        response_format: Some(format()),
        reasoning_effort: Some("lowest".to_owned()),
        ..CompletionRequest::default()
    };
    let body = body(&preset(), &request).expect("body");
    assert_eq!(body["model"], "deepseek-chat");
    assert_eq!(body["reasoning_effort"], "none");
    assert_eq!(body["response_format"], json!({"type": "json_object"}));
    assert_eq!(body["stream_options"], json!({"include_usage": true}));
    assert_eq!(body["temperature"], 1);
    assert_eq!(
        body["messages"][1],
        json!({"role": "user", "content": "hi"})
    );
    assert_eq!(body["messages"][0]["role"], "system");
}

#[test]
fn input_token_estimate_counts_bytes() {
    let request = CompletionRequest {
        messages: vec![
            Message::new(Role::User, "abcd"),
            Message::new(Role::Assistant, "  "),
        ],
        reasoning_effort: Some("high".to_owned()),
        ..CompletionRequest::default()
    };
    assert_eq!(
        estimate_input_tokens(&preset(), &request).expect("estimate"),
        64 + 8 + 4 + 16
    );
}

fn stream(chunks: &[&str]) -> Result<crate::ai::CompletionResult, Error> {
    let mut receipt = Receipt::new("deepseek-chat");
    let mut stream = ChatStream::new(&mut receipt);
    for chunk in chunks {
        if stream.accept(chunk.as_bytes())? {
            break;
        }
    }
    stream.finish()
}

const FINISH: &str = r#"{"id":"c1","choices":[{"index":0,"delta":{},"finish_reason":"stop"}]}"#;
const USAGE: &str = r#"{"id":"c1","model":"ds","choices":[],"usage":{"prompt_tokens":3,"completion_tokens":2,"total_tokens":5,"prompt_tokens_details":{"cached_tokens":1},"completion_tokens_details":{"reasoning_tokens":1}}}"#;

#[test]
fn chat_stream_accumulates_text_and_usage() {
    let result = stream(&[
        r#"{"id":"c1","choices":[{"index":0,"delta":{"content":"hi ","reasoning_content":"hidden"}}]}"#,
        r#"{"id":"c1","choices":[{"index":0,"delta":{"content":"there"}}]}"#,
        FINISH,
        USAGE,
        "[DONE]",
    ])
    .expect("result");
    assert_eq!(result.text, "hi there");
    assert!(result.usage_reported);
    assert_eq!(
        (
            result.usage.input,
            result.usage.output,
            result.usage.reasoning_output
        ),
        (3, 2, 1)
    );
    assert_eq!(result.model, "ds");
}

type Case<'a> = (&'a [&'a str], &'a str);

fn outcome(chunks: &[&str]) -> String {
    match stream(chunks) {
        Ok(result) => format!("ok {}", result.text),
        Err(Error::Malformed(kind)) => format!("malformed {kind:?}"),
        Err(Error::StreamFailed(text)) => format!("failed {text}"),
        Err(Error::Output(OutputError::Empty)) => "empty".to_owned(),
        Err(Error::StreamIncomplete) => "incomplete".to_owned(),
        Err(Error::OutputTooLarge) => "too large".to_owned(),
        Err(error) => format!("other {error}"),
    }
}

fn delta(id: &str, index: u32, text: &str) -> String {
    format!(r#"{{"id":"{id}","choices":[{{"index":{index},"delta":{{"content":"{text}"}}}}]}}"#)
}

#[test]
fn chat_stream_rejects_protocol_violations() {
    let cases: [Case<'_>; 10] = [
        (&[&delta("c1", 1, "a")], "malformed Chunk"),
        (
            &[r#"{"choices":[{"index":0,"delta":{}},{"index":1,"delta":{}}]}"#],
            "malformed Chunk",
        ),
        (
            &[&delta("c1", 0, "a"), &delta("c2", 0, "b")],
            "malformed Chunk",
        ),
        (&[FINISH, &delta("c1", 0, "late")], "malformed Chunk"),
        (
            &[
                r#"{"choices":[],"usage":{"prompt_tokens":1}}"#,
                r#"{"choices":[],"usage":{"prompt_tokens":2}}"#,
            ],
            "malformed Chunk",
        ),
        (&["{"], "malformed Chunk"),
        (
            &[r#"["c1","model",[{"index":0,"delta":{"content":"a"},"finish_reason":"stop"}]]"#],
            "malformed Chunk",
        ),
        (
            &[r#"{"id":"c1","id":"c1","choices":[]}"#, FINISH],
            "malformed Chunk",
        ),
        (
            &[r#"{"id":"c1","choices":[null]}"#, FINISH],
            "malformed Chunk",
        ),
        (
            &[r#"{"error":{"code":"rate_limit"}}"#],
            "failed error (rate_limit)",
        ),
    ];
    for (chunks, expected) in cases {
        assert_eq!(outcome(chunks), expected, "{chunks:?}");
    }
}

#[test]
fn chat_stream_requires_stop_and_text() {
    let big = delta("c1", 0, &"a".repeat((1 << 20) + 1));
    let cases: [Case<'_>; 5] = [
        (
            &[
                r#"{"id":"c1","choices":[{"index":0,"delta":{"content":"a"},"finish_reason":"length"}]}"#,
                "[DONE]",
            ],
            "incomplete",
        ),
        (&[&delta("c1", 0, "a")], "incomplete"),
        (&[FINISH], "empty"),
        (&[&big], "too large"),
        (&[&delta("c1", 0, "a"), FINISH, "[DONE]", "ignored"], "ok a"),
    ];
    for (chunks, expected) in cases {
        assert_eq!(outcome(chunks), expected);
    }
}

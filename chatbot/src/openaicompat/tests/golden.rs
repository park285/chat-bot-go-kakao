use std::num::NonZeroU32;
use std::sync::Arc;
use std::time::Duration;

use base64ct::{Base64, Encoding as _};
use serde_json::{Map, Value, json};

use super::support::{Captured, Observed, Reply, Server};
use crate::ai::attempt::Policy;
use crate::ai::llm::OutputError;
use crate::ai::{
    CompletionRequest, ImageGenerationRequest, InputImage, Message, ResponseFormat, Role,
    TokenUsage, Video, WebSearch, transport,
};
use crate::openaicompat::{Client, Error, Provider, Settings, Unsupported};
use crate::platform::analytics::{Billing, Observation, Recorder};
use crate::platform::errorchain::Chain;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const HEADERS: [&str; 6] = [
    "authorization",
    "content-type",
    "accept",
    "openai-organization",
    "openai-project",
    "openai-beta",
];

fn text(value: &Value, key: &str) -> String {
    value
        .get(key)
        .and_then(Value::as_str)
        .unwrap_or_default()
        .to_owned()
}

fn images(value: &Value) -> Vec<InputImage> {
    value
        .as_array()
        .into_iter()
        .flatten()
        .map(|image| InputImage {
            data: Base64::decode_vec(&text(image, "data_b64"))
                .unwrap_or_default()
                .into(),
            mime_type: text(image, "mime"),
            detail: text(image, "detail"),
        })
        .collect()
}

fn role(name: &str) -> Role {
    match name {
        "system" => Role::System,
        "developer" => Role::Developer,
        "assistant" => Role::Assistant,
        _ => Role::User,
    }
}

fn web_search(mode: &str) -> WebSearch {
    match mode {
        "allowed" => WebSearch::Allowed,
        "required" => WebSearch::Required,
        _ => WebSearch::Disabled,
    }
}

fn completion(value: &Value) -> CompletionRequest {
    let messages = value["messages"]
        .as_array()
        .into_iter()
        .flatten()
        .map(|message| Message {
            cache_breakpoint: message["cache"].as_bool().unwrap_or_default(),
            ..Message::new(role(&text(message, "role")), text(message, "content"))
        });
    let format = value
        .get("format")
        .filter(|format| format.is_object())
        .map(|format| ResponseFormat {
            name: text(format, "name"),
            schema: format["schema"].as_object().cloned().unwrap_or_default(),
            strict: format["strict"].as_bool().unwrap_or_default(),
        });
    CompletionRequest {
        messages: messages.collect(),
        input_images: images(&value["images"]),
        videos: value["videos"]
            .as_array()
            .into_iter()
            .flatten()
            .map(|url| Video::new(url.as_str().unwrap_or_default()))
            .collect(),
        cache_key: crate::ai::specified(&text(value, "cache_key")),
        web_search: web_search(&text(value, "web_search")),
        max_tool_calls: value["max_tool_calls"]
            .as_u64()
            .and_then(|count| u32::try_from(count).ok())
            .and_then(NonZeroU32::new),
        disable_retries: true,
        reasoning_effort: crate::ai::specified(&text(value, "effort")),
        model: crate::ai::specified(&text(value, "model")),
        response_format: format,
        ..CompletionRequest::default()
    }
}

fn image_request(value: &Value) -> ImageGenerationRequest {
    ImageGenerationRequest {
        prompt: text(value, "prompt"),
        instructions: crate::ai::specified(&text(value, "instructions")),
        model: crate::ai::specified(&text(value, "model")),
        size: crate::ai::specified(&text(value, "size")),
        quality: crate::ai::specified(&text(value, "quality")),
        moderation: crate::ai::specified(&text(value, "moderation")),
        action: crate::ai::specified(&text(value, "action")),
        output_format: crate::ai::specified(&text(value, "output_format")),
        input_images: images(&value["images"]),
        input_fidelity: crate::ai::specified(&text(value, "input_fidelity")),
    }
}

fn reply(response: &Value) -> Reply {
    let body = match response
        .get("body_b64")
        .and_then(Value::as_str)
        .filter(|body| !body.is_empty())
    {
        Some(encoded) => Base64::decode_vec(encoded).expect("body"),
        None => text(response, "body").into_bytes(),
    };
    let headers: Vec<(String, String)> = response["headers"]
        .as_object()
        .into_iter()
        .flatten()
        .map(|(name, value)| (name.clone(), value.as_str().unwrap_or_default().to_owned()))
        .collect();
    let pairs: Vec<(&str, &str)> = headers
        .iter()
        .map(|(name, value)| (name.as_str(), value.as_str()))
        .collect();
    let status = response["status"]
        .as_u64()
        .and_then(|status| u16::try_from(status).ok())
        .unwrap_or(200);
    Reply::Full(super::support::response(status, &pairs, &body))
}

fn billing(billing: &Billing) -> Value {
    let mut out = Map::new();
    out.insert("service_tier".into(), json!(billing.service_tier));
    if let Some(count) = billing.billable_search_requests {
        out.insert("billable_search_requests".into(), json!(count));
    }
    if let Some(image) = billing.image {
        out.insert(
            "image".into(),
            json!({"text_input": image.text_input, "image_input": image.image_input}),
        );
    }
    Value::Object(out)
}

fn usage(usage: &TokenUsage) -> Value {
    json!({"input": usage.input, "output": usage.output, "total": usage.total, "cached_input": usage.cached_input, "cache_write": usage.cache_write, "reasoning_output": usage.reasoning_output})
}

fn observation(observation: &Observation) -> Value {
    let usage = observation.usage;
    json!({
        "provider": observation.provider.as_str(), "model": observation.model, "operation": observation.operation,
        "outcome": observation.outcome.map_or("", |outcome| outcome.as_str()),
        "usage": {"reported": usage.reported, "input": usage.input, "output": usage.output, "cached_input": usage.cached_input, "cache_write": usage.cache_write, "reasoning_output": usage.reasoning_output},
        "billing": billing(&observation.billing), "search_requests": observation.search_requests,
        "additional_cost_unknown": observation.additional_cost_unknown,
    })
}

fn classify(error: &Error) -> String {
    let status =
        |prefix: &str, status: &crate::ai::StatusError| format!("{prefix}:{}", status.status);
    match error {
        Error::Status(error) => status("status", error),
        Error::InputTokenCountUnavailable(error) => status("input_token_unsupported", error),
        Error::Refused(Some(error)) => status("image_refused", error),
        Error::Refused(None) => "image_refused".to_owned(),
        Error::WebSearchNotObserved => "web_search_not_observed".to_owned(),
        Error::Output(OutputError::Refusal) => "refusal".to_owned(),
        Error::Output(OutputError::Empty) => "empty_output".to_owned(),
        Error::OutputTooLarge => "too_large".to_owned(),
        Error::StreamFailed(_) => "stream_failed".to_owned(),
        Error::Malformed(_) => "malformed".to_owned(),
        Error::StreamIncomplete => "incomplete".to_owned(),
        Error::ImageStreamIncomplete => "image_incomplete".to_owned(),
        Error::NoImage => "no_image".to_owned(),
        Error::Unsupported(Unsupported::VideoInput) => "video_unsupported".to_owned(),
        _ => "other".to_owned(),
    }
}

fn detail(error: &Error) -> String {
    match error {
        Error::Status(status)
        | Error::InputTokenCountUnavailable(status)
        | Error::Refused(Some(status)) => status.to_string(),
        Error::StreamFailed(_) => Chain(error).to_string(),
        _ => String::new(),
    }
}

fn completion_json(result: &crate::ai::CompletionResult) -> Value {
    let citations: Vec<Value> = result
        .citations
        .iter()
        .map(|citation| json!({"title": citation.title, "url": citation.url}))
        .collect();
    json!({
        "text": result.text, "usage": usage(&result.usage), "usage_reported": result.usage_reported, "billing": billing(&result.billing),
        "additional_cost_unknown": result.additional_cost_unknown, "model": result.model, "web_search_calls": result.web_search_calls,
        "citations": citations,
    })
}

fn image_json(result: &crate::ai::ImageGenerationResult) -> Value {
    json!({
        "text": result.text, "usage": usage(&result.usage), "usage_reported": result.usage_reported, "billing": billing(&result.billing),
        "image_b64": Base64::encode_string(&result.image_data), "mime": result.mime_type, "model": result.model,
    })
}

async fn execute(client: &Client, case: &Value) -> Result<Value, Error> {
    let deadline = tokio::time::Instant::now() + Duration::from_secs(30);
    match text(case, "op").as_str() {
        "complete" => client
            .complete(&completion(&case["request"]), deadline)
            .await
            .map(|result| completion_json(&result)),
        "tokens" => client
            .count_input_tokens(&completion(&case["request"]), deadline)
            .await
            .map(|count| json!({"count": count})),
        "image" => client
            .generate_image(&image_request(&case["image"]), deadline)
            .await
            .map(|result| image_json(&result)),
        _ => client
            .generate_image_edit(&image_request(&case["image"]), deadline)
            .await
            .map(|result| image_json(&result)),
    }
}

fn find(haystack: &[u8], needle: &[u8]) -> Option<usize> {
    haystack
        .windows(needle.len())
        .position(|window| window == needle)
}

fn part(head: &str, value: &[u8]) -> Value {
    let disposition = head.lines().next().unwrap_or_default();
    let attribute = |name: &str| {
        disposition
            .split(';')
            .find_map(|piece| {
                piece
                    .trim()
                    .strip_prefix(name)
                    .map(|value| value.trim_matches('"').to_owned())
            })
            .unwrap_or_default()
    };
    let (name, filename) = (attribute("name="), attribute("filename="));
    let content_type = head
        .lines()
        .find_map(|line| line.strip_prefix("Content-Type: "))
        .unwrap_or_default();
    let mut entry = json!({"name": name, "filename": filename, "content_type": content_type});
    if filename.is_empty() {
        entry["value"] = json!(String::from_utf8_lossy(value));
    } else {
        entry["value_b64"] = json!(Base64::encode_string(value));
    }
    entry
}

fn multipart(content_type: &str, body: &[u8]) -> Value {
    let boundary = content_type.split("boundary=").nth(1).expect("boundary");
    let delimiter = format!("\r\n--{boundary}");
    let mut rest =
        &body[find(body, boundary.as_bytes()).expect("first boundary") + boundary.len()..];
    let mut fields = Vec::new();
    while let Some(after) = rest.strip_prefix(b"\r\n") {
        let head_end = find(after, b"\r\n\r\n").expect("part head");
        let value_start = head_end + 4;
        let end =
            find(&after[value_start..], delimiter.as_bytes()).expect("part end") + value_start;
        fields.push(part(
            &String::from_utf8_lossy(&after[..head_end]),
            &after[value_start..end],
        ));
        rest = &after[end + delimiter.len()..];
    }
    Value::Array(fields)
}

fn captured(request: &Captured) -> Value {
    let mut parts = request.request_line().split(' ');
    let method = parts.next().unwrap_or_default();
    let path = parts.next().unwrap_or_default();
    let mut headers = Map::new();
    for name in HEADERS {
        if let Some(value) = request.header(name).filter(|value| !value.is_empty()) {
            headers.insert(name.into(), json!(value));
        }
    }
    let content_type = request.header("content-type").unwrap_or_default();
    let body = if content_type.starts_with("multipart/") {
        headers.insert("content-type".into(), json!("multipart/form-data"));
        multipart(content_type, &request.body)
    } else {
        serde_json::from_slice(&request.body)
            .unwrap_or_else(|_| json!(String::from_utf8_lossy(&request.body)))
    };
    json!({"method": method, "path": path, "headers": headers, "body": body})
}

const SINGLE_ATTEMPT: Policy = Policy {
    max_attempts: NonZeroU32::MIN,
    header_timeout: Duration::from_secs(30),
    hedge_after: None,
    observer: None,
};

async fn replay(case: &Value) -> Value {
    let server = Server::start(vec![reply(&case["response"]), reply(&case["response"])]).await;
    let observed = Arc::new(Observed::default());
    let recorder: Arc<dyn Recorder> = observed.clone();
    let provider = match text(&case["client"], "provider").as_str() {
        "deepseek_chat_completions" => Provider::DeepSeekChatCompletions,
        _ => Provider::OpenAiResponses,
    };
    let (model, effort) = (
        text(&case["client"], "model"),
        text(&case["client"], "effort"),
    );
    let settings = Settings {
        provider,
        base_url: &server.base_url,
        api_key: "fixture-key",
        model: &model,
        reasoning_effort: &effort,
        policy: SINGLE_ATTEMPT,
        breaker: None,
    };
    let http = transport::client(Duration::from_secs(5), Duration::from_secs(90), 4).expect("http");
    let client = Client::new(&settings, http, Some(recorder)).expect("client");
    let outcome = execute(&client, case).await;
    let mut output = Map::new();
    match &outcome {
        Ok(result) => output.extend([
            ("result".into(), result.clone()),
            ("error_class".into(), json!("")),
            ("error_detail".into(), json!("")),
        ]),
        Err(error) => output.extend([
            ("error_class".into(), json!(classify(error))),
            ("error_detail".into(), json!(detail(error))),
        ]),
    }
    output.insert(
        "captured".into(),
        server.requests().iter().map(captured).collect(),
    );
    output.insert(
        "observations".into(),
        observed.taken().iter().map(observation).collect(),
    );
    Value::Object(output)
}

#[tokio::test]
async fn golden_cases_replay() {
    let mut failures = Vec::new();
    let mut count = 0;
    for line in GOLDEN.lines().filter(|line| !line.trim().is_empty()) {
        let golden: Value = serde_json::from_str(line).expect("golden line");
        let actual = replay(&golden["case"]).await;
        count += 1;
        if actual != golden["expect"] {
            failures.push(format!(
                "{}: expected {} got {actual}",
                golden["id"], golden["expect"]
            ));
        }
    }
    assert!(count >= 60, "golden corpus too small: {count}");
    assert!(failures.is_empty(), "{}", failures.join("\n"));
}

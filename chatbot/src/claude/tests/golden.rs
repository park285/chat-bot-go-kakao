use std::num::NonZeroU32;

use base64ct::{Base64, Encoding};
use serde::Deserialize;
use serde_json::{Map, Value};

use super::super::{
    BuildError, Client, CompleteError, CompleteFailure, CountError, Invalid, ProviderError,
    Settings,
};
use super::{API_KEY, WORKSPACE};
use crate::ai::exchange::SharedRecorder;
use crate::ai::exchange::tests::support::{Recorded, Reply, Stub, deadline, http, policy};
use crate::ai::{
    CompletionRequest, CompletionResult, InputImage, Message, ResponseFormat, Role, Video,
    WebSearch, provider_status, provider_transport,
};
use crate::platform::analytics::Observation;
use crate::platform::errorchain::Chain;
use crate::tests::support::json::canonical;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const MODEL: &str = "claude-probe-model";
const DEFAULT_STREAM: &str = "event: message_start\ndata: {\"type\":\"message_start\",\"message\":{\"id\":\"m\",\"type\":\"message\",\"role\":\"assistant\",\"model\":\"served\",\"content\":[],\"stop_reason\":null,\"usage\":{\"input_tokens\":3,\"output_tokens\":1}}}\n\nevent: content_block_start\ndata: {\"type\":\"content_block_start\",\"index\":0,\"content_block\":{\"type\":\"text\",\"text\":\"ok\"}}\n\nevent: content_block_stop\ndata: {\"type\":\"content_block_stop\",\"index\":0}\n\nevent: message_delta\ndata: {\"type\":\"message_delta\",\"delta\":{\"stop_reason\":\"end_turn\"},\"usage\":{\"output_tokens\":2}}\n\nevent: message_stop\ndata: {\"type\":\"message_stop\"}\n\n";

#[derive(Deserialize)]
struct Line {
    name: String,
    op: String,
    case: Case,
    want: Want,
}

#[derive(Deserialize, Default)]
#[serde(default)]
struct Case {
    messages: Vec<CaseMessage>,
    images: Vec<CaseImage>,
    videos: Vec<String>,
    web: String,
    max_tool_calls: i64,
    effort: String,
    model: String,
    schema: Option<Map<String, Value>>,
    streams: Vec<String>,
    status: u16,
    error_body: String,
    content_type: String,
    request_id: String,
    count_body: String,
    count_type: String,
}

#[derive(Deserialize, Default)]
#[serde(default)]
struct CaseMessage {
    role: String,
    content: String,
    cache: bool,
}

#[derive(Deserialize, Default)]
#[serde(default)]
struct CaseImage {
    b64: String,
    mime: String,
}

#[derive(Deserialize, Default, Debug, PartialEq, Eq)]
#[serde(default)]
struct Want {
    bodies: Vec<String>,
    error: String,
    classes: Vec<String>,
    result: Option<WantResult>,
    count: u64,
    observation: Option<WantObservation>,
}

#[derive(Deserialize, Default, Debug, PartialEq, Eq)]
#[serde(default)]
struct WantResult {
    text: String,
    model: String,
    input: i64,
    output: i64,
    total: i64,
    cached: i64,
    write: i64,
    usage_reported: bool,
    web_search_calls: i64,
    additional_cost_unknown: bool,
    citations: Vec<WantCitation>,
}

#[derive(Deserialize, Default, Debug, PartialEq, Eq)]
#[serde(default)]
struct WantCitation {
    title: String,
    url: String,
}

#[derive(Deserialize, Default, Debug, PartialEq, Eq)]
#[serde(default)]
struct WantObservation {
    outcome: String,
    model: String,
    operation: String,
    reported: bool,
    input: i64,
    output: i64,
    cached_input: i64,
    cache_write: i64,
    search_requests: i64,
    additional_cost_unknown: bool,
}

fn role(name: &str) -> Role {
    match name {
        "system" => Role::System,
        "developer" => Role::Developer,
        "assistant" => Role::Assistant,
        _ => Role::User,
    }
}

fn message(case: &CaseMessage) -> Message {
    let message = Message::new(role(&case.role), case.content.as_str());
    if case.cache {
        message.cached()
    } else {
        message
    }
}

fn image(case: &CaseImage) -> InputImage {
    InputImage {
        data: Base64::decode_vec(&case.b64)
            .expect("golden image base64")
            .into(),
        mime_type: case.mime.clone(),
        detail: String::new(),
    }
}

fn request(case: &Case) -> CompletionRequest {
    CompletionRequest {
        messages: case.messages.iter().map(message).collect(),
        input_images: case.images.iter().map(image).collect(),
        videos: case.videos.iter().cloned().map(Video::new).collect(),
        web_search: match case.web.as_str() {
            "allowed" => WebSearch::Allowed,
            "required" => WebSearch::Required,
            _ => WebSearch::Disabled,
        },
        max_tool_calls: u32::try_from(case.max_tool_calls)
            .ok()
            .and_then(NonZeroU32::new),
        reasoning_effort: crate::ai::specified(&case.effort),
        model: crate::ai::specified(&case.model),
        response_format: case.schema.clone().map(|schema| ResponseFormat {
            name: "answer".to_owned(),
            schema,
            strict: true,
        }),
        ..CompletionRequest::default()
    }
}

fn or<'a>(value: &'a str, fallback: &'a str) -> &'a str {
    if value.is_empty() { fallback } else { value }
}

fn respond(case: &Case, status: u16, content_type: &str, body: &str) -> Reply {
    let reply = Reply::new(status, content_type, body.as_bytes().to_vec());
    if case.request_id.is_empty() {
        reply
    } else {
        reply.header("Request-Id", &case.request_id)
    }
}

fn replies(case: &Case, op: &str) -> Vec<Reply> {
    if case.status != 0 {
        return vec![respond(
            case,
            case.status,
            "application/json",
            &case.error_body,
        )];
    }
    if op == "count" {
        let body = or(&case.count_body, r#"{"input_tokens": 321}"#);
        let content_type = or(&case.count_type, "application/json");
        return vec![respond(case, 200, content_type, body)];
    }
    let content_type = or(&case.content_type, "text/event-stream");
    if case.streams.is_empty() {
        return vec![respond(case, 200, content_type, DEFAULT_STREAM)];
    }
    case.streams
        .iter()
        .map(|stream| respond(case, 200, content_type, stream))
        .collect()
}

fn provider_classes(error: &(dyn std::error::Error + 'static)) -> Vec<String> {
    let mut found = vec!["provider".to_owned()];
    found.extend(provider_status(error).map(|status| format!("status:{}", status.status)));
    found.extend(provider_transport(error).map(|_| "net".to_owned()));
    found
}

fn provider_failure(
    failure: &ProviderError,
    error: &(dyn std::error::Error + 'static),
) -> Vec<String> {
    match failure {
        ProviderError::Deadline(_) => vec!["deadline".to_owned()],
        _ => provider_classes(error),
    }
}

fn build_classes(error: &BuildError) -> Vec<String> {
    match error {
        BuildError::VideoInputUnsupported => vec!["video_unsupported".to_owned()],
        _ => Vec::new(),
    }
}

fn complete_classes(error: &CompleteError) -> Vec<String> {
    let mut found = match &error.failure {
        CompleteFailure::Build(build) => build_classes(build),
        CompleteFailure::Stream(failure) => provider_failure(failure, error),
        CompleteFailure::Validate(Invalid::Refused(_)) => vec!["refused".to_owned()],
        CompleteFailure::Accumulate(_) | CompleteFailure::Validate(_) => vec!["invalid".to_owned()],
    };
    found.sort();
    found
}

fn count_classes(error: &CountError) -> Vec<String> {
    let mut found = match error {
        CountError::Build(build) => build_classes(build),
        CountError::Provider(failure) => provider_failure(failure, error),
        CountError::InvalidCount => vec!["invalid".to_owned()],
    };
    found.sort();
    found
}

fn result_of(result: &CompletionResult) -> WantResult {
    WantResult {
        text: result.text.clone(),
        model: result.model.clone(),
        input: result.usage.input,
        output: result.usage.output,
        total: result.usage.total,
        cached: result.usage.cached_input,
        write: result.usage.cache_write,
        usage_reported: result.usage_reported,
        web_search_calls: result.web_search_calls,
        additional_cost_unknown: result.additional_cost_unknown,
        citations: result
            .citations
            .iter()
            .map(|citation| WantCitation {
                title: citation.title.clone(),
                url: citation.url.clone(),
            })
            .collect(),
    }
}

fn observation_of(observations: &[Observation]) -> Option<WantObservation> {
    let (first, last) = (observations.first()?, observations.last()?);
    let sum = |field: fn(&Observation) -> i64| observations.iter().map(field).sum();
    Some(WantObservation {
        outcome: last
            .outcome
            .map_or_else(String::new, |outcome| outcome.as_str().to_owned()),
        model: last.model.clone(),
        operation: last.operation.clone(),
        reported: first.usage.reported,
        input: sum(|observation| observation.usage.input),
        output: sum(|observation| observation.usage.output),
        cached_input: sum(|observation| observation.usage.cached_input),
        cache_write: sum(|observation| observation.usage.cache_write),
        search_requests: sum(|observation| observation.search_requests),
        additional_cost_unknown: observations
            .iter()
            .any(|observation| observation.additional_cost_unknown),
    })
}

struct Outcome {
    error: String,
    classes: Vec<String>,
    result: Option<WantResult>,
    count: u64,
}

async fn complete(client: &Client, case: &Case) -> Outcome {
    match client.complete(&request(case), deadline(), None).await {
        Ok(result) => Outcome {
            error: String::new(),
            classes: Vec::new(),
            result: Some(result_of(&result)),
            count: 0,
        },
        Err(error) => Outcome {
            error: Chain(&error).to_string(),
            classes: complete_classes(&error),
            result: Some(result_of(&error.result)),
            count: 0,
        },
    }
}

async fn count(client: &Client, case: &Case) -> Outcome {
    let (error, classes, count) = match client.count_input_tokens(&request(case), deadline()).await
    {
        Ok(count) => (String::new(), Vec::new(), count),
        Err(error) => (Chain(&error).to_string(), count_classes(&error), 0),
    };
    Outcome {
        error,
        classes,
        result: None,
        count,
    }
}

fn client(url: &str, recorded: &std::sync::Arc<Recorded>) -> Client {
    let sink: SharedRecorder = recorded.clone();
    let settings = Settings {
        base_url: url,
        api_key: API_KEY,
        workspace_id: WORKSPACE,
        model: MODEL,
        effort: "medium",
    };
    Client::new(settings, http(), policy(1, None))
        .expect("client")
        .with_recorder(sink)
}

async fn replay(line: &Line) {
    let stub = Stub::start(replies(&line.case, &line.op)).await;
    let recorded = std::sync::Arc::new(Recorded::default());
    let client = client(&stub.url, &recorded);
    let outcome = if line.op == "count" {
        count(&client, &line.case).await
    } else {
        complete(&client, &line.case).await
    };
    let bodies: Vec<String> = stub
        .captured()
        .into_iter()
        .map(|captured| canonical(&String::from_utf8(captured.body).expect("utf-8 body")))
        .collect();
    let wanted: Vec<String> = line
        .want
        .bodies
        .iter()
        .map(|body| canonical(body))
        .collect();
    assert_eq!(bodies, wanted, "{}", line.name);
    let actual = Want {
        bodies: line.want.bodies.clone(),
        error: outcome.error,
        classes: outcome.classes,
        result: outcome.result,
        count: outcome.count,
        observation: observation_of(&recorded.observations()),
    };
    assert_eq!(actual, line.want, "{}", line.name);
}

#[tokio::test]
async fn golden_cases_replay_identically() {
    let lines: Vec<Line> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden line"))
        .collect();
    assert!(lines.len() > 200, "{}", lines.len());
    for line in &lines {
        replay(line).await;
    }
}

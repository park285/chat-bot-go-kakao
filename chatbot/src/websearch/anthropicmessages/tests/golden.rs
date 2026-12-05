use std::sync::Arc;

use serde::Deserialize;

use super::super::{Client, Error, ResponseError, StreamError};
use super::{QUERY, settings};
use crate::ai::exchange::SharedRecorder;
use crate::ai::exchange::tests::support::{Recorded, Reply, Stub, deadline, http, policy};
use crate::ai::{Failure, provider_status};
use crate::platform::analytics::Observation;
use crate::platform::errorchain::Chain;
use crate::websearch::Grounding;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");

#[derive(Deserialize)]
struct Case {
    name: String,
    status: u16,
    content_type: String,
    body: String,
    max_uses: u64,
    query: String,
    want: Want,
}

#[derive(Deserialize)]
struct Want {
    request_body: Option<String>,
    error: String,
    classes: Vec<String>,
    result: Option<WantResult>,
    observation: Option<WantObservation>,
}

#[derive(Deserialize, Debug, PartialEq, Eq)]
struct WantResult {
    brief: String,
    sources: Vec<WantSource>,
    search_requests: i64,
}

#[derive(Deserialize, Debug, PartialEq, Eq)]
struct WantSource {
    title: String,
    url: String,
}

#[derive(Deserialize, Debug, PartialEq, Eq)]
struct WantObservation {
    outcome: String,
    reported: bool,
    input: i64,
    output: i64,
    cached_input: i64,
    cache_write: i64,
    search_requests: i64,
}

fn reply(case: &Case) -> Reply {
    let headers = if case.content_type == "-" {
        Vec::new()
    } else {
        vec![("Content-Type".to_owned(), case.content_type.clone())]
    };
    Reply::Respond {
        status: case.status,
        headers,
        body: case.body.clone().into_bytes(),
    }
}

fn classes(error: &Error) -> Vec<String> {
    let mut found: Vec<String> = std::iter::successors(
        Some(error as &(dyn std::error::Error + 'static)),
        |current| current.source(),
    )
    .filter_map(|current| current.downcast_ref::<Failure>())
    .map(|failure| match failure {
        Failure::MalformedProviderEnvelope => "malformed".to_owned(),
        Failure::StreamFailed => "stream_failed".to_owned(),
        Failure::StreamIncomplete => "stream_incomplete".to_owned(),
        other => other.to_string(),
    })
    .collect();
    match error {
        Error::Stream(StreamError::TooLarge) => found.push("too_large".to_owned()),
        Error::Response(ResponseError::SearchToolFailed(_)) => {
            found.push("search_tool_failed".to_owned());
        }
        _ => {}
    }
    found.extend(provider_status(error).map(|status| format!("status:{}", status.status)));
    found.sort();
    found
}

fn result_of(grounding: Grounding) -> WantResult {
    WantResult {
        brief: grounding.brief,
        sources: grounding
            .sources
            .into_iter()
            .map(|source| WantSource {
                title: source.title,
                url: source.url,
            })
            .collect(),
        search_requests: grounding.search_requests,
    }
}

fn observation_of(observation: &Observation) -> WantObservation {
    WantObservation {
        outcome: observation
            .outcome
            .map_or_else(String::new, |outcome| outcome.as_str().to_owned()),
        reported: observation.usage.reported,
        input: observation.usage.input,
        output: observation.usage.output,
        cached_input: observation.usage.cached_input,
        cache_write: observation.usage.cache_write,
        search_requests: observation.search_requests,
    }
}

fn check_outcome(case: &Case, outcome: Result<Grounding, Error>) {
    let name = &case.name;
    match outcome {
        Ok(grounding) => assert_eq!(Some(result_of(grounding)), case.want.result, "{name}"),
        Err(error) => {
            assert_eq!(Chain(&error).to_string(), case.want.error, "{name}");
            assert_eq!(classes(&error), case.want.classes, "{name}");
        }
    }
}

async fn check(case: Case) {
    let stub = Stub::start(vec![reply(&case)]).await;
    let mut configured = settings(&stub.url);
    configured.max_uses = case.max_uses;
    configured.model = "probe-model";
    let recorded = Arc::new(Recorded::default());
    let sink: SharedRecorder = recorded.clone();
    let client = Client::new(configured, http(), policy(1, None))
        .expect("client")
        .with_recorder(sink);
    let query = if case.query.is_empty() {
        QUERY
    } else {
        case.query.as_str()
    };
    check_outcome(&case, client.ground_until(query, deadline()).await);
    let name = &case.name;
    let bodies: Vec<String> = stub
        .captured()
        .into_iter()
        .map(|request| String::from_utf8(request.body).expect("utf8 body"))
        .collect();
    assert_eq!(bodies.first().cloned(), case.want.request_body, "{name}");
    let observed = recorded.observations().first().map(observation_of);
    assert_eq!(observed, case.want.observation, "{name}");
}

#[tokio::test]
async fn golden_cases_match_recorded_outputs() {
    for line in GOLDEN.lines() {
        check(serde_json::from_str(line).expect("golden line")).await;
    }
}

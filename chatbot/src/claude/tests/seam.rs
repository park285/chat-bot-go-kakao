use std::time::Duration;

use super::{SEARCHED, ask, message_sse, recorded, structured_request};
use crate::ai::provider_status;
use crate::claude::exchange::tests::support::{Reply, Stub, deadline};
use crate::claude::{CountError, ProviderError};
use crate::platform::analytics::Outcome;

#[tokio::test]
async fn retryable_status_is_retried_after_retry_after() {
    let stub = Stub::start(vec![
        Reply::json(503, r#"{"error":{"type":"overloaded_error"}}"#).header("Retry-After", "1"),
        Reply::events(message_sse(SEARCHED)),
    ])
    .await;
    let (client, recorded) = recorded(&stub.url, 3, None);
    let started = std::time::Instant::now();
    let result = client
        .complete(&structured_request(), deadline(), None)
        .await
        .expect("complete");
    assert_eq!(result.text, r#"{"answer":"ok"}"#);
    assert!(started.elapsed() >= Duration::from_secs(1));
    assert_eq!(stub.captured().len(), 2);
    assert_eq!(recorded.outcomes(), [Outcome::Failed, Outcome::Succeeded]);
}

#[tokio::test]
async fn stalled_attempt_is_hedged_and_canceled() {
    let stub = Stub::start(vec![
        Reply::stall("text/event-stream"),
        Reply::events(message_sse(SEARCHED)),
    ])
    .await;
    let (client, recorded) = recorded(&stub.url, 3, Some(Duration::from_millis(200)));
    let result = client
        .complete(&structured_request(), deadline(), None)
        .await
        .expect("complete");
    assert_eq!(result.text, r#"{"answer":"ok"}"#);
    assert_eq!(stub.captured().len(), 2);
    let mut outcomes = recorded.outcomes();
    outcomes.sort_by_key(|outcome| outcome.as_str());
    assert_eq!(outcomes, [Outcome::Canceled, Outcome::Succeeded]);
    let succeeded = recorded
        .observations()
        .into_iter()
        .find(|observation| observation.outcome == Some(Outcome::Succeeded))
        .expect("succeeded observation");
    assert_eq!(succeeded.usage.input, 150);
    assert_eq!(succeeded.search_requests, 1);
}

#[tokio::test]
async fn client_errors_are_not_retried() {
    let stub = Stub::start(vec![
        Reply::json(400, r#"{"error":{"type":"invalid_request_error"}}"#)
            .header("request-id", "req_1"),
        Reply::events(message_sse(SEARCHED)),
    ])
    .await;
    let (client, recorded) = recorded(&stub.url, 3, None);
    let error = client
        .complete(&ask("q"), deadline(), None)
        .await
        .expect_err("bad request");
    assert_eq!(
        provider_status(&error).map(|status| status.status),
        Some(400)
    );
    assert_eq!(
        error.to_string(),
        "stream claude message: claude status 400 type=invalid_request_error request_id=req_1: claude provider request failed"
    );
    assert_eq!(stub.captured().len(), 1);
    assert_eq!(recorded.outcomes(), [Outcome::Failed]);
}

#[tokio::test]
async fn token_counting_is_not_hedged() {
    let stub = Stub::start(vec![
        Reply::stall("application/json"),
        Reply::json(200, r#"{"input_tokens": 7}"#),
    ])
    .await;
    let (client, recorded) = recorded(&stub.url, 3, Some(Duration::from_millis(50)));
    let error = client
        .count_input_tokens(
            &ask("q"),
            tokio::time::Instant::now() + Duration::from_millis(400),
        )
        .await
        .expect_err("deadline");
    assert!(
        matches!(error, CountError::Provider(ProviderError::Deadline(_))),
        "{error:?}"
    );
    assert_eq!(stub.captured().len(), 1);
    assert!(recorded.observations().is_empty());
}

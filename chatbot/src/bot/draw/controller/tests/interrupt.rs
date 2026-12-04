use std::sync::atomic::Ordering;
use std::time::Duration;

use super::{Fake, Harness, LIMIT, locked};
use crate::bot::draw::controller::Base;
use crate::bot::draw::tests::support::{BRIEF, grounding_reply, image_reply};
use crate::bot::types::JobOutcome;
use crate::inbox::Outcome;
use crate::openaicompat::tests::support::{Reply, stream_headers};

const SETTLE_AFTER: Duration = Duration::from_millis(300);

#[tokio::test]
async fn interruptions_before_the_provider_call_are_refunded() {
    let harness = Harness::new(vec![Reply::Stall(stream_headers())]).await;
    harness.submit(Base::Previous).await;
    let settled = harness.interrupt(SETTLE_AFTER, JobOutcome::Timeout).await;
    assert_eq!(settled, Outcome::Timeout);
    assert_eq!(
        harness.replies(),
        ["accepted", "failed", &format!("remaining {LIMIT}/{LIMIT}")]
    );
    assert_eq!(harness.used().await, 0);
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 0);
    harness.close().await;
}

#[tokio::test]
async fn interruptions_after_the_provider_start_stay_unknown() {
    let replies = vec![grounding_reply(1, BRIEF), Reply::Stall(stream_headers())];
    let harness = Harness::new(replies).await;
    harness.submit(Base::Previous).await;
    let settled = harness.interrupt(SETTLE_AFTER, JobOutcome::Timeout).await;
    assert_eq!(settled, Outcome::Unknown);
    assert_eq!(
        harness.replies(),
        [
            "accepted",
            "unknown",
            &format!("remaining {}/{LIMIT}", LIMIT - 1)
        ]
    );
    assert_eq!(harness.used().await, 1);
    harness.close().await;
}

#[tokio::test]
async fn delivered_images_are_not_reported_as_failures_after_a_timeout() {
    let fake = Fake::default();
    fake.hang_finalize.store(true, Ordering::SeqCst);
    let harness = Harness::with(vec![grounding_reply(1, BRIEF), image_reply()], fake).await;
    harness.submit(Base::Previous).await;
    let settled = harness.interrupt(SETTLE_AFTER, JobOutcome::Timeout).await;
    assert_eq!(settled, Outcome::Timeout);
    assert_eq!(
        harness.replies(),
        [
            "accepted",
            "mention",
            &format!("remaining {}/{LIMIT}", LIMIT - 1)
        ]
    );
    assert_eq!(locked(&harness.fake().images).len(), 1);
    assert_eq!(harness.used().await, 1);
    harness.close().await;
}

#[tokio::test]
async fn jobs_that_never_start_are_refunded_quietly() {
    let harness = Harness::new(Vec::new()).await;
    harness.submit(Base::Previous).await;
    let job = harness.take_job();
    let settled = (job.settle)(super::context(), JobOutcome::Stale).await;
    assert_eq!(settled, Outcome::Stale);
    assert_eq!(harness.replies(), ["failed"]);
    assert_eq!(harness.used().await, 0);
    harness.close().await;
}

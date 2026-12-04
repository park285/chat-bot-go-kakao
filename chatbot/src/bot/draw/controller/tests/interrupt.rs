use std::sync::atomic::Ordering;

use super::{Fake, Harness, LIMIT, locked};
use crate::bot::draw::controller::Base;
use crate::bot::draw::tests::support::{BRIEF, grounding_reply, image_reply};
use crate::bot::types::JobOutcome;
use crate::inbox::Outcome;
use crate::openaicompat::tests::support::{Reply, stream_headers};

#[tokio::test]
async fn interruptions_before_the_provider_call_are_refunded() {
    let harness = Harness::new(vec![Reply::Stall(stream_headers())]).await;
    harness.submit(Base::Previous).await;
    let grounding = || harness.server.seen() == 1;
    let settled = harness.interrupt_when(grounding, JobOutcome::Timeout).await;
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
    let generating = || harness.server.seen() == 2;
    let settled = harness
        .interrupt_when(generating, JobOutcome::Timeout)
        .await;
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
    let remembering = || !locked(&harness.fake().finalized).is_empty();
    let settled = harness
        .interrupt_when(remembering, JobOutcome::Timeout)
        .await;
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
async fn stale_jobs_are_refunded_with_a_failure_notice() {
    let harness = Harness::new(Vec::new()).await;
    harness.submit(Base::Previous).await;
    let job = harness.take_job();
    let settled = (job.settle)(super::context(), JobOutcome::Stale).await;
    assert_eq!(settled, Outcome::Stale);
    assert_eq!(harness.replies(), ["failed"]);
    assert_eq!(harness.used().await, 0);
    harness.close().await;
}

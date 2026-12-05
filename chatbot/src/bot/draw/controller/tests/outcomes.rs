use std::sync::atomic::Ordering;

use super::{Fake, Harness, LIMIT, PROMPT, context, locked, settings};
use crate::bot::draw::controller::Base;
use crate::bot::draw::tests::support::{BRIEF, empty_image_reply, grounding_reply, image_reply};
use crate::bot::media::ImageSource;
use crate::bot::types::{ImageDownloadResult, JobOutcome};
use crate::inbox::Outcome;
use crate::openaicompat::tests::support::{Reply, json};

fn generation() -> Vec<Reply> {
    vec![grounding_reply(1, BRIEF), image_reply()]
}

#[tokio::test]
async fn generated_images_are_delivered_remembered_and_charged() {
    let harness = Harness::new(generation()).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 1);
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(
        harness.replies(),
        [
            "accepted",
            "mention",
            &format!("remaining {}/{LIMIT}", LIMIT - 1)
        ]
    );
    let images = locked(&harness.fake().images).clone();
    assert_eq!(images.len(), 1);
    assert_eq!(images[0].image_data, &b"hello"[..]);
    assert_eq!(images[0].thread_id, "thread-1");
    assert!(images[0].client_request_id.contains(":image:"));
    assert_eq!(
        locked(&harness.fake().finalized).clone(),
        [(PROMPT.to_owned(), "이미지 생성 완료".to_owned())]
    );
    assert!(
        harness
            .controller
            .has_previous_state(&context())
            .await
            .expect("state")
    );
    assert_eq!(harness.used().await, 1);
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 0);
    harness.close().await;
}

#[tokio::test]
async fn grounding_failures_are_refunded() {
    let harness = Harness::new(vec![grounding_reply(0, BRIEF)]).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(
        harness.replies(),
        ["accepted", "failed", &format!("remaining {LIMIT}/{LIMIT}")]
    );
    assert_eq!(harness.used().await, 0);
    assert!(locked(&harness.fake().images).is_empty());
    harness.close().await;
}

#[tokio::test]
async fn missing_images_are_charged_and_explained() {
    let harness = Harness::new(vec![grounding_reply(1, BRIEF), empty_image_reply()]).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(
        harness.replies(),
        [
            "accepted",
            "no image",
            &format!("remaining {}/{LIMIT}", LIMIT - 1)
        ]
    );
    assert_eq!(harness.used().await, 1);
    harness.close().await;
}

#[tokio::test]
async fn provider_failures_leave_the_outcome_unknown() {
    let replies = vec![grounding_reply(1, BRIEF), Reply::Full(json(500, "{}"))];
    let harness = Harness::new(replies).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Unknown);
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
async fn errors_raised_before_the_provider_call_are_refunded() {
    let fake = Fake::default();
    *locked(&fake.upload) = Some(Ok(ImageDownloadResult {
        data: b"GIF89a".to_vec().into(),
        mime_type: "image/gif".to_owned(),
    }));
    let harness = Harness::with(Vec::new(), fake).await;
    let source = ImageSource::url("https://example.invalid/a.gif").expect("source");
    harness.submit(Base::Upload(source)).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(
        harness.replies(),
        [
            "edit accepted",
            "failed",
            &format!("remaining {LIMIT}/{LIMIT}")
        ]
    );
    assert_eq!(harness.used().await, 0);
    assert!(harness.server.requests().is_empty());
    harness.close().await;
}

#[tokio::test]
async fn rejected_jobs_are_refunded_and_a_redelivery_runs() {
    let harness = Harness::new(generation()).await;
    harness.fake().reject.store(true, Ordering::SeqCst);
    harness.submit(Base::Previous).await;
    let rejected = harness.take_job();
    let settled = (rejected.settle)(context(), JobOutcome::Rejected).await;
    assert_eq!(settled, Outcome::Rejected);
    assert_eq!(harness.replies(), ["bot.draw.queue_full"]);
    assert_eq!(harness.used().await, 0);
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 0);
    harness.fake().reject.store(false, Ordering::SeqCst);
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(harness.used().await, 1);
    assert_eq!(locked(&harness.fake().images).len(), 1);
    harness.close().await;
}

#[tokio::test]
async fn duplicates_of_a_running_draw_report_an_unknown_outcome() {
    let harness = Harness::new(generation()).await;
    harness.submit(Base::Previous).await;
    let first = harness.take_job();
    let duplicate = harness.submit(Base::Previous).await;
    assert_eq!(duplicate.reported(), Outcome::Unknown);
    assert!(locked(&harness.fake().jobs).is_empty());
    (first.run)(context()).await;
    assert_eq!(
        (first.settle)(context(), JobOutcome::Success).await,
        Outcome::Success
    );
    harness.close().await;
}

#[tokio::test]
async fn exhausted_quota_is_explained_before_queueing() {
    let harness = Harness::new(Vec::new()).await;
    for index in 0..LIMIT {
        let mut context = context();
        context.canonical_message_id = format!("seed-{index}");
        let request = crate::bot::quota::DrawRequest::new(
            &context,
            false,
            std::time::Duration::from_secs(60),
        );
        harness
            .quota
            .reserve_draw(request, None)
            .await
            .expect("seed");
    }
    harness.submit(Base::Previous).await;
    assert_eq!(harness.replies(), [format!("exceeded {LIMIT}/{LIMIT}")]);
    assert!(locked(&harness.fake().jobs).is_empty());
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 0);
    harness.close().await;
}

#[tokio::test]
async fn redelivered_finished_draws_are_not_repeated() {
    let harness = Harness::new(generation()).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    harness.replies();
    harness.submit(Base::Previous).await;
    assert!(locked(&harness.fake().jobs).is_empty());
    assert_eq!(harness.replies(), Vec::<String>::new());
    assert_eq!(locked(&harness.fake().images).len(), 1);
    assert_eq!(harness.used().await, 1);
    assert_eq!(harness.fake().held.load(Ordering::SeqCst), 0);
    harness.close().await;
}

#[tokio::test]
async fn exempt_users_are_never_charged() {
    let mut settings = settings();
    settings.exempt_users.insert(super::USER.to_owned());
    let harness = Harness::configured(generation(), Fake::default(), settings).await;
    harness.submit(Base::Previous).await;
    assert_eq!(harness.complete().await, Outcome::Success);
    assert_eq!(harness.replies(), ["accepted", "mention"]);
    assert_eq!(locked(&harness.fake().images).len(), 1);
    assert_eq!(harness.used().await, 0);
    harness.close().await;
}

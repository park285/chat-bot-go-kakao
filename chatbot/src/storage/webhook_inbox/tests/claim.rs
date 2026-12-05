use std::task::Poll;
use std::time::Duration;

use super::{Fixture, Row, body, message, request};
use crate::storage::webhook_inbox::{ClaimResult, Error, Settlement};

const DECODE_FAILURE: &str = "webhook inbox payload decode failed";
const RELEASED_AFTER_CLAIM: &str = "SELECT count(*) FROM iris_webhook_inbox WHERE status = 'pending' AND attempts = 0 AND claim_token IS NULL AND updated_at > created_at";

#[tokio::test]
async fn claim_leases_only_the_partition_head() {
    let fixture = Fixture::open().await;
    fixture.admit_in("first", "").await;
    fixture.admit_in("second", "").await;
    let claimed = fixture.claim(10).await;
    let heads: Vec<_> = claimed
        .items
        .iter()
        .map(|item| {
            (
                item.message_id.as_str(),
                item.attempts,
                item.message.msg.as_str(),
            )
        })
        .collect();
    assert_eq!(heads, [("message:first", 1, "hello")]);
    let item = &claimed.items[0];
    assert_eq!(item.claim_token.len(), 32);
    assert!(
        item.claim_token
            .bytes()
            .all(|byte| byte.is_ascii_hexdigit())
    );
    assert_eq!(fixture.claim(10).await, ClaimResult::default());
    fixture.settle(item, Settlement::Succeeded).await;
    assert_eq!(fixture.claim_one().await.message_id, "message:second");
    fixture.close().await;
}

#[tokio::test]
async fn claim_runs_different_threads_in_parallel() {
    let fixture = Fixture::open().await;
    fixture.admit_in("a", "thread-a").await;
    fixture.admit_in("b", "thread-b").await;
    assert_eq!(fixture.claim(10).await.items.len(), 2);
    fixture.close().await;
}

#[tokio::test]
async fn undecodable_payload_is_dead_lettered_inside_the_claim() {
    let fixture = Fixture::open().await;
    let broken = message(&body(&request("broken", "")));
    fixture
        .repo
        .admit(&broken, b"{}", None)
        .await
        .expect("admit undecodable payload");
    fixture.admit_in("next", "").await;
    let claimed = fixture.claim(10).await;
    let id = fixture
        .count("SELECT id FROM iris_webhook_inbox WHERE message_id = 'message:broken'")
        .await;
    assert_eq!(
        (claimed.items.len(), claimed.decode_failed_row_ids),
        (0, vec![id])
    );
    assert_eq!(
        fixture.row("broken").await,
        Row::terminal("manual_review", Some(DECODE_FAILURE), 1, DECODE_FAILURE)
    );
    assert_eq!(fixture.claim_one().await.message_id, "message:next");
    fixture.close().await;
}

#[tokio::test]
async fn unknown_claim_commit_leaves_the_row_claimable_once() {
    let fixture = Fixture::open().await;
    fixture.admit_in("unknown", "").await;
    let admitted = fixture.row("unknown").await;
    fixture.fail_commits_after("UPDATE").await;
    let failed = fixture
        .repo
        .claim(10)
        .await
        .expect_err("claim commit must fail");
    assert!(
        matches!(failed, Error::ClaimUnknown { release: None, .. }),
        "{failed:?}"
    );
    assert_eq!(fixture.row("unknown").await, admitted);
    assert_eq!(
        fixture
            .count("SELECT count(*) FROM iris_webhook_inbox WHERE claim_token IS NOT NULL")
            .await,
        0
    );
    fixture.allow_commits().await;
    let item = fixture.claim_one().await;
    assert_eq!(
        (item.message_id.as_str(), item.attempts),
        ("message:unknown", 1)
    );
    fixture.close().await;
}

#[tokio::test]
async fn claim_without_metadata_rolls_back() {
    let fixture = Fixture::open().await;
    fixture.admit_in("orphan", "").await;
    fixture
        .exec("DELETE FROM chatbot_webhook_inbox_metadata", Vec::new())
        .await;
    let failed = fixture
        .repo
        .claim(10)
        .await
        .expect_err("metadata is missing");
    assert_eq!(
        failed.to_string(),
        "webhook inbox metadata missing for claim"
    );
    assert_eq!(
        fixture
            .count(
                "SELECT count(*) FROM iris_webhook_inbox WHERE status = 'pending' AND attempts = 0"
            )
            .await,
        1
    );
    fixture.close().await;
}

#[tokio::test]
async fn dropped_claim_releases_its_rows() {
    let fixture = Fixture::open().await;
    fixture.admit_in("dropped", "").await;
    tokio::time::sleep(Duration::from_millis(5)).await;
    let mut claim = Box::pin(fixture.repo.claim(10));
    let first = std::future::poll_fn(|context| Poll::Ready(claim.as_mut().poll(context))).await;
    assert!(first.is_pending(), "claim finished before it was dropped");
    drop(claim);
    let mut released = false;
    for _ in 0..3000 {
        released = fixture.count(RELEASED_AFTER_CLAIM).await == 1;
        if released {
            break;
        }
        tokio::time::sleep(Duration::from_millis(10)).await;
    }
    assert!(released, "dropped claim left its row leased");
    assert_eq!(fixture.claim_one().await.attempts, 1);
    fixture.close().await;
}

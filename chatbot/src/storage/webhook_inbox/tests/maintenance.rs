use std::sync::Arc;
use std::time::{Duration, SystemTime, UNIX_EPOCH};

use iris_client::webhook::SetOnceNonceStore;
use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::types::Value;

use super::{Fixture, POLICY, now_ms};
use crate::storage::webhook_inbox::{
    ActiveBacklog, DeadReason, ReplayStore, Settlement, TerminalBacklog, prune_nonce,
};

const KEY_DIGEST: &str = "8254c329a92850f6d539dd376f4816ee2764517da5e0235514af433164480d7a";
const MINUTE: Duration = Duration::from_mins(1);

async fn prune(fixture: &Fixture, before: SystemTime, limit: usize) -> usize {
    fixture
        .repo
        .prune_terminal_before(before, limit, None)
        .await
        .expect("prune terminal rows")
}

async fn settle_pair(fixture: &Fixture, later: SystemTime) {
    let claimed = fixture.claim(10).await;
    for item in &claimed.items {
        let detail = if item.message_id == "message:dead" {
            "permanent"
        } else {
            "failed"
        };
        let settlement = Settlement::Retry {
            detail,
            available_at: later,
            max_attempts: 5,
            terminal: (detail == "permanent").then_some(DeadReason::Permanent),
        };
        fixture.settle(item, settlement).await;
    }
}

#[tokio::test]
async fn prune_removes_expired_terminal_rows_only() {
    let fixture = Fixture::open().await;
    for id in ["done", "dead", "live"] {
        fixture.admit_in(id, id).await;
    }
    let done = fixture.claim_one().await;
    fixture.settle(&done, Settlement::Succeeded).await;
    settle_pair(&fixture, SystemTime::now() + MINUTE).await;
    let retention_ms = i64::try_from(POLICY.terminal_retention.as_millis()).expect("retention");
    fixture.shift("terminal_at", retention_ms + 1_000).await;
    assert_eq!(prune(&fixture, UNIX_EPOCH, 10).await, 0);
    let pruned = [
        prune(&fixture, SystemTime::now(), 1).await,
        prune(&fixture, SystemTime::now(), 10).await,
        prune(&fixture, SystemTime::now(), 10).await,
    ];
    assert_eq!(pruned, [1, 1, 0]);
    assert_eq!(fixture.row("live").await.status, "pending");
    fixture.close().await;
}

#[tokio::test]
async fn replay_store_records_a_digest_once_until_it_expires() {
    let fixture = Fixture::open().await;
    let store = ReplayStore::new(Arc::clone(&fixture.state.db), MINUTE);
    assert!(!store.is_duplicate("k", MINUTE).await.expect("first nonce"));
    assert!(
        store
            .is_duplicate("k", MINUTE)
            .await
            .expect("replayed nonce")
    );
    let stored: String = fixture.scalar("SELECT nonce_key FROM iris_nonce").await;
    assert_eq!(stored, KEY_DIGEST);
    fixture
        .exec(
            "UPDATE iris_nonce SET expires_at = ?1",
            vec![Value::Integer(now_ms() - 1)],
        )
        .await;
    assert!(
        !store
            .is_duplicate("k", MINUTE)
            .await
            .expect("expired nonce")
    );
    let invalid = (
        store.is_duplicate("", MINUTE).await.is_err(),
        store.is_duplicate("k", Duration::ZERO).await.is_err(),
    );
    assert_eq!(invalid, (true, true));
    fixture.close().await;
}

#[tokio::test]
async fn replay_store_gives_up_at_its_timeout_without_recording_the_nonce() {
    let fixture = Fixture::open().await;
    let store = ReplayStore::new(Arc::clone(&fixture.state.db), Duration::from_millis(50));
    let release = fixture.state.hold_writer().await;
    let checked =
        tokio::time::timeout(Duration::from_secs(10), store.is_duplicate("k", MINUTE)).await;
    release.send(()).expect("release the held writer");
    assert!(
        checked
            .expect("the nonce check ends at its own timeout")
            .is_err()
    );
    assert_eq!(fixture.count("SELECT count(*) FROM iris_nonce").await, 0);
    fixture.close().await;
}

#[tokio::test]
async fn nonce_prune_removes_expired_keys() {
    let fixture = Fixture::open().await;
    let store = ReplayStore::new(Arc::clone(&fixture.state.db), MINUTE);
    for key in ["a", "b"] {
        store.is_duplicate(key, MINUTE).await.expect("record nonce");
    }
    fixture
        .exec(
            "UPDATE iris_nonce SET expires_at = ?1",
            vec![Value::Integer(now_ms() - 1)],
        )
        .await;
    store
        .is_duplicate("c", MINUTE)
        .await
        .expect("record live nonce");
    let pruned = fixture
        .state
        .db
        .write(WriteOptions::default(), |tx| prune_nonce(tx, 10))
        .await
        .expect("prune nonce");
    assert_eq!(pruned, 2);
    assert_eq!(fixture.count("SELECT count(*) FROM iris_nonce").await, 1);
    fixture.close().await;
}

#[tokio::test]
async fn ready_snapshot_counts_due_partition_heads() {
    let fixture = Fixture::open().await;
    for (id, thread) in [("a1", "a"), ("a2", "a"), ("b1", "b")] {
        fixture.admit_in(id, thread).await;
    }
    fixture.shift("available_at", 5_000).await;
    let ready = fixture.repo.ready_snapshot().await.expect("ready snapshot");
    assert_eq!(ready.depth, 2);
    assert!(ready.oldest_age >= Duration::from_secs(5), "{ready:?}");
    fixture.claim_one().await;
    let after = fixture.repo.ready_snapshot().await.expect("ready snapshot");
    assert_eq!(after.depth, 1);
    fixture.close().await;
}

#[tokio::test]
async fn backlog_snapshots_separate_dead_work_from_retries() {
    let fixture = Fixture::open().await;
    fixture.admit_in("retry", "retry").await;
    fixture.admit_in("dead", "dead").await;
    settle_pair(&fixture, SystemTime::now() + MINUTE).await;
    fixture.shift("created_at", 10_000).await;
    fixture.shift("terminal_at", 20_000).await;
    let ActiveBacklog { oldest_retry_age } =
        fixture.repo.active_backlog().await.expect("active backlog");
    let TerminalBacklog {
        dead,
        unresolved_dead,
        oldest_dead_age,
    } = fixture
        .repo
        .terminal_backlog()
        .await
        .expect("terminal backlog");
    assert!(
        (Duration::from_secs(10)..MINUTE).contains(&oldest_retry_age),
        "{oldest_retry_age:?}"
    );
    assert_eq!((dead, unresolved_dead), (1, 1));
    assert!(
        oldest_dead_age >= Duration::from_secs(20),
        "{oldest_dead_age:?}"
    );
    fixture.close().await;
}

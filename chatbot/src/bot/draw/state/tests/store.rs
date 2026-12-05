use std::time::{Duration, SystemTime};

use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::types::Value;

use super::{PNG, image_state, open_chat_meta, probe_time};
use crate::bot::draw::state::keys::scope_keys;
use crate::bot::draw::state::{StateError, StateStore, prune_expired};
use crate::bot::media::MAX_IMAGE_BYTES;
use crate::bot::types::MessageContext;
use crate::platform::digest::sha256_hex;
use crate::tests::support::TempState;

const ROWS: &str = "SELECT count(*) FROM draw_image_context";

fn later() -> SystemTime {
    probe_time() + Duration::from_mins(5)
}

fn next_day() -> SystemTime {
    probe_time() + Duration::from_hours(25)
}

async fn rows(state: &TempState) -> i64 {
    state
        .db
        .read(|connection| {
            connection
                .query_row(ROWS, [], |row| row.get(0))
                .map_err(|source| StateError::Sql("count", source))
        })
        .await
        .expect("count rows")
}

fn thread(meta: &MessageContext, thread_id: &str) -> MessageContext {
    MessageContext {
        thread_id: thread_id.to_owned(),
        observed_thread_id: thread_id.to_owned(),
        ..meta.clone()
    }
}

#[tokio::test]
async fn stored_state_is_found_through_every_alias_until_it_expires() {
    let state = TempState::open().await;
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let meta = open_chat_meta();
    store
        .store(image_state("prompt", PNG.to_vec()), &meta)
        .await
        .expect("store");
    assert_eq!(rows(&state).await, 2);
    let found = store.get(&meta).await.expect("get").expect("state");
    assert_eq!((found.prompt.as_str(), found.edit_count), ("prompt", 1));
    assert_eq!(found.stored_at, probe_time());
    let anchor = MessageContext {
        observed_thread_id: String::new(),
        thread_id: String::new(),
        chat_log_id: "thr ead".to_owned(),
        ..meta.clone()
    };
    assert!(store.get(&anchor).await.expect("anchor").is_some());
    let expired = StateStore::new(state.db.clone()).with_clock(next_day);
    assert_eq!(expired.get(&meta).await.expect("expired"), None);
    let pruned = state
        .db
        .write(WriteOptions::default(), |tx| prune_expired(tx, 10))
        .await
        .expect("prune");
    assert_eq!(pruned, 2);
    state.close().await;
}

#[tokio::test]
async fn an_older_write_never_replaces_a_newer_state() {
    let state = TempState::open().await;
    let meta = open_chat_meta();
    let newer = StateStore::new(state.db.clone()).with_clock(later);
    newer
        .store(image_state("newer", PNG.to_vec()), &meta)
        .await
        .expect("newer");
    let older = StateStore::new(state.db.clone()).with_clock(probe_time);
    older
        .store(image_state("older", PNG.to_vec()), &meta)
        .await
        .expect("older");
    let found = newer.get(&meta).await.expect("get").expect("state");
    assert_eq!(found.prompt, "newer");
    state.close().await;
}

#[tokio::test]
async fn per_user_capacity_rejects_both_aliases_together() {
    let state = TempState::open().await;
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let meta = open_chat_meta();
    for index in 0..4 {
        let scoped = thread(&meta, &format!("thread-{index}"));
        store
            .store(image_state("p", PNG.to_vec()), &scoped)
            .await
            .expect("within capacity");
    }
    let error = store
        .store(image_state("p", PNG.to_vec()), &thread(&meta, "thread-4"))
        .await
        .expect_err("over capacity");
    assert!(
        matches!(
            error,
            StateError::Limit {
                kind: "user record count",
                actual: 10,
                limit: 8
            }
        ),
        "{error}"
    );
    assert_eq!(rows(&state).await, 8);
    state.close().await;
}

#[tokio::test]
async fn global_capacity_counts_other_users() {
    let state = TempState::open().await;
    state
        .exec(
            "WITH RECURSIVE n(i) AS (SELECT 1 UNION ALL SELECT i + 1 FROM n WHERE i < 1999) INSERT INTO draw_image_context (scope_id, owner_id, payload, stored_at, expires_at, valid_until) SELECT randomblob(32), zeroblob(32), x'00', 1, ?1, ?1 FROM n",
            vec![Value::Integer(i64::MAX)],
        )
        .await
        .expect("seed rows");
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let error = store
        .store(image_state("p", PNG.to_vec()), &open_chat_meta())
        .await
        .expect_err("over global capacity");
    assert!(
        matches!(
            error,
            StateError::Limit {
                kind: "global record count",
                ..
            }
        ),
        "{error}"
    );
    assert_eq!(rows(&state).await, 1999);
    state.close().await;
}

#[tokio::test]
async fn oversized_images_never_reach_the_database() {
    let state = TempState::open().await;
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let error = store
        .store(
            image_state("p", vec![0; MAX_IMAGE_BYTES + 1]),
            &open_chat_meta(),
        )
        .await
        .expect_err("oversized");
    assert!(
        matches!(
            error,
            StateError::Limit {
                kind: "image bytes",
                ..
            }
        ),
        "{error}"
    );
    assert_eq!(rows(&state).await, 0);
    state.close().await;
}

#[tokio::test]
async fn invalid_rows_are_skipped_or_reported() {
    let state = TempState::open().await;
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let meta = open_chat_meta();
    store
        .store(image_state("p", PNG.to_vec()), &meta)
        .await
        .expect("store");
    state
        .exec("UPDATE draw_image_context SET payload = x'7b7d' WHERE rowid = (SELECT min(rowid) FROM draw_image_context)", Vec::new())
        .await
        .expect("corrupt one alias");
    assert!(store.get(&meta).await.expect("valid alias").is_some());
    state
        .exec(
            "UPDATE draw_image_context SET payload = x'7b7d'",
            Vec::new(),
        )
        .await
        .expect("corrupt every alias");
    let error = store.get(&meta).await.expect_err("no valid candidate");
    assert!(matches!(error, StateError::NoValidCandidate(2)), "{error}");
    state.close().await;
}

#[tokio::test]
async fn records_of_another_scope_are_rejected() {
    let state = TempState::open().await;
    let store = StateStore::new(state.db.clone()).with_clock(probe_time);
    let meta = open_chat_meta();
    let other = MessageContext {
        user_id: "someone-else".to_owned(),
        ..meta.clone()
    };
    store
        .store(image_state("p", PNG.to_vec()), &other)
        .await
        .expect("store other");
    let scope = sha256_hex(scope_keys(&meta).expect("keys")[0].as_bytes());
    state
        .exec(
            "INSERT INTO draw_image_context SELECT unhex(?1), owner_id, payload, stored_at, expires_at, valid_until FROM draw_image_context LIMIT 1",
            vec![Value::Text(scope)],
        )
        .await
        .expect("alias another user's record");
    let error = store.get(&meta).await.expect_err("foreign record");
    assert!(matches!(error, StateError::NoValidCandidate(1)), "{error}");
    state.close().await;
}

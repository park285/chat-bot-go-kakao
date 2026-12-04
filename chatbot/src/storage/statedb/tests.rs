use std::collections::BTreeSet;
use std::path::Path;
use std::sync::Arc;
use std::time::Duration;

use sqlitedb::rusqlite::types::Value;
use tokio::sync::oneshot;
use tokio::time::Instant;

use super::{OriginError, is_constraint, is_trigger_rejection, is_unique, migrations};
use crate::tests::support::{TempState, text};

#[test]
fn migration_list_matches_the_migrations_directory() {
    let directory =
        Path::new(env!("CARGO_MANIFEST_DIR")).join("../internal/storage/statedb/migrations");
    let on_disk: BTreeSet<String> = std::fs::read_dir(&directory)
        .expect("read migrations directory")
        .map(|entry| {
            entry
                .expect("read migrations entry")
                .file_name()
                .into_string()
                .expect("migration names are UTF-8")
        })
        .collect();
    let listed: Vec<String> = migrations()
        .into_iter()
        .map(|migration| migration.name.into_owned())
        .collect();
    assert_eq!(listed.iter().cloned().collect::<BTreeSet<_>>(), on_disk);
    for migration in migrations() {
        let bytes = std::fs::read(directory.join(migration.name.as_ref())).expect("read migration");
        assert_eq!(migration.sql.as_bytes(), bytes, "{}", migration.name);
    }
}

#[tokio::test]
async fn origin_is_required_and_sealed() {
    let state = TempState::open().await;
    assert!(matches!(
        state.db.read_origin().await,
        Err(OriginError::Missing)
    ));
    state
        .db
        .record_fresh_origin()
        .await
        .expect("record fresh origin");
    let origin = state.db.read_origin().await.expect("read origin");
    assert_eq!(origin.disposition, "fresh");
    assert_eq!(origin.source_target_id, None);
    match state.db.record_fresh_origin().await {
        Err(sqlitedb::WriteError::Aborted(error)) => assert!(is_unique(&error), "{error}"),
        other => panic!("a second origin = {other:?}, want a unique violation"),
    }
    for statement in [
        "UPDATE chatbot_state_origin SET disposition = 'fresh'",
        "DELETE FROM chatbot_state_origin",
    ] {
        let error = state.exec(statement, vec![]).await.expect_err(statement);
        assert!(is_constraint(&error), "{statement}: {error}");
    }
    state.close().await;
}

#[tokio::test]
async fn numeric_identifier_checks_match_the_postgres_pattern() {
    let state = TempState::open().await;
    let insert = "INSERT INTO mention_digest_claims (id, room_id, target_user_id, return_message_id, reply_thread_id, returned_at, created_at, updated_at) VALUES (?1, ?2, 'user', '1', '1', 0, 0, 0)";
    let digest = |c: char| c.to_string().repeat(64);
    let cases = [
        (digest('a'), "1", true),
        (digest('b'), "9007199254740993", true),
        (digest('c'), "0", false),
        (digest('d'), "01", false),
        (digest('e'), "", false),
        (digest('f'), "1a", false),
        (digest('0'), "-1", false),
        (digest('1'), "1 ", false),
        (digest('A'), "2", false),
        (digest('a')[..63].to_owned(), "3", false),
        (digest('a') + "0", "4", false),
        (digest('g'), "5", false),
    ];
    for (id, room, ok) in cases {
        let result = state.exec(insert, vec![text(&id), text(room)]).await;
        match result {
            Ok(_) => assert!(ok, "id {id:?} room {room:?} accepted"),
            Err(error) => assert!(
                !ok && is_constraint(&error),
                "id {id:?} room {room:?}: {error}"
            ),
        }
    }
    state.close().await;
}

#[tokio::test]
async fn date_columns_reject_non_calendar_text() {
    let state = TempState::open().await;
    for (date, ok) in [
        ("2026-11-27", true),
        ("2026-02-29", false),
        ("2026-1-27", false),
        ("2026-11-27 00:00:00", false),
        ("", false),
    ] {
        let result = state
            .exec(
                "INSERT INTO image_quota_usage (user_id, used_date) VALUES (?1, ?2)",
                vec![text(&format!("user-{date}")), text(date)],
            )
            .await;
        match result {
            Ok(_) => assert!(ok, "{date:?} accepted"),
            Err(error) => assert!(!ok && is_constraint(&error), "{date:?}: {error}"),
        }
    }
    state.close().await;
}

#[tokio::test]
async fn session_metadata_thread_guard() {
    let state = TempState::open().await;
    let insert = "INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, created_at, updated_at) VALUES (?1, 'room', 'user', ?2, ?3, 0, 0)";
    state
        .exec(insert, vec![text("s1"), text("thread"), Value::Integer(1)])
        .await
        .expect("first session");
    let error = state
        .exec(insert, vec![text("s2"), text("thread"), Value::Integer(2)])
        .await
        .expect_err("a second session on the same thread");
    assert!(is_trigger_rejection(&error, "PTB01"), "{error}");
    assert!(!is_trigger_rejection(&error, "PTB0"), "{error}");
    let error = state
        .exec(
            "UPDATE session_metadata SET thread_id = thread_id WHERE session_id = 's1'",
            vec![],
        )
        .await
        .expect_err("thread update");
    assert!(is_constraint(&error), "{error}");
    assert!(!is_trigger_rejection(&error, "PTB01"), "{error}");
    state.close().await;
}

#[tokio::test]
async fn inbox_resolution_requires_manual_review() {
    let state = TempState::open().await;
    state
        .exec(
            "INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, available_at, created_at, updated_at) VALUES ('chatbotgo', 'm1', 'room', '{\"k\":1}', 0, 0, 0)",
            vec![],
        )
        .await
        .expect("admit");
    let resolve = "INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, resolved_at, resolved_by, resolution_disposition) VALUES (1, 1, ?1, 'closed_without_replay')";
    let error = state
        .exec(resolve, vec![text("operator")])
        .await
        .expect_err("resolution of a pending row");
    assert!(is_constraint(&error), "{error}");
    state
        .exec(
            "UPDATE iris_webhook_inbox SET status = 'manual_review', payload = '{}', terminal_at = 1, terminal_reason = 'dead' WHERE id = 1",
            vec![],
        )
        .await
        .expect("manual review");
    let error = state
        .exec(resolve, vec![text(" operator")])
        .await
        .expect_err("untrimmed resolver");
    assert!(is_constraint(&error), "{error}");
    state
        .exec(resolve, vec![text("operator")])
        .await
        .expect("resolution");
    let error = state
        .exec(
            "UPDATE iris_webhook_inbox SET status = 'pending', terminal_at = NULL, terminal_reason = NULL WHERE id = 1",
            vec![],
        )
        .await
        .expect_err("reopening a resolved row");
    assert!(is_constraint(&error), "{error}");
    state.close().await;
}

#[tokio::test]
async fn close_waits_for_reads_whose_callers_stopped_waiting() {
    const HELD: Duration = Duration::from_millis(300);
    let state = TempState::open().await;
    state
        .exec("CREATE TABLE close_probe (v INTEGER) STRICT", vec![])
        .await
        .expect("create probe table");
    state
        .exec("INSERT INTO close_probe VALUES (1)", vec![])
        .await
        .expect("seed probe table");
    let (entered, started) = oneshot::channel();
    let db = Arc::clone(&state.db);
    let reader = tokio::spawn(async move {
        db.read(move |connection| {
            let mut statement = connection
                .prepare("SELECT v FROM close_probe")
                .expect("prepare probe read");
            let mut rows = statement.query([]).expect("query probe table");
            rows.next().expect("step probe read");
            entered.send(()).expect("signal the open snapshot");
            std::thread::sleep(HELD);
            Ok::<_, OriginError>(())
        })
        .await
    });
    started.await.expect("read holds a snapshot");
    state
        .exec("INSERT INTO close_probe VALUES (2)", vec![])
        .await
        .expect("write past the snapshot");
    reader.abort();
    let closing = Instant::now();
    let closed = state.db.close().await;
    let waited = closing.elapsed();
    assert!(
        closed.is_ok() && waited >= HELD / 3,
        "{closed:?} after {waited:?}"
    );
}

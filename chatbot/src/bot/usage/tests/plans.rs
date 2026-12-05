use sqlitedb::rusqlite::types::Value;

use super::Fixture;
use crate::bot::usage::queries::{CANCEL_SESSION_REPLIES, DAILY_USAGE};
use crate::tests::support::text;

async fn plan(fixture: &Fixture, sql: &str, args: Vec<Value>) -> Vec<String> {
    fixture
        .rows(&format!("EXPLAIN QUERY PLAN {sql}"), args)
        .await
        .into_iter()
        .filter_map(|row| match row.into_iter().nth(3) {
            Some(Value::Text(detail)) => Some(detail),
            _ => None,
        })
        .collect()
}

#[tokio::test]
async fn daily_usage_reads_only_the_covering_index() {
    let fixture = Fixture::open().await;
    let details = plan(
        &fixture,
        DAILY_USAGE,
        vec![text("user-1"), text("2026-07-18")],
    )
    .await;
    assert!(
        details
            .iter()
            .any(|detail| detail.contains("COVERING INDEX idx_ai_usage_ledger_user_date")),
        "{details:?}"
    );
    fixture.state.close().await;
}

#[tokio::test]
async fn session_cancel_searches_the_active_session_index() {
    let fixture = Fixture::open().await;
    let details = plan(
        &fixture,
        CANCEL_SESSION_REPLIES,
        vec![text("session-1"), Value::Integer(0)],
    )
    .await;
    let want = "SEARCH question_reply_outbox USING INDEX idx_question_reply_outbox_active_session (active_session_id=?)";
    assert!(details.iter().any(|detail| detail == want), "{details:?}");
    fixture.state.close().await;
}

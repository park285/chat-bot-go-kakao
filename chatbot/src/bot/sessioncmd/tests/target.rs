use super::{Fixture, LIMITS, context};
use crate::bot::sessioncmd::Error;
use crate::bot::types::LockScope;
use crate::session::SessionOwner;
use crate::tests::support::text;

const PARTS: &str = "SELECT count(*) FROM session_context_parts WHERE session_id = ?1";
const TURNS: &str = "SELECT turn_count FROM session_metadata WHERE session_id = ?1";

async fn seed_selected_with_memory(fixture: &Fixture) -> String {
    let session = fixture.seed(1, "", "").await;
    let owner = SessionOwner::new(super::ROOM, super::USER);
    let catalog = &fixture.controller.stores.catalog;
    catalog
        .set_active_session(owner, &session, None)
        .await
        .expect("select");
    fixture
        .exec(
            "INSERT INTO session_context_parts(session_id, part, body, expires_at) VALUES (?1, 'state', '{}', NULL)",
            vec![text(&session)],
        )
        .await;
    fixture
        .exec(
            "UPDATE session_metadata SET turn_count = 3 WHERE session_id = ?1",
            vec![text(&session)],
        )
        .await;
    session
}

#[tokio::test]
async fn reset_clears_memory_and_turns_of_the_resolved_session() {
    let fixture = Fixture::open(LIMITS).await;
    let session = seed_selected_with_memory(&fixture).await;
    fixture.controller.reset(&context("")).await;
    assert_eq!(fixture.replies(), ["reset_done"]);
    assert_eq!(fixture.scalar::<i64>(PARTS, &session).await, 0);
    assert_eq!(fixture.scalar::<i64>(TURNS, &session).await, 0);
    let scopes: Vec<LockScope> = fixture
        .locks()
        .into_iter()
        .map(|(scope, _)| scope)
        .collect();
    let want = [
        LockScope::Session,
        LockScope::Ask,
        LockScope::Draw,
        LockScope::Image,
    ];
    assert_eq!(scopes, want);
    fixture.state.close().await;
}

#[tokio::test]
async fn busy_target_keeps_memory_and_reports_failure() {
    let fixture = Fixture::open(LIMITS).await;
    let session = seed_selected_with_memory(&fixture).await;
    fixture.refuse(LockScope::Draw);
    let error = fixture
        .controller
        .reset_target(&context(""))
        .await
        .expect_err("busy");
    assert!(
        matches!(error, Error::TargetBusy(LockScope::Draw)),
        "{error}"
    );
    fixture.controller.reset(&context("")).await;
    assert_eq!(fixture.replies(), ["reset_failed"]);
    assert_eq!(fixture.scalar::<i64>(PARTS, &session).await, 1);
    assert_eq!(fixture.scalar::<i64>(TURNS, &session).await, 3);
    fixture.state.close().await;
}

#[tokio::test]
async fn reset_without_a_session_changes_nothing() {
    let fixture = Fixture::open(LIMITS).await;
    fixture.controller.reset(&context("")).await;
    assert_eq!(fixture.replies(), ["reset_done"]);
    assert_eq!(fixture.locks().len(), 1);
    assert_eq!(fixture.metadata_rows().await, 0);
    fixture.state.close().await;
}

#[tokio::test]
async fn targets_need_a_room_and_a_user() {
    let fixture = Fixture::open(LIMITS).await;
    let mut message = context("");
    message.room_id = " ".to_owned();
    let room = fixture.controller.snapshot_target(&message).await;
    assert!(matches!(room, Err(Error::TargetRoomRequired)));
    message = context("");
    message.user_id = String::new();
    let user = fixture.controller.reset_target(&message).await;
    assert!(matches!(user, Err(Error::TargetUserRequired)));
    assert_eq!(fixture.locks(), []);
    fixture.state.close().await;
}

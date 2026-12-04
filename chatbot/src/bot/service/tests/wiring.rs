use std::sync::Arc;
use std::time::{Duration, Instant};

use tokio_util::task::TaskTracker;

use crate::bot::question::{self, Draft, Replies, Timeouts};
use crate::bot::service::command::CommandStage;
use crate::bot::service::dispatch::{DIRECT_CHAT_ONLY_REPLY, context_id_reply};
use crate::bot::service::paidwork::Refusal;
use crate::bot::service::pipeline::parse_reference;
use crate::bot::service::referenced::ReferencedReply;
use crate::bot::service::runtime::{
    ErrorReply, QuestionSettlement, refusal_outcome, settle_detached,
};
use crate::bot::service::scope::Attribution;
use crate::bot::service::split::split_reply_text;
use crate::bot::service::staged::split_off_runtime;
use crate::bot::types::{IncomingMessage, MessageContext};
use crate::bot::usage::{self, Content, ReplyState, Repository};
use crate::inbox::{Outcome, Processing};
use crate::session::SessionError;
use crate::tests::support::TempState;
use crate::tests::support::logs::Logs;

fn meta(id: &str) -> MessageContext {
    MessageContext {
        canonical_message_id: id.to_owned(),
        user_id: "user-1".to_owned(),
        room_id: "room-1".to_owned(),
        ..MessageContext::default()
    }
}

async fn staged_notice(state: &TempState, id: &str) -> (Replies, Repository) {
    let repository = Repository::new(Arc::clone(&state.db));
    let timeouts = Timeouts {
        lookup: Duration::from_secs(5),
        write: Duration::from_secs(5),
    };
    let replies = Replies::new(repository.clone(), timeouts);
    let draft = Draft {
        rich_text: false,
        reply_text: "안내".to_owned(),
        content: Content::Notice,
    };
    replies
        .stage_reply(&meta(id), draft, None)
        .await
        .expect("stage notice");
    (replies, repository)
}

#[tokio::test]
async fn settlement_finishes_after_the_delivery_future_is_dropped() {
    let state = TempState::open().await;
    let (replies, repository) = staged_notice(&state, "drop-1").await;
    let tracker = TaskTracker::new();
    let context = meta("drop-1");
    let settling = settle_detached(&tracker, &replies, &context, QuestionSettlement::Delivered);
    let interrupted = tokio::time::timeout(Duration::ZERO, settling).await;
    assert!(interrupted.is_err());
    tracker.close();
    tracker.wait().await;
    let stored = repository
        .load_reply("drop-1")
        .await
        .expect("load")
        .expect("row");
    assert_eq!(stored.state, ReplyState::Delivered);
}

#[tokio::test]
async fn awaited_settlement_reports_success() {
    let state = TempState::open().await;
    let (replies, repository) = staged_notice(&state, "block-1").await;
    let tracker = TaskTracker::new();
    let blocked = settle_detached(
        &tracker,
        &replies,
        &meta("block-1"),
        QuestionSettlement::Blocked,
    )
    .await;
    assert!(blocked);
    let stored = repository
        .load_reply("block-1")
        .await
        .expect("load")
        .expect("row");
    assert_eq!(stored.state, ReplyState::Blocked);
}

#[test]
fn outbox_errors_choose_the_previous_replies() {
    let deleted = question::Error::Usage(usage::Error::SessionDeleted);
    let deleting = question::Error::Usage(usage::Error::SessionDeletionInProgress);
    let conflict =
        question::Error::Usage(usage::Error::Binding(SessionError::ThreadBindingConflict));
    let owner = question::Error::Usage(usage::Error::Binding(
        SessionError::ThreadBindingOwnerUnavailable,
    ));
    assert_eq!(
        ErrorReply::of(&deleted),
        ErrorReply::Notice {
            key: "bot.session.errors.deleted_active",
            failure_log: "send_deleted_active_session_message_failed",
        }
    );
    assert_eq!(
        ErrorReply::of(&deleting),
        ErrorReply::Notice {
            key: "bot.session.errors.delete_retry_required",
            failure_log: "send_session_deletion_in_progress_message_failed",
        }
    );
    let sqlstates = [&conflict, &owner].map(|error| match ErrorReply::of(error) {
        ErrorReply::ThreadBinding { sqlstate } => sqlstate,
        ErrorReply::Notice { .. } | ErrorReply::Unreported => "",
    });
    assert_eq!(
        sqlstates,
        [
            SessionError::ThreadBindingConflict.thread_binding_sql_state(),
            SessionError::ThreadBindingOwnerUnavailable.thread_binding_sql_state(),
        ]
        .map(Option::unwrap_or_default)
    );
    assert!(!sqlstates.contains(&""));
    assert_eq!(
        ErrorReply::of(&question::Error::LookupExpired),
        ErrorReply::Unreported
    );
    assert_eq!(
        ErrorReply::of(&question::Error::IdentityRequired),
        ErrorReply::Unreported
    );
}

#[test]
fn paid_work_refusals_map_to_the_previous_outcomes() {
    assert_eq!(
        refusal_outcome(Refusal::Contention { notified: true }),
        None
    );
    assert_eq!(
        refusal_outcome(Refusal::Contention { notified: false }),
        Some(Outcome::Failed)
    );
    assert_eq!(refusal_outcome(Refusal::Invariant), Some(Outcome::Failed));
}

#[tokio::test]
async fn refusals_reach_the_job_that_raised_them() {
    let stage = CommandStage::default();
    Attribution::Job(stage.clone())
        .scope(async { Attribution::report(Outcome::Failed) })
        .await;
    assert_eq!(stage.reported(), Outcome::Failed);
    let processing = Processing::default();
    Attribution::Message(processing.clone())
        .scope(async { Attribution::report(Outcome::Permanent) })
        .await;
    assert_eq!(processing.reported(), Outcome::Permanent);
}

#[test]
fn unattributed_reports_are_logged_instead_of_lost() {
    let (logs, _guard) = Logs::capture();
    Attribution::report(Outcome::Failed);
    assert_eq!(logs.count("processing_outcome_unattributed"), 1);
}

#[test]
fn context_ids_are_shown_only_in_direct_chats() {
    let mut direct = meta("ids");
    direct.room_type = " directchat ".to_owned();
    assert_eq!(context_id_reply(&direct, "room-1"), "room-1");
    let open = MessageContext {
        room_type: "OpenMultiChat".to_owned(),
        ..meta("ids")
    };
    assert_eq!(context_id_reply(&open, "room-1"), DIRECT_CHAT_ONLY_REPLY);
}

#[tokio::test]
async fn large_replies_split_off_the_runtime_like_inline() {
    let paragraph = "가나다라마바사 ".repeat(400);
    let text = format!("{paragraph}\n\n").repeat(40);
    assert!(text.len() > 64 << 10);
    let started = Instant::now();
    assert_eq!(split_off_runtime(&text).await, split_reply_text(&text));
    assert!(started.elapsed() < Duration::from_secs(5));
}

#[tokio::test]
async fn oversized_reference_attachments_parse_off_the_runtime_like_inline() {
    let quoted = "인용 ".repeat(40_000);
    let attachment =
        serde_json::json!({ "src_logId": "77", "src_type": "1", "src_message": quoted })
            .to_string();
    let message = IncomingMessage {
        message_type: "26".to_owned(),
        attachment,
        thread_id: "77".to_owned(),
        ..IncomingMessage::default()
    };
    let started = Instant::now();
    let parsed = parse_reference(&message).await;
    assert_eq!(parsed, ReferencedReply::parse(&message));
    assert!(parsed.is_some());
    assert!(started.elapsed() < Duration::from_secs(5));
}

#[test]
fn rejected_command_jobs_count_under_the_previous_metric_name() {
    let metrics = crate::platform::observability::Metrics::default();
    let (logs, _guard) = Logs::capture();
    crate::bot::service::jobs::observe_command_queue_full(&metrics, "ask", &meta("full-1"));
    assert_eq!(
        super::counter(&metrics, "chat_bot_command_queue_full_total"),
        1
    );
    assert_eq!(logs.count("command_queue_full"), 1);
    assert_eq!(
        logs.field("command_queue_full", "user_id"),
        crate::platform::digest::log_ref("user-1")
    );
}

pub(super) const ABORT_SESSION_DELETION: &str =
    include_str!("../../../../internal/bot/usage/queries/abort_session_deletion.sql");
pub(super) const BLOCK_REPLY: &str =
    include_str!("../../../../internal/bot/usage/queries/block_reply.sql");
pub(super) const CANCEL_SESSION_REPLIES: &str =
    include_str!("../../../../internal/bot/usage/queries/cancel_session_replies.sql");
pub(super) const CLEAR_REPLY: &str =
    include_str!("../../../../internal/bot/usage/queries/clear_reply.sql");
pub(super) const COMMIT_SESSION_DELETION: &str =
    include_str!("../../../../internal/bot/usage/queries/commit_session_deletion.sql");
pub(super) const FINALIZE_STAGED_USAGE: &str =
    include_str!("../../../../internal/bot/usage/queries/finalize_staged_usage.sql");
pub(super) const DAILY_USAGE: &str = include_str!("../../../../internal/bot/usage/queries/get.sql");
pub(super) const LOAD_REPLY: &str =
    include_str!("../../../../internal/bot/usage/queries/load_reply.sql");
pub(super) const DELETION_STATE: &str =
    include_str!("../../../../internal/bot/usage/queries/load_session_deletion_state.sql");
pub(super) const MARK_REPLY_DELIVERED: &str =
    include_str!("../../../../internal/bot/usage/queries/mark_reply_delivered.sql");
pub(super) const PREPARE_SESSION_DELETION: &str =
    include_str!("../../../../internal/bot/usage/queries/prepare_session_deletion.sql");
pub(super) const PRUNE_LEDGER: &str =
    include_str!("../../../../internal/bot/usage/queries/prune_before.sql");
pub(super) const PRUNE_REPLIES: &str =
    include_str!("../../../../internal/bot/usage/queries/prune_replies_before.sql");
pub(super) const PRUNE_SESSION_DELETIONS: &str =
    include_str!("../../../../internal/bot/usage/queries/prune_session_deletions_before.sql");
pub(super) const RESERVE_USAGE: &str =
    include_str!("../../../../internal/bot/usage/queries/reserve.sql");
pub(super) const STAGE_REPLY: &str =
    include_str!("../../../../internal/bot/usage/queries/stage_reply.sql");

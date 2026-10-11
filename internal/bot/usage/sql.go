package usage

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryReserve                     = sqlutil.MustQuery(queryFS, "queries/reserve.sql")
	queryGet                         = sqlutil.MustQuery(queryFS, "queries/get.sql")
	queryPruneBefore                 = sqlutil.MustQuery(queryFS, "queries/prune_before.sql")
	queryLoadReply                   = sqlutil.MustQuery(queryFS, "queries/load_reply.sql")
	queryStageReply                  = sqlutil.MustQuery(queryFS, "queries/stage_reply.sql")
	queryMarkReplyDelivered          = sqlutil.MustQuery(queryFS, "queries/mark_reply_delivered.sql")
	queryFinalizeStagedUsage         = sqlutil.MustQuery(queryFS, "queries/finalize_staged_usage.sql")
	queryClearReply                  = sqlutil.MustQuery(queryFS, "queries/clear_reply.sql")
	queryBlockReply                  = sqlutil.MustQuery(queryFS, "queries/block_reply.sql")
	queryPrepareSessionDeletion      = sqlutil.MustQuery(queryFS, "queries/prepare_session_deletion.sql")
	queryLockSession                 = sqlutil.MustQuery(queryFS, "queries/lock_session.sql")
	queryLoadSessionDeletionState    = sqlutil.MustQuery(queryFS, "queries/load_session_deletion_state.sql")
	queryCommitSessionDeletion       = sqlutil.MustQuery(queryFS, "queries/commit_session_deletion.sql")
	queryAbortSessionDeletion        = sqlutil.MustQuery(queryFS, "queries/abort_session_deletion.sql")
	queryPruneRepliesBefore          = sqlutil.MustQuery(queryFS, "queries/prune_replies_before.sql")
	queryPruneSessionTurnsBefore     = sqlutil.MustQuery(queryFS, "queries/prune_session_turn_applications_before.sql")
	queryPruneSessionDeletionsBefore = sqlutil.MustQuery(queryFS, "queries/prune_session_deletions_before.sql")
	queryPruneImageQuotaBefore       = sqlutil.MustQuery(queryFS, "queries/prune_image_quota_before.sql")
	queryReconcileExpiredDraws       = sqlutil.MustQuery(queryFS, "queries/reconcile_expired_draws.sql")
	queryPruneDrawOperations         = sqlutil.MustQuery(queryFS, "queries/prune_draw_operations.sql")
)

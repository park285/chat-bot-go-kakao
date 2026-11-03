package usage

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	reserveSQL                            = sqlutil.MustQuery(queryFS, "queries/reserve.sql")
	getSQL                                = sqlutil.MustQuery(queryFS, "queries/get.sql")
	pruneBeforeSQL                        = sqlutil.MustQuery(queryFS, "queries/prune_before.sql")
	loadReplySQL                          = sqlutil.MustQuery(queryFS, "queries/load_reply.sql")
	stageReplySQL                         = sqlutil.MustQuery(queryFS, "queries/stage_reply.sql")
	markReplyDeliveredSQL                 = sqlutil.MustQuery(queryFS, "queries/mark_reply_delivered.sql")
	finalizeStagedUsageSQL                = sqlutil.MustQuery(queryFS, "queries/finalize_staged_usage.sql")
	clearReplySQL                         = sqlutil.MustQuery(queryFS, "queries/clear_reply.sql")
	blockReplySQL                         = sqlutil.MustQuery(queryFS, "queries/block_reply.sql")
	prepareSessionDeletionSQL             = sqlutil.MustQuery(queryFS, "queries/prepare_session_deletion.sql")
	lockSessionSQL                        = sqlutil.MustQuery(queryFS, "queries/lock_session.sql")
	loadSessionDeletionStateSQL           = sqlutil.MustQuery(queryFS, "queries/load_session_deletion_state.sql")
	commitSessionDeletionSQL              = sqlutil.MustQuery(queryFS, "queries/commit_session_deletion.sql")
	abortSessionDeletionSQL               = sqlutil.MustQuery(queryFS, "queries/abort_session_deletion.sql")
	pruneRepliesBeforeSQL                 = sqlutil.MustQuery(queryFS, "queries/prune_replies_before.sql")
	pruneSessionTurnApplicationsBeforeSQL = sqlutil.MustQuery(queryFS, "queries/prune_session_turn_applications_before.sql")
	pruneSessionDeletionsBeforeSQL        = sqlutil.MustQuery(queryFS, "queries/prune_session_deletions_before.sql")
	pruneImageQuotaBeforeSQL              = sqlutil.MustQuery(queryFS, "queries/prune_image_quota_before.sql")
	pruneDrawOperationsSQL                = sqlutil.MustQuery(queryFS, "queries/prune_draw_operations.sql")
)

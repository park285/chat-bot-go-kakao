package usage

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	reserveSQL                     = sqlitedb.MustQuery(queryFS, "queries/reserve.sql")
	getSQL                         = sqlitedb.MustQuery(queryFS, "queries/get.sql")
	pruneBeforeSQL                 = sqlitedb.MustQuery(queryFS, "queries/prune_before.sql")
	loadReplySQL                   = sqlitedb.MustQuery(queryFS, "queries/load_reply.sql")
	stageReplySQL                  = sqlitedb.MustQuery(queryFS, "queries/stage_reply.sql")
	markReplyDeliveredSQL          = sqlitedb.MustQuery(queryFS, "queries/mark_reply_delivered.sql")
	finalizeStagedUsageSQL         = sqlitedb.MustQuery(queryFS, "queries/finalize_staged_usage.sql")
	clearReplySQL                  = sqlitedb.MustQuery(queryFS, "queries/clear_reply.sql")
	blockReplySQL                  = sqlitedb.MustQuery(queryFS, "queries/block_reply.sql")
	prepareSessionDeletionSQL      = sqlitedb.MustQuery(queryFS, "queries/prepare_session_deletion.sql")
	loadSessionDeletionStateSQL    = sqlitedb.MustQuery(queryFS, "queries/load_session_deletion_state.sql")
	commitSessionDeletionSQL       = sqlitedb.MustQuery(queryFS, "queries/commit_session_deletion.sql")
	cancelSessionRepliesSQL        = sqlitedb.MustQuery(queryFS, "queries/cancel_session_replies.sql")
	abortSessionDeletionSQL        = sqlitedb.MustQuery(queryFS, "queries/abort_session_deletion.sql")
	pruneRepliesBeforeSQL          = sqlitedb.MustQuery(queryFS, "queries/prune_replies_before.sql")
	pruneSessionDeletionsBeforeSQL = sqlitedb.MustQuery(queryFS, "queries/prune_session_deletions_before.sql")
)

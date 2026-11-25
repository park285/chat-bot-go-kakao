package usage

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	reserveSQL                     = pgxdb.MustStatement(queryFS, "queries/reserve.sql")
	getSQL                         = pgxdb.MustStatement(queryFS, "queries/get.sql")
	pruneBeforeSQL                 = pgxdb.MustStatement(queryFS, "queries/prune_before.sql")
	loadReplySQL                   = pgxdb.MustStatement(queryFS, "queries/load_reply.sql")
	stageReplySQL                  = pgxdb.MustStatement(queryFS, "queries/stage_reply.sql")
	markReplyDeliveredSQL          = pgxdb.MustStatement(queryFS, "queries/mark_reply_delivered.sql")
	finalizeStagedUsageSQL         = pgxdb.MustStatement(queryFS, "queries/finalize_staged_usage.sql")
	clearReplySQL                  = pgxdb.MustStatement(queryFS, "queries/clear_reply.sql")
	blockReplySQL                  = pgxdb.MustStatement(queryFS, "queries/block_reply.sql")
	prepareSessionDeletionSQL      = pgxdb.MustStatement(queryFS, "queries/prepare_session_deletion.sql")
	lockSessionSQL                 = pgxdb.MustStatement(queryFS, "queries/lock_session.sql")
	loadSessionDeletionStateSQL    = pgxdb.MustStatement(queryFS, "queries/load_session_deletion_state.sql")
	commitSessionDeletionSQL       = pgxdb.MustStatement(queryFS, "queries/commit_session_deletion.sql")
	abortSessionDeletionSQL        = pgxdb.MustStatement(queryFS, "queries/abort_session_deletion.sql")
	pruneRepliesBeforeSQL          = pgxdb.MustStatement(queryFS, "queries/prune_replies_before.sql")
	pruneSessionDeletionsBeforeSQL = pgxdb.MustStatement(queryFS, "queries/prune_session_deletions_before.sql")
)

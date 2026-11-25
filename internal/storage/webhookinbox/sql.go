package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	insertMetadataSQL      = pgxdb.MustStatement(queryFS, "queries/insert_metadata.sql")
	countClaimMetadataSQL  = pgxdb.MustStatement(queryFS, "queries/count_claim_metadata.sql")
	updateRetryErrorsSQL   = pgxdb.MustStatement(queryFS, "queries/update_retry_errors.sql")
	lockExpiredInboxSQL    = pgxdb.MustStatement(queryFS, "queries/lock_expired_inbox.sql")
	lockStaleInboxSQL      = pgxdb.MustStatement(queryFS, "queries/lock_stale_inbox.sql")
	lockStaleClaimSQL      = pgxdb.MustStatement(queryFS, "queries/lock_stale_claim.sql")
	classifyLockedInboxSQL = pgxdb.MustStatement(queryFS, "queries/classify_locked_inbox.sql")

	readActiveBacklogSnapshotSQL   = pgxdb.MustStatement(queryFS, "queries/read_active_backlog_snapshot.sql")
	readTerminalBacklogSnapshotSQL = pgxdb.MustStatement(queryFS, "queries/read_terminal_backlog_snapshot.sql")
)

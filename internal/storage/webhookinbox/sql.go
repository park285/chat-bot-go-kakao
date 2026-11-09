package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	insertMetadataSQL      = sqlutil.MustQuery(queryFS, "queries/insert_metadata.sql")
	countClaimMetadataSQL  = sqlutil.MustQuery(queryFS, "queries/count_claim_metadata.sql")
	updateRetryErrorsSQL   = sqlutil.MustQuery(queryFS, "queries/update_retry_errors.sql")
	lockExpiredInboxSQL    = sqlutil.MustQuery(queryFS, "queries/lock_expired_inbox.sql")
	lockStaleInboxSQL      = sqlutil.MustQuery(queryFS, "queries/lock_stale_inbox.sql")
	lockStaleClaimSQL      = sqlutil.MustQuery(queryFS, "queries/lock_stale_claim.sql")
	classifyLockedInboxSQL = sqlutil.MustQuery(queryFS, "queries/classify_locked_inbox.sql")

	readActiveBacklogSnapshotSQL   = sqlutil.MustQuery(queryFS, "queries/read_active_backlog_snapshot.sql")
	readTerminalBacklogSnapshotSQL = sqlutil.MustQuery(queryFS, "queries/read_terminal_backlog_snapshot.sql")
)

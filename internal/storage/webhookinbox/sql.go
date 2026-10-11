package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryInsertMetadata       = sqlutil.MustQuery(queryFS, "queries/insert_metadata.sql")
	queryReadTraceparents     = sqlutil.MustQuery(queryFS, "queries/read_traceparents.sql")
	queryUpdateRetryErrors    = sqlutil.MustQuery(queryFS, "queries/update_retry_errors.sql")
	queryLockExpiredInbox     = sqlutil.MustQuery(queryFS, "queries/lock_expired_inbox.sql")
	queryLockStaleInbox       = sqlutil.MustQuery(queryFS, "queries/lock_stale_inbox.sql")
	queryLockStaleClaim       = sqlutil.MustQuery(queryFS, "queries/lock_stale_claim.sql")
	queryReconcileLockedInbox = sqlutil.MustQuery(queryFS, "queries/reconcile_locked_inbox.sql")
)

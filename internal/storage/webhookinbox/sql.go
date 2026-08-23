package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryAdmit                = sqlutil.MustQuery(queryFS, "queries/admit.sql")
	queryClaim                = sqlutil.MustQuery(queryFS, "queries/claim.sql")
	queryMarkSucceeded        = sqlutil.MustQuery(queryFS, "queries/mark_succeeded.sql")
	queryMarkDead             = sqlutil.MustQuery(queryFS, "queries/mark_dead.sql")
	queryMarkRetry            = sqlutil.MustQuery(queryFS, "queries/mark_retry.sql")
	queryMarkStaleClaim       = sqlutil.MustQuery(queryFS, "queries/mark_stale_claim.sql")
	queryReleaseUnattempted   = sqlutil.MustQuery(queryFS, "queries/release_unattempted.sql")
	queryRecoverExpiredClaims = sqlutil.MustQuery(queryFS, "queries/recover_expired_claims.sql")
	queryMarkStaleBefore      = sqlutil.MustQuery(queryFS, "queries/mark_stale_before.sql")
	queryPruneTerminalBefore  = sqlutil.MustQuery(queryFS, "queries/prune_terminal_before.sql")
	queryReadBacklogSnapshot  = sqlutil.MustQuery(queryFS, "queries/read_backlog_snapshot.sql")
	queryReadReadySnapshot    = sqlutil.MustQuery(queryFS, "queries/read_ready_snapshot.sql")
)

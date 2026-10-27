package quota

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryGetUsage         = sqlutil.MustQuery(queryFS, "queries/get_usage.sql")
	queryReserveUsage     = sqlutil.MustQuery(queryFS, "queries/reserve_usage.sql")
	queryReleaseUsage     = sqlutil.MustQuery(queryFS, "queries/release_usage.sql")
	queryInsertDraw       = sqlutil.MustQuery(queryFS, "queries/insert_draw.sql")
	queryReadDraw         = sqlutil.MustQuery(queryFS, "queries/read_draw.sql")
	querySetDrawRemaining = sqlutil.MustQuery(queryFS, "queries/set_draw_remaining.sql")
	queryCheckDraw        = sqlutil.MustQuery(queryFS, "queries/check_draw.sql")
	queryExpireDraws      = sqlutil.MustQuery(queryFS, "queries/expire_draws.sql")
	queryLockDueDraws     = sqlutil.MustQuery(queryFS, "queries/lock_due_draws.sql")
	queryLockInboxDraws   = sqlutil.MustQuery(queryFS, "queries/lock_inbox_draws.sql")
	queryTransitionDraw   = sqlutil.MustQuery(queryFS, "queries/transition_draw.sql")
	queryReclaimDraw      = sqlutil.MustQuery(queryFS, "queries/reclaim_draw.sql")
)

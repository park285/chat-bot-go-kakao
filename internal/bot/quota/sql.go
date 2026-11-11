package quota

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getUsageSQL         = sqlutil.MustQuery(queryFS, "queries/get_usage.sql")
	reserveUsageSQL     = sqlutil.MustQuery(queryFS, "queries/reserve_usage.sql")
	insertDrawSQL       = sqlutil.MustQuery(queryFS, "queries/insert_draw.sql")
	readDrawSQL         = sqlutil.MustQuery(queryFS, "queries/read_draw.sql")
	setDrawRemainingSQL = sqlutil.MustQuery(queryFS, "queries/set_draw_remaining.sql")
	checkDrawSQL        = sqlutil.MustQuery(queryFS, "queries/check_draw.sql")
	expireDrawsSQL      = sqlutil.MustQuery(queryFS, "queries/expire_draws.sql")
	lockDueDrawsSQL     = sqlutil.MustQuery(queryFS, "queries/lock_due_draws.sql")
	lockInboxDrawsSQL   = sqlutil.MustQuery(queryFS, "queries/lock_inbox_draws.sql")
	transitionDrawSQL   = sqlutil.MustQuery(queryFS, "queries/transition_draw.sql")
	reclaimDrawSQL      = sqlutil.MustQuery(queryFS, "queries/reclaim_draw.sql")
	pruneDrawsSQL       = sqlutil.MustQuery(queryFS, "queries/prune_draw_operations.sql")
	pruneUsageSQL       = sqlutil.MustQuery(queryFS, "queries/prune_usage_before.sql")
)

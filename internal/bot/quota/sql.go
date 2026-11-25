package quota

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getUsageSQL         = pgxdb.MustStatement(queryFS, "queries/get_usage.sql")
	reserveUsageSQL     = pgxdb.MustStatement(queryFS, "queries/reserve_usage.sql")
	insertDrawSQL       = pgxdb.MustStatement(queryFS, "queries/insert_draw.sql")
	readDrawSQL         = pgxdb.MustStatement(queryFS, "queries/read_draw.sql")
	setDrawRemainingSQL = pgxdb.MustStatement(queryFS, "queries/set_draw_remaining.sql")
	checkDrawSQL        = pgxdb.MustStatement(queryFS, "queries/check_draw.sql")
	expireDrawsSQL      = pgxdb.MustStatement(queryFS, "queries/expire_draws.sql")
	lockDueDrawsSQL     = pgxdb.MustStatement(queryFS, "queries/lock_due_draws.sql")
	lockInboxDrawsSQL   = pgxdb.MustStatement(queryFS, "queries/lock_inbox_draws.sql")
	transitionDrawSQL   = pgxdb.MustStatement(queryFS, "queries/transition_draw.sql")
	reclaimDrawSQL      = pgxdb.MustStatement(queryFS, "queries/reclaim_draw.sql")
	pruneDrawsSQL       = pgxdb.MustStatement(queryFS, "queries/prune_draw_operations.sql")
	pruneUsageSQL       = pgxdb.MustStatement(queryFS, "queries/prune_usage_before.sql")
)

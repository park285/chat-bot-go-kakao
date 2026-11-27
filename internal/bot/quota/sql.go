package quota

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getUsageSQL         = sqlitedb.MustQuery(queryFS, "queries/get_usage.sql")
	reserveUsageSQL     = sqlitedb.MustQuery(queryFS, "queries/reserve_usage.sql")
	refundUsageSQL      = sqlitedb.MustQuery(queryFS, "queries/refund_usage.sql")
	insertDrawSQL       = sqlitedb.MustQuery(queryFS, "queries/insert_draw.sql")
	readDrawSQL         = sqlitedb.MustQuery(queryFS, "queries/read_draw.sql")
	setDrawRemainingSQL = sqlitedb.MustQuery(queryFS, "queries/set_draw_remaining.sql")
	checkDrawSQL        = sqlitedb.MustQuery(queryFS, "queries/check_draw.sql")
	expireDrawsSQL      = sqlitedb.MustQuery(queryFS, "queries/expire_draws.sql")
	selectDueDrawsSQL   = sqlitedb.MustQuery(queryFS, "queries/select_due_draws.sql")
	readInboxDrawsSQL   = sqlitedb.MustQuery(queryFS, "queries/read_inbox_draws.sql")
	transitionDrawSQL   = sqlitedb.MustQuery(queryFS, "queries/transition_draw.sql")
	reclaimDrawSQL      = sqlitedb.MustQuery(queryFS, "queries/reclaim_draw.sql")
	pruneDrawsSQL       = sqlitedb.MustQuery(queryFS, "queries/prune_draw_operations.sql")
	pruneUsageSQL       = sqlitedb.MustQuery(queryFS, "queries/prune_usage_before.sql")
)

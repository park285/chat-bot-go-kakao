package draw

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertDrawStateSQL       = sqlitedb.MustQuery(queryFS, "queries/upsert_draw_state.sql")
	recentDrawStateExistsSQL = sqlitedb.MustQuery(queryFS, "queries/recent_draw_state_exists.sql")
	drawStateUsageSQL        = sqlitedb.MustQuery(queryFS, "queries/draw_state_usage.sql")
	getDrawStateSQL          = sqlitedb.MustQuery(queryFS, "queries/get_draw_state.sql")
	pruneDrawStateSQL        = sqlitedb.MustQuery(queryFS, "queries/prune_draw_state.sql")
)

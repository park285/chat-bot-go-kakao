package draw

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	verifyDrawImportSQL      = pgxdb.MustStatement(queryFS, "queries/verify_draw_import.sql")
	drawAliasExistsSQL       = pgxdb.MustStatement(queryFS, "queries/draw_alias_exists.sql")
	lockDrawStateSQL         = pgxdb.MustStatement(queryFS, "queries/lock_draw_state.sql")
	upsertDrawStateSQL       = pgxdb.MustStatement(queryFS, "queries/upsert_draw_state.sql")
	importDrawStateSQL       = pgxdb.MustStatement(queryFS, "queries/import_draw_state.sql")
	recentDrawStateExistsSQL = pgxdb.MustStatement(queryFS, "queries/recent_draw_state_exists.sql")
	drawStateUsageSQL        = pgxdb.MustStatement(queryFS, "queries/draw_state_usage.sql")
	getDrawStateSQL          = pgxdb.MustStatement(queryFS, "queries/get_draw_state.sql")
	pruneDrawStateSQL        = pgxdb.MustStatement(queryFS, "queries/prune_draw_state.sql")
)

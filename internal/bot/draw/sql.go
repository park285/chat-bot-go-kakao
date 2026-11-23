package draw

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	verifyDrawImportSQL      = sqlutil.MustQuery(queryFS, "queries/verify_draw_import.sql")
	drawAliasExistsSQL       = sqlutil.MustQuery(queryFS, "queries/draw_alias_exists.sql")
	lockDrawStateSQL         = sqlutil.MustQuery(queryFS, "queries/lock_draw_state.sql")
	upsertDrawStateSQL       = sqlutil.MustQuery(queryFS, "queries/upsert_draw_state.sql")
	importDrawStateSQL       = sqlutil.MustQuery(queryFS, "queries/import_draw_state.sql")
	recentDrawStateExistsSQL = sqlutil.MustQuery(queryFS, "queries/recent_draw_state_exists.sql")
	drawStateUsageSQL        = sqlutil.MustQuery(queryFS, "queries/draw_state_usage.sql")
	getDrawStateSQL          = sqlutil.MustQuery(queryFS, "queries/get_draw_state.sql")
	pruneDrawStateSQL        = sqlutil.MustQuery(queryFS, "queries/prune_draw_state.sql")
)

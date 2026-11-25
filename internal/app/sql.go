package app

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql queries/*.sql.tpl
var queryFS embed.FS

var (
	listCutoverTablesSQL            = pgxdb.MustStatement(queryFS, "queries/list_cutover_tables.sql")
	requireStateCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/require_state_cutover.sql")
	selectValkeyCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/select_valkey_cutover.sql")
	updateValkeyCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/update_valkey_cutover.sql")
	lockCutoverTableTemplateSQL     = sqlutil.MustQuery(queryFS, "queries/lock_cutover_table.sql.tpl")
	cutoverTableOccupiedTemplateSQL = sqlutil.MustQuery(queryFS, "queries/cutover_table_occupied.sql.tpl")
)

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
	clockTimestampSQL               = pgxdb.MustStatement(queryFS, "queries/clock_timestamp.sql")
	requireStateCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/require_state_cutover.sql")
	verifyValkeySourceSQL           = pgxdb.MustStatement(queryFS, "queries/verify_valkey_source.sql")
	selectValkeyCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/select_valkey_cutover.sql")
	updateValkeyCutoverSQL          = pgxdb.MustStatement(queryFS, "queries/update_valkey_cutover.sql")
	irisNonceExistsSQL              = pgxdb.MustStatement(queryFS, "queries/iris_nonce_exists.sql")
	importIrisNonceSQL              = pgxdb.MustStatement(queryFS, "queries/import_iris_nonce.sql")
	lockCutoverTableTemplateSQL     = sqlutil.MustQuery(queryFS, "queries/lock_cutover_table.sql.tpl")
	cutoverTableOccupiedTemplateSQL = sqlutil.MustQuery(queryFS, "queries/cutover_table_occupied.sql.tpl")
)

package app

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql queries/*.sql.tpl
var queryFS embed.FS

var (
	listCutoverTablesSQL            = sqlutil.MustQuery(queryFS, "queries/list_cutover_tables.sql")
	clockTimestampSQL               = sqlutil.MustQuery(queryFS, "queries/clock_timestamp.sql")
	requireStateCutoverSQL          = sqlutil.MustQuery(queryFS, "queries/require_state_cutover.sql")
	verifyValkeySourceSQL           = sqlutil.MustQuery(queryFS, "queries/verify_valkey_source.sql")
	selectValkeyCutoverSQL          = sqlutil.MustQuery(queryFS, "queries/select_valkey_cutover.sql")
	updateValkeyCutoverSQL          = sqlutil.MustQuery(queryFS, "queries/update_valkey_cutover.sql")
	irisNonceExistsSQL              = sqlutil.MustQuery(queryFS, "queries/iris_nonce_exists.sql")
	importIrisNonceSQL              = sqlutil.MustQuery(queryFS, "queries/import_iris_nonce.sql")
	lockCutoverTableTemplateSQL     = sqlutil.MustQuery(queryFS, "queries/lock_cutover_table.sql.tpl")
	cutoverTableOccupiedTemplateSQL = sqlutil.MustQuery(queryFS, "queries/cutover_table_occupied.sql.tpl")
)

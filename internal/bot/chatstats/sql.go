package chatstats

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	loadCursorSQL   = sqlitedb.MustQuery(queryFS, "queries/load_cursor.sql")
	rebaseCursorSQL = sqlitedb.MustQuery(queryFS, "queries/rebase_cursor.sql")
	storeCursorSQL  = sqlitedb.MustQuery(queryFS, "queries/store_cursor.sql")
)

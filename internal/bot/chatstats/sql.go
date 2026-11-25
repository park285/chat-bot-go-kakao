package chatstats

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	loadCursorSQL   = pgxdb.MustStatement(queryFS, "queries/load_cursor.sql")
	rebaseCursorSQL = pgxdb.MustStatement(queryFS, "queries/rebase_cursor.sql")
	storeCursorSQL  = pgxdb.MustStatement(queryFS, "queries/store_cursor.sql")
)

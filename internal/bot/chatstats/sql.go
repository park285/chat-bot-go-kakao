package chatstats

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryLoadCursor   = sqlutil.MustQuery(queryFS, "queries/load_cursor.sql")
	queryRebaseCursor = sqlutil.MustQuery(queryFS, "queries/rebase_cursor.sql")
	queryStoreCursor  = sqlutil.MustQuery(queryFS, "queries/store_cursor.sql")
)

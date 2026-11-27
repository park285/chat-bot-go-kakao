package analytics

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	recordSQL         = sqlitedb.MustQuery(queryFS, "queries/record.sql")
	readSQL           = sqlitedb.MustQuery(queryFS, "queries/read.sql")
	availableSinceSQL = sqlitedb.MustQuery(queryFS, "queries/available_since.sql")
	pruneSQL          = sqlitedb.MustQuery(queryFS, "queries/prune.sql")
)

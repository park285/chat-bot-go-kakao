package statedb

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryAssets embed.FS

var (
	recordFreshOriginSQL    = sqlitedb.MustQuery(queryAssets, "queries/record_fresh_origin.sql")
	readOriginSQL           = sqlitedb.MustQuery(queryAssets, "queries/read_origin.sql")
	recordImportedOriginSQL = sqlitedb.MustQuery(queryAssets, "queries/record_imported_origin.sql")
)

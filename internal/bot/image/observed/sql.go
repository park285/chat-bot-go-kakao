package observed

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertObservedSQL      = sqlitedb.MustQuery(queryFS, "queries/upsert_observed.sql")
	trimObservedSourcesSQL = sqlitedb.MustQuery(queryFS, "queries/trim_observed_sources.sql")
	getObservedSourcesSQL  = sqlitedb.MustQuery(queryFS, "queries/get_observed_sources.sql")
	pruneObservedSQL       = sqlitedb.MustQuery(queryFS, "queries/prune_observed.sql")
)

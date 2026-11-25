package observed

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lockObservedStateSQL   = pgxdb.MustStatement(queryFS, "queries/lock_observed_state.sql")
	upsertObservedSQL      = pgxdb.MustStatement(queryFS, "queries/upsert_observed.sql")
	trimObservedSourcesSQL = pgxdb.MustStatement(queryFS, "queries/trim_observed_sources.sql")
	getObservedSourcesSQL  = pgxdb.MustStatement(queryFS, "queries/get_observed_sources.sql")
	pruneObservedSQL       = pgxdb.MustStatement(queryFS, "queries/prune_observed.sql")
)

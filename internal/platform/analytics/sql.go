package analytics

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	recordSQL = pgxdb.MustStatement(queryFS, "queries/record.sql")
	readSQL   = pgxdb.MustStatement(queryFS, "queries/read.sql")
	pruneSQL  = pgxdb.MustStatement(queryFS, "queries/prune.sql")
)

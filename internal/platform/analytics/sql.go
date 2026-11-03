package analytics

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	recordSQL = sqlutil.MustQuery(queryFS, "queries/record.sql")
	readSQL   = sqlutil.MustQuery(queryFS, "queries/read.sql")
	pruneSQL  = sqlutil.MustQuery(queryFS, "queries/prune.sql")
)

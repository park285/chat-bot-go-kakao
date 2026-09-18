package webhookinbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryInsertMetadata      = sqlutil.MustQuery(queryFS, "queries/insert_metadata.sql")
	queryReadTraceparents    = sqlutil.MustQuery(queryFS, "queries/read_traceparents.sql")
	queryUpdateRetryErrors   = sqlutil.MustQuery(queryFS, "queries/update_retry_errors.sql")
	queryReadBacklogSnapshot = sqlutil.MustQuery(queryFS, "queries/read_backlog_snapshot.sql")
)

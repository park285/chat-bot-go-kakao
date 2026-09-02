package quota

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryGetUsage     = sqlutil.MustQuery(queryFS, "queries/get_usage.sql")
	queryReserveUsage = sqlutil.MustQuery(queryFS, "queries/reserve_usage.sql")
	queryReleaseUsage = sqlutil.MustQuery(queryFS, "queries/release_usage.sql")
)

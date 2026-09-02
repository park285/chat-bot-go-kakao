package mentioninbox

import "github.com/park285/shared-go/v2/pkg/sqlutil"

var (
	queryFailClaim         = sqlutil.MustQuery(queryFS, "queries/fail_claim.sql")
	queryFailItems         = sqlutil.MustQuery(queryFS, "queries/fail_items.sql")
	queryRecordSendFailure = sqlutil.MustQuery(queryFS, "queries/record_send_failure.sql")
)

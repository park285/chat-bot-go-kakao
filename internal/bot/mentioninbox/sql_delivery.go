package mentioninbox

import "github.com/park285/shared-go/v2/pkg/sqlutil"

var queryRecordDeliveryStart = sqlutil.MustQuery(queryFS, "queries/record_delivery_start.sql")

package mentioninbox

var (
	queryFailClaim         = mustQuery("queries/fail_claim.sql")
	queryFailItems         = mustQuery("queries/fail_items.sql")
	queryRecordSendFailure = mustQuery("queries/record_send_failure.sql")
)

package mentioninbox

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	captureItemSQL           = sqlitedb.MustQuery(queryFS, "queries/capture_item.sql")
	ignoreExpiredSQL         = sqlitedb.MustQuery(queryFS, "queries/ignore_expired.sql")
	ignoreRecentSQL          = sqlitedb.MustQuery(queryFS, "queries/ignore_recent.sql")
	countDueSQL              = sqlitedb.MustQuery(queryFS, "queries/count_due.sql")
	hasActiveClaimSQL        = sqlitedb.MustQuery(queryFS, "queries/has_active_claim.sql")
	selectDueSQL             = sqlitedb.MustQuery(queryFS, "queries/select_due.sql")
	insertClaimSQL           = sqlitedb.MustQuery(queryFS, "queries/insert_claim.sql")
	claimItemsSQL            = sqlitedb.MustQuery(queryFS, "queries/claim_items.sql")
	loadActiveClaimSQL       = sqlitedb.MustQuery(queryFS, "queries/load_active_claim.sql")
	loadClaimSQL             = sqlitedb.MustQuery(queryFS, "queries/load_claim.sql")
	loadClaimItemsSQL        = sqlitedb.MustQuery(queryFS, "queries/load_claim_items.sql")
	prepareClaimSQL          = sqlitedb.MustQuery(queryFS, "queries/prepare_claim.sql")
	readClaimStateSQL        = sqlitedb.MustQuery(queryFS, "queries/read_claim_state.sql")
	readClaimItemsSQL        = sqlitedb.MustQuery(queryFS, "queries/read_claim_items.sql")
	completeClaimSQL         = sqlitedb.MustQuery(queryFS, "queries/complete_claim.sql")
	completeItemsSQL         = sqlitedb.MustQuery(queryFS, "queries/complete_items.sql")
	expirePendingSQL         = sqlitedb.MustQuery(queryFS, "queries/expire_pending.sql")
	deleteTerminalItemsSQL   = sqlitedb.MustQuery(queryFS, "queries/delete_terminal_items.sql")
	deleteDeliveredClaimsSQL = sqlitedb.MustQuery(queryFS, "queries/delete_delivered_claims.sql")
	countPendingSQL          = sqlitedb.MustQuery(queryFS, "queries/count_pending.sql")
	failClaimSQL             = sqlitedb.MustQuery(queryFS, "queries/fail_claim.sql")
	failItemsSQL             = sqlitedb.MustQuery(queryFS, "queries/fail_items.sql")
	recordSendFailureSQL     = sqlitedb.MustQuery(queryFS, "queries/record_send_failure.sql")
	recordDeliveryStartSQL   = sqlitedb.MustQuery(queryFS, "queries/record_delivery_start.sql")
)

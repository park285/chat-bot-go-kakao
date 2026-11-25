package mentioninbox

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	captureItemSQL                 = pgxdb.MustStatement(queryFS, "queries/capture_item.sql")
	advisoryLockSQL                = pgxdb.MustStatement(queryFS, "queries/advisory_lock.sql")
	ignoreExpiredSQL               = pgxdb.MustStatement(queryFS, "queries/ignore_expired.sql")
	ignoreRecentSQL                = pgxdb.MustStatement(queryFS, "queries/ignore_recent.sql")
	countDueSQL                    = pgxdb.MustStatement(queryFS, "queries/count_due.sql")
	selectDueUnlessActiveSQL       = pgxdb.MustStatement(queryFS, "queries/select_due_unless_active.sql")
	insertClaimSQL                 = pgxdb.MustStatement(queryFS, "queries/insert_claim.sql")
	claimItemsSQL                  = pgxdb.MustStatement(queryFS, "queries/claim_items.sql")
	loadActiveClaimSQL             = pgxdb.MustStatement(queryFS, "queries/load_active_claim.sql")
	loadClaimSQL                   = pgxdb.MustStatement(queryFS, "queries/load_claim.sql")
	loadClaimItemsSQL              = pgxdb.MustStatement(queryFS, "queries/load_claim_items.sql")
	prepareClaimSQL                = pgxdb.MustStatement(queryFS, "queries/prepare_claim.sql")
	lockClaimForCompletionSQL      = pgxdb.MustStatement(queryFS, "queries/lock_claim_for_completion.sql")
	lockClaimItemsForCompletionSQL = pgxdb.MustStatement(queryFS, "queries/lock_claim_items_for_completion.sql")
	completeClaimSQL               = pgxdb.MustStatement(queryFS, "queries/complete_claim.sql")
	completeItemsSQL               = pgxdb.MustStatement(queryFS, "queries/complete_items.sql")
	expirePendingSQL               = pgxdb.MustStatement(queryFS, "queries/expire_pending.sql")
	deleteTerminalItemsSQL         = pgxdb.MustStatement(queryFS, "queries/delete_terminal_items.sql")
	deleteDeliveredClaimsSQL       = pgxdb.MustStatement(queryFS, "queries/delete_delivered_claims.sql")
	countPendingSQL                = pgxdb.MustStatement(queryFS, "queries/count_pending.sql")
	failClaimSQL                   = pgxdb.MustStatement(queryFS, "queries/fail_claim.sql")
	failItemsSQL                   = pgxdb.MustStatement(queryFS, "queries/fail_items.sql")
	recordSendFailureSQL           = pgxdb.MustStatement(queryFS, "queries/record_send_failure.sql")
	recordDeliveryStartSQL         = pgxdb.MustStatement(queryFS, "queries/record_delivery_start.sql")
)

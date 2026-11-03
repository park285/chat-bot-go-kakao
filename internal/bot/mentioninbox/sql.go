package mentioninbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	captureItemSQL                 = sqlutil.MustQuery(queryFS, "queries/capture_item.sql")
	advisoryLockSQL                = sqlutil.MustQuery(queryFS, "queries/advisory_lock.sql")
	ignoreExpiredSQL               = sqlutil.MustQuery(queryFS, "queries/ignore_expired.sql")
	ignoreRecentSQL                = sqlutil.MustQuery(queryFS, "queries/ignore_recent.sql")
	loadActiveClaimIDSQL           = sqlutil.MustQuery(queryFS, "queries/load_active_claim_id.sql")
	countDueSQL                    = sqlutil.MustQuery(queryFS, "queries/count_due.sql")
	selectDueItemIDsSQL            = sqlutil.MustQuery(queryFS, "queries/select_due_item_ids.sql")
	insertClaimSQL                 = sqlutil.MustQuery(queryFS, "queries/insert_claim.sql")
	claimItemsSQL                  = sqlutil.MustQuery(queryFS, "queries/claim_items.sql")
	loadActiveClaimSQL             = sqlutil.MustQuery(queryFS, "queries/load_active_claim.sql")
	loadClaimSQL                   = sqlutil.MustQuery(queryFS, "queries/load_claim.sql")
	loadClaimItemsSQL              = sqlutil.MustQuery(queryFS, "queries/load_claim_items.sql")
	prepareClaimSQL                = sqlutil.MustQuery(queryFS, "queries/prepare_claim.sql")
	lockClaimForCompletionSQL      = sqlutil.MustQuery(queryFS, "queries/lock_claim_for_completion.sql")
	lockClaimItemsForCompletionSQL = sqlutil.MustQuery(queryFS, "queries/lock_claim_items_for_completion.sql")
	completeClaimSQL               = sqlutil.MustQuery(queryFS, "queries/complete_claim.sql")
	completeItemsSQL               = sqlutil.MustQuery(queryFS, "queries/complete_items.sql")
	expirePendingSQL               = sqlutil.MustQuery(queryFS, "queries/expire_pending.sql")
	deleteTerminalItemsSQL         = sqlutil.MustQuery(queryFS, "queries/delete_terminal_items.sql")
	deleteDeliveredClaimsSQL       = sqlutil.MustQuery(queryFS, "queries/delete_delivered_claims.sql")
	countPendingSQL                = sqlutil.MustQuery(queryFS, "queries/count_pending.sql")
	failClaimSQL                   = sqlutil.MustQuery(queryFS, "queries/fail_claim.sql")
	failItemsSQL                   = sqlutil.MustQuery(queryFS, "queries/fail_items.sql")
	recordSendFailureSQL           = sqlutil.MustQuery(queryFS, "queries/record_send_failure.sql")
	recordDeliveryStartSQL         = sqlutil.MustQuery(queryFS, "queries/record_delivery_start.sql")
)

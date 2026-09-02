package mentioninbox

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryCaptureItem                 = sqlutil.MustQuery(queryFS, "queries/capture_item.sql")
	queryAdvisoryLock                = sqlutil.MustQuery(queryFS, "queries/advisory_lock.sql")
	queryIgnoreExpired               = sqlutil.MustQuery(queryFS, "queries/ignore_expired.sql")
	queryIgnoreRecent                = sqlutil.MustQuery(queryFS, "queries/ignore_recent.sql")
	queryLoadActiveClaimID           = sqlutil.MustQuery(queryFS, "queries/load_active_claim_id.sql")
	queryCountDue                    = sqlutil.MustQuery(queryFS, "queries/count_due.sql")
	querySelectDueItemIDs            = sqlutil.MustQuery(queryFS, "queries/select_due_item_ids.sql")
	queryInsertClaim                 = sqlutil.MustQuery(queryFS, "queries/insert_claim.sql")
	queryClaimItems                  = sqlutil.MustQuery(queryFS, "queries/claim_items.sql")
	queryLoadActiveClaim             = sqlutil.MustQuery(queryFS, "queries/load_active_claim.sql")
	queryLoadClaim                   = sqlutil.MustQuery(queryFS, "queries/load_claim.sql")
	queryLoadClaimItems              = sqlutil.MustQuery(queryFS, "queries/load_claim_items.sql")
	queryPrepareClaim                = sqlutil.MustQuery(queryFS, "queries/prepare_claim.sql")
	queryLockClaimForCompletion      = sqlutil.MustQuery(queryFS, "queries/lock_claim_for_completion.sql")
	queryLockClaimItemsForCompletion = sqlutil.MustQuery(queryFS, "queries/lock_claim_items_for_completion.sql")
	queryCompleteClaim               = sqlutil.MustQuery(queryFS, "queries/complete_claim.sql")
	queryCompleteItems               = sqlutil.MustQuery(queryFS, "queries/complete_items.sql")
	queryExpirePending               = sqlutil.MustQuery(queryFS, "queries/expire_pending.sql")
	queryDeleteTerminalItems         = sqlutil.MustQuery(queryFS, "queries/delete_terminal_items.sql")
	queryDeleteDeliveredClaims       = sqlutil.MustQuery(queryFS, "queries/delete_delivered_claims.sql")
	queryCountPending                = sqlutil.MustQuery(queryFS, "queries/count_pending.sql")
)

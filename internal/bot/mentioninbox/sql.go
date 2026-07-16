package mentioninbox

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed queries/*.sql
var queryFS embed.FS

func mustQuery(name string) string {
	content, err := queryFS.ReadFile(name)
	if err != nil {
		panic(fmt.Sprintf("missing mention inbox SQL asset %s: %v", name, err))
	}

	query := strings.TrimSpace(string(content))
	if query == "" {
		panic(fmt.Sprintf("empty mention inbox SQL asset %s", name))
	}

	return query
}

var (
	queryCaptureItem                 = mustQuery("queries/capture_item.sql")
	queryAdvisoryLock                = mustQuery("queries/advisory_lock.sql")
	queryIgnoreExpired               = mustQuery("queries/ignore_expired.sql")
	queryIgnoreRecent                = mustQuery("queries/ignore_recent.sql")
	queryLoadActiveClaimID           = mustQuery("queries/load_active_claim_id.sql")
	queryCountDue                    = mustQuery("queries/count_due.sql")
	querySelectDueItemIDs            = mustQuery("queries/select_due_item_ids.sql")
	queryInsertClaim                 = mustQuery("queries/insert_claim.sql")
	queryClaimItems                  = mustQuery("queries/claim_items.sql")
	queryLoadActiveClaim             = mustQuery("queries/load_active_claim.sql")
	queryLoadClaim                   = mustQuery("queries/load_claim.sql")
	queryLoadClaimItems              = mustQuery("queries/load_claim_items.sql")
	queryPrepareClaim                = mustQuery("queries/prepare_claim.sql")
	queryRecordAttempt               = mustQuery("queries/record_attempt.sql")
	queryLockClaimForCompletion      = mustQuery("queries/lock_claim_for_completion.sql")
	queryLockClaimItemsForCompletion = mustQuery("queries/lock_claim_items_for_completion.sql")
	queryCompleteClaim               = mustQuery("queries/complete_claim.sql")
	queryCompleteItems               = mustQuery("queries/complete_items.sql")
	queryLoadClaimState              = mustQuery("queries/load_claim_state.sql")
	queryExpirePending               = mustQuery("queries/expire_pending.sql")
	queryDeleteTerminalItems         = mustQuery("queries/delete_terminal_items.sql")
	queryDeleteDeliveredClaims       = mustQuery("queries/delete_delivered_claims.sql")
	queryCountPending                = mustQuery("queries/count_pending.sql")
)

package webhookinbox

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed queries/*.sql
var queryFS embed.FS

func mustQuery(name string) string {
	b, err := queryFS.ReadFile(name)
	if err != nil {
		panic(fmt.Sprintf("missing SQL asset %s: %v", name, err))
	}

	query := strings.TrimSpace(string(b))
	if query == "" {
		panic(fmt.Sprintf("empty SQL asset %s", name))
	}

	return query
}

var (
	queryAdmit                = mustQuery("queries/admit.sql")
	queryClaim                = mustQuery("queries/claim.sql")
	queryMarkSucceeded        = mustQuery("queries/mark_succeeded.sql")
	queryMarkDead             = mustQuery("queries/mark_dead.sql")
	queryMarkRetry            = mustQuery("queries/mark_retry.sql")
	queryMarkStaleClaim       = mustQuery("queries/mark_stale_claim.sql")
	queryRecoverExpiredClaims = mustQuery("queries/recover_expired_claims.sql")
	queryMarkStaleBefore      = mustQuery("queries/mark_stale_before.sql")
	queryPruneTerminalBefore  = mustQuery("queries/prune_terminal_before.sql")
	queryReadBacklogSnapshot  = mustQuery("queries/read_backlog_snapshot.sql")
)

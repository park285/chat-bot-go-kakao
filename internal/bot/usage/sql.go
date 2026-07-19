package usage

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
	queryRecord                      = mustQuery("queries/record.sql")
	queryReserve                     = mustQuery("queries/reserve.sql")
	queryFinalize                    = mustQuery("queries/finalize.sql")
	queryGet                         = mustQuery("queries/get.sql")
	queryPruneBefore                 = mustQuery("queries/prune_before.sql")
	queryLoadReply                   = mustQuery("queries/load_reply.sql")
	queryStageReply                  = mustQuery("queries/stage_reply.sql")
	queryMarkReplyDelivered          = mustQuery("queries/mark_reply_delivered.sql")
	queryFinalizeStagedUsage         = mustQuery("queries/finalize_staged_usage.sql")
	queryClearReply                  = mustQuery("queries/clear_reply.sql")
	queryBlockReply                  = mustQuery("queries/block_reply.sql")
	queryPrepareSessionDeletion      = mustQuery("queries/prepare_session_deletion.sql")
	queryLockSession                 = mustQuery("queries/lock_session.sql")
	queryLoadSessionDeletionState    = mustQuery("queries/load_session_deletion_state.sql")
	queryCommitSessionDeletion       = mustQuery("queries/commit_session_deletion.sql")
	queryAbortSessionDeletion        = mustQuery("queries/abort_session_deletion.sql")
	queryPruneRepliesBefore          = mustQuery("queries/prune_replies_before.sql")
	queryPruneSessionTurnsBefore     = mustQuery("queries/prune_session_turn_applications_before.sql")
	queryPruneSessionDeletionsBefore = mustQuery("queries/prune_session_deletions_before.sql")
)

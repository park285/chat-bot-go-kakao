package agentmemory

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

	q := strings.TrimSpace(string(b))
	if q == "" {
		panic(fmt.Sprintf("empty SQL asset %s", name))
	}

	return q
}

var (
	queryUpsertMemory          = mustQuery("queries/upsert_memory.sql")
	queryListMemories          = mustQuery("queries/list_memories.sql")
	queryRecallRecentMemories  = mustQuery("queries/recall_recent_memories.sql")
	queryRecallMatchedMemories = mustQuery("queries/recall_matched_memories.sql")
	queryResetMemories         = mustQuery("queries/reset_memories.sql")
	queryDeleteMemory          = mustQuery("queries/delete_memory.sql")
	queryPruneExpiredMemories  = mustQuery("queries/prune_expired_memories.sql")
	queryGetMemoryEnabled      = mustQuery("queries/get_memory_enabled.sql")
	querySetMemoryEnabled      = mustQuery("queries/set_memory_enabled.sql")
	queryGetChatSettings       = mustQuery("queries/get_chat_settings.sql")
	querySetChatSettings       = mustQuery("queries/set_chat_settings.sql")
	queryGetThreadReplies      = mustQuery("queries/get_thread_replies_enabled.sql")
	querySetThreadReplies      = mustQuery("queries/set_thread_replies_enabled.sql")
	queryCaptureCompleted      = mustQuery("queries/capture_completed.sql")
	queryInsertCaptureRun      = mustQuery("queries/insert_capture_run.sql")
	queryPruneCaptureRuns      = mustQuery("queries/prune_capture_runs.sql")
)

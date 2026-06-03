package agentmemory

import (
	"os"
	"strings"
	"testing"
)

func TestMigration0007CreatesAgentMemorySchema(t *testing.T) {
	t.Parallel()

	data, err := os.ReadFile("../../scripts/migrations/0007_agent_memory.sql")
	if err != nil {
		t.Fatalf("read 0007 migration: %v", err)
	}

	sql := string(data)

	for _, fragment := range []string{
		"CREATE EXTENSION IF NOT EXISTS pg_trgm",
		"CREATE TABLE IF NOT EXISTS memories",
		"id TEXT PRIMARY KEY",
		"scope_key TEXT NOT NULL",
		"tags JSONB NOT NULL DEFAULT '[]'",
		"CREATE INDEX IF NOT EXISTS idx_memories_body_trgm",
		"CREATE INDEX IF NOT EXISTS idx_memories_title_trgm",
		"CREATE INDEX IF NOT EXISTS idx_memories_summary_trgm",
		"CREATE INDEX IF NOT EXISTS idx_memories_scope",
		"ON memories (scope_key, updated_at DESC)",
	} {
		if !strings.Contains(sql, fragment) {
			t.Fatalf("0007 migration missing %q", fragment)
		}
	}
}

func TestMigrationManifestIncludes0007(t *testing.T) {
	t.Parallel()

	data, err := os.ReadFile("../../scripts/migrations/manifest.txt")
	if err != nil {
		t.Fatalf("read manifest: %v", err)
	}

	if !strings.Contains(string(data), "0007 0007_agent_memory.sql") {
		t.Fatal("manifest missing 0007_agent_memory.sql entry")
	}
}

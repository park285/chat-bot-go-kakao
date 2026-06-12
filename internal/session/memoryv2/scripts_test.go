package memoryv2

import (
	"os"
	"strings"
	"testing"
)

func TestMemoryV2LuaScriptsRemoved(t *testing.T) {
	t.Parallel()

	for _, path := range []string{
		"valkey/append.lua",
		"valkey/append_catalog_refresh.lua",
		"valkey/commit.lua",
	} {
		if _, err := os.Stat(path); !os.IsNotExist(err) {
			t.Fatalf("%s still exists: %v", path, err)
		}
	}

	scripts, err := os.ReadFile("scripts.go")
	if err != nil && !os.IsNotExist(err) {
		t.Fatalf("ReadFile(scripts.go) error = %v", err)
	}

	for _, forbidden := range []string{"LuaAppend", "LuaCommit", "go:embed valkey/"} {
		if strings.Contains(string(scripts), forbidden) {
			t.Fatalf("scripts.go still embeds memoryv2 lua via %q: %q", forbidden, scripts)
		}
	}
}

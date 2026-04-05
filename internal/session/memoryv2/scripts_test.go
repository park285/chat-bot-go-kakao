package memoryv2

import (
	"strings"
	"testing"
)

func TestLuaAppendDoesNotTrimRecentRaw(t *testing.T) {
	t.Parallel()

	if strings.Contains(LuaAppend, "LTRIM") {
		t.Fatalf("LuaAppend must not trim recent raw: %q", LuaAppend)
	}

	if !strings.Contains(LuaAppend, "RPUSH") {
		t.Fatalf("LuaAppend = %q, want RPUSH append path", LuaAppend)
	}
}

func TestLuaAppendMatchesRuntimeContract(t *testing.T) {
	t.Parallel()

	for _, want := range []string{
		"'updated_at_ms'",
		"ARGV[15]",
		"ARGV[16]",
		"ARGV[19]",
	} {
		if !strings.Contains(LuaAppend, want) {
			t.Fatalf("LuaAppend = %q, want contract fragment %q", LuaAppend, want)
		}
	}
}

func TestLuaCommitTrimsRecentRaw(t *testing.T) {
	t.Parallel()

	if !strings.Contains(LuaCommit, "LTRIM") {
		t.Fatalf("LuaCommit = %q, want LTRIM in commit path", LuaCommit)
	}

	if !strings.Contains(LuaCommit, "HDEL") || !strings.Contains(LuaCommit, "overflow_flag") {
		t.Fatalf("LuaCommit = %q, want overflow flag cleanup", LuaCommit)
	}
}

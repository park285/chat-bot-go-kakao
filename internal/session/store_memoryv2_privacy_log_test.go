package session

import (
	"bytes"
	"log/slog"
	"regexp"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	privacyCanaryRoomID   = "18446744073709551615"
	privacyCanaryThreadID = "4611686018427387904"
	privacyCanaryUserID   = "8691114094424718810"
)

var sidRefPattern = regexp.MustCompile(`"sid_ref":"[0-9a-f]{16}"`)

func TestContextWindowFallbackLogOmitsScopeSessionID(t *testing.T) {
	t.Parallel()

	buf := &bytes.Buffer{}
	store := &Store{memoryV2: &MemoryV2Runtime{logger: slog.New(slog.NewJSONHandler(buf, nil))}}

	scopeSID := sessionScopeID(privacyCanaryRoomID, privacyCanaryThreadID, privacyCanaryUserID)
	if scopeSID != strings.Join([]string{privacyCanaryRoomID, privacyCanaryThreadID, privacyCanaryUserID}, ":") {
		t.Fatalf("sessionScopeID() = %q, want the composite Kakao scope id", scopeSID)
	}

	compacted, err := store.compactMemoryV2SnapshotWithDecision(
		t.Context(),
		scopeSID,
		&memtypes.Snapshot{},
		memoryv2.TriggerDecision{UsedFallbackWindow: true, Model: "gpt-test", ContextWindow: 8, ProjectedNextInput: 9},
	)
	if err != nil || compacted {
		t.Fatalf("compactMemoryV2SnapshotWithDecision() = (%v, %v), want (false, nil)", compacted, err)
	}

	logs := buf.String()

	if !strings.Contains(logs, `"msg":"session_memoryv2_context_window_fallback"`) {
		t.Fatalf("session_memoryv2_context_window_fallback missing; assertion would be vacuous. logs=%s", logs)
	}

	if strings.Contains(logs, scopeSID) {
		t.Fatalf("unmanaged scope session id %q leaked into logs: %s", scopeSID, logs)
	}

	if !sidRefPattern.MatchString(logs) {
		t.Fatalf("sid_ref correlation attr missing or malformed. logs=%s", logs)
	}
}

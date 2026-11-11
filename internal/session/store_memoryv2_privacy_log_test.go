package session

import (
	"bytes"
	"log/slog"
	"regexp"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

const privacyCanarySessionID = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"

var sidRefPattern = regexp.MustCompile(`"sid_ref":"[0-9a-f]{16}"`)

func TestContextWindowFallbackLogOmitsSessionID(t *testing.T) {
	t.Parallel()

	buf := &bytes.Buffer{}
	store := &Store{memoryV2: &MemoryV2Runtime{logger: slog.New(slog.NewJSONHandler(buf, nil))}}

	compacted, err := store.compactMemoryV2WithDecision(
		t.Context(),
		privacyCanarySessionID,
		memoryv2.TriggerDecision{UsedFallbackWindow: true, Model: "gpt-test", ContextWindow: 8, ProjectedNextInput: 9},
	)
	if err != nil || compacted {
		t.Fatalf("compactMemoryV2WithDecision() = (%v, %v), want (false, nil)", compacted, err)
	}

	logs := buf.String()

	if !strings.Contains(logs, `"msg":"session_memoryv2_context_window_fallback"`) {
		t.Fatalf("session_memoryv2_context_window_fallback missing; assertion would be vacuous. logs=%s", logs)
	}

	if strings.Contains(logs, privacyCanarySessionID) {
		t.Fatalf("session id %q leaked into logs: %s", privacyCanarySessionID, logs)
	}

	if !sidRefPattern.MatchString(logs) {
		t.Fatalf("sid_ref correlation attr missing or malformed. logs=%s", logs)
	}
}

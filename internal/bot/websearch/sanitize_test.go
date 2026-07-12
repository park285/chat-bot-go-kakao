package websearch

import (
	"errors"
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestSanitizeDropsRejectedSourceAndKeepsSafeSource(t *testing.T) {
	t.Parallel()

	const rejectedSentinel = "REJECTED_SOURCE_SENTINEL"

	raw := `{"schema_version":1,"queries":["topic"],"sources":[` +
		`{"title":"Rejected","url":"https://example.com/bad","excerpt":"REJECTED_SOURCE_SENTINEL"},` +
		`{"title":"Safe","url":"https://example.org/good","excerpt":"Useful evidence"}]}`
	guard := &researchTestGuard{blocked: rejectedSentinel, decision: promptguard.DecisionReview}
	pipeline := newResearchTestPipeline(t, &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}, guard, nil, "")

	message, err := pipeline.Research(t.Context(), "topic")
	if err != nil {
		t.Fatalf("Research() error = %v", err)
	}

	if strings.Contains(message.Content, rejectedSentinel) || strings.Contains(message.Content, `"Rejected"`) || !strings.Contains(message.Content, `"Safe"`) {
		t.Fatalf("sanitized synthesis message = %s", message.Content)
	}
}

func TestSanitizeFailsClosedForUnavailableOrAggregateRejectedGuard(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		guard   *researchTestGuard
		wantErr error
	}{
		{name: "unavailable", guard: &researchTestGuard{unavailable: true}, wantErr: ErrGuardUnavailable},
		{name: "aggregate review", guard: &researchTestGuard{blocked: `"schema_version"`, decision: promptguard.DecisionReview}, wantErr: ErrUnsafeResult},
	}
	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			pipeline := newResearchTestPipeline(t, &researchTestGenerator{result: cliproxy.CompletionResult{Text: validResearchJSON}}, tc.guard, nil, "")
			message, err := pipeline.Research(t.Context(), "topic")

			if !errors.Is(err, tc.wantErr) || strings.Contains(message.Content, "Official source") {
				t.Fatalf("Research() = (%#v, %v), want %v", message, err, tc.wantErr)
			}
		})
	}
}

func TestDecodeResearchResultRejectsUnknownOrTrailingJSON(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{
		`{"schema_version":1,"queries":[],"sources":[],"unknown":true}`,
		validResearchJSON + `{}`,
	} {
		if _, err := decodeResearchResult(raw); err == nil {
			t.Fatalf("decodeResearchResult(%q) error = nil", raw)
		}
	}
}

func TestValidPublicHTTPSURL(t *testing.T) {
	t.Parallel()

	valid := []string{"https://example.com/path", "https://sub.example.org:443/news?q=1"}
	for _, raw := range valid {
		if !validPublicHTTPSURL(raw) {
			t.Errorf("validPublicHTTPSURL(%q) = false", raw)
		}
	}

	invalid := []string{
		"http://example.com", "https://user@example.com", "https://example.com/#fragment",
		"https://localhost/x", "https://service.local/x", "https://127.0.0.1/x",
		"https://10.0.0.1/x", "https://example.com:8443/x", "https://example.test/x",
		"https://127.1/x", "https://0x7f.0.0.1/x", "https://0177.0.0.1/x",
		"https://100.64.0.1/x", "https://198.18.0.1/x", "https://192.0.2.1/x",
		"https://198.51.100.1/x", "https://203.0.113.1/x", "https://[2001:db8::1]/x",
	}
	for _, raw := range invalid {
		if validPublicHTTPSURL(raw) {
			t.Errorf("validPublicHTTPSURL(%q) = true", raw)
		}
	}
}

func TestResearchResultLimitsRejectOversizeFieldsAndNoSafeSources(t *testing.T) {
	t.Parallel()

	oversize := `{"schema_version":1,"queries":["` + strings.Repeat("x", MaxQueryRunes+1) + `"],"sources":[{"title":"Safe","url":"https://example.com","excerpt":"safe"}]}`
	pipeline := newResearchTestPipeline(t, &researchTestGenerator{result: cliproxy.CompletionResult{Text: oversize}}, &researchTestGuard{}, nil, "")

	if _, err := pipeline.Research(t.Context(), "topic"); !errors.Is(err, ErrInvalidOutput) {
		t.Fatalf("Research(oversize) error = %v", err)
	}

	noSafe := `{"schema_version":1,"queries":[],"sources":[{"title":"Local","url":"https://127.0.0.1/x","excerpt":"safe"}]}`

	pipeline = newResearchTestPipeline(t, &researchTestGenerator{result: cliproxy.CompletionResult{Text: noSafe}}, &researchTestGuard{}, nil, "")

	if _, err := pipeline.Research(t.Context(), "topic"); !errors.Is(err, ErrNoSafeSources) {
		t.Fatalf("Research(no safe sources) error = %v", err)
	}
}

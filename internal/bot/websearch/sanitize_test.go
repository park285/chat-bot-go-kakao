package websearch

import (
	"errors"
	"reflect"
	"slices"
	"strings"
	"testing"

	sharedjson "github.com/park285/shared-go/pkg/json"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestSanitizeDropsRejectedSourceAndKeepsSafeSource(t *testing.T) {
	t.Parallel()

	const rejectedSentinel = "REJECTED_SOURCE_SENTINEL"

	raw := `{"schema_version":1,"queries":["topic"],"sources":[` +
		`{"title":"Rejected","url":"https://www.iana.org/bad","excerpt":"REJECTED_SOURCE_SENTINEL"},` +
		`{"title":"Safe","url":"https://www.iana.org/domains/reserved","excerpt":"Useful evidence"}]}`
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

func TestValidResearchURLInput(t *testing.T) {
	t.Parallel()

	valid := []string{"https://www.iana.org/domains/reserved", "https://www.iana.org:443/news?q=1"}
	for _, raw := range valid {
		if !validResearchURLInput(raw) {
			t.Errorf("validResearchURLInput(%q) = false", raw)
		}
	}

	invalid := []string{
		"http://example.com", "https://user@example.com", "https://example.com/#fragment",
		"https://localhost/x", "https://service.local/x", "https://127.0.0.1/x",
		"https://10.0.0.1/x", "https://example.com:8443/x", "https://example.test/x",
		"https://sub.example.com/x", "https://sub.example.net/x", "https://sub.example.org/x",
		"https://127.1/x", "https://0x7f.0.0.1/x", "https://0177.0.0.1/x",
		"https://100.64.0.1/x", "https://198.18.0.1/x", "https://192.0.2.1/x",
		"https://198.51.100.1/x", "https://203.0.113.1/x", "https://[2001:db8::1]/x",
		"https://192.88.99.2/x", "https://[100::1]/x", "https://[100:0:0:1::1]/x",
		"https://[3fff::1]/x", "https://[5f00::1]/x",
	}
	for _, raw := range invalid {
		if validResearchURLInput(raw) {
			t.Errorf("validResearchURLInput(%q) = true", raw)
		}
	}
}

func TestSanitizeOmitsUnverifiedURLFromSynthesis(t *testing.T) {
	t.Parallel()

	rawURL := "https://www.iana.org/domains/reserved"
	raw := `{"schema_version":1,"queries":["topic"],"sources":[{"title":"IANA","url":"` + rawURL + `","excerpt":"Reserved domain information."}]}`
	pipeline := newResearchTestPipeline(t, &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}, &researchTestGuard{}, nil, "")

	encoded, _, _, err := pipeline.sanitize(raw, nil)
	if err != nil {
		t.Fatalf("sanitize() error = %v", err)
	}

	if strings.Contains(encoded, rawURL) || strings.Contains(encoded, `"url"`) {
		t.Fatalf("synthesis contains raw URL: %s", encoded)
	}

	var root map[string]sharedjson.RawMessage

	if err := sharedjson.Unmarshal([]byte(encoded), &root); err != nil {
		t.Fatalf("decode synthesis root: %v", err)
	}

	if got, want := sortedKeys(root), []string{"queries", "schema_version", "sources"}; !slices.Equal(got, want) {
		t.Fatalf("synthesis root keys = %v, want %v", got, want)
	}

	var sources []map[string]sharedjson.RawMessage

	if err := sharedjson.Unmarshal(root["sources"], &sources); err != nil {
		t.Fatalf("decode synthesis sources: %v", err)
	}

	if len(sources) != 1 {
		t.Fatalf("synthesis source count = %d, want 1", len(sources))
	}

	if got, want := sortedKeys(sources[0]), []string{"excerpt", "title"}; !slices.Equal(got, want) {
		t.Fatalf("synthesis source keys = %v, want %v", got, want)
	}
}

func TestSanitizeRedactsURLLikeSynthesisText(t *testing.T) {
	t.Parallel()

	rawSourceURL := "https://www.iana.org/domains/reserved"
	markdownURL := "https://different.example.net/tracker"
	raw := `{"schema_version":1,"queries":["research ` + rawSourceURL + ` [tracker](` + markdownURL + `)"],"sources":[{"title":"Source ` + rawSourceURL + ` [tracker](` + markdownURL + `)","url":"` + rawSourceURL + `","excerpt":"Evidence ` + rawSourceURL + ` [tracker](` + markdownURL + `)"}]}`
	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")

	encoded, _, _, err := pipeline.sanitize(raw, nil)
	if err != nil {
		t.Fatalf("sanitize() error = %v", err)
	}

	for _, forbidden := range []string{rawSourceURL, markdownURL, "https://", "[tracker]("} {
		if strings.Contains(encoded, forbidden) {
			t.Fatalf("synthesis contains URL-like text %q: %s", forbidden, encoded)
		}
	}
}

func sortedKeys(values map[string]sharedjson.RawMessage) []string {
	keys := make([]string, 0, len(values))
	for key := range values {
		keys = append(keys, key)
	}

	slices.Sort(keys)

	return keys
}

func TestSynthesisTypesCannotCarryURLs(t *testing.T) {
	t.Parallel()

	for _, value := range []any{SynthesisResearchResult{}, SynthesisSource{}} {
		typ := reflect.TypeOf(value)
		for field := range typ.Fields() {
			name := strings.ToLower(field.Name + "," + field.Tag.Get("json"))
			if strings.Contains(name, "url") {
				t.Fatalf("%s exposes URL field %q", typ.Name(), field.Name)
			}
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

package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

func TestSourcesFromCitationsAppliesCanonicalURLValidation(t *testing.T) {
	t.Parallel()

	sources := sourcesFromCitations(cliproxy.CitationMetadata{
		{Title: "good\nsource", URL: "https://example.com/article"},
		{Title: "userinfo", URL: "https://trusted.example@evil.example/path"},
		{Title: "loopback", URL: "https://127.0.0.1/admin"},
		{Title: "local", URL: "https://service.local/admin"},
		{Title: "long", URL: "https://example.com/" + strings.Repeat("a", websearch.MaxSourceURLBytes)},
	})

	if len(sources) != 1 {
		t.Fatalf("sources = %+v, want one validated source", sources)
	}

	if sources[0].Title != "good source" || sources[0].URL != "https://example.com/article" {
		t.Fatalf("validated source = %+v", sources[0])
	}
}

func TestCitationTitleDropsBidiFormatting(t *testing.T) {
	t.Parallel()

	if got := citationTitle("trusted\u202eevil", "https://example.com"); got != "trusted evil" {
		t.Fatalf("citationTitle() = %q", got)
	}
}

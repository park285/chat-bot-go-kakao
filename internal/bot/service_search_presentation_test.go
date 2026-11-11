package bot

import (
	"path/filepath"
	"strconv"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const testSourceArticleURL = "https://example.com/article"

func TestSourcesFromCitationsAppliesCanonicalURLValidation(t *testing.T) {
	t.Parallel()

	sources := sourcesFromCitations(ai.CitationMetadata{
		{Title: "good\nsource", URL: testSourceArticleURL},
		{Title: "userinfo", URL: "https://trusted.example@evil.example/path"},
		{Title: "loopback", URL: "https://127.0.0.1/admin"},
		{Title: "local", URL: "https://service.local/admin"},
		{Title: "long", URL: "https://example.com/" + strings.Repeat("a", websearch.MaxSourceURLBytes)},
	})

	if len(sources) != 1 {
		t.Fatalf("sources = %+v, want one validated source", sources)
	}

	if sources[0].Title != "good source" || sources[0].URL != testSourceArticleURL {
		t.Fatalf("validated source = %+v", sources[0])
	}
}

func TestSourcesFromCitationsDropsBidiFormatting(t *testing.T) {
	t.Parallel()

	sources := sourcesFromCitations(ai.CitationMetadata{{Title: "trusted\u202eevil", URL: "https://example.com"}})
	if len(sources) != 1 || sources[0].Title != "trusted evil" {
		t.Fatalf("sources = %+v, want bidi-free title", sources)
	}
}

func TestStructuredSourceFallbackFillsUntitledDuplicateLikeProviderCitations(t *testing.T) {
	t.Parallel()

	resp := botresponse.AssistantResponse{Sources: []botresponse.Source{
		{Title: "", URL: testSourceArticleURL},
		{Title: "Article", URL: "https://EXAMPLE.com/article"},
	}}

	applySearchMetadata(&resp, ai.CompletionResult{WebSearchCalls: 1})

	if len(resp.Sources) != 1 || resp.Sources[0].Title != "Article" || resp.Sources[0].URL != testSourceArticleURL {
		t.Fatalf("fallback sources = %+v, want first URL with backfilled title", resp.Sources)
	}
}

func TestUnavailableGroundingRendersFailureInsteadOfInventedSearchResults(t *testing.T) {
	t.Parallel()

	labels, err := botresponse.LoadLabelCatalogFromPath(filepath.Join("..", "..", "configs", "ui_labels.yml"))
	if err != nil {
		t.Fatal(err)
	}

	renderer, err := botresponse.NewRendererFromPath(filepath.Join("..", "..", "configs", "response_renderer.yml"), labels)
	if err != nil {
		t.Fatal(err)
	}

	for _, locale := range []string{"ko", "en", "ja", "zh"} {
		for _, calls := range []int{0, 2} {
			t.Run(locale+strconv.Itoa(calls), func(t *testing.T) {
				t.Parallel()

				resp := botresponse.AssistantResponse{
					ResponseMode: botresponse.ModeAnswer,
					AnswerBody:   "Answer without web verification.",
					Sources:      []botresponse.Source{{Title: "fabricated", URL: "https://fabricated.example/"}},
				}
				applySearchMetadata(&resp, ai.CompletionResult{
					WebSearchGroundingFailed: true,
					WebSearchCalls:           calls,
					Citations:                ai.CitationMetadata{{Title: "partial", URL: "https://partial.example/"}},
				})

				if resp.SearchStatus != botresponse.SearchStatusUnavailable || len(resp.Sources) != 0 {
					t.Fatalf("response = %+v, want unavailable status without any claimed sources", resp)
				}

				rendered, renderErr := renderer.Render(&resp, botresponse.RenderContext{Locale: locale})
				if renderErr != nil {
					t.Fatal(renderErr)
				}

				resolved, resolveErr := labels.Resolve(locale, "ko")
				if resolveErr != nil {
					t.Fatal(resolveErr)
				}

				unavailable := resolved.SearchStatus[string(botresponse.SearchStatusUnavailable)]
				if unavailable == "" || !strings.Contains(rendered, unavailable) {
					t.Fatalf("rendered = %q, want localized deterministic unavailable status", rendered)
				}

				if strings.Contains(rendered, "https://") ||
					strings.Contains(rendered, resolved.SearchStatus[string(botresponse.SearchStatusWebSearchNoResults)]) {
					t.Fatalf("rendered = %q, must not fabricate sources or claim a verified no-match", rendered)
				}
			})
		}
	}
}

func TestSearchMetadataNoSearchDoesNotBecomeUnavailable(t *testing.T) {
	t.Parallel()

	resp := botresponse.AssistantResponse{
		ResponseMode: botresponse.ModeAnswer,
		AnswerBody:   "Answer.",
		Sources:      []botresponse.Source{{Title: "fabricated", URL: "https://fabricated.example/"}},
	}
	applySearchMetadata(&resp, ai.CompletionResult{})

	if resp.SearchStatus != botresponse.SearchStatusNotApplicable || len(resp.Sources) != 0 {
		t.Fatalf("response = %+v, want no search without unavailable or invented citations", resp)
	}
}

func TestSearchMetadataRendersCanonicalCitationURL(t *testing.T) {
	t.Parallel()

	const canonicalURL = "https://example.com/CaseSensitive?Token=AbC&other=XyZ"

	resp := botresponse.AssistantResponse{
		ResponseMode: botresponse.ModeAnswer,
		AnswerBody:   "Answer (" + canonicalURL + ").",
		Sources:      []botresponse.Source{{Title: "rewritten", URL: "https://example.com/casesensitive?token=abc"}},
	}
	applySearchMetadata(&resp, ai.CompletionResult{
		WebSearchCalls: 1,
		Citations:      ai.CitationMetadata{{Title: "Canonical", URL: canonicalURL}},
	})

	if resp.SearchStatus != botresponse.SearchStatusWebSearchUsed || len(resp.Sources) != 1 || resp.Sources[0].URL != canonicalURL {
		t.Fatalf("response = %+v, want canonical provider citation", resp)
	}

	labels, err := botresponse.LoadLabelCatalogFromPath(filepath.Join("..", "..", "configs", "ui_labels.yml"))
	if err != nil {
		t.Fatal(err)
	}

	renderer, err := botresponse.NewRendererFromPath(filepath.Join("..", "..", "configs", "response_renderer.yml"), labels)
	if err != nil {
		t.Fatal(err)
	}

	rendered, err := renderer.Render(&resp, botresponse.RenderContext{Locale: "en"})
	if err != nil {
		t.Fatal(err)
	}

	want := "Answer ([1]).\n\nSources: Canonical"
	if rendered != want || strings.Contains(rendered, canonicalURL) || strings.Contains(rendered, "＆") {
		t.Fatalf("rendered = %q, want %q with inline canonical URL compacted and omitted from footer", rendered, want)
	}
}

func TestNativeVideoMetadataDoesNotInventWebEvidence(t *testing.T) {
	t.Parallel()

	const video = "https://www.youtube.com/watch?v=J-uSa6gguww"

	for _, tc := range []struct {
		name       string
		calls      int
		citations  ai.CitationMetadata
		failed     bool
		wantStatus botresponse.SearchStatus
		wantWeb    int
	}{
		{name: "video only", wantStatus: botresponse.SearchStatusNotApplicable},
		{name: "missing citations", calls: 2, wantStatus: botresponse.SearchStatusNotApplicable},
		{name: "unusable citations", calls: 1, citations: ai.CitationMetadata{{Title: "unsafe", URL: "https://127.0.0.1/admin"}}, wantStatus: botresponse.SearchStatusNotApplicable},
		{name: "web and video", calls: 2, citations: ai.CitationMetadata{{Title: "Article", URL: testSourceArticleURL}}, wantStatus: botresponse.SearchStatusWebSearchUsed, wantWeb: 1},
		{name: "failed web", failed: true, wantStatus: botresponse.SearchStatusUnavailable},
		{name: "failed partial web", calls: 1, failed: true, citations: ai.CitationMetadata{{Title: "Partial", URL: "https://example.com/partial"}}, wantStatus: botresponse.SearchStatusUnavailable},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			resp := botresponse.AssistantResponse{
				ResponseMode: botresponse.ModeAnswer,
				AnswerBody:   "Video answer.",
				Sources:      []botresponse.Source{{Title: "Invented", URL: "https://fabricated.example/article"}},
			}
			completion := ai.CompletionResult{
				InputVideoURLs:           []string{video},
				WebSearchCalls:           tc.calls,
				Citations:                tc.citations,
				WebSearchGroundingFailed: tc.failed,
			}
			applySearchMetadata(&resp, completion)

			if resp.SearchStatus != tc.wantStatus || len(resp.Sources) != tc.wantWeb {
				t.Fatalf("metadata = %+v, want status %s and %d web sources", resp, tc.wantStatus, tc.wantWeb)
			}

			if len(resp.InputVideoURLs) != 1 || resp.InputVideoURLs[0] != video || completion.WebSearchCalls != tc.calls {
				t.Fatalf("native input changed web accounting or lost evidence: %+v, %+v", resp, completion)
			}

			completion.InputVideoURLs[0] = "changed"
			if resp.InputVideoURLs[0] != video {
				t.Fatal("presentation aliases provider-owned input metadata")
			}
		})
	}
}

package response

import (
	"fmt"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestRenderProtectsLiteralSourceSpoilerDelimiters(t *testing.T) {
	t.Parallel()

	rendered, err := testRenderer(t).Render(&AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "답변의 ||스포일러||는 유지합니다.",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources:      []Source{{Title: "공개 ||가격|| 안내", URL: "https://example.com/price"}},
	}, RenderContext{Locale: "ko"})
	if err != nil {
		t.Fatal(err)
	}

	if !strings.Contains(rendered, `공개 \|\|가격\|\| 안내`) {
		t.Fatalf("출처 제목의 리터럴 파이프가 보호되지 않음: %q", rendered)
	}

	if !strings.Contains(rendered, "답변의 ||스포일러||는 유지합니다.") {
		t.Fatalf("의도한 답변 서식이 변경됨: %q", rendered)
	}
}

func TestRenderMatchesGolden(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	renderTime := time.Date(2026, time.April, 5, 18, 11, 18, 0, time.FixedZone("KST", 9*60*60))

	tests := []struct {
		name       string
		locale     string
		resp       AssistantResponse
		goldenPath string
	}{
		{
			name:   "ko full",
			locale: "ko",
			resp: AssistantResponse{
				ResponseMode: ModeAnswer,
				AnswerBody:   "정답 본문입니다.",
				SearchStatus: SearchStatusWebSearchUsed,
				Sources: []Source{
					{Title: "OpenAI Structured Outputs", URL: "https://example.com/structured"},
					{Title: "JSON Schema", URL: "https://example.com/schema"},
				},
			},
			goldenPath: filepath.Join("testdata", "render_ko_full.golden.txt"),
		},
		{
			name:   "en no results",
			locale: "en-US",
			resp: AssistantResponse{
				ResponseMode: ModeAnswer,
				AnswerBody:   "Here is the answer body.",
				SearchStatus: SearchStatusWebSearchNoResults,
			},
			goldenPath: filepath.Join("testdata", "render_en_no_results.golden.txt"),
		},
		{
			name:   "ja no results",
			locale: "ja",
			resp: AssistantResponse{
				ResponseMode: ModeAnswer,
				AnswerBody:   "回答本文です。",
				SearchStatus: SearchStatusWebSearchNoResults,
			},
			goldenPath: filepath.Join("testdata", "render_ja_no_results.golden.txt"),
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assertRenderMatchesGolden(t, renderer, &tt.resp, RenderContext{
				Locale:      tt.locale,
				CurrentTime: renderTime,
			}, tt.goldenPath)
		})
	}
}

func TestRenderOmitsNotApplicableSearchStatusAndEmptySections(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	renderTime := time.Date(2026, time.April, 5, 18, 11, 18, 0, time.FixedZone("KST", 9*60*60))

	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "Body only.",
		SearchStatus: SearchStatusNotApplicable,
	}

	got, err := renderer.Render(&resp, RenderContext{
		Locale:      "ko",
		CurrentTime: renderTime,
	})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	want := "Body only."
	if got != want {
		t.Fatalf("Render() = %q, want %q", got, want)
	}
}

func TestRenderUsesChineseLabelsForChineseLocale(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	renderTime := time.Date(2026, time.April, 5, 18, 11, 18, 0, time.FixedZone("KST", 9*60*60))
	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "这是正文。",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources:      []Source{{Title: "示例来源", URL: "https://example.com/zh"}},
	}

	got, err := renderer.Render(&resp, RenderContext{
		Locale:      "zh",
		CurrentTime: renderTime,
	})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	if got != "这是正文。\n\n来源: 示例来源" {
		t.Fatalf("Render() = %q, want compact Chinese source line", got)
	}

	noSourceResp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "这是正文。",
		SearchStatus: SearchStatusWebSearchNoResults,
	}

	noSourceGot, err := renderer.Render(&noSourceResp, RenderContext{
		Locale:      "zh",
		CurrentTime: renderTime,
	})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	if !strings.Contains(noSourceGot, "没有可验证的网页来源") {
		t.Fatalf("Render() = %q, want Chinese search status label", noSourceGot)
	}
}

func TestRenderCompactsVerifiedInlineCitationLinks(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "보호대가 도움이 될 수 있습니다. ([MedlinePlus](https://example.com/wrist))",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources:      []Source{{Title: "MedlinePlus", URL: "https://example.com/wrist"}},
	}

	got, err := renderer.Render(&resp, RenderContext{Locale: "ko"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	want := "보호대가 도움이 될 수 있습니다. ([1])\n\n출처: MedlinePlus"
	if got != want {
		t.Fatalf("Render() = %q, want %q", got, want)
	}

	if strings.Contains(got, "https://example.com/wrist") {
		t.Fatalf("Render() leaked raw source URL: %q", got)
	}
}

func TestRenderCompactsObservedPlainCitationFormat(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "보호대가 도움이 될 수 있습니다. (medlineplus.gov( https://example.com/wrist ))",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources:      []Source{{Title: "MedlinePlus", URL: "https://example.com/wrist"}},
	}

	got, err := renderer.Render(&resp, RenderContext{Locale: "ko"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	if !strings.Contains(got, "도움이 될 수 있습니다. ([1])") || !strings.Contains(got, "출처: MedlinePlus") || strings.Contains(got, "https://example.com/wrist") {
		t.Fatalf("Render() = %q, want one compact marker and single-line source summary without URL", got)
	}
}

func TestRenderSourcesSummarizesSingleLineWithoutURLs(t *testing.T) {
	t.Parallel()

	renderer := testRenderer(t)
	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "본문 (https://example.com/dup/subpath) (https://example.com/dup) (https://vertexaisearch.cloud.google.com/grounding-api-redirect/opaque)",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources: []Source{
			{
				Title: "Vertex [source]",
				URL:   "https://example.com/dup",
			},
			{
				Title: "vertex [source] (https://example.com/dup/subpath)",
				URL:   "https://example.com/dup/subpath",
			},
			{
				Title: "https://www.docs.example.com/spec/very/long/path",
				URL:   "https://vertexaisearch.cloud.google.com/grounding-api-redirect/opaque",
			},
			{
				Title: strings.Repeat("가", 45),
				URL:   "https://example.com/long",
			},
		},
	}

	got, err := renderer.Render(&resp, RenderContext{Locale: "ko"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	want := "본문 ([1]) ([1]) ([2])\n\n출처: Vertex \\[source\\] · docs.example.com · " + strings.Repeat("가", 40) + "…"
	if got != want {
		t.Fatalf("Render() = %q, want %q", got, want)
	}
}

func TestLoadRendererConfigDefaultsToAnswerFirstOrder(t *testing.T) {
	t.Parallel()

	path := filepath.Join(t.TempDir(), "renderer.yml")
	if err := os.WriteFile(path, []byte("fallback_locale: ko\n"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	config, err := loadRendererConfig(path)
	if err != nil {
		t.Fatalf("loadRendererConfig() error = %v", err)
	}

	want := []string{"answer_body", "sources", "search_status"}
	if strings.Join(config.SectionOrder, ",") != strings.Join(want, ",") {
		t.Fatalf("SectionOrder = %#v, want %#v", config.SectionOrder, want)
	}
}

// fallback_locale은 설정 파일이 정한다. 비어 있을 때 "en"으로 채우던 load·render 이중 기본값 대신 생성 시 거절한다.
func TestNewRendererRequiresFallbackLocale(t *testing.T) {
	t.Parallel()

	labels := testLabelCatalog(t)

	for name, raw := range map[string]string{
		"missing": "section_order:\n  - answer_body\n",
		"blank":   "fallback_locale: \"  \"\n",
	} {
		path := filepath.Join(t.TempDir(), "renderer.yml")
		if err := os.WriteFile(path, []byte(raw), 0o600); err != nil {
			t.Fatalf("WriteFile() error = %v", err)
		}

		if _, err := NewRendererFromPath(path, labels); err == nil {
			t.Fatalf("NewRendererFromPath(%s) error = nil, want fallback_locale required error", name)
		}
	}
}

// fallback locale 라벨이 catalog에 없으면 render마다 라벨 해석이 실패하므로 생성 시 거절한다.
func TestNewRendererRejectsFallbackLocaleWithoutLabels(t *testing.T) {
	t.Parallel()

	path := filepath.Join(t.TempDir(), "renderer.yml")
	if err := os.WriteFile(path, []byte("fallback_locale: fr\n"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	if _, err := NewRendererFromPath(path, testLabelCatalog(t)); err == nil {
		t.Fatal("NewRendererFromPath() error = nil, want missing fallback labels error")
	}
}

// catalog에 없는 요청 locale은 설정한 fallback locale 라벨로만 해석하며 암묵적인 "en" 후보를 두지 않는다.
func TestRenderResolvesUnknownLocaleToConfiguredFallback(t *testing.T) {
	t.Parallel()

	path := filepath.Join(t.TempDir(), "renderer.yml")
	if err := os.WriteFile(path, []byte("fallback_locale: ko\n"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	renderer, err := NewRendererFromPath(path, testLabelCatalog(t))
	if err != nil {
		t.Fatalf("NewRendererFromPath() error = %v", err)
	}

	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "본문",
		Sources:      []Source{{Title: "출처 문서", URL: "https://example.com/doc"}},
	}

	got, err := renderer.Render(&resp, RenderContext{Locale: "fr-FR"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	if !strings.Contains(got, "출처: 출처 문서") {
		t.Fatalf("Render() = %q, want configured ko fallback labels", got)
	}
}

func testLabelCatalog(t *testing.T) *LabelCatalog {
	t.Helper()

	labels, err := LoadLabelCatalogFromPath(filepath.Join("..", "..", "..", "configs", "ui_labels.yml"))
	if err != nil {
		t.Fatalf("LoadLabelCatalogFromPath() error = %v", err)
	}

	return labels
}

func testRenderer(t *testing.T) *Renderer {
	t.Helper()

	renderer, err := NewRendererFromPath(filepath.Join("..", "..", "..", "configs", "response_renderer.yml"), testLabelCatalog(t))
	if err != nil {
		t.Fatalf("NewRendererFromPath() error = %v", err)
	}

	return renderer
}

func assertRenderMatchesGolden(t *testing.T, renderer *Renderer, resp *AssistantResponse, ctx RenderContext, goldenPath string) {
	t.Helper()

	got, err := renderer.Render(resp, ctx)
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	want := loadGolden(t, goldenPath)
	if got != want {
		t.Fatalf("Render() = %q, want %q", got, want)
	}
}

func loadGolden(t *testing.T, path string) string {
	t.Helper()

	//nolint:gosec // 테스트는 리포지토리 내부 golden fixture만 읽는다.
	raw, err := os.ReadFile(path)
	if err != nil {
		t.Fatalf("ReadFile(%q) error = %v", path, err)
	}

	return strings.TrimRight(string(raw), "\n")
}

func TestRenderUnavailableCannotSilentlyLoseStatus(t *testing.T) {
	t.Parallel()

	for _, failure := range []string{"missing label", "omitted status", "omitted section"} {
		t.Run(failure, func(t *testing.T) {
			t.Parallel()

			renderer := testRenderer(t)

			switch failure {
			case "missing label":
				delete(renderer.labels.locales["ko"].SearchStatus, string(SearchStatusUnavailable))
			case "omitted status":
				renderer.config.SearchStatus.OmitWhen = []string{string(SearchStatusUnavailable)}
			case "omitted section":
				renderer.config.SectionOrder = []string{"answer_body", "sources"}
			}

			resp := AssistantResponse{
				ResponseMode: ModeAnswer,
				AnswerBody:   "Answer without web verification.",
				SearchStatus: SearchStatusUnavailable,
			}
			rendered, err := renderer.Render(&resp, RenderContext{Locale: "ko"})

			if err == nil || rendered != "" {
				t.Fatalf("rendered = %q error = %v, want failure rather than silently missing unavailable status", rendered, err)
			}

			resp.SearchStatus = SearchStatusNotApplicable
			if _, err := renderer.Render(&resp, RenderContext{Locale: "ko"}); err != nil {
				t.Fatalf("unrelated no-search rendering changed: %v", err)
			}
		})
	}
}

func TestRenderNativeVideosCanonicalizesAllTenWithoutWebAttribution(t *testing.T) {
	t.Parallel()

	for locale, heading := range map[string]string{
		"ko": "입력 영상",
		"en": "Input videos",
		"ja": "入力動画",
		"zh": "输入视频",
	} {
		t.Run(locale, func(t *testing.T) {
			t.Parallel()

			resp := AssistantResponse{ResponseMode: ModeAnswer, AnswerBody: "Video answer.", SearchStatus: SearchStatusNotApplicable}

			for i := range 10 {
				resp.InputVideoURLs = append(resp.InputVideoURLs, fmt.Sprintf("https://youtu.be/video%06d?t=30&si=tracking", i))
			}

			resp.InputVideoURLs = append(resp.InputVideoURLs, " https://www.youtube.com/watch?v=video000000&list=playlist ")

			rendered, err := testRenderer(t).Render(&resp, RenderContext{Locale: locale})
			if err != nil {
				t.Fatal(err)
			}

			if !strings.Contains(rendered, "\n\n"+heading+"\n") || len(resp.Sources) != 0 || len(resp.InputVideoURLs) != 10 {
				t.Fatalf("missing separate native video section: %q; %+v", rendered, resp)
			}

			for i := range 10 {
				link := fmt.Sprintf("https://www.youtube.com/watch?v=video%06d", i)
				if strings.Count(rendered, link) != 1 {
					t.Fatalf("video %d not rendered exactly once: %q", i, rendered)
				}
			}

			if strings.Contains(rendered, "tracking") || strings.Contains(rendered, "playlist") || strings.Contains(rendered, "t=30") {
				t.Fatalf("noncanonical video parameters leaked: %q", rendered)
			}
		})
	}
}

func TestRenderInputVideosCannotSilentlyLoseEvidence(t *testing.T) {
	t.Parallel()

	for _, failure := range []string{"missing heading", "omitted sources", "invalid URL", "overflow"} {
		t.Run(failure, func(t *testing.T) {
			t.Parallel()

			renderer := testRenderer(t)
			resp := AssistantResponse{
				ResponseMode:   ModeAnswer,
				AnswerBody:     "Video answer.",
				InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww"},
			}

			switch failure {
			case "missing heading":
				labels := renderer.labels.locales["en"]

				labels.InputVideosTitle = " "
				renderer.labels.locales["en"] = labels
			case "omitted sources":
				renderer.config.SectionOrder = []string{"answer_body", "search_status"}
			case "invalid URL":
				resp.InputVideoURLs = append(resp.InputVideoURLs, "https://youtube.com@evil.example/watch?v=J-uSa6gguww")
			case "overflow":
				for i := range 10 {
					resp.InputVideoURLs = append(resp.InputVideoURLs, fmt.Sprintf("https://youtu.be/video%06d", i))
				}
			}

			rendered, err := renderer.Render(&resp, RenderContext{Locale: "en"})
			if err == nil || rendered != "" {
				t.Fatalf("rendered = %q, error = %v; want explicit failure without partial evidence", rendered, err)
			}

			resp.InputVideoURLs = nil
			if _, err := renderer.Render(&resp, RenderContext{Locale: "en"}); err != nil {
				t.Fatalf("video-only protection changed ordinary responses: %v", err)
			}
		})
	}
}

func TestRenderRejectsUntrustedNativeVideoDestinations(t *testing.T) {
	t.Parallel()

	for _, rawURL := range []string{
		"javascript:alert(1)",
		"https://evil.example/watch?v=J-uSa6gguww",
		"https://youtube.com:8443/watch?v=J-uSa6gguww",
		"https://user:password@youtube.com/watch?v=J-uSa6gguww",
		"https://www.youtube.com/watch?v=short",
		"https://www.youtube.com/watch?v=J-uSa6gguww&v=video000000",
		"https://youtu.be/J-uSa6gguww\nInjected heading",
	} {
		t.Run(rawURL, func(t *testing.T) {
			t.Parallel()

			resp := AssistantResponse{
				ResponseMode:   ModeAnswer,
				AnswerBody:     "Video answer.",
				InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww", rawURL},
			}
			rendered, err := testRenderer(t).Render(&resp, RenderContext{Locale: "en"})

			if err == nil || rendered != "" {
				t.Fatalf("rendered = %q, error = %v; untrusted destination must reject the entire receipt", rendered, err)
			}
		})
	}
}

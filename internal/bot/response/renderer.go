package response

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
	"slices"
	"strconv"
	"strings"
	"time"

	"go.yaml.in/yaml/v3"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
)

type RenderContext struct {
	Locale      string
	CurrentTime time.Time
}

type Renderer struct {
	config RendererConfig
	labels *LabelCatalog
}

type RendererConfig struct {
	FallbackLocale  string   `yaml:"fallback_locale"`
	TimestampFormat string   `yaml:"timestamp_format"`
	SectionOrder    []string `yaml:"section_order"`
	SearchStatus    struct {
		OmitWhen []string `yaml:"omit_when"`
	} `yaml:"search_status"`
}

func NewRendererFromPath(path string, labels *LabelCatalog) (*Renderer, error) {
	if labels == nil {
		return nil, errors.New("new renderer: labels are required")
	}

	config, err := loadRendererConfig(path)
	if err != nil {
		return nil, fmt.Errorf("new renderer: %w", err)
	}

	// fallback locale은 요청 locale 라벨이 없을 때의 유일한 대체 대상이다. 라벨이 없으면 render마다
	// 해석이 실패하므로 암묵적인 "en" 후보를 두지 않고 생성 시 거절한다.
	if !labels.has(config.FallbackLocale) {
		return nil, fmt.Errorf("new renderer: labels for fallback_locale %q not found", config.FallbackLocale)
	}

	return &Renderer{
		config: config,
		labels: labels,
	}, nil
}

func loadRendererConfig(path string) (RendererConfig, error) {
	cleanedPath := filepath.Clean(strings.TrimSpace(path))
	if cleanedPath == "" || cleanedPath == "." {
		return RendererConfig{}, errors.New("load renderer config: path is required")
	}

	raw, err := os.ReadFile(cleanedPath)
	if err != nil {
		return RendererConfig{}, fmt.Errorf("read renderer config: %w", err)
	}

	var config RendererConfig

	if err := yaml.Unmarshal(raw, &config); err != nil {
		return RendererConfig{}, fmt.Errorf("unmarshal renderer config: %w", err)
	}

	config.FallbackLocale = normalizeLocale(config.FallbackLocale)
	if config.FallbackLocale == "" {
		return RendererConfig{}, errors.New("load renderer config: fallback_locale is required")
	}

	if len(config.SectionOrder) == 0 {
		config.SectionOrder = []string{"answer_body", "sources", "search_status"}
	}

	return config, nil
}

func (r *Renderer) Render(resp *AssistantResponse, ctx RenderContext) (string, error) {
	if resp == nil {
		return "", errors.New("render response: response is nil")
	}

	resp.Normalize()

	if err := resp.Validate(); err != nil {
		return "", fmt.Errorf("render response: %w", err)
	}

	labels, err := r.labels.Resolve(ctx.Locale, r.config.FallbackLocale)
	if err != nil {
		return "", fmt.Errorf("resolve labels: %w", err)
	}

	if resp.SearchStatus == SearchStatusUnavailable &&
		(!slices.Contains(r.config.SectionOrder, "search_status") ||
			r.renderSearchStatus(resp.SearchStatus, len(resp.Sources), labels) == "") {
		return "", errors.New("render response: unavailable search status must have a visible localized label")
	}

	if len(resp.InputVideoURLs) > 0 {
		if !slices.Contains(r.config.SectionOrder, "sources") || strings.TrimSpace(labels.InputVideosTitle) == "" {
			return "", errors.New("render response: input videos must have a visible localized section")
		}

		videos, videoErr := canonicalInputVideoURLs(resp.InputVideoURLs)
		if videoErr != nil {
			return "", fmt.Errorf("render response: %w", videoErr)
		}

		resp.InputVideoURLs = videos
	}

	headerLines := r.headerLines(ctx)
	bodySections := r.bodySections(resp, labels)

	if len(headerLines) == 0 && len(bodySections) == 0 {
		return "", nil
	}

	if len(headerLines) == 0 {
		return strings.Join(bodySections, "\n\n"), nil
	}

	if len(bodySections) == 0 {
		return strings.Join(headerLines, "\n"), nil
	}

	return strings.Join(headerLines, "\n") + "\n\n" + strings.Join(bodySections, "\n\n"), nil
}

func (r *Renderer) headerLines(ctx RenderContext) []string {
	lines := make([]string, 0, 1)

	for _, section := range r.config.SectionOrder {
		if section == "timestamp" {
			if line := renderTimestamp(r.config.TimestampFormat, ctx.CurrentTime); line != "" {
				lines = append(lines, line)
			}
		}
	}

	return lines
}

func (r *Renderer) bodySections(resp *AssistantResponse, labels Labels) []string {
	sections := make([]string, 0, 3)

	for _, section := range r.config.SectionOrder {
		switch section {
		case "answer_body":
			if body := strings.TrimSpace(compactCitationLinks(resp.AnswerBody, resp.Sources)); body != "" {
				sections = append(sections, body)
			}
		case "sources":
			if sectionText := renderSourcesSection(labels.SourcesTitle, resp.Sources); sectionText != "" {
				sections = append(sections, sectionText)
			}

			if len(resp.InputVideoURLs) > 0 {
				sections = append(sections, renderInputVideosSection(labels.InputVideosTitle, resp.InputVideoURLs))
			}
		case "search_status":
			if line := r.renderSearchStatus(resp.SearchStatus, len(resp.Sources), labels); line != "" {
				sections = append(sections, line)
			}
		}
	}

	return sections
}

func renderTimestamp(format string, currentTime time.Time) string {
	if currentTime.IsZero() {
		currentTime = time.Now().In(bottypes.KSTZone)
	}

	return strings.ReplaceAll(format, "{currentTime}", currentTime.In(bottypes.KSTZone).Format(time.TimeOnly))
}

func (r *Renderer) renderSearchStatus(status SearchStatus, sourceCount int, labels Labels) string {
	if status == "" || r.omitSearchStatus(status) {
		return ""
	}

	if labels.SearchStatus == nil {
		return ""
	}

	label := strings.TrimSpace(labels.SearchStatus[string(status)])

	return strings.ReplaceAll(label, "{sourceCount}", strconv.Itoa(sourceCount))
}

func (r *Renderer) omitSearchStatus(status SearchStatus) bool {
	for _, omitted := range r.config.SearchStatus.OmitWhen {
		if strings.TrimSpace(omitted) == string(status) {
			return true
		}
	}

	return false
}

func canonicalInputVideoURLs(rawURLs []string) ([]string, error) {
	videos := make([]string, 0, min(len(rawURLs), youtube.MaxVideos))
	for _, rawURL := range rawURLs {
		canonical, err := youtube.CanonicalURL(strings.TrimSpace(rawURL))
		if err != nil {
			return nil, fmt.Errorf("invalid input video: %w", err)
		}

		if slices.Contains(videos, canonical) {
			continue
		}

		if len(videos) == youtube.MaxVideos {
			return nil, youtube.ErrTooManyVideos
		}

		videos = append(videos, canonical)
	}

	return videos, nil
}

func renderInputVideosSection(title string, videos []string) string {
	lines := make([]string, 0, len(videos)+1)

	lines = append(lines, strings.TrimSpace(title))

	for i, video := range videos {
		lines = append(lines, fmt.Sprintf("%d. <%s>", i+1, video))
	}

	return strings.Join(lines, "\n")
}

func renderSourcesSection(title string, sources []Source) string {
	filtered := make([]Source, 0, len(sources))
	for _, source := range sources {
		if source.Title != "" && source.URL != "" {
			filtered = append(filtered, source)
		}
	}

	if len(filtered) == 0 {
		return ""
	}

	lines := make([]string, 0, len(filtered)+1)

	lines = append(lines, strings.TrimSpace(title))

	for i, source := range filtered {
		lines = append(lines, fmt.Sprintf(
			"%d. [%s](%s)",
			i+1,
			markdownLinkText(source.Title),
			markdownLinkDestination(source.URL),
		))
	}

	return strings.Join(lines, "\n")
}

func markdownLinkText(value string) string {
	value = strings.Join(strings.Fields(value), " ")

	return strings.NewReplacer(
		`\`, `\\`,
		`[`, `\[`,
		`]`, `\]`,
	).Replace(value)
}

func markdownLinkDestination(value string) string {
	return strings.NewReplacer(
		`\`, `%5C`,
		`(`, `%28`,
		`)`, `%29`,
		`<`, `%3C`,
		`>`, `%3E`,
	).Replace(strings.TrimSpace(value))
}

func localeCandidates(locale, fallback string) []string {
	normalizedLocale := normalizeLocale(locale)
	normalizedFallback := normalizeLocale(fallback)
	candidates := make([]string, 0, 3)

	if normalizedLocale != "" {
		candidates = append(candidates, normalizedLocale)

		if base := localeBase(normalizedLocale); base != normalizedLocale {
			candidates = append(candidates, base)
		}
	}

	if normalizedFallback != "" {
		candidates = append(candidates, normalizedFallback)
	}

	return dedupeStrings(candidates)
}

func normalizeLocale(locale string) string {
	normalized := strings.ToLower(strings.TrimSpace(locale))

	normalized = strings.ReplaceAll(normalized, "_", "-")

	return normalized
}

func localeBase(locale string) string {
	base, _, ok := strings.Cut(locale, "-")
	if ok {
		return base
	}

	return locale
}

func dedupeStrings(values []string) []string {
	seen := make(map[string]struct{}, len(values))
	out := make([]string, 0, len(values))

	for _, value := range values {
		if value == "" {
			continue
		}

		if _, ok := seen[value]; ok {
			continue
		}

		seen[value] = struct{}{}
		out = append(out, value)
	}

	return out
}

package config

import (
	"fmt"
	"net/url"
	"os"
	"strconv"
	"strings"
)

const (
	ima2MinImagePixels = 655_360
	ima2MaxImagePixels = 8_294_400
	ima2MaxImageSide   = 3_840
	ima2MaxImageRatio  = 3
)

type ima2ImageSize struct {
	width  int
	height int
}

func appendRequiredString(problems []string, value, message string) []string {
	if value == "" {
		return append(problems, message)
	}

	return problems
}

func appendMinInt(problems []string, value, minValue int, message string) []string {
	if value < minValue {
		return append(problems, message)
	}

	return problems
}

func appendPositiveDuration(problems []string, value int64, message string) []string {
	if value <= 0 {
		return append(problems, message)
	}

	return problems
}

func appendFloatRange(problems []string, value, minValue, maxValue float64, message string) []string {
	if value < minValue || value > maxValue {
		return append(problems, message)
	}

	return problems
}

func appendOptionalURL(problems []string, raw, message string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return problems
	}

	if _, err := url.ParseRequestURI(trimmed); err != nil {
		return append(problems, message)
	}

	return problems
}

func appendRequiredHTTPURL(problems []string, raw, requiredMessage, invalidMessage string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return append(problems, requiredMessage)
	}

	parsed, err := url.ParseRequestURI(trimmed)
	if err != nil || parsed.Scheme == "" || parsed.Host == "" {
		return append(problems, invalidMessage)
	}

	switch strings.ToLower(parsed.Scheme) {
	case "http", "https":
		return problems
	default:
		return append(problems, invalidMessage)
	}
}

func appendCLIProxyProvider(problems []string, raw string) []string {
	return appendChatProvider(problems, raw, "CLIPROXY_PROVIDER")
}

func appendChatProvider(problems []string, raw, label string) []string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto", "openai_responses", "google_chat_completions", "moonshot_chat_completions":
		return problems
	default:
		return append(problems, label+" must be empty, auto, openai_responses, google_chat_completions, or moonshot_chat_completions")
	}
}

func appendImageBackendProblems(problems, backends []string, ima2ServerURL, ima2ImageSize string) []string {
	ima2Configured := false

	for _, backend := range backends {
		switch strings.ToLower(strings.TrimSpace(backend)) {
		case ImageBackendIMA2:
			ima2Configured = true
		case ImageBackendCLIProxy, ImageBackendGeminiAPI, ImageBackendGeminiVertex:
		default:
			problems = append(problems, fmt.Sprintf("IMAGE_BACKENDS contains unknown backend %q; allowed values are ima2, cliproxy, gemini_api, gemini_vertex", backend))
		}
	}

	if ima2Configured {
		problems = appendRequiredHTTPURL(
			problems,
			ima2ServerURL,
			"IMA2_SERVER_URL is required when IMAGE_BACKENDS includes ima2",
			"IMA2_SERVER_URL must be an absolute http(s) URL when IMAGE_BACKENDS includes ima2",
		)
		problems = appendIMA2ImageSize(problems, ima2ImageSize)
	}

	return problems
}

func appendIMA2ImageSize(problems []string, raw string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" || isValidIMA2ImageSize(trimmed) {
		return problems
	}

	return append(problems, "IMA2_IMAGE_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels when IMAGE_BACKENDS includes ima2")
}

func isValidIMA2ImageSize(size string) bool {
	if size == "auto" {
		return true
	}

	parsedSize, ok := parseIMA2ImageSize(size)
	if !ok {
		return false
	}

	return hasValidIMA2ImageSides(parsedSize) && hasValidIMA2ImagePixels(parsedSize)
}

func parseIMA2ImageSize(size string) (ima2ImageSize, bool) {
	widthText, heightText, ok := strings.Cut(size, "x")
	if !ok || strings.Contains(heightText, "x") {
		return ima2ImageSize{}, false
	}

	width, err := strconv.Atoi(widthText)
	if err != nil {
		return ima2ImageSize{}, false
	}

	height, err := strconv.Atoi(heightText)
	if err != nil {
		return ima2ImageSize{}, false
	}

	return ima2ImageSize{
		width:  width,
		height: height,
	}, true
}

func hasValidIMA2ImageSides(size ima2ImageSize) bool {
	if size.width <= 0 || size.height <= 0 {
		return false
	}

	if size.width%16 != 0 || size.height%16 != 0 {
		return false
	}

	longSide := size.width
	shortSide := size.height

	if size.height > size.width {
		longSide = size.height
		shortSide = size.width
	}

	return longSide <= ima2MaxImageSide && longSide <= shortSide*ima2MaxImageRatio
}

func hasValidIMA2ImagePixels(size ima2ImageSize) bool {
	pixels := int64(size.width) * int64(size.height)

	return pixels >= ima2MinImagePixels && pixels <= ima2MaxImagePixels
}

func appendExistingFileIfSet(problems []string, raw, message string) []string {
	if !hasExistingRegularFile(raw) {
		if strings.TrimSpace(raw) == "" {
			return problems
		}

		return append(problems, message)
	}

	return problems
}

func appendExistingDirIfSet(problems []string, raw, message string) []string {
	if !hasExistingDir(raw) {
		if strings.TrimSpace(raw) == "" {
			return problems
		}

		return append(problems, message)
	}

	return problems
}

func hasExistingRegularFile(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	info, err := os.Stat(trimmed)

	return err == nil && info.Mode().IsRegular()
}

func hasExistingDir(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	info, err := os.Stat(trimmed)

	return err == nil && info.IsDir()
}

func appendSessionModelAliasProblems(problems, models []string) []string {
	seen := make(map[string]string, len(models))

	for _, model := range models {
		canonical := strings.TrimSpace(model)
		if canonical == "" {
			continue
		}

		display := normalizeSessionUserFacingModelAlias(canonical)
		if display == "" {
			continue
		}

		if prev, ok := seen[display]; ok && !strings.EqualFold(prev, canonical) {
			return append(problems, fmt.Sprintf("SESSION_ALLOWED_MODELS has ambiguous user-facing model alias %q: %q vs %q", display, prev, canonical))
		}

		seen[display] = canonical
	}

	return problems
}

func normalizeSessionUserFacingModelAlias(model string) string {
	trimmed := strings.TrimSpace(model)
	replacer := strings.NewReplacer(".", "-", "_", "-", " ", "-", ":", "-")
	normalized := strings.ToLower(strings.TrimSpace(replacer.Replace(trimmed)))

	normalized = strings.Trim(normalized, "-")
	for strings.Contains(normalized, "--") {
		normalized = strings.ReplaceAll(normalized, "--", "-")
	}

	switch normalized {
	case "gpt-5-5", "gpt5-5", "gpt55", "5-5", "55":
		return "gpt-5-5"
	case "gpt-5-4", "gpt5-4", "gpt54", "5-4", "54":
		return "gpt-5-4"
	case "gpt-5-4-mini", "gpt5-4-mini", "gpt54mini", "5-4-mini", "54mini":
		return "gpt-5-4-mini"
	case "gpt-5-6-sol", "gpt5-6-sol", "gpt56sol", "5-6-sol", "56sol", "sol",
		"gpt-5-6", "gpt5-6", "gpt56", "5-6", "56":
		return "gpt-5-6-sol"
	case "gpt-5-6-terra", "gpt5-6-terra", "gpt56terra", "5-6-terra", "56terra", "terra":
		return "gpt-5-6-terra"
	case "gpt-5-6-luna", "gpt5-6-luna", "gpt56luna", "5-6-luna", "56luna", "luna":
		return "gpt-5-6-luna"
	case "grok-4-5", "그록-4-5", "그록4-5", "그록45", "grok4-5", "grok45", "grok", "그록":
		return "grok-4-5"
	case "kimi-k2-6", "kimi-2-6", "kimi2-6", "kimi26", "k2-6", "k26", "kimi":
		return "kimi-2-6"
	}

	if strings.HasPrefix(normalized, "gemini-3-1-pro") || normalized == "재미니-3-1-프로" {
		return "gemini-3-1-pro"
	}

	return normalized
}

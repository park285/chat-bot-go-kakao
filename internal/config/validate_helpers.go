package config

import (
	"net/url"
	"os"
	"strconv"
	"strings"
)

const (
	imageGenerationMinPixels = 655_360
	imageGenerationMaxPixels = 8_294_400
	imageGenerationMaxSide   = 3_840
	imageGenerationMaxRatio  = 3
	imageGenerationValueAuto = "auto"
)

type imageGenerationSize struct {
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

	parsed, err := url.ParseRequestURI(trimmed)
	if err != nil || parsed.Hostname() == "" {
		return append(problems, message)
	}

	return problems
}

func appendCLIProxyProvider(problems []string, raw string) []string {
	return appendChatProvider(problems, raw, "CLIPROXY_PROVIDER")
}

func appendChatProvider(problems []string, raw, label string) []string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto", "openai_responses", "google_chat_completions", "moonshot_chat_completions", "deepseek_chat_completions":
		return problems
	default:
		return append(problems, label+" must be empty, auto, openai_responses, google_chat_completions, moonshot_chat_completions, or deepseek_chat_completions")
	}
}

func appendImageGenerationSize(problems []string, raw string) []string {
	trimmed := strings.TrimSpace(raw)
	if isValidImageGenerationSize(trimmed) {
		return problems
	}

	return append(problems, "IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels")
}

func isValidImageGenerationSize(size string) bool {
	if size == imageGenerationValueAuto {
		return true
	}

	parsedSize, ok := parseImageGenerationSize(size)
	if !ok {
		return false
	}

	return hasValidImageGenerationSides(parsedSize) && hasValidImageGenerationPixels(parsedSize)
}

func parseImageGenerationSize(size string) (imageGenerationSize, bool) {
	widthText, heightText, ok := strings.Cut(size, "x")
	if !ok || strings.Contains(heightText, "x") {
		return imageGenerationSize{}, false
	}

	width, err := strconv.Atoi(widthText)
	if err != nil {
		return imageGenerationSize{}, false
	}

	height, err := strconv.Atoi(heightText)
	if err != nil {
		return imageGenerationSize{}, false
	}

	return imageGenerationSize{
		width:  width,
		height: height,
	}, true
}

func hasValidImageGenerationSides(size imageGenerationSize) bool {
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

	return longSide <= imageGenerationMaxSide && longSide <= shortSide*imageGenerationMaxRatio
}

func hasValidImageGenerationPixels(size imageGenerationSize) bool {
	pixels := int64(size.width) * int64(size.height)

	return pixels >= imageGenerationMinPixels && pixels <= imageGenerationMaxPixels
}

func appendImageGenerationModeration(problems []string, raw string) []string {
	switch strings.TrimSpace(raw) {
	case DefaultImageGenerationModeration, imageGenerationValueAuto:
		return problems
	default:
		return append(problems, "IMAGE_GENERATION_MODERATION must be low or auto")
	}
}

func appendImageGenerationQuality(problems []string, raw string) []string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "low", "medium", DefaultImageGenerationQuality, imageGenerationValueAuto:
		return problems
	default:
		return append(problems, "IMAGE_GENERATION_QUALITY must be low, medium, high, or auto")
	}
}

func appendImageGenerationGrounding(problems []string, raw string) []string {
	if strings.EqualFold(strings.TrimSpace(raw), DefaultImageGenerationGrounding) {
		return problems
	}

	return append(problems, "IMAGE_GENERATION_GROUNDING must be force")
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
	if err != nil || info == nil {
		return false
	}

	return info.Mode().IsRegular()
}

func hasExistingDir(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	info, err := os.Stat(trimmed)
	if err != nil || info == nil {
		return false
	}

	return info.IsDir()
}

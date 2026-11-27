//go:build integration

package llmlive

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"image"
	"image/color"
	"image/png"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type Provider interface {
	Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error)
	CountInputTokens(ctx context.Context, req *ai.CompletionRequest) (int, error)
}

type Options struct {
	Label               string
	Model               string
	RepoRoot            string
	RequireCacheRead    bool
	CountOverheadTokens int
	VideoURL            string
	LongVideoURL        string
	LongVideoDuration   time.Duration
}

func Enabled(env string) bool {
	return strings.EqualFold(strings.TrimSpace(os.Getenv(env)), "true")
}

func Run(t *testing.T, client Provider, opts Options) {
	t.Helper()

	t.Run("count tokens matches streamed usage", func(t *testing.T) { countTokensAndCache(t, client, opts) })
	t.Run("required web search with structured output", func(t *testing.T) { requiredSearch(t, client, opts) })
	t.Run("image input", func(t *testing.T) { imageInput(t, client) })

	if opts.VideoURL != "" {
		t.Run("video input", func(t *testing.T) { videoInput(t, client, opts) })
	}

	if opts.LongVideoURL != "" {
		t.Run("agentic long video input", func(t *testing.T) { agenticVideoInput(t, client, opts) })
		t.Run("clipped long video input", func(t *testing.T) { clippedVideoInput(t, client, opts) })
	}

	t.Run("memoryv2 patch generation", func(t *testing.T) { memoryPatch(t, client, opts) })
}

func countTokensAndCache(t *testing.T, client Provider, opts Options) {
	t.Helper()

	request := ProductionRequest(t, opts.RepoRoot, "한국어 맞춤법에서 '되'와 '돼'를 구분하는 방법을 짧게 알려줘.")

	counted, err := client.CountInputTokens(t.Context(), request)
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	first := generate(t, client, request, opts.Label)
	second := generate(t, client, request, opts.Label)

	t.Logf("%s count_tokens=%d first_usage=%+v second_usage=%+v", opts.Label, counted, first.Usage, second.Usage)

	allowed := max(first.Usage.InputTokens/10, opts.CountOverheadTokens)
	if diff := first.Usage.InputTokens - counted; diff < -allowed || diff > allowed {
		t.Errorf("count_tokens=%d differs from usage input=%d by more than %d tokens", counted, first.Usage.InputTokens, allowed)
	}

	if opts.RequireCacheRead && second.Usage.CachedInput == 0 {
		t.Errorf("second identical request read no prompt cache: %+v", second.Usage)
	}
}

func requiredSearch(t *testing.T, client Provider, opts Options) {
	t.Helper()

	request := ProductionRequest(t, opts.RepoRoot, "오늘 기준 가장 최근에 발표된 Go 언어 정식 버전 번호를 출처와 함께 알려줘.")

	request.RequireWebSearch = true
	request.MaxToolCalls = 3

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	t.Logf("%s search duration=%s searches=%d citations=%d usage=%+v", opts.Label, time.Since(started), result.WebSearchCalls, len(result.Citations), result.Usage)
	requireJSONObject(t, result.Text)

	if len(result.Citations) == 0 {
		t.Error("web search answer has no normalized citations")
	}
}

func imageInput(t *testing.T, client Provider) {
	t.Helper()

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: ai.MessageRoleUser, Content: "이 이미지의 단색 배경은 무슨 색인가? 영어 소문자 색 이름 하나로 답하라."}},
		InputImages:    []ai.ImageGenerationInputImage{{Data: solidPNG(t, color.RGBA{R: 220, A: 255}), MIMEType: "image/png"}},
		ResponseFormat: &ai.ResponseFormat{Name: "color", Strict: true, Schema: singleStringSchema("color")},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	var decoded struct {
		Color string `json:"color"`
	}

	if err := jsonv2.Unmarshal([]byte(result.Text), &decoded); err != nil || !strings.Contains(strings.ToLower(decoded.Color), "red") {
		t.Fatalf("image answer = %q (decode error %v), want red", result.Text, err)
	}
}

func videoInput(t *testing.T, client Provider, opts Options) {
	t.Helper()

	request := &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: ai.MessageRoleUser, Content: "이 영상에 등장하는 동물을 영어 소문자 한 단어로 답하라."}},
		InputVideoURLs: []string{opts.VideoURL},
		ResponseFormat: &ai.ResponseFormat{Name: "animal", Strict: true, Schema: singleStringSchema("animal")},
	}

	counted, err := client.CountInputTokens(t.Context(), request)
	if err != nil {
		t.Fatalf("CountInputTokens(video) error = %v", err)
	}

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	t.Logf("%s video duration=%s count_tokens=%d answer=%s usage=%+v", opts.Label, time.Since(started), counted, result.Text, result.Usage)

	allowed := max(result.Usage.InputTokens/10, opts.CountOverheadTokens)
	if result.Usage.InputTokens-counted > allowed {
		t.Errorf("video count_tokens=%d undercounts usage input=%d by more than %d tokens", counted, result.Usage.InputTokens, allowed)
	}

	requireJSONObject(t, result.Text)
}

func agenticVideoInput(t *testing.T, client Provider, opts Options) {
	t.Helper()

	estimator, ok := client.(interface {
		EstimateVideoDurations(ctx context.Context, req *ai.CompletionRequest) ([]time.Duration, error)
	})
	if !ok {
		t.Fatal("provider does not estimate video durations")
	}

	request := &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: ai.MessageRoleUser, Content: "이 영상에서 발표자가 주장하는 핵심을 한국어 한 문장으로 답하라."}},
		InputVideoURLs: []string{opts.LongVideoURL},
		DisableRetries: true,
		ResponseFormat: &ai.ResponseFormat{Name: "claim", Strict: true, Schema: singleStringSchema("claim")},
	}

	durations, err := estimator.EstimateVideoDurations(t.Context(), request)
	if err != nil {
		t.Fatalf("EstimateVideoDurations() error = %v", err)
	}

	if len(durations) != 1 || durations[0] < opts.LongVideoDuration*8/10 || durations[0] > opts.LongVideoDuration*12/10 {
		t.Errorf("estimated durations = %v, want within 20%% of %s", durations, opts.LongVideoDuration)
	}

	request.InputVideoProcessing = []ai.VideoProcessing{ai.VideoProcessingAgentic}

	counted, err := client.CountInputTokens(t.Context(), request)
	if err != nil {
		t.Fatalf("CountInputTokens(agentic video) error = %v", err)
	}

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if errors.Is(err, ai.ErrAgenticVideoUnsupported) {
		t.Skipf("%s rejects agentic video: %v", opts.Model, err)
	}

	if err != nil {
		t.Fatalf("Complete(agentic video) error = %v", err)
	}

	t.Logf("%s agentic video estimate=%v duration=%s count_tokens=%d answer=%s usage=%+v",
		opts.Label, durations, time.Since(started), counted, result.Text, result.Usage)
	requireJSONObject(t, result.Text)
}

func clippedVideoInput(t *testing.T, client Provider, opts Options) {
	t.Helper()

	estimator, ok := client.(interface {
		EstimateVideoDurations(ctx context.Context, req *ai.CompletionRequest) ([]time.Duration, error)
	})
	if !ok {
		t.Fatal("provider does not estimate video durations")
	}

	clip := ai.VideoClip{Start: opts.LongVideoDuration / 2, End: opts.LongVideoDuration/2 + time.Minute}
	request := &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: ai.MessageRoleUser, Content: "이 영상 구간에서 발표자가 하는 말을 한국어 한 문장으로 요약하라."}},
		InputVideoURLs: []string{opts.LongVideoURL},
		InputVideoClip: clip,
		DisableRetries: true,
		ResponseFormat: &ai.ResponseFormat{Name: "summary", Strict: true, Schema: singleStringSchema("summary")},
	}

	durations, err := estimator.EstimateVideoDurations(t.Context(), request)
	if err != nil {
		t.Fatalf("EstimateVideoDurations(clip) error = %v", err)
	}

	if span := clip.End - clip.Start; len(durations) != 1 || durations[0] < span*8/10 || durations[0] > span*12/10 {
		t.Errorf("estimated clip durations = %v, want within 20%% of %s", durations, span)
	}

	counted, err := client.CountInputTokens(t.Context(), request)
	if err != nil {
		t.Fatalf("CountInputTokens(clip) error = %v", err)
	}

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if err != nil {
		t.Fatalf("Complete(clip) error = %v", err)
	}

	t.Logf("%s clipped video clip=%s-%s estimate=%v duration=%s count_tokens=%d answer=%s usage=%+v",
		opts.Label, clip.Start, clip.End, durations, time.Since(started), counted, result.Text, result.Usage)

	allowed := max(result.Usage.InputTokens/10, opts.CountOverheadTokens)
	if result.Usage.InputTokens-counted > allowed {
		t.Errorf("clip count_tokens=%d undercounts usage input=%d by more than %d tokens", counted, result.Usage.InputTokens, allowed)
	}

	requireJSONObject(t, result.Text)
}

func memoryPatch(t *testing.T, client Provider, opts Options) {
	t.Helper()

	generator, err := memoryv2.NewStructuredPatchGenerator(
		client, memoryv2.EmbeddedPromptRenderer{}, opts.Model, 2*time.Minute, memoryv2.PatchSchemaJSON,
	)
	if err != nil {
		t.Fatalf("NewStructuredPatchGenerator() error = %v", err)
	}

	turns := []memtypes.Turn{
		{TurnID: 1, ExchangeID: 1, Role: memtypes.RoleUser, Content: "앞으로 답변은 항상 존댓말로 짧게 해줘. 나는 Go 백엔드 개발자야."},
		{TurnID: 2, ExchangeID: 1, Role: memtypes.RoleAssistant, Content: "알겠습니다. 앞으로 존댓말로 짧게 답변드리겠습니다."},
	}

	patch, err := generator.GeneratePatch(t.Context(), memoryv2.PatchGenInput{Turns: turns})
	if err != nil {
		t.Fatalf("GeneratePatch() error = %v", err)
	}

	if err := memoryv2.ValidatePatch(&patch, &memtypes.CanonicalState{}, turns); err != nil {
		t.Fatalf("ValidatePatch() error = %v (patch %+v)", err, patch)
	}
}

func ProductionRequest(t *testing.T, repoRoot, question string) *ai.CompletionRequest {
	t.Helper()

	prompts, err := prompt.NewStoreFromPath(filepath.Join(repoRoot, "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("load production prompts: %v", err)
	}

	personas, err := prompt.NewStoreFromPath(filepath.Join(repoRoot, "configs", "personas.yml"))
	if err != nil {
		t.Fatalf("load production personas: %v", err)
	}

	sharedDeveloper, err := prompts.Static("bot.structured.developer")
	if err != nil {
		t.Fatalf("load production shared developer: %v", err)
	}

	personaRegistry, err := persona.NewRegistry(personas, sharedDeveloper)
	if err != nil {
		t.Fatalf("build production persona registry: %v", err)
	}

	defaultPersona, ok := personaRegistry.StructuredDeveloper(persona.DefaultID)
	if !ok {
		t.Fatal("default persona missing from production registry")
	}

	guard, err := promptguard.NewGuard(promptguard.Config{Enabled: true, UseEmbeddedDefaults: true, CacheMaxSize: 100, CacheTTL: time.Hour}, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("create prompt guard: %v", err)
	}

	messages, err := promptcomposer.NewStructuredComposer(prompts, guard, slog.New(slog.DiscardHandler)).
		WithPersonaDeveloper(defaultPersona).
		Compose(session.Session{}, question)
	if err != nil {
		t.Fatalf("compose production prompt: %v", err)
	}

	raw, err := os.ReadFile(filepath.Join(repoRoot, "configs", "schemas", "bot.json")) //nolint:gosec // 테스트가 고정한 저장소 상대 경로다.
	if err != nil {
		t.Fatalf("read production bot schema: %v", err)
	}

	var schema map[string]any

	if err := jsonv2.Unmarshal(raw, &schema); err != nil {
		t.Fatalf("decode production bot schema: %v", err)
	}

	return &ai.CompletionRequest{
		Messages:       messages,
		AllowWebSearch: true,
		DisableRetries: true,
		ResponseFormat: &ai.ResponseFormat{Name: "bot_response", Strict: true, Schema: schema},
	}
}

func generate(t *testing.T, client Provider, request *ai.CompletionRequest, label string) ai.CompletionResult {
	t.Helper()

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	t.Logf("%s generation total=%s searches=%d answer_bytes=%d", label, time.Since(started), result.WebSearchCalls, len(result.Text))
	requireJSONObject(t, result.Text)

	return result
}

func requireJSONObject(t *testing.T, text string) {
	t.Helper()

	var decoded map[string]any

	if err := jsonv2.Unmarshal([]byte(text), &decoded); err != nil {
		t.Fatalf("answer is not a JSON object: %v (%q)", err, text)
	}
}

func singleStringSchema(field string) map[string]any {
	return map[string]any{
		"type": "object", "additionalProperties": false,
		"properties": map[string]any{field: map[string]any{"type": "string"}},
		"required":   []string{field},
	}
}

func solidPNG(t *testing.T, fill color.RGBA) []byte {
	t.Helper()

	img := image.NewRGBA(image.Rect(0, 0, 64, 64))

	for y := range 64 {
		for x := range 64 {
			img.Set(x, y, fill)
		}
	}

	var buf bytes.Buffer

	if err := png.Encode(&buf, img); err != nil {
		t.Fatalf("encode png: %v", err)
	}

	return buf.Bytes()
}

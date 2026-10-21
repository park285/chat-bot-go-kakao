//go:build integration

// Package llmlive는 과금되는 대화 provider 실호출 smoke를 provider와 무관한 같은 항목으로 실행한다.
// 운영 프롬프트·응답 스키마로 생성, token count, 필수 검색+구조화 출력, 이미지·영상 입력, memoryv2 patch를 확인하고
// 지연·사용량을 같은 형식으로 기록해 provider끼리 비교할 수 있게 한다.
package llmlive

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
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

	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type Provider interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
	CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error)
}

type Options struct {
	// Label은 로그 접두어다(예: CLAUDE_LIVE, VERTEX_LIVE).
	Label string
	Model string
	// RepoRoot는 테스트 패키지 기준 저장소 루트 상대 경로다.
	RepoRoot string
	// RequireCacheRead는 같은 요청을 두 번 보냈을 때 두 번째 요청의 캐시 읽기를 요구한다.
	RequireCacheRead bool
	// CountOverheadTokens는 count가 세지 못하는 요청당 고정 입력 크기다. Google countTokens는 google_search tool
	// 지시문과 응답 스키마 대부분을 세지 않아 운영 요청에서 약 600~850 tokens 적게 센다(2026-10-15 실측).
	CountOverheadTokens int
	// VideoURL이 있으면 전체 YouTube 영상 입력도 확인한다.
	VideoURL string
	// LongVideoURL이 있으면 길이 추정과 agentic 영상 입력을 확인한다. LongVideoDuration은 그 영상의 실제 길이다.
	LongVideoURL      string
	LongVideoDuration time.Duration
}

// Enabled는 과금 smoke opt-in env가 true인지 확인한다.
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

	// 문맥 압축 기준(수십만 tokens)에서 의미 있는 오차만 실패로 본다: 10%와 provider의 고정 overhead 중 큰 값.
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

	result, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{
		Messages:       []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "이 이미지의 단색 배경은 무슨 색인가? 영어 소문자 색 이름 하나로 답하라."}},
		InputImages:    []cliproxy.ImageGenerationInputImage{{Data: solidPNG(t, color.RGBA{R: 220, A: 255}), MIMEType: "image/png"}},
		ResponseFormat: &cliproxy.ResponseFormat{Name: "color", Strict: true, Schema: singleStringSchema("color")},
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

	request := &cliproxy.CompletionRequest{
		Messages:       []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "이 영상에 등장하는 동물을 영어 소문자 한 단어로 답하라."}},
		InputVideoURLs: []string{opts.VideoURL},
		ResponseFormat: &cliproxy.ResponseFormat{Name: "animal", Strict: true, Schema: singleStringSchema("animal")},
	}

	// 운영은 영상 질문의 token count를 필수로 요구하므로 영상 입력이 count에 포함되는지도 확인한다.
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

	// 영상은 적게 세는 경우만 실패로 본다. Vertex countTokens는 영상을 과금 sampling보다 크게 세며(실측 약 2.5배),
	// 이는 압축을 일찍 할 뿐 문맥 초과를 만들지 않는다.
	allowed := max(result.Usage.InputTokens/10, opts.CountOverheadTokens)
	if result.Usage.InputTokens-counted > allowed {
		t.Errorf("video count_tokens=%d undercounts usage input=%d by more than %d tokens", counted, result.Usage.InputTokens, allowed)
	}

	requireJSONObject(t, result.Text)
}

// agenticVideoInput은 운영 엔진이 긴 영상에 쓰는 두 공급자 경로를 확인한다. 영상 하나씩의 static 집계로 환산한 길이가
// 실제와 맞아야 5분 기준 선택이 의미 있고, 탐색형 요청은 사전 집계와 처리 증거가 있는 정상 완료가 모두 되어야 한다.
func agenticVideoInput(t *testing.T, client Provider, opts Options) {
	t.Helper()

	estimator, ok := client.(interface {
		SupportsAgenticVideo(model string) bool
		EstimateVideoDurations(ctx context.Context, req *cliproxy.CompletionRequest) ([]time.Duration, error)
	})
	if !ok {
		t.Fatal("provider does not estimate video durations")
	}

	if !estimator.SupportsAgenticVideo(opts.Model) {
		t.Skipf("%s does not support agentic video", opts.Model)
	}

	request := &cliproxy.CompletionRequest{
		Messages:       []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "이 영상에서 발표자가 주장하는 핵심을 한국어 한 문장으로 답하라."}},
		InputVideoURLs: []string{opts.LongVideoURL},
		DisableRetries: true,
		ResponseFormat: &cliproxy.ResponseFormat{Name: "claim", Strict: true, Schema: singleStringSchema("claim")},
	}

	durations, err := estimator.EstimateVideoDurations(t.Context(), request)
	if err != nil {
		t.Fatalf("EstimateVideoDurations() error = %v", err)
	}

	if len(durations) != 1 || durations[0] < opts.LongVideoDuration*8/10 || durations[0] > opts.LongVideoDuration*12/10 {
		t.Errorf("estimated durations = %v, want within 20%% of %s", durations, opts.LongVideoDuration)
	}

	request.InputVideoProcessing = []cliproxy.VideoProcessing{cliproxy.VideoProcessingAgentic}

	counted, err := client.CountInputTokens(t.Context(), request)
	if err != nil {
		t.Fatalf("CountInputTokens(agentic video) error = %v", err)
	}

	started := time.Now()

	result, err := client.Complete(t.Context(), request)
	if err != nil {
		t.Fatalf("Complete(agentic video) error = %v", err)
	}

	t.Logf("%s agentic video estimate=%v duration=%s count_tokens=%d answer=%s usage=%+v",
		opts.Label, durations, time.Since(started), counted, result.Text, result.Usage)
	requireJSONObject(t, result.Text)
}

// clippedVideoInput은 질문에 구간을 지정한 긴 영상 요청을 확인한다. 길이 추정·사전 집계·생성이 모두 같은 구간만
// 세야 하므로, 추정 길이가 구간 길이와 맞고 생성 입력이 구간 집계를 크게 넘지 않아야 공급자가 구간을 적용한 것이다.
func clippedVideoInput(t *testing.T, client Provider, opts Options) {
	t.Helper()

	estimator, ok := client.(interface {
		EstimateVideoDurations(ctx context.Context, req *cliproxy.CompletionRequest) ([]time.Duration, error)
	})
	if !ok {
		t.Fatal("provider does not estimate video durations")
	}

	clip := cliproxy.VideoClip{Start: opts.LongVideoDuration / 2, End: opts.LongVideoDuration/2 + time.Minute}
	request := &cliproxy.CompletionRequest{
		Messages:       []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "이 영상 구간에서 발표자가 하는 말을 한국어 한 문장으로 요약하라."}},
		InputVideoURLs: []string{opts.LongVideoURL},
		InputVideoClip: clip,
		DisableRetries: true,
		ResponseFormat: &cliproxy.ResponseFormat{Name: "summary", Strict: true, Schema: singleStringSchema("summary")},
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

	// 구간을 무시하면 전체 영상(구간의 약 20배)이 입력되므로 videoInput과 같은 과소 집계 기준으로 잡힌다.
	allowed := max(result.Usage.InputTokens/10, opts.CountOverheadTokens)
	if result.Usage.InputTokens-counted > allowed {
		t.Errorf("clip count_tokens=%d undercounts usage input=%d by more than %d tokens", counted, result.Usage.InputTokens, allowed)
	}

	requireJSONObject(t, result.Text)
}

func memoryPatch(t *testing.T, client Provider, opts Options) {
	t.Helper()

	generator := memoryv2.NewStructuredPatchGenerator(
		memoryv2.NewCompletionAdapter(client), memoryv2.EmbeddedPromptRenderer{}, opts.Model, 2*time.Minute, memoryv2.PatchSchemaJSON,
	)
	turns := []memtypes.Turn{
		{TurnID: 1, ExchangeID: 1, Role: memtypes.RoleUser, Content: "앞으로 답변은 항상 존댓말로 짧게 해줘. 나는 Go 백엔드 개발자야."},
		{TurnID: 2, ExchangeID: 1, Role: memtypes.RoleAssistant, Content: "알겠습니다. 앞으로 존댓말로 짧게 답변드리겠습니다."},
	}

	patch, err := generator.GeneratePatch(t.Context(), memoryv2.PatchGenInput{Turns: turns})
	if err != nil {
		t.Fatalf("GeneratePatch() error = %v", err)
	}

	// 디코딩뿐 아니라 운영 merge 전에 쓰는 patch 계약 검증까지 통과해야 한다.
	if err := memoryv2.ValidatePatch(&patch, &memtypes.CanonicalState{}, turns); err != nil {
		t.Fatalf("ValidatePatch() error = %v (patch %+v)", err, patch)
	}
}

// ProductionRequest는 운영 composer·guard·응답 스키마로 실제 질문 요청을 만든다.
func ProductionRequest(t *testing.T, repoRoot, question string) *cliproxy.CompletionRequest {
	t.Helper()

	prompts, err := prompt.NewStoreFromPath(filepath.Join(repoRoot, "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("load production prompts: %v", err)
	}

	templates, err := prompt.NewUserTemplateStore(filepath.Join(repoRoot, "configs", "user_templates"))
	if err != nil {
		t.Fatalf("load production user templates: %v", err)
	}

	guard, err := promptguard.NewGuard(promptguard.Config{Enabled: true, UseEmbeddedDefaults: true, CacheMaxSize: 100, CacheTTL: time.Hour}, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("create prompt guard: %v", err)
	}

	messages, err := promptcomposer.NewStructuredComposer(prompts, templates, guard, slog.New(slog.DiscardHandler)).Compose(session.Session{}, question)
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

	return &cliproxy.CompletionRequest{
		Messages:       messages,
		AllowWebSearch: true,
		DisableRetries: true,
		ResponseFormat: &cliproxy.ResponseFormat{Name: "bot_response", Strict: true, Schema: schema},
	}
}

func generate(t *testing.T, client Provider, request *cliproxy.CompletionRequest, label string) cliproxy.CompletionResult {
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

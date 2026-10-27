// Package analytics는 관리 화면에 필요한 수치만 저장하고 공급자 호출의 관측 누락을 보존합니다.
package analytics

import (
	"context"
	"errors"
	"strings"
	"time"
	"uuid"
)

// Usage는 공급자가 보고한 token 수입니다. CachedInput과 ReasoningOutput은 각 합계의 부분집합입니다.
// OpenAI의 CacheWrite도 CachedInput과 겹치지 않는 Input의 부분집합입니다.
type Usage struct {
	Reported        bool
	Input           int64
	Output          int64
	CachedInput     int64
	CacheWrite      int64
	ReasoningOutput int64
}

// Billing은 본문·주소·식별자 없이 공급자가 보고한 과금 근거만 보존합니다.
// BillableSearchRequests가 nil이면 과거 검색 동작의 과금 여부를 확인하지 못한 상태입니다.
type Billing struct {
	ServiceTier            string      `json:"service_tier,omitempty"`
	BillableSearchRequests *int64      `json:"billable_search_requests,omitempty"`
	Image                  *ImageUsage `json:"image,omitempty"`
}

// ImageUsage는 직접 Images API가 보고한 입력 modality를 구분합니다.
// Responses 이미지 도구의 보고되지 않은 캐시 사용량은 이 값으로 합성하지 않습니다.
type ImageUsage struct {
	TextInput  int64 `json:"text_input"`
	ImageInput int64 `json:"image_input"`
}

// Provider는 admin_ai_observations.provider와 /admin/analytics groups[].provider의 닫힌 집합이다.
// 소비자(iris-console)는 형식만 검사하므로 이 집합과 README가 정본이다. 이름을 추가하면 adapter와 README를,
// 제거하면 30일 보존 범위의 행이 0건인지 먼저 확인한다.
type Provider string

const (
	ProviderOpenAI              Provider = "openai"
	ProviderDeepSeek            Provider = "deepseek"
	ProviderVertex              Provider = "vertex"
	ProviderGeminiAPI           Provider = "gemini_api"
	ProviderAnthropic           Provider = "anthropic"
	ProviderAnthropicCompatible Provider = "anthropic_compatible"
	// ProviderChatbot은 operation=request인 webhook 요청 관측 전용이다. 공급자 호출이 아니어서 groups에 나오지 않는다.
	ProviderChatbot Provider = "chatbot"
)

// validFor는 집합 안의 이름인지와 chatbot이 request 관측에만 쓰이는지를 함께 확인한다.
func (p Provider) validFor(operation string) bool {
	switch p {
	case ProviderChatbot:
		return operation == "request"
	case ProviderOpenAI, ProviderDeepSeek, ProviderVertex, ProviderGeminiAPI, ProviderAnthropic, ProviderAnthropicCompatible:
		return operation != "request"
	default:
		return false
	}
}

// Observation은 개인정보·본문·endpoint 없이 한 업무 또는 공급자 호출의 결과를 표현합니다.
type Observation struct {
	ID                    string
	Provider              Provider
	Model                 string
	Region                string
	Operation             string
	StartedAt             time.Time
	Duration              time.Duration
	Outcome               string
	Usage                 Usage
	Billing               Billing
	SearchRequests        int64
	AdditionalCostUnknown bool
}

// Start는 실제 호출 전에 한 번 생성하는 식별자와 시각을 반환합니다. I/O를 수행하지 않습니다.
func Start(provider Provider, model, region, operation string) Observation {
	return Observation{ID: uuid.New().String(), Provider: provider, Model: model, Region: region, Operation: operation, StartedAt: time.Now()}
}

// Finish는 원래 호출 결과와 사용량을 기록하며 recorder 오류로 해당 결과를 바꾸지 않습니다.
func (observation Observation) Finish(ctx context.Context, recorder Recorder, usage Usage, err error) {
	if recorder == nil {
		return
	}

	observation.Duration = time.Since(observation.StartedAt)
	observation.Usage = usage
	observation.Outcome = "succeeded"

	if errors.Is(err, context.Canceled) {
		observation.Outcome = "canceled"
	} else if err != nil {
		observation.Outcome = "failed"
	}

	recorder.Record(ctx, observation)
}

// Recorder는 한 호출을 한 번 기록합니다. 기록 실패는 원래 업무 결과를 변경하지 않습니다.
type Recorder interface {
	Record(context.Context, Observation)
}

// Metrics는 관측한 표본의 집계입니다. 시간·비용 null은 관측 없음 또는 계산 불가를 뜻합니다.
type Metrics struct {
	Count                 int64    `json:"count"`
	Succeeded             int64    `json:"succeeded"`
	Failed                int64    `json:"failed"`
	Canceled              int64    `json:"canceled"`
	Unknown               int64    `json:"unknown"`
	AverageMS             *float64 `json:"averageMs"`
	P95MS                 *float64 `json:"p95Ms"`
	InputTokens           int64    `json:"inputTokens"`
	OutputTokens          int64    `json:"outputTokens"`
	CachedInputTokens     int64    `json:"cachedInputTokens"`
	CacheWriteTokens      int64    `json:"cacheWriteTokens"`
	ReasoningOutputTokens int64    `json:"reasoningOutputTokens"`
	UsageReported         int64    `json:"usageReported"`
	EstimatedCostUSD      *string  `json:"estimatedCostUsd"`
	CostComplete          int64    `json:"costComplete"`
	SearchRequests        int64    `json:"searchRequests"`
}

// Point는 한 시간 버킷에서 관측한 호출 집계이며 없는 버킷은 0으로 합성하지 않습니다.
type Point struct {
	At      int64   `json:"at"`
	Metrics Metrics `json:"metrics"`
}

// Group은 원시 주소 대신 제한한 공급자·모델·용도별 집계를 제공합니다.
type Group struct {
	Provider  string  `json:"provider"`
	Model     string  `json:"model"`
	Operation string  `json:"operation"`
	Metrics   Metrics `json:"metrics"`
}

// Snapshot은 기록된 표본만 나타내며 실제 청구 전체의 완전성을 주장하지 않습니다.
type Snapshot struct {
	Status          string  `json:"status"`
	Window          string  `json:"window"`
	From            int64   `json:"from"`
	To              int64   `json:"to"`
	BucketSeconds   int64   `json:"bucketSeconds"`
	GeneratedAt     int64   `json:"generatedAt"`
	AvailableSince  *int64  `json:"availableSince"`
	Coverage        string  `json:"coverage"`
	RecordingErrors uint64  `json:"recordingErrors"`
	Calls           Metrics `json:"calls"`
	Requests        Metrics `json:"requests"`
	Series          []Point `json:"series"`
	RequestSeries   []Point `json:"requestSeries"`
	Groups          []Group `json:"groups"`
}

// Window는 허용한 기간과 최대 288개의 시간 버킷만 선택합니다.
func Window(value string, now time.Time) (from time.Time, bucket time.Duration, err error) {
	switch value {
	case "24h":
		return now.Add(-24 * time.Hour), 5 * time.Minute, nil
	case "7d":
		return now.Add(-7 * 24 * time.Hour), time.Hour, nil
	case "30d":
		return now.Add(-30 * 24 * time.Hour), 6 * time.Hour, nil
	default:
		return time.Time{}, 0, errors.New("window must be 24h, 7d, or 30d")
	}
}

func label(value string) bool {
	return value != "" && len(value) <= 128 && strings.IndexFunc(value, func(r rune) bool {
		return (r < 'a' || r > 'z') && (r < 'A' || r > 'Z') && (r < '0' || r > '9') && !strings.ContainsRune("._-", r)
	}) == -1
}

func valid(observation Observation) bool {
	u := observation.Usage
	if !observation.Provider.validFor(observation.Operation) || !label(observation.Model) || !label(observation.Operation) || observation.StartedAt.IsZero() || observation.Duration < 0 || observation.Duration > 24*time.Hour || observation.SearchRequests < 0 {
		return false
	}

	if u.Input < 0 || u.Output < 0 || u.CachedInput < 0 || u.CacheWrite < 0 || u.ReasoningOutput < 0 || u.CachedInput > u.Input || u.ReasoningOutput > u.Output {
		return false
	}

	if !observation.Billing.valid(observation.SearchRequests) {
		return false
	}

	switch observation.Outcome {
	case "succeeded", "failed", "canceled", "unknown":
		return true
	default:
		return false
	}
}

func (billing Billing) valid(searchRequests int64) bool {
	if billing.BillableSearchRequests != nil && (*billing.BillableSearchRequests < 0 || *billing.BillableSearchRequests > searchRequests) {
		return false
	}

	if billing.Image != nil && (billing.Image.TextInput < 0 || billing.Image.ImageInput < 0) {
		return false
	}

	return billing.ServiceTier == "" || label(billing.ServiceTier)
}

package analytics

import (
	"context"
	"errors"
	"strings"
	"time"
	"uuid"
)

type Usage struct {
	Reported        bool
	Input           int64
	Output          int64
	CachedInput     int64
	CacheWrite      int64
	ReasoningOutput int64
}

type Billing struct {
	ServiceTier            string      `json:"service_tier,omitempty"`
	BillableSearchRequests *int64      `json:"billable_search_requests,omitempty"`
	Image                  *ImageUsage `json:"image,omitempty"`
}

type ImageUsage struct {
	TextInput  int64 `json:"text_input"`
	ImageInput int64 `json:"image_input"`
}

type Provider string

const (
	ProviderOpenAI              Provider = "openai"
	ProviderDeepSeek            Provider = "deepseek"
	ProviderVertex              Provider = "vertex"
	ProviderGeminiAPI           Provider = "gemini_api"
	ProviderAnthropic           Provider = "anthropic"
	ProviderAnthropicCompatible Provider = "anthropic_compatible"
	ProviderChatbot             Provider = "chatbot"
)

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

func Start(provider Provider, model, region, operation string) Observation {
	return Observation{ID: uuid.New().String(), Provider: provider, Model: model, Region: region, Operation: operation, StartedAt: time.Now()}
}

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

type Recorder interface {
	Record(context.Context, Observation)
}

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

type Point struct {
	At      int64   `json:"at"`
	Metrics Metrics `json:"metrics"`
}

type Group struct {
	Provider  string  `json:"provider"`
	Model     string  `json:"model"`
	Operation string  `json:"operation"`
	Metrics   Metrics `json:"metrics"`
}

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

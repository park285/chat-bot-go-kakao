package websearch

import (
	"context"
	"strings"
	"time"
	"unicode/utf8"

	sharedjson "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const (
	researchResponseFormatName = "web_search_research"
	fixedWebSearchModel        = "gpt-5.6-luna"
	jsonSchemaTypeKey          = "type"
	defaultDecisionInvariant   = "Decide whether external web search is required. Return strict JSON only."
	defaultDecisionDeveloper   = "Search only for current, verification, unfamiliar, high-risk, or explicit-search requests."
)

var researchTimeZone = time.FixedZone("KST", 9*60*60)

type Config struct {
	Generator Generator
	Guard     Guard
	Metrics   Metrics
	Model     string

	DecisionInvariant string
	DecisionDeveloper string
	DecisionSchema    map[string]any
	DecisionTimeout   time.Duration

	Invariant string
	Developer string
	Schema    map[string]any
	Timeout   time.Duration
	Now       func() time.Time
}

type Pipeline struct {
	generator Generator
	guard     Guard
	metrics   Metrics
	model     string

	decisionInvariant string
	decisionDeveloper string
	decisionSchema    map[string]any
	decisionTimeout   time.Duration

	outputGuard *outputguard.BoundGuard
	invariant   string
	developer   string
	schema      map[string]any
	timeout     time.Duration
	now         func() time.Time
}

type researchInput struct {
	Query       string `json:"query"`
	Locale      string `json:"locale"`
	CurrentDate string `json:"current_date"`
}

func NewPipeline(cfg Config) (*Pipeline, error) {
	model := strings.TrimSpace(cfg.Model)
	if model == "" {
		model = fixedWebSearchModel
	}

	decisionInvariant := strings.TrimSpace(cfg.DecisionInvariant)
	decisionDeveloper := strings.TrimSpace(cfg.DecisionDeveloper)
	decisionSchema := cfg.DecisionSchema

	if decisionInvariant == "" && decisionDeveloper == "" && len(decisionSchema) == 0 {
		decisionInvariant = defaultDecisionInvariant
		decisionDeveloper = defaultDecisionDeveloper
		decisionSchema = defaultDecisionSchema()
	}

	invariant := strings.TrimSpace(cfg.Invariant)
	developer := strings.TrimSpace(cfg.Developer)

	if cfg.Generator == nil || cfg.Guard == nil ||
		decisionInvariant == "" || decisionDeveloper == "" || len(decisionSchema) == 0 ||
		invariant == "" || developer == "" || len(cfg.Schema) == 0 {
		return nil, ErrInvalidRequest
	}

	decisionTimeout := cfg.DecisionTimeout
	if decisionTimeout <= 0 {
		decisionTimeout = DefaultDecisionTimeout
	}

	timeout := cfg.Timeout
	if timeout <= 0 {
		timeout = DefaultResearchTimeout
	}

	now := cfg.Now
	if now == nil {
		now = time.Now
	}

	boundOutputGuard, err := outputguard.NewGuard().Bind([]string{invariant, developer})
	if err != nil {
		return nil, ErrInvalidRequest
	}

	return &Pipeline{
		generator:         cfg.Generator,
		guard:             cfg.Guard,
		metrics:           cfg.Metrics,
		model:             model,
		decisionInvariant: decisionInvariant,
		decisionDeveloper: decisionDeveloper,
		decisionSchema:    decisionSchema,
		decisionTimeout:   decisionTimeout,
		outputGuard:       boundOutputGuard,
		invariant:         invariant,
		developer:         developer,
		schema:            cfg.Schema,
		timeout:           timeout,
		now:               now,
	}, nil
}

func defaultDecisionSchema() map[string]any {
	return map[string]any{
		jsonSchemaTypeKey:      "object",
		"additionalProperties": false,
		"required":             []string{"needs_search", "reason", "query"},
		"properties": map[string]any{
			"needs_search": map[string]any{jsonSchemaTypeKey: "boolean"},
			"reason": map[string]any{
				jsonSchemaTypeKey: "string",
				"enum":            []string{"stable", "current", "verification", "unfamiliar", "high_risk", "explicit_search", "explicit_no_search"},
			},
			"query": map[string]any{jsonSchemaTypeKey: "string", "maxLength": MaxDecisionQueryRunes},
		},
	}
}

func (p *Pipeline) buildRequest(query string) (*cliproxy.CompletionRequest, error) {
	query = strings.TrimSpace(query)
	if query == "" || utf8.RuneCountInString(query) > MaxResearchInputRunes {
		return nil, ErrInvalidRequest
	}

	input, err := sharedjson.Marshal(researchInput{
		Query: query, Locale: "ko-KR", CurrentDate: p.now().In(researchTimeZone).Format(time.DateOnly),
	})
	if err != nil {
		return nil, ErrInvalidRequest
	}

	return &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: p.invariant},
			{Role: cliproxy.MessageRoleDeveloper, Content: p.developer},
			{Role: cliproxy.MessageRoleUser, Content: "research_request_json:\n" + string(input)},
		},
		Model:                 p.model,
		AllowWebSearch:        true,
		DisableRetries:        true,
		DisableCircuitBreaker: true,
		ResponseFormat: &cliproxy.ResponseFormat{
			Name: researchResponseFormatName, Schema: p.schema, Strict: true,
		},
	}, nil
}

func (p *Pipeline) researchContext(ctx context.Context) (context.Context, context.CancelFunc, bool) {
	timeout := p.timeout

	if deadline, ok := ctx.Deadline(); ok {
		remaining := deadline.Sub(p.now())
		if remaining <= 0 {
			return nil, nil, false
		}

		timeout = min(timeout, remaining/2)
	}

	if timeout < MinResearchCallBudget {
		return nil, nil, false
	}

	researchCtx, cancel := context.WithTimeout(ctx, timeout)

	return researchCtx, cancel, true
}

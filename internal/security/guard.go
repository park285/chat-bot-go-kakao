package security

import (
	"errors"
	"fmt"
	"log/slog"
	"math"
	"strings"
	"time"

	"golang.org/x/sync/singleflight"
)

const (
	hitActionDampen = "dampen"
	hitActionBlock  = "block"
)

type Config struct {
	Enabled      bool
	Threshold    float64
	RulepacksDir string
	CacheMaxSize int
	CacheTTL     time.Duration
	OnReview     func(Evaluation)
}

type Guard struct {
	cfg      Config
	logger   *slog.Logger
	packs    []compiledPack
	cache    *TTLCache[string, Evaluation]
	group    singleflight.Group
	onReview func(Evaluation)
}

func NewGuard(cfg Config, logger *slog.Logger) (*Guard, error) {
	if logger == nil {
		logger = slog.Default()
	}

	if !cfg.Enabled {
		return &Guard{cfg: cfg, logger: logger}, nil
	}

	if strings.TrimSpace(cfg.RulepacksDir) == "" {
		return nil, errors.New("rulepacks dir is empty")
	}

	if cfg.CacheTTL <= 0 {
		cfg.CacheTTL = time.Hour
	}

	if cfg.CacheMaxSize <= 0 {
		cfg.CacheMaxSize = 10000
	}

	packs, err := loadRulepacks(cfg.RulepacksDir, logger)
	if err != nil {
		return nil, fmt.Errorf("load rulepacks: %w", err)
	}

	return &Guard{
		cfg:      cfg,
		logger:   logger,
		packs:    packs,
		cache:    NewTTLCache[string, Evaluation](cfg.CacheMaxSize, cfg.CacheTTL),
		onReview: cfg.OnReview,
	}, nil
}

func (g *Guard) Evaluate(input string) Evaluation {
	return g.evaluate(input, "")
}

// EnsureSafe checks the input and returns an error if it is malicious.
func (g *Guard) EnsureSafe(input string) error {
	evaluation := g.evaluate(input, "")
	if evaluation.Malicious() {
		return &BlockedError{Score: evaluation.Score, Threshold: evaluation.Threshold}
	}

	return nil
}

// EnsureSafeFrom checks the input and tags the evaluation source for review logging.
func (g *Guard) EnsureSafeFrom(input, source string) error {
	evaluation := g.evaluate(input, source)
	if evaluation.Malicious() {
		return &BlockedError{Score: evaluation.Score, Threshold: evaluation.Threshold}
	}

	return nil
}

func (g *Guard) evaluate(input, source string) Evaluation {
	if g == nil || !g.cfg.Enabled {
		return Evaluation{Score: 0, Hits: nil, Threshold: math.Inf(1)}
	}

	if cached, ok := g.cache.Get(input); ok {
		return cached
	}

	value, err, _ := g.group.Do(input, func() (any, error) {
		result := g.evaluateRaw(input, source)
		g.cache.Set(input, result)

		return result, nil
	})
	if err != nil {
		policy := g.policy()

		return Evaluation{Decision: DecisionAllow, Score: 0, Hits: nil, Threshold: policy.BlockThreshold, ReviewThreshold: policy.ReviewThreshold}
	}

	if evaluation, ok := value.(Evaluation); ok {
		return evaluation
	}

	policy := g.policy()

	return Evaluation{Decision: DecisionAllow, Score: 0, Hits: nil, Threshold: policy.BlockThreshold, ReviewThreshold: policy.ReviewThreshold}
}

func (g *Guard) policy() compiledPolicy {
	if len(g.packs) == 0 {
		return mergePolicies(nil, g.cfg.Threshold)
	}

	return mergePolicies(g.packs, g.cfg.Threshold)
}

func (g *Guard) threshold() float64 {
	return g.policy().BlockThreshold
}

func (g *Guard) evaluateRaw(input, source string) Evaluation {
	policy := g.policy()
	segments := splitTextSegments(input)
	evaluation := g.evaluateSegments(policy, segments)

	evaluation.Source = source
	g.logReviewEvaluation(&evaluation)

	return evaluation
}

func (g *Guard) evaluateSegments(policy compiledPolicy, segments []textSegment) Evaluation {
	state := evaluationState{hits: make([]Match, 0)}

	for _, pack := range g.packs {
		state.collectPackHits(pack, segments, policy)
	}

	families := distinctPositiveFamilies(state.hits)
	effectiveDampen := calculateEffectiveDampen(policy, state.positiveTotal, state.dampenTotal, len(families))
	score := math.Max(0, state.positiveTotal-effectiveDampen)
	decision := decideEvaluation(policy, score, len(families), state.hardPlainHit)

	return Evaluation{
		Decision:         decision,
		Score:            score,
		PositiveScore:    state.positiveTotal,
		DampenScore:      effectiveDampen,
		Hits:             state.hits,
		Threshold:        policy.BlockThreshold,
		ReviewThreshold:  policy.ReviewThreshold,
		DistinctFamilies: len(families),
	}
}

func (g *Guard) logReviewEvaluation(evaluation *Evaluation) {
	if g == nil || evaluation == nil || evaluation.Decision != DecisionReview {
		return
	}

	if g.logger != nil {
		attrs := []any{
			slog.Float64("score", evaluation.Score),
			slog.Float64("review_threshold", evaluation.ReviewThreshold),
			slog.Float64("block_threshold", evaluation.Threshold),
			slog.Int("distinct_families", evaluation.DistinctFamilies),
			slog.Any("families", distinctPositiveFamilies(evaluation.Hits)),
			slog.Any("rules", matchedRuleIDs(evaluation.Hits)),
		}
		if evaluation.Source != "" {
			attrs = append(attrs, slog.String("source", evaluation.Source))
		}

		g.logger.Warn("guard_review_detected", attrs...)
	}

	if g.onReview != nil {
		g.onReview(*evaluation)
	}
}

func matchedRuleIDs(hits []Match) []string {
	if len(hits) == 0 {
		return nil
	}

	seen := make(map[string]struct{}, len(hits))

	ids := make([]string, 0, len(hits))
	for _, hit := range hits {
		if hit.Action == hitActionDampen || hit.ID == "" {
			continue
		}

		if _, ok := seen[hit.ID]; ok {
			continue
		}

		seen[hit.ID] = struct{}{}
		ids = append(ids, hit.ID)
	}

	return ids
}

type evaluationState struct {
	positiveTotal float64
	dampenTotal   float64
	hits          []Match
	hardPlainHit  bool
}

func (s *evaluationState) collectPackHits(pack compiledPack, segments []textSegment, policy compiledPolicy) {
	for ruleIndex := range pack.Rules {
		s.collectRuleHits(&pack.Rules[ruleIndex], segments, policy)
	}
}

func (s *evaluationState) collectRuleHits(rule *compiledRule, segments []textSegment, policy compiledPolicy) {
	for _, segment := range segments {
		s.applyHits(rule.matchSegment(segment, policy))
	}
}

func (s *evaluationState) applyHits(matched []Match) {
	for _, hit := range matched {
		s.hits = append(s.hits, hit)
		if hit.Action == hitActionDampen {
			s.dampenTotal += hit.Weight
			continue
		}

		s.positiveTotal += hit.Weight
		if hit.Action == hitActionBlock && hit.Segment == string(segmentPlain) {
			s.hardPlainHit = true
		}
	}
}

func calculateEffectiveDampen(policy compiledPolicy, positiveTotal, dampenTotal float64, familyCount int) float64 {
	limit := positiveTotal

	if familyCount >= policy.MinBlockFamilies {
		limit = positiveTotal * 0.5
	}

	return math.Min(dampenTotal, limit)
}

func decideEvaluation(policy compiledPolicy, score float64, familyCount int, hardPlainHit bool) Decision {
	switch {
	case hardPlainHit:
		return DecisionBlock
	case score >= policy.BlockThreshold && familyCount >= policy.MinBlockFamilies:
		return DecisionBlock
	case score >= policy.ReviewThreshold:
		return DecisionReview
	default:
		return DecisionAllow
	}
}

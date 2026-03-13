package security

import (
	"errors"
	"log/slog"
	"math"
	"strings"
	"time"

	"golang.org/x/sync/singleflight"
)

type Config struct {
	Enabled      bool
	Threshold    float64
	RulepacksDir string
	CacheMaxSize int
	CacheTTL     time.Duration
}

type Guard struct {
	cfg    Config
	logger *slog.Logger
	packs  []compiledPack
	cache  *TTLCache[string, Evaluation]
	group  singleflight.Group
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
		return nil, err
	}
	return &Guard{
		cfg:    cfg,
		logger: logger,
		packs:  packs,
		cache:  NewTTLCache[string, Evaluation](cfg.CacheMaxSize, cfg.CacheTTL),
	}, nil
}

func (g *Guard) Evaluate(input string) Evaluation {
	if g == nil || !g.cfg.Enabled {
		return Evaluation{Score: 0, Hits: nil, Threshold: math.Inf(1)}
	}
	if cached, ok := g.cache.Get(input); ok {
		return cached
	}

	value, _, _ := g.group.Do(input, func() (any, error) {
		result := g.evaluateInternal(input)
		g.cache.Set(input, result)
		return result, nil
	})
	if evaluation, ok := value.(Evaluation); ok {
		return evaluation
	}
	return Evaluation{Score: 0, Hits: nil, Threshold: g.threshold()}
}

func (g *Guard) EnsureSafe(input string) error {
	evaluation := g.Evaluate(input)
	if evaluation.Malicious() {
		return &BlockedError{Score: evaluation.Score, Threshold: evaluation.Threshold}
	}
	return nil
}

func (g *Guard) threshold() float64 {
	if g.cfg.Threshold > 0 {
		return g.cfg.Threshold
	}
	if len(g.packs) == 0 {
		return 0.7
	}
	maxThreshold := 0.0
	for _, pack := range g.packs {
		if pack.Threshold > maxThreshold {
			maxThreshold = pack.Threshold
		}
	}
	if maxThreshold > 0 {
		return maxThreshold
	}
	return 0.7
}

func (g *Guard) evaluateInternal(input string) Evaluation {
	threshold := g.threshold()
	if isJamoOnly(input) {
		return Evaluation{Score: threshold, Hits: []Match{{ID: "jamo_only", Weight: threshold}}, Threshold: threshold}
	}
	if containsEmoji(input) {
		return Evaluation{Score: threshold, Hits: []Match{{ID: "emoji_detected", Weight: threshold}}, Threshold: threshold}
	}
	if containsSuspiciousBase64(input) {
		return Evaluation{Score: threshold, Hits: []Match{{ID: "base64_payload", Weight: threshold}}, Threshold: threshold}
	}

	composed := composeJamoSequences(input)
	normalized := normalizeText(composed)
	score, hits := g.evaluatePacks(normalized)
	return Evaluation{Score: score, Hits: hits, Threshold: threshold}
}

func (g *Guard) evaluatePacks(text string) (float64, []Match) {
	total := 0.0
	hits := make([]Match, 0)
	textLower := strings.ToLower(text)

	for _, pack := range g.packs {
		for _, rule := range pack.RegexRules {
			if rule.Pattern.MatchString(text) {
				total += rule.Weight
				hits = append(hits, Match{ID: rule.ID, Weight: rule.Weight})
			}
		}
		if pack.PhraseMatcher == nil {
			continue
		}
		matches := pack.PhraseMatcher.MatchThreadSafe([]byte(textLower))
		for _, index := range matches {
			if index < 0 || index >= len(pack.Phrases) {
				continue
			}
			phrase := pack.Phrases[index]
			weight := pack.PhraseWeights[phrase]
			if weight <= 0 {
				continue
			}
			total += weight
			hits = append(hits, Match{ID: "phrase:" + phrase, Weight: weight})
		}
	}

	return total, hits
}

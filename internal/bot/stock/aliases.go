package stock

import (
	_ "embed"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

const stockAliasRulepackSchemaVersion = 1

//go:embed assets/aliases.json
var stockAliasRulepackJSON []byte

type stockAliasRulepack struct {
	SchemaVersion int              `json:"schema_version"`
	Rules         []stockAliasRule `json:"rules"`
}

type stockAliasRule struct {
	Symbol  string            `json:"symbol"`
	Name    string            `json:"name"`
	Market  tossinvest.Market `json:"market"`
	Aliases []string          `json:"aliases"`
}

func loadStockAliasIndex() (map[string][]Resolution, error) {
	var rulepack stockAliasRulepack

	if err := jsonv2.Unmarshal(stockAliasRulepackJSON, &rulepack); err != nil {
		return nil, fmt.Errorf("decode stock alias rulepack: %w", err)
	}

	if rulepack.SchemaVersion != stockAliasRulepackSchemaVersion {
		return nil, fmt.Errorf("unsupported stock alias rulepack schema %d", rulepack.SchemaVersion)
	}

	if len(rulepack.Rules) == 0 {
		return nil, errors.New("stock alias rulepack has no rules")
	}

	index := make(map[string][]Resolution, len(rulepack.Rules)*2)
	for ruleIndex, rule := range rulepack.Rules {
		resolution, err := validateStockAliasRule(rule)
		if err != nil {
			return nil, fmt.Errorf("validate stock alias rule %d: %w", ruleIndex, err)
		}

		for _, rawAlias := range rule.Aliases {
			alias := normalizeStockName(rawAlias)
			if alias == "" {
				return nil, fmt.Errorf("stock alias rule %d has an empty alias", ruleIndex)
			}

			if slices.ContainsFunc(index[alias], func(candidate Resolution) bool {
				return candidate.Symbol == resolution.Symbol && candidate.Market == resolution.Market
			}) {
				return nil, fmt.Errorf("stock alias rule %d duplicates alias %q for %s", ruleIndex, rawAlias, resolution.Symbol)
			}

			index[alias] = append(index[alias], resolution)
		}
	}

	for alias := range index {
		sortResolutions(index[alias])
	}

	return index, nil
}

func validateStockAliasRule(rule stockAliasRule) (Resolution, error) {
	symbol := strings.ToUpper(strings.TrimSpace(rule.Symbol))
	name := strings.TrimSpace(rule.Name)

	if !isSymbol(symbol) {
		return Resolution{}, fmt.Errorf("invalid symbol %q", rule.Symbol)
	}

	if name == "" {
		return Resolution{}, errors.New("empty name")
	}

	if !slices.Contains(catalogMarkets, rule.Market) {
		return Resolution{}, fmt.Errorf("unsupported market %q", rule.Market)
	}

	if len(rule.Aliases) == 0 {
		return Resolution{}, errors.New("no aliases")
	}

	return Resolution{Symbol: symbol, Name: name, Market: rule.Market}, nil
}

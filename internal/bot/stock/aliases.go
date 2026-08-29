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

const stockAliasRulepackSchemaVersion = 2

//go:embed assets/company_aliases.json
var stockCompanyAliasRulepackJSON []byte

//go:embed assets/product_aliases.json
var stockProductAliasRulepackJSON []byte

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

type stockAliasRulepackSource struct {
	name string
	data []byte
}

func loadStockAliasIndex() (map[string][]Resolution, error) {
	sources := [...]stockAliasRulepackSource{
		{name: "company", data: stockCompanyAliasRulepackJSON},
		{name: "product", data: stockProductAliasRulepackJSON},
	}

	index := make(map[string][]Resolution)
	symbolSources := make(map[string]string)

	for _, source := range sources {
		rulepack, err := decodeStockAliasRulepack(source)
		if err != nil {
			return nil, fmt.Errorf("load %s stock alias rulepack: %w", source.name, err)
		}

		for ruleIndex, rule := range rulepack.Rules {
			resolution, err := validateStockAliasRule(rule)
			if err != nil {
				return nil, fmt.Errorf("validate %s stock alias rule %d: %w", source.name, ruleIndex, err)
			}

			if previousSource, exists := symbolSources[resolution.Symbol]; exists {
				return nil, fmt.Errorf(
					"%s stock alias rule %d duplicates symbol %s from %s rulepack",
					source.name,
					ruleIndex,
					resolution.Symbol,
					previousSource,
				)
			}

			symbolSources[resolution.Symbol] = source.name

			inputs := rule.Aliases
			if normalizeStockName(rule.Name) != normalizeStockName(resolution.Symbol) {
				inputs = make([]string, 1, len(rule.Aliases)+1)
				inputs[0] = rule.Name
				inputs = append(inputs, rule.Aliases...)
			}

			for _, rawAlias := range inputs {
				alias := normalizeStockName(rawAlias)
				if alias == "" {
					return nil, fmt.Errorf("%s stock alias rule %d has an empty alias", source.name, ruleIndex)
				}

				if slices.ContainsFunc(index[alias], func(candidate Resolution) bool {
					return candidate.Symbol == resolution.Symbol && candidate.Market == resolution.Market
				}) {
					return nil, fmt.Errorf(
						"%s stock alias rule %d duplicates alias %q for %s",
						source.name,
						ruleIndex,
						rawAlias,
						resolution.Symbol,
					)
				}

				index[alias] = append(index[alias], resolution)
			}
		}
	}

	for alias := range index {
		sortResolutions(index[alias])
	}

	return index, nil
}

func decodeStockAliasRulepack(source stockAliasRulepackSource) (stockAliasRulepack, error) {
	var rulepack stockAliasRulepack

	if err := jsonv2.Unmarshal(source.data, &rulepack, jsonv2.RejectUnknownMembers(true)); err != nil {
		return stockAliasRulepack{}, fmt.Errorf("decode %s stock alias rulepack: %w", source.name, err)
	}

	if rulepack.SchemaVersion != stockAliasRulepackSchemaVersion {
		return stockAliasRulepack{}, fmt.Errorf(
			"unsupported %s stock alias rulepack schema %d",
			source.name,
			rulepack.SchemaVersion,
		)
	}

	if len(rulepack.Rules) == 0 {
		return stockAliasRulepack{}, fmt.Errorf("%s stock alias rulepack has no rules", source.name)
	}

	return rulepack, nil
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

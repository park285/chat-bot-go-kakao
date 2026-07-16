package app

import (
	"errors"
	"fmt"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type webSearchBuildResult struct {
	researcher *websearch.Pipeline
}

func buildWebSearchResearcher(in *botBuildInput, client *cliproxy.Client, guard *promptguard.Guard) (webSearchBuildResult, error) {
	mode := strings.TrimSpace(in.Cfg.WebSearchMode)
	if mode == "" || mode == config.WebSearchModeDisabled {
		return webSearchBuildResult{}, nil
	}

	if mode != config.WebSearchModeSelectiveIsolated {
		return webSearchBuildResult{}, errors.New("build web search researcher: unsupported mode")
	}

	if client == nil || !client.SupportsIsolatedWebSearch() {
		return webSearchBuildResult{}, errors.New("build web search researcher: provider lacks isolated web search with strict schema")
	}

	promptStore, err := resolveWebSearchPromptStore(in)
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	prompts, err := loadWebSearchPrompts(promptStore)
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	decisionSchema, researchSchema, err := loadWebSearchSchemas(in.Cfg.ResponseSchemaDir)
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	pipeline, err := websearch.NewPipeline(websearch.Config{
		Generator:         client,
		Guard:             guard,
		Metrics:           in.Metrics,
		Model:             in.Cfg.CLIProxyModel,
		DecisionInvariant: prompts.decisionInvariant,
		DecisionDeveloper: prompts.decisionDeveloper,
		DecisionSchema:    decisionSchema,
		DecisionTimeout:   in.Cfg.WebSearchDecisionTimeout,
		Invariant:         prompts.researchInvariant,
		Developer:         prompts.researchDeveloper,
		Schema:            researchSchema,
		Timeout:           in.Cfg.WebSearchResearchTimeout,
	})
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	return webSearchBuildResult{researcher: pipeline}, nil
}

type webSearchPrompts struct {
	decisionInvariant string
	decisionDeveloper string
	researchInvariant string
	researchDeveloper string
}

func resolveWebSearchPromptStore(in *botBuildInput) (*prompt.Store, error) {
	promptStore := in.PromptStore
	if promptStore == nil {
		var err error

		promptStore, err = prompt.NewStoreFromPath(in.Cfg.PromptsPath)
		if err != nil {
			return nil, fmt.Errorf("load prompts: %w", err)
		}
	}

	if err := promptStore.RequireStatic(
		"web_search.decision.system",
		"web_search.decision.developer",
		"web_search.research.system",
		"web_search.research.developer",
	); err != nil {
		return nil, fmt.Errorf("require prompts: %w", err)
	}

	return promptStore, nil
}

func loadWebSearchPrompts(store *prompt.Store) (webSearchPrompts, error) {
	loaded := webSearchPrompts{}
	targets := []struct {
		key   string
		label string
		dst   *string
	}{
		{key: "web_search.decision.system", label: "decision invariant", dst: &loaded.decisionInvariant},
		{key: "web_search.decision.developer", label: "decision developer prompt", dst: &loaded.decisionDeveloper},
		{key: "web_search.research.system", label: "researcher invariant", dst: &loaded.researchInvariant},
		{key: "web_search.research.developer", label: "researcher developer prompt", dst: &loaded.researchDeveloper},
	}

	for _, target := range targets {
		value, err := store.Static(target.key)
		if err != nil {
			return webSearchPrompts{}, fmt.Errorf("%s: %w", target.label, err)
		}

		*target.dst = value
	}

	return loaded, nil
}

func loadWebSearchSchemas(dir string) (map[string]any, map[string]any, error) {
	schemas, err := prompt.NewSchemaStoreFromDir(dir)
	if err != nil {
		return nil, nil, fmt.Errorf("schema store: %w", err)
	}

	decisionSchema, err := schemas.Load("web_search_decision")
	if err != nil {
		return nil, nil, fmt.Errorf("decision schema: %w", err)
	}

	researchSchema, err := schemas.Load("web_search_research")
	if err != nil {
		return nil, nil, fmt.Errorf("research schema: %w", err)
	}

	return decisionSchema, researchSchema, nil
}

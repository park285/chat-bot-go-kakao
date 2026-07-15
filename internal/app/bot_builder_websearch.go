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

	promptStore := in.PromptStore
	if promptStore == nil {
		var err error
		promptStore, err = prompt.NewStoreFromPath(in.Cfg.PromptsPath)
		if err != nil {
			return webSearchBuildResult{}, fmt.Errorf("build web search researcher: load prompts: %w", err)
		}
	}

	if err := promptStore.RequireStatic(
		"web_search.decision.system",
		"web_search.decision.developer",
		"web_search.research.system",
		"web_search.research.developer",
	); err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	decisionInvariant, err := promptStore.Static("web_search.decision.system")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search decision invariant: %w", err)
	}
	decisionDeveloper, err := promptStore.Static("web_search.decision.developer")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search decision developer prompt: %w", err)
	}
	researchInvariant, err := promptStore.Static("web_search.research.system")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher invariant: %w", err)
	}
	researchDeveloper, err := promptStore.Static("web_search.research.developer")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher developer prompt: %w", err)
	}

	schemas, err := prompt.NewSchemaStoreFromDir(in.Cfg.ResponseSchemaDir)
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search schema store: %w", err)
	}
	decisionSchema, err := schemas.Load("web_search_decision")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search decision schema: %w", err)
	}
	researchSchema, err := schemas.Load("web_search_research")
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search research schema: %w", err)
	}

	pipeline, err := websearch.NewPipeline(websearch.Config{
		Generator:         client,
		Guard:             guard,
		Metrics:           in.Metrics,
		Model:             in.Cfg.CLIProxyModel,
		DecisionInvariant: decisionInvariant,
		DecisionDeveloper: decisionDeveloper,
		DecisionSchema:    decisionSchema,
		DecisionTimeout:   in.Cfg.WebSearchDecisionTimeout,
		Invariant:         researchInvariant,
		Developer:         researchDeveloper,
		Schema:            researchSchema,
		Timeout:           in.Cfg.WebSearchResearchTimeout,
	})
	if err != nil {
		return webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
	}

	return webSearchBuildResult{researcher: pipeline}, nil
}

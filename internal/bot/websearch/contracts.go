package websearch

import (
	"context"
	"errors"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const (
	SchemaVersion          = 1
	MaxQueries             = 3
	MaxSources             = 8
	MaxQueryRunes          = 160
	MaxTitleRunes          = 200
	MaxURLRunes            = 2048
	MaxExcerptRunes        = 2000
	MaxEncodedResultBytes  = 64 << 10
	DefaultResearchTimeout = 15 * time.Second
	MinResearchCallBudget  = time.Second
	MaxResearchInputRunes  = 4000
)

const (
	StatusSuccess          TerminalStatus = "success"
	StatusSkippedBudget    TerminalStatus = "skipped_budget"
	StatusCallError        TerminalStatus = "call_error"
	StatusOutputBlocked    TerminalStatus = "output_blocked"
	StatusInvalidOutput    TerminalStatus = "invalid_output"
	StatusGuardUnavailable TerminalStatus = "guard_unavailable"
	StatusUnsafeResult     TerminalStatus = "unsafe_result"
	StatusNoSafeSources    TerminalStatus = "no_safe_sources"
)

var (
	ErrInsufficientBudget = errors.New("web search research budget is insufficient")
	ErrInvalidRequest     = errors.New("web search research request is invalid")
	ErrResearchCall       = errors.New("web search research call failed")
	ErrOutputBlocked      = errors.New("web search research output blocked")
	ErrInvalidOutput      = errors.New("web search research output is invalid")
	ErrGuardUnavailable   = errors.New("web search guard unavailable")
	ErrUnsafeResult       = errors.New("web search research result rejected")
	ErrNoSafeSources      = errors.New("web search research has no safe sources")
)

type ResearchResult struct {
	SchemaVersion int              `json:"schema_version"`
	Queries       []string         `json:"queries"`
	Sources       []ResearchSource `json:"sources"`
}

type ResearchSource struct {
	Title   string `json:"title"`
	URL     string `json:"url"`
	Excerpt string `json:"excerpt"`
}

type SynthesisResearchResult struct {
	SchemaVersion int               `json:"schema_version"`
	Queries       []string          `json:"queries"`
	Sources       []SynthesisSource `json:"sources"`
}

type SynthesisSource struct {
	Title   string `json:"title"`
	Excerpt string `json:"excerpt"`
}

type TerminalStatus string

type Observation struct {
	Status          TerminalStatus
	Called          bool
	Duration        time.Duration
	AcceptedSources int
	RejectedSources int
}

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type Guard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type Metrics interface {
	ObserveWebSearchResearch(observation Observation)
}

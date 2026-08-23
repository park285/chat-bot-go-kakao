//nolint:nilnil // 법령 test double은 결과 부재를 nil 포인터로 표현하는 계약을 파일 전반에서 공유한다.
package law

import (
	"context"
	"errors"
	"strings"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

type testLawGenerator struct {
	mu sync.Mutex

	calls   int
	reply   string
	usage   cliproxy.TokenUsage
	model   string
	err     error
	input   cliproxy.CompletionRequest
	replies []string
	usages  []cliproxy.TokenUsage
	models  []string
	errs    []error
	inputs  []cliproxy.CompletionRequest

	ctxErr      error
	hasDeadline bool
	deadline    time.Time
	started     chan struct{}
	unblock     chan struct{}
	blockOnce   sync.Once
}

func (g *testLawGenerator) Complete(ctx context.Context, input *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	copied := cloneLawCompletionRequest(input)
	deadline, hasDeadline := ctx.Deadline()

	g.mu.Lock()

	g.calls++

	call := g.calls

	g.ctxErr = ctx.Err()
	g.hasDeadline = hasDeadline
	g.deadline = deadline
	g.input = copied
	g.inputs = append(g.inputs, copied)

	reply := g.reply
	usage := g.usage
	model := g.model
	err := g.err

	if len(g.errs) >= call {
		err = g.errs[call-1]
	}

	if len(g.replies) >= call {
		reply = g.replies[call-1]
	}

	if len(g.usages) >= call {
		usage = g.usages[call-1]
	}

	if len(g.models) >= call {
		model = g.models[call-1]
	}

	shouldBlock := false

	if g.started != nil && g.unblock != nil {
		g.blockOnce.Do(func() { shouldBlock = true })
	}

	g.mu.Unlock()

	if shouldBlock {
		g.started <- struct{}{}

		<-g.unblock
	}

	if err != nil {
		return cliproxy.CompletionResult{}, err
	}

	return cliproxy.CompletionResult{Text: reply, Usage: usage, Model: model}, nil
}

func cloneLawCompletionRequest(input *cliproxy.CompletionRequest) cliproxy.CompletionRequest {
	if input == nil {
		return cliproxy.CompletionRequest{}
	}

	copied := cliproxy.CompletionRequest{
		Messages:        append([]cliproxy.Message(nil), input.Messages...),
		CacheKey:        input.CacheKey,
		AllowWebSearch:  input.AllowWebSearch,
		ReasoningEffort: input.ReasoningEffort,
		Model:           input.Model,
		Temperature:     input.Temperature,
	}
	if input.ResponseFormat != nil {
		copied.ResponseFormat = &cliproxy.ResponseFormat{
			Name:   input.ResponseFormat.Name,
			Strict: input.ResponseFormat.Strict,
			Schema: input.ResponseFormat.Schema,
		}
	}

	return copied
}

type testLawClient struct {
	context string
	err     error
	queries []string
}

func (s *testLawClient) Search(_ context.Context, query string) ([]beopmang.SearchResult, error) {
	s.queries = append(s.queries, query)
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.SearchResult{{LawID: testLawID, LawName: "민법"}}, nil
}

func (s *testLawClient) GetLaw(_ context.Context, _ beopmang.GetLawOptions) ([]beopmang.Article, error) {
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.Article{{LawID: testLawID, LawName: "민법", Label: testLawArticle750, FullText: s.context}}, nil
}

func (s *testLawClient) SearchCases(context.Context, beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	if s.err != nil {
		return nil, s.err
	}

	return nil, nil
}

func (s *testLawClient) GetCase(context.Context, string) (*beopmang.CaseDetail, error) {
	if s.err != nil {
		return nil, s.err
	}

	return nil, nil
}

func (s *testLawClient) Overview(context.Context, beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	if s.err != nil {
		return nil, s.err
	}

	return nil, nil
}

type deadlineAwareLawClient struct {
	hasDeadline bool
	deadline    time.Time
}

func (c *deadlineAwareLawClient) Search(ctx context.Context, _ string) ([]beopmang.SearchResult, error) {
	c.deadline, c.hasDeadline = ctx.Deadline()
	return []beopmang.SearchResult{{LawID: testLawID, LawName: "민법"}}, nil
}

func (c *deadlineAwareLawClient) GetLaw(ctx context.Context, _ beopmang.GetLawOptions) ([]beopmang.Article, error) {
	if !c.hasDeadline {
		c.deadline, c.hasDeadline = ctx.Deadline()
	}

	return []beopmang.Article{{LawID: testLawID, LawName: "민법", Label: testLawArticle750, FullText: testLawArticleFull}}, nil
}

func (c *deadlineAwareLawClient) SearchCases(context.Context, beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	return nil, nil
}

func (c *deadlineAwareLawClient) GetCase(context.Context, string) (*beopmang.CaseDetail, error) {
	return nil, nil
}

func (c *deadlineAwareLawClient) Overview(context.Context, beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	return nil, nil
}

type delayedLookupLawClient struct {
	delay time.Duration
}

func (c *delayedLookupLawClient) Search(context.Context, string) ([]beopmang.SearchResult, error) {
	return []beopmang.SearchResult{{LawID: testLawID, LawName: "민법"}}, nil
}

func (c *delayedLookupLawClient) GetLaw(context.Context, beopmang.GetLawOptions) ([]beopmang.Article, error) {
	time.Sleep(c.delay)

	return []beopmang.Article{{LawID: testLawID, LawName: "민법", Label: testLawArticle750, FullText: testLawArticleFull}}, nil
}

func (c *delayedLookupLawClient) SearchCases(context.Context, beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	return nil, nil
}

func (c *delayedLookupLawClient) GetCase(context.Context, string) (*beopmang.CaseDetail, error) {
	return nil, nil
}

func (c *delayedLookupLawClient) Overview(context.Context, beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	return nil, nil
}

type allowLawGuard struct{}

func (allowLawGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type failingLawGuard struct{}

func (failingLawGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{}, errors.New("guard failed")
}

type guardCall struct {
	input  string
	source string
}

type recordingGuard struct {
	calls []guardCall
}

func (g *recordingGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.calls = append(g.calls, guardCall{input: req.Text, source: string(req.Source)})

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type sequenceGuard struct {
	calls   []guardCall
	results []error
}

type keywordLawGuard struct {
	keyword  string
	decision promptguard.Decision
	requests []promptguard.CheckRequest
}

func (g *keywordLawGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.requests = append(g.requests, req)
	if !strings.Contains(req.Text, g.keyword) {
		return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
	}

	decision := g.decision
	if decision == "" {
		decision = promptguard.DecisionBlock
	}

	return promptguard.Evaluation{Decision: decision}, &promptguard.BlockedError{Decision: decision}
}

func (g *sequenceGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.calls = append(g.calls, guardCall{input: req.Text, source: string(req.Source)})
	if len(g.results) == 0 {
		return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
	}

	result := g.results[0]

	g.results = g.results[1:]

	return promptguard.Evaluation{}, result
}

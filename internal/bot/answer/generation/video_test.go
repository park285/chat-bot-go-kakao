package generation

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

var errVideoBudget = errors.New("media exceeds available context")

type videoBudgetGenerator struct {
	groundingRequestGenerator

	countErr error
}

func (*videoBudgetGenerator) SupportsVideoInput() bool { return true }
func (g *videoBudgetGenerator) CountInputTokens(context.Context, *cliproxy.CompletionRequest) (int, error) {
	return 10000, g.countErr
}

type videoBudgetSessions struct{ groundingRequestSessions }

func (*videoBudgetSessions) CompactBeforeGeneration(_ context.Context, _, _, _, _ string, tokens int, requireBudget bool) (bool, error) {
	if requireBudget && tokens >= 10000 {
		return false, errVideoBudget
	}

	return false, nil
}

func TestVideoCannotSkipFailedOrOverBudgetPreflight(t *testing.T) {
	t.Parallel()

	for _, countErr := range []error{nil, cliproxy.ErrInputTokenCountUnsupported} {
		t.Run(map[bool]string{true: "counter unsupported", false: "media over budget"}[countErr != nil], func(t *testing.T) {
			t.Parallel()

			generator := &videoBudgetGenerator{countErr: countErr}
			engine := Engine{Deps: contracts.Deps{Runtime: &groundingRequestRuntime{}, Sessions: &videoBudgetSessions{}, Generator: generator, NativeWebSearchEnabled: true}}
			question := "https://youtu.be/J-uSa6gguww 이 영상 전체를 요약해줘"
			messages := []cliproxy.Message{{Role: cliproxy.MessageRoleSystem, Content: "Trusted generation instructions."}, {Role: cliproxy.MessageRoleUser, Content: question}}
			_, err := engine.GenerateAsk(t.Context(), &types.MessageContext{}, question, messages)
			want := errVideoBudget

			if countErr != nil {
				want = countErr
			}

			if !errors.Is(err, want) || generator.completeCalls != 0 || generator.streamCalls != 0 {
				t.Fatalf("video generated without budget: error=%v complete=%d stream=%d", err, generator.completeCalls, generator.streamCalls)
			}
		})
	}
}

func TestVideoPromiseCannotTriggerAnotherPaidGeneration(t *testing.T) {
	t.Parallel()

	generator := &groundingRequestGenerator{}
	engine := Engine{Deps: contracts.Deps{Generator: generator}}
	_, err := engine.CorrectPromiseOnly(t.Context(), &cliproxy.CompletionRequest{InputVideoURLs: []string{"https://www.youtube.com/watch?v=J-uSa6gguww"}}, cliproxy.CompletionResult{Text: "확인해 볼게요."})

	if !errors.Is(err, ErrPromiseOnlyAnswer) || generator.completeCalls != 0 {
		t.Fatalf("video promise correction: %v calls=%d", err, generator.completeCalls)
	}
}

func TestUnsupportedGeneratorDoesNotDowngradeVideoToText(t *testing.T) {
	t.Parallel()

	generator := &groundingRequestGenerator{}
	engine := Engine{Deps: contracts.Deps{Runtime: &groundingRequestRuntime{}, Sessions: &groundingRequestSessions{}, Generator: generator}}
	_, err := engine.GenerateAsk(t.Context(), &types.MessageContext{}, "https://youtu.be/J-uSa6gguww 요약", groundingTestMessages())

	if !errors.Is(err, cliproxy.ErrVideoInputUnsupported) || generator.completeCalls != 0 || len(generator.counted) != 0 {
		t.Fatalf("unsupported native video was processed as text: %v calls=%d", err, generator.completeCalls)
	}
}

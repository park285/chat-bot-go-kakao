package answer

import (
	"context"
	"encoding/base64"
	"net/url"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestValidateLateAskOutputDefersOnlyStrictStructuredEnvelope(t *testing.T) {
	t.Parallel()

	protection, err := generationprotect.NewFromInstructionTexts(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	field := nestedEncodedSafeText()
	envelope := strictAnswerEnvelope(field)
	require.Error(t, validateLateAskOutput(protection, envelope, nil))
	require.Error(t, validateLateAskOutput(protection, envelope, &cliproxy.ResponseFormat{}))
	require.NoError(t, validateLateAskOutput(protection, envelope, &cliproxy.ResponseFormat{Strict: true}))
	require.NoError(t, protection.ValidateDecodedStructuredText(field))
}

func TestAskCompletionDefersStrictStructuredEnvelopeForStreamingAndNonStreaming(t *testing.T) {
	t.Parallel()

	protection, err := generationprotect.NewFromInstructionTexts(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	output := strictAnswerEnvelope(nestedEncodedSafeText())
	req := &cliproxy.CompletionRequest{ResponseFormat: &cliproxy.ResponseFormat{Strict: true}}

	for name, complete := range map[string]func(context.Context, *messageContext, *cliproxy.CompletionRequest, generationprotect.GenerationProtection) (cliproxy.CompletionResult, error){
		"non_streaming": func(ctx context.Context, meta *messageContext, request *cliproxy.CompletionRequest, bound generationprotect.GenerationProtection) (cliproxy.CompletionResult, error) {
			generator := &stubGenerator{result: cliproxy.CompletionResult{Text: output, Usage: cliproxy.TokenUsage{InputTokens: 1}}}
			controller := Controller{Deps: Deps{Generator: generator, Metrics: &stubMetrics{}}}

			return controller.completeAskRequest(ctx, meta, request, bound)
		},
		"streaming": func(ctx context.Context, meta *messageContext, request *cliproxy.CompletionRequest, bound generationprotect.GenerationProtection) (cliproxy.CompletionResult, error) {
			generator := &stubGenerator{result: cliproxy.CompletionResult{Text: output, Usage: cliproxy.TokenUsage{InputTokens: 1}}}
			controller := Controller{Deps: Deps{
				Runtime: &stubRuntime{}, StreamGen: generator,
				Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
				StreamNotifyFirstDelay: time.Hour, StreamNotifySecondDelay: 2 * time.Hour,
			}}

			return controller.completeStreamingAskRequest(ctx, meta, request, bound)
		},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			result, completeErr := complete(t.Context(), testMeta(), req, protection)
			require.NoError(t, completeErr)
			require.Equal(t, output, result.Text)
		})
	}
}

func nestedEncodedSafeText() string {
	escaped := url.PathEscape("ordinary safe text")
	inner := base64.StdEncoding.EncodeToString([]byte(escaped))

	return base64.StdEncoding.EncodeToString([]byte(inner))
}

func strictAnswerEnvelope(answerBody string) string {
	return `{"response_mode":"answer","answer_body":"` + answerBody +
		`","artifact":null,"search_status":"not_applicable","related_concepts":[],"sources":[]}`
}

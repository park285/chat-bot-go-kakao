package pipeline

import (
	"encoding/base64"
	"net/url"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestValidateLateAskOutputDefersOnlyStrictStructuredEnvelope(t *testing.T) {
	t.Parallel()

	protection, err := types.NewGenerationProtectionFromInstructions(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	field := nestedEncodedSafeText()
	envelope := strictAnswerEnvelope(field)
	require.Error(t, generation.ValidateLateOutput(protection, envelope, nil))
	require.Error(t, generation.ValidateLateOutput(protection, envelope, &cliproxy.ResponseFormat{}))
	require.NoError(t, generation.ValidateLateOutput(protection, envelope, &cliproxy.ResponseFormat{Strict: true}))
	require.NoError(t, protection.ValidateDecodedStructuredText(field))
}

func TestAskCompletionDefersStrictStructuredEnvelopeForStreamingAndNonStreaming(t *testing.T) {
	t.Parallel()

	protection, err := types.NewGenerationProtectionFromInstructions(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	output := strictAnswerEnvelope(nestedEncodedSafeText())
	req := &cliproxy.CompletionRequest{ResponseFormat: &cliproxy.ResponseFormat{Strict: true}}

	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: output, Usage: cliproxy.TokenUsage{InputTokens: 1}}}
	controller := Controller{Deps: contracts.Deps{Generator: generator, Metrics: &stubMetrics{}}}

	result, completeErr := (generation.Engine{Deps: controller.Deps}).Complete(t.Context(), testMeta(), req, protection)
	require.NoError(t, completeErr)
	require.Equal(t, output, result.Text)
}

func nestedEncodedSafeText() string {
	escaped := url.PathEscape("ordinary safe text")
	inner := base64.StdEncoding.EncodeToString([]byte(escaped))

	return base64.StdEncoding.EncodeToString([]byte(inner))
}

func strictAnswerEnvelope(answerBody string) string {
	return `{"response_mode":"answer","answer_body":"` + answerBody +
		`","artifact":null,"sources":[]}`
}

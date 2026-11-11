package answer

import (
	"encoding/base64"
	"net/url"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestValidateLateAskOutputDefersOnlyStrictStructuredEnvelope(t *testing.T) {
	t.Parallel()

	protection, err := prompt.NewGenerationProtectionFromInstructions(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	field := nestedEncodedSafeText()
	envelope := strictAnswerEnvelope(field)
	require.Error(t, validateLateOutput(protection, envelope, nil))
	require.Error(t, validateLateOutput(protection, envelope, &ai.ResponseFormat{}))
	require.NoError(t, validateLateOutput(protection, envelope, &ai.ResponseFormat{Strict: true}))
	require.NoError(t, protection.ValidateDecodedStructuredText(field))
}

func TestAskCompletionDefersStrictStructuredEnvelopeForStreamingAndNonStreaming(t *testing.T) {
	t.Parallel()

	protection, err := prompt.NewGenerationProtectionFromInstructions(strings.Repeat("canonical instruction token ", 12))
	require.NoError(t, err)

	output := strictAnswerEnvelope(nestedEncodedSafeText())
	req := &ai.CompletionRequest{ResponseFormat: &ai.ResponseFormat{Strict: true}}

	generator := &stubGenerator{result: ai.CompletionResult{Text: output, Usage: ai.TokenUsage{InputTokens: 1}}}
	controller := Controller{Deps: Deps{Generator: generator, Metrics: &stubMetrics{}}}

	result, completeErr := (GenerationEngine{Deps: controller.Deps}).Complete(t.Context(), testMeta(), parse.CommandAsk, req, protection, CompletionSteps{
		ValidateLateOutput: true, CorrectPromiseOnly: true, FillInputTokens: true,
	})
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

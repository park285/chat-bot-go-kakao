package answer

import (
	"encoding/base64"
	"net/url"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestAskCompletionDefersStrictStructuredEnvelopeForStreamingAndNonStreaming(t *testing.T) {
	t.Parallel()

	output := strictAnswerEnvelope(nestedEncodedSafeText())
	req := &ai.CompletionRequest{ResponseFormat: &ai.ResponseFormat{Strict: true}}

	generator := &stubGenerator{result: ai.CompletionResult{Text: output, Usage: ai.TokenUsage{InputTokens: 1}}}
	controller := Controller{Deps: Deps{Logger: testLogger(), Generator: generator, Metrics: &stubMetrics{}}}

	result, completeErr := (GenerationEngine{Deps: controller.Deps}).Complete(t.Context(), testMeta(), parse.CommandAsk, req, CompletionSteps{
		CorrectPromiseOnly: true, FillInputTokens: true,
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

package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestServiceStructuredOutputDepsPreserveOptions(t *testing.T) {
	botSchema := map[string]any{"bot": true}
	lawSchema := map[string]any{"law": true}
	simSchema := map[string]any{"sim": true}

	opts := &Options{StructuredOutputOptions: StructuredOutputOptions{
		StructuredOutputsEnabled:  true,
		StructuredOutputSchema:    botSchema,
		StructuredOutputLawSchema: lawSchema,
		StructuredOutputSimSchema: simSchema,
	}}

	got := newServiceFeatureDeps(opts)

	require.True(t, got.structuredOutput.enabled)
	require.Equal(t, botSchema, got.structuredOutput.schema)
	require.Equal(t, lawSchema, got.structuredOutput.lawSchema)
	require.Equal(t, simSchema, got.structuredOutput.simSchema)
}

func TestPrepareQuestionAnswerOutputBuildsSanitizedArtifact(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"HTML 파일로 만들어줘",
		parse.CommandAsk,
		"gpt-test",
		`{"response_mode":"artifact","answer_body":"요청하신 HTML 파일입니다.","artifact":{"format":"html","file_name":"report.html","language":"","content":"<h1>보고서</h1><script>alert(1)</script>"},"search_status":"not_applicable","related_concepts":[],"sources":[]}`,
	)
	require.NoError(t, err)
	require.NotNil(t, output.Artifact)
	require.Equal(t, "report.html", output.Artifact.FileName)
	require.Equal(t, "text/html", output.Artifact.ContentType)
	require.Contains(t, string(output.Artifact.Content), "<h1>보고서</h1>")
	require.NotContains(t, string(output.Artifact.Content), "alert(1)")
}

func TestPrepareQuestionAnswerOutputRejectsInvalidArtifact(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	_, err := prepareQuestionAnswerOutput(svc,
		&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"파일로 만들어줘",
		parse.CommandAsk,
		"gpt-test",
		`{"response_mode":"artifact","answer_body":"파일입니다.","artifact":{"format":"code","file_name":"malware.exe","language":"go","content":"package main"},"search_status":"not_applicable","related_concepts":[],"sources":[]}`,
	)
	require.ErrorContains(t, err, "extension")
}

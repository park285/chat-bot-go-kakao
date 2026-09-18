package bot

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestServiceStructuredOutputDepsPreserveOptions(t *testing.T) {
	botSchema := map[string]any{"bot": true}
	lawSchema := map[string]any{"law": true}
	simSchema := map[string]any{"sim": true}

	opts := &Options{
		StructuredOutputsEnabled:  true,
		StructuredOutputSchema:    botSchema,
		StructuredOutputLawSchema: lawSchema,
		StructuredOutputSimSchema: simSchema,
	}

	got := newServicePromptDeps(opts)

	require.True(t, got.structuredOutput.enabled)
	require.Equal(t, botSchema, got.structuredOutput.schema)
	require.Equal(t, lawSchema, got.structuredOutput.lawSchema)
	require.Equal(t, simSchema, got.structuredOutput.simSchema)
}

func TestBotStructuredSchemaKeepsSearchStatusAsPlaceholder(t *testing.T) {
	t.Parallel()

	schema := testStructuredOutputSchemaByName(t, "bot")
	properties, ok := schema["properties"].(map[string]any)
	require.True(t, ok)

	searchStatus, ok := properties["search_status"].(map[string]any)
	require.True(t, ok)
	require.Equal(t, []any{"not_applicable"}, searchStatus["enum"])
	require.Contains(t, searchStatus["description"], "placeholder")

	sources, ok := properties["sources"].(map[string]any)
	require.True(t, ok)
	require.Contains(t, sources["description"], "Untrusted citation candidates")
}

func TestBotStructuredSchemaArtifactContractsAreRuntimeSupported(t *testing.T) {
	t.Parallel()

	schema := testStructuredOutputSchemaByName(t, "bot")
	properties := testutil.AssertType[map[string]any](t, "properties", schema["properties"])

	artifactProperty := testutil.AssertType[map[string]any](t, "artifactProperty", properties["artifact"])

	artifactOptions := testutil.AssertType[[]any](t, "artifactOptions", artifactProperty["anyOf"])

	artifactSchema := testutil.AssertType[map[string]any](t, "artifactSchema", artifactOptions[0])

	artifactProperties := testutil.AssertType[map[string]any](t, "artifactProperties", artifactSchema["properties"])

	formatSchema := testutil.AssertType[map[string]any](t, "formatSchema", artifactProperties["format"])

	formatEnum := testutil.AssertType[[]any](t, "format enum", formatSchema["enum"])

	for _, rawFormat := range formatEnum {
		format := artifact.Format(testutil.AssertType[string](t, "format enum entry", rawFormat))
		request := artifact.Request{Format: format, FileName: "artifact.wrong", Content: "source"}

		if format == artifact.FormatCode {
			request.Language = "markdown"
		}

		prepared, err := artifact.Prepare(request)
		require.NoError(t, err)
		require.Equal(t, format, prepared.Format)
	}

	languageSchema := testutil.AssertType[map[string]any](t, "languageSchema", artifactProperties["language"])

	languageEnum := testutil.AssertType[[]any](t, "language enum", languageSchema["enum"])

	for _, rawLanguage := range languageEnum {
		language := testutil.AssertType[string](t, "language", rawLanguage)

		if language == "" {
			continue
		}

		prepared, err := artifact.Prepare(artifact.Request{
			Format:   artifact.FormatCode,
			FileName: "source.wrong",
			Language: language,
			Content:  "source",
		})
		require.NoError(t, err)
		require.Equal(t, artifact.FormatCode, prepared.Format)
	}
}

func TestAskImageUsesStrictBotStructuredOutputs(t *testing.T) {
	t.Parallel()

	botSchema := map[string]any{"type": "object"}
	svc := &Service{
		structuredOutput: serviceStructuredOutputDeps{
			enabled: true,
			schema:  botSchema,
		},
	}

	require.True(t, svc.shouldUseStructuredOutputs(parse.CommandAskImage))

	format := svc.structuredResponseFormat(parse.CommandAskImage)
	require.NotNil(t, format)
	assert.Equal(t, structuredBotResponseFormatName, format.Name)
	assert.True(t, format.Strict)
	assert.Equal(t, botSchema, format.Schema)
}

func TestPrepareQuestionAnswerOutputBuildsAskImageArtifact(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"이 이미지 풀이를 코드 파일로 만들어줘",
		parse.CommandAskImage,
		"gpt-test",
		cliproxy.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 코드 파일입니다.","artifact":{"format":"code","file_name":"solution.go","language":"go","content":"package main"},"search_status":"not_applicable","sources":[]}`},
	)
	require.NoError(t, err)
	require.NotNil(t, output.Artifact)
	assert.Equal(t, "solution.go", output.Artifact.FileName)
	assert.Equal(t, "text/x-go", output.Artifact.ContentType)
	assert.Equal(t, "요청하신 코드 파일입니다.", output.StorageText)
}

func TestPrepareQuestionAnswerOutputKeepsAskImageAnswerAsText(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"이 이미지가 무엇인지 설명해줘",
		parse.CommandAskImage,
		"gpt-test",
		cliproxy.CompletionResult{Text: `{"response_mode":"answer","answer_body":"이미지 설명입니다.","artifact":null,"search_status":"not_applicable","sources":[]}`},
	)
	require.NoError(t, err)
	assert.Nil(t, output.Artifact)
	assert.Equal(t, "이미지 설명입니다.", output.StorageText)
	assert.Contains(t, output.ReplyText, "이미지 설명입니다.")
}

func TestPrepareQuestionAnswerOutputBuildsSanitizedArtifact(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"HTML 파일로 만들어줘",
		parse.CommandAsk,
		"gpt-test",
		cliproxy.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 HTML 파일입니다.","artifact":{"format":"html","file_name":"report.html","language":"","content":"<h1>보고서</h1><script>alert(1)</script>"},"search_status":"not_applicable","sources":[]}`},
	)
	require.NoError(t, err)
	require.NotNil(t, output.Artifact)
	require.Equal(t, "report.html", output.Artifact.FileName)
	require.Equal(t, "text/html", output.Artifact.ContentType)
	require.Contains(t, string(output.Artifact.Content), "<h1>보고서</h1>")
	require.Contains(t, string(output.Artifact.Content), "<script>alert(1)</script>")
}

func TestPrepareQuestionAnswerOutputCanonicalizesMarkdownFileName(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"Markdown 파일로 만들어줘",
		parse.CommandAsk,
		"gpt-test",
		cliproxy.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 Markdown 파일입니다.","artifact":{"format":"code","file_name":"guide.markdown","language":"markdown","content":"# Guide"},"search_status":"not_applicable","sources":[]}`},
	)
	require.NoError(t, err)
	require.NotNil(t, output.Artifact)
	require.Equal(t, "guide.md", output.Artifact.FileName)
	require.Equal(t, "text/markdown", output.Artifact.ContentType)
}

func TestPrepareQuestionAnswerOutputCanonicalizesMismatchedCodeExtension(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"파일로 만들어줘",
		parse.CommandAsk,
		"gpt-test",
		cliproxy.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"파일입니다.","artifact":{"format":"code","file_name":"malware.exe","language":"go","content":"package main"},"search_status":"not_applicable","sources":[]}`},
	)
	require.NoError(t, err)
	require.NotNil(t, output.Artifact)
	require.Equal(t, "malware.go", output.Artifact.FileName)
	require.Equal(t, "text/x-go", output.Artifact.ContentType)
}

func TestPrepareQuestionAnswerOutputUsesObservedSearchMetadata(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	completion := cliproxy.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"보호대가 도움이 될 수 있습니다. ([MedlinePlus](https://example.com/wrist))","artifact":null,"search_status":"not_applicable","sources":[{"title":"모델 출처","url":"https://unverified.example/source"}]}`,
		WebSearchCalls: 1,
		Citations: cliproxy.CitationMetadata{{
			Title: "MedlinePlus Wrist guidance",
			URL:   "https://example.com/wrist",
		}},
	}

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"손목 보호대가 도움 될까?",
		parse.CommandAsk,
		"gpt-test",
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "보호대가 도움이 될 수 있습니다. ([1])\n\n출처\n1. [MedlinePlus Wrist guidance](https://example.com/wrist)\n\n웹에서 확인함 · 출처 1개", output.ReplyText)
	require.NotContains(t, output.ReplyText, "unverified.example")
}

func TestPrepareQuestionAnswerOutputReportsMissingObservedCitations(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	completion := cliproxy.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"검색했지만 확인 가능한 출처가 없습니다.","artifact":null,"search_status":"not_applicable","sources":[]}`,
		WebSearchCalls: 1,
	}

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"검색해줘",
		parse.CommandAsk,
		"gpt-test",
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "검색했지만 확인 가능한 출처가 없습니다.\n\n확인 가능한 웹 출처 없음", output.ReplyText)
}

func TestPrepareQuestionAnswerOutputUsesBoundedSourceFallback(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	completion := cliproxy.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"RFC 원문을 확인했습니다. (rfc-editor.org( https://www.rfc-editor.org/rfc/rfc9114 ))","artifact":null,"search_status":"not_applicable","sources":[{"title":"RFC 9114","url":"https://www.rfc-editor.org/rfc/rfc9114"},{"title":"안전하지 않은 후보","url":"http://example.com/source"}]}`,
		WebSearchCalls: 1,
	}

	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"HTTP/3 RFC를 확인해줘",
		parse.CommandAsk,
		"gpt-test",
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "RFC 원문을 확인했습니다. ([1])\n\n출처\n1. [RFC 9114](https://www.rfc-editor.org/rfc/rfc9114)\n\n웹에서 확인함 · 출처 1개", output.ReplyText)
	require.NotContains(t, output.ReplyText, "http://example.com")
}

func TestPrepareQuestionAnswerOutputRemovesUnobservedSourceCandidates(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	completion := cliproxy.CompletionResult{Text: `{"response_mode":"answer","answer_body":"검색 없는 답변입니다.","artifact":null,"search_status":"not_applicable","sources":[{"title":"임의 출처","url":"https://unverified.example/source"}]}`}
	output, err := prepareQuestionAnswerOutput(svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"안정된 사실 질문",
		parse.CommandAsk,
		"gpt-test",
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "검색 없는 답변입니다.", output.ReplyText)
}

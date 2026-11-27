package bot

import (
	"errors"
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestServiceStructuredOutputDepsPreserveOptions(t *testing.T) {
	botSchema := map[string]any{"bot": true}

	opts := &Options{
		StructuredOutputSchema: botSchema,
	}

	got := newServicePromptDeps(opts)

	require.Equal(t, botSchema, got.structuredOutput.schema)
}

func TestBotStructuredSchemaOmitsApplicationOwnedSearchStatus(t *testing.T) {
	t.Parallel()

	schema := testBotStructuredOutputSchema(t)
	properties, ok := schema["properties"].(map[string]any)
	require.True(t, ok)
	require.Contains(t, properties, "active_stance")
	require.Contains(t, schema["required"], "active_stance")
	require.NotContains(t, properties, "search_status")
	require.NotContains(t, schema["required"], "search_status")
	require.NotContains(t, properties, "input_video_urls")
	require.NotContains(t, schema["required"], "input_video_urls")

	sources, ok := properties["sources"].(map[string]any)
	require.True(t, ok)
	require.Contains(t, sources["description"], "Untrusted citation candidates")
}

func TestPrepareQuestionAnswerOutputNeverExposesActiveStance(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"나 배고파",
		parse.CommandAsk,
		ai.CompletionResult{Text: `{"active_stance":"내면의 차가운 조소","response_mode":"answer","answer_body":"허기쯤은 스스로 해결하게.","artifact":null,"sources":[]}`},
	)
	require.NoError(t, err)
	assert.NotContains(t, output.ReplyText, "내면의 차가운 조소")
	assert.NotContains(t, output.StorageText, "내면의 차가운 조소")
	assert.Contains(t, output.ReplyText, "허기쯤은 스스로 해결하게.")
	assert.Equal(t, "허기쯤은 스스로 해결하게.", output.StorageText)
}

func TestBotStructuredSchemaArtifactContractsAreRuntimeSupported(t *testing.T) {
	t.Parallel()

	schema := testBotStructuredOutputSchema(t)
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
			schema: botSchema,
		},
	}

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

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"이 이미지 풀이를 코드 파일로 만들어줘",
		parse.CommandAskImage,
		ai.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 코드 파일입니다.","artifact":{"format":"code","file_name":"solution.go","language":"go","content":"package main"},"sources":[]}`},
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

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"이 이미지가 무엇인지 설명해줘",
		parse.CommandAskImage,
		ai.CompletionResult{Text: `{"response_mode":"answer","answer_body":"이미지 설명입니다.","artifact":null,"sources":[]}`},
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

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"HTML 파일로 만들어줘",
		parse.CommandAsk,
		ai.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 HTML 파일입니다.","artifact":{"format":"html","file_name":"report.html","language":"","content":"<h1>보고서</h1><script>alert(1)</script>"},"sources":[]}`},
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

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"Markdown 파일로 만들어줘",
		parse.CommandAsk,
		ai.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"요청하신 Markdown 파일입니다.","artifact":{"format":"code","file_name":"guide.markdown","language":"markdown","content":"# Guide"},"sources":[]}`},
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

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"파일로 만들어줘",
		parse.CommandAsk,
		ai.CompletionResult{Text: `{"response_mode":"artifact","answer_body":"파일입니다.","artifact":{"format":"code","file_name":"malware.exe","language":"go","content":"package main"},"sources":[]}`},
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

	completion := ai.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"보호대가 도움이 될 수 있습니다. ([MedlinePlus](https://example.com/wrist))","artifact":null,"sources":[{"title":"모델 출처","url":"https://unverified.example/source"}]}`,
		WebSearchCalls: 1,
		Citations: ai.CitationMetadata{{
			Title: "MedlinePlus Wrist guidance",
			URL:   "https://example.com/wrist",
		}},
	}

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"손목 보호대가 도움 될까?",
		parse.CommandAsk,
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "보호대가 도움이 될 수 있습니다. ([1])\n\n출처: MedlinePlus Wrist guidance", output.ReplyText)
	require.NotContains(t, output.ReplyText, "unverified.example")
}

func TestPrepareQuestionAnswerOutputReportsMissingObservedCitations(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	completion := ai.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"검색했지만 확인 가능한 출처가 없습니다.","artifact":null,"sources":[]}`,
		WebSearchCalls: 1,
	}

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"검색해줘",
		parse.CommandAsk,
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
	completion := ai.CompletionResult{
		Text:           `{"response_mode":"answer","answer_body":"RFC 원문을 확인했습니다. (rfc-editor.org( https://www.rfc-editor.org/rfc/rfc9114 ))","artifact":null,"sources":[{"title":"RFC 9114","url":"https://www.rfc-editor.org/rfc/rfc9114"},{"title":"안전하지 않은 후보","url":"http://example.com/source"}]}`,
		WebSearchCalls: 1,
	}

	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"HTTP/3 RFC를 확인해줘",
		parse.CommandAsk,
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "RFC 원문을 확인했습니다. ([1])\n\n출처: RFC 9114", output.ReplyText)
	require.NotContains(t, output.ReplyText, "http://example.com")
}

func TestPrepareQuestionAnswerOutputRemovesUnobservedSourceCandidates(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

	completion := ai.CompletionResult{Text: `{"response_mode":"answer","answer_body":"검색 없는 답변입니다.","artifact":null,"sources":[{"title":"임의 출처","url":"https://unverified.example/source"}]}`}
	output, err := prepareQuestionAnswerOutput(t.Context(), svc,
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		"안정된 사실 질문",
		parse.CommandAsk,
		completion,
	)
	require.NoError(t, err)
	require.Equal(t, "검색 없는 답변입니다.", output.ReplyText)
}

func TestPrepareQuestionAnswerOutputPreservesUnavailableAcrossPresentationModes(t *testing.T) {
	t.Parallel()

	labels, err := botresponse.LoadLabelCatalogFromPath(filepath.Join("..", "..", "configs", "ui_labels.yml"))
	require.NoError(t, err)

	resolved, err := labels.Resolve("ko", "ko")
	require.NoError(t, err)

	unavailable := resolved.SearchStatus[string(botresponse.SearchStatusUnavailable)]
	require.NotEmpty(t, unavailable)

	for _, tc := range []struct {
		name     string
		prompt   string
		text     string
		artifact bool
	}{
		{
			name: "ordinary reply", prompt: "검색해서 알려줘",
			text: `{"response_mode":"answer","answer_body":"답변입니다.","sources":[{"title":"fabricated","url":"https://fabricated.example/"}]}`,
		},
		{
			name: "compact casual", prompt: "안녕",
			text: `{"response_mode":"answer","answer_body":"답변입니다.","sources":[{"title":"fabricated","url":"https://fabricated.example/"}]}`,
		},
		{
			name: "artifact", prompt: "검색해서 코드 파일로 만들어줘",
			text:     `{"response_mode":"artifact","answer_body":"답변입니다.","artifact":{"format":"code","file_name":"answer.go","language":"go","content":"package main"},"sources":[{"title":"fabricated","url":"https://fabricated.example/"}]}`,
			artifact: true,
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			opts := Options{}
			applyStructuredOutputTestOptions(t, &opts)

			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
			output, err := prepareQuestionAnswerOutput(t.Context(), svc,
				&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
				tc.prompt, parse.CommandAsk,
				ai.CompletionResult{
					Text: tc.text, WebSearchGroundingFailed: true, WebSearchCalls: 1,
					Citations: ai.CitationMetadata{{Title: "partial", URL: "https://partial.example/"}},
				},
			)
			require.NoError(t, err)
			require.Contains(t, output.ReplyText, unavailable)
			require.NotContains(t, output.ReplyText, "https://")
			require.NotContains(t, output.ReplyText, resolved.SearchStatus[string(botresponse.SearchStatusWebSearchNoResults)])
			require.Equal(t, "답변입니다.", output.StorageText)

			if tc.artifact {
				require.NotNil(t, output.Artifact)
				require.Equal(t, "answer.go", output.Artifact.FileName)
				require.Contains(t, string(output.Artifact.Content), "package main")
				require.NotContains(t, string(output.Artifact.Content), unavailable)
			} else {
				require.Nil(t, output.Artifact)
			}
		})
	}
}

type unavailableStatusErrorRenderer struct {
	err   error
	calls int
}

func (r *unavailableStatusErrorRenderer) Render(*botresponse.AssistantResponse, botresponse.RenderContext) (string, error) {
	r.calls++

	return "", r.err
}

func TestPrepareQuestionAnswerOutputDoesNotHideUnavailableOnRenderError(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name   string
		prompt string
		text   string
	}{
		{
			name: "ordinary reply", prompt: "검색해서 알려줘",
			text: `{"response_mode":"answer","answer_body":"답변입니다.","sources":[]}`,
		},
		{
			name: "compact casual", prompt: "안녕",
			text: `{"response_mode":"answer","answer_body":"답변입니다.","sources":[]}`,
		},
		{
			name: "artifact", prompt: "검색해서 코드 파일로 만들어줘",
			text: `{"response_mode":"artifact","answer_body":"답변입니다.","artifact":{"format":"code","file_name":"answer.go","language":"go","content":"package main"},"sources":[]}`,
		},
	} {
		for _, unavailable := range []bool{true, false} {
			name := tc.name

			if unavailable {
				name += "/unavailable"
			}

			t.Run(name, func(t *testing.T) {
				t.Parallel()

				opts := Options{}
				applyStructuredOutputTestOptions(t, &opts)

				renderErr := errors.New("render unavailable")
				renderer := &unavailableStatusErrorRenderer{err: renderErr}

				opts.StructuredOutputRenderer = renderer

				svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
				output, err := prepareQuestionAnswerOutput(t.Context(), svc,
					&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
					tc.prompt, parse.CommandAsk,
					ai.CompletionResult{Text: tc.text, WebSearchGroundingFailed: unavailable},
				)

				if unavailable {
					require.ErrorIs(t, err, renderErr)
					require.Empty(t, output.ReplyText)
					require.Empty(t, output.StorageText)
					require.Nil(t, output.Artifact)
					require.Equal(t, 1, renderer.calls)
				} else {
					require.NoError(t, err)
					require.Equal(t, "답변입니다.", output.ReplyText)
					require.Equal(t, "답변입니다.", output.StorageText)
				}
			})
		}
	}
}

func TestPrepareQuestionAnswerOutputPreservesNativeVideoAcrossPresentationModes(t *testing.T) {
	t.Parallel()

	const canonical = "https://www.youtube.com/watch?v=J-uSa6gguww"

	for _, mode := range []struct {
		name     string
		prompt   string
		text     string
		artifact bool
	}{
		{
			name: "ordinary", prompt: "영상을 설명해줘",
			text: `{"response_mode":"answer","answer_body":"영상 답변입니다.","sources":[{"title":"Invented","url":"https://fabricated.example/"}]}`,
		},
		{
			name: "compact casual", prompt: "안녕",
			text: `{"response_mode":"answer","answer_body":"영상 답변입니다.","sources":[{"title":"Invented","url":"https://fabricated.example/"}]}`,
		},
		{
			name: "generated file", prompt: "영상 설명을 코드 파일로 만들어줘", artifact: true,
			text: `{"response_mode":"artifact","answer_body":"영상 답변입니다.","artifact":{"format":"code","file_name":"answer.go","language":"go","content":"package main"},"sources":[{"title":"Invented","url":"https://fabricated.example/"}]}`,
		},
	} {
		t.Run(mode.name, func(t *testing.T) {
			t.Parallel()

			opts := Options{}
			applyStructuredOutputTestOptions(t, &opts)

			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
			output, err := prepareQuestionAnswerOutput(t.Context(), svc,
				&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
				mode.prompt, parse.CommandAsk,
				ai.CompletionResult{
					Text: mode.text, InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww?t=30&si=tracking"},
				},
			)
			require.NoError(t, err)
			require.Contains(t, output.ReplyText, canonical)
			require.NotContains(t, output.ReplyText, "fabricated.example")
			require.NotContains(t, output.StorageText, canonical)

			if mode.artifact {
				require.NotNil(t, output.Artifact)
				require.Equal(t, "answer.go", output.Artifact.FileName)
				require.Contains(t, string(output.Artifact.Content), "package main")
				require.NotContains(t, string(output.Artifact.Content), canonical)
			} else {
				require.Nil(t, output.Artifact)
			}
		})
	}
}

func TestPrepareQuestionAnswerOutputDoesNotHideNativeVideoOnRenderError(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name   string
		prompt string
		text   string
	}{
		{name: "ordinary", prompt: "영상 설명", text: `{"response_mode":"answer","answer_body":"영상 답변입니다.","sources":[]}`},
		{name: "compact", prompt: "안녕", text: `{"response_mode":"answer","answer_body":"영상 답변입니다.","sources":[]}`},
		{name: "generated file", prompt: "파일로 만들어줘", text: `{"response_mode":"artifact","answer_body":"영상 답변입니다.","artifact":{"format":"code","file_name":"answer.go","language":"go","content":"package main"},"sources":[]}`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			opts := Options{}
			applyStructuredOutputTestOptions(t, &opts)

			renderErr := errors.New("video rendering unavailable")
			renderer := &unavailableStatusErrorRenderer{err: renderErr}

			opts.StructuredOutputRenderer = renderer

			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)

			output, err := prepareQuestionAnswerOutput(t.Context(), svc,
				&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
				tc.prompt, parse.CommandAsk,
				ai.CompletionResult{Text: tc.text, InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww"}},
			)
			require.ErrorIs(t, err, renderErr)
			require.Empty(t, output.ReplyText)
			require.Empty(t, output.StorageText)
			require.Nil(t, output.Artifact)
			require.Equal(t, 1, renderer.calls)
		})
	}
}

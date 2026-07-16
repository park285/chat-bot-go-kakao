package law

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestBuildLawAnswerResultIgnoresStoredSessionModel(t *testing.T) {
	t.Parallel()

	const primaryModel = "gpt-5.6-luna"

	harness := newLawControllerHarness(t)

	harness.controller.Deps.ChatModel = primaryModel

	meta := testLawMeta()

	meta.SessionModel = "grok-4.5"

	result, ok := harness.controller.buildLawAnswerResult(
		t.Context(),
		meta,
		"법령 질문",
		cliproxy.CompletionResult{Text: testLawAnswer},
		false,
	)
	if !ok {
		t.Fatal("buildLawAnswerResult() rejected a safe answer")
	}

	if result.Model != primaryModel {
		t.Fatalf("result.Model = %q, want %q", result.Model, primaryModel)
	}
}

func TestPreserveLawGrounding(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		model       string
		rawAnswer   string
		storageText string
		want        string
	}{
		{
			name:        "already_grounded_returns_unchanged",
			model:       defaultLawCompletionModel,
			rawAnswer:   "unused",
			storageText: "답변입니다\n### 관련 법령\n민법 제750조",
			want:        "답변입니다\n### 관련 법령\n민법 제750조",
		},
		{
			name:        "grounded_via_article_pattern",
			model:       defaultLawCompletionModel,
			rawAnswer:   "unused",
			storageText: "제750조에 따르면 불법행위 책임이 있습니다",
			want:        "제750조에 따르면 불법행위 책임이 있습니다",
		},
		{
			name:        "grounded_via_case_pattern",
			model:       defaultLawCompletionModel,
			rawAnswer:   "unused",
			storageText: "2023다12345 판결에 따르면",
			want:        "2023다12345 판결에 따르면",
		},
		{
			name:        "no_sources_in_raw_returns_unchanged",
			model:       defaultLawCompletionModel,
			rawAnswer:   "plain text without json",
			storageText: "일반 답변",
			want:        "일반 답변",
		},
		{
			name:        "empty_storage_with_no_sources",
			model:       defaultLawCompletionModel,
			rawAnswer:   "no json",
			storageText: "",
			want:        "",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := PreserveLawGrounding(tt.model, tt.rawAnswer, tt.storageText)
			assert.Equal(t, tt.want, got)
		})
	}
}

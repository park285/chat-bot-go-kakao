package law

import (
	"testing"

	"github.com/stretchr/testify/assert"
)

func TestLawUsageTipConstant(t *testing.T) {
	t.Parallel()

	assert.Contains(t, LawUsageTip, "!법령")
	assert.Contains(t, LawUsageTip, "사용법")
}

func TestLawFollowUpArticlePattern(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  bool
	}{
		{name: "matches_article", input: testLawArticle750, want: true},
		{name: "matches_article_inline", input: "민법 제1조에 따르면", want: true},
		{name: "no_match_plain", input: "일반 텍스트", want: false},
		{name: "no_match_partial", input: "제조업", want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := lawFollowUpArticlePattern.MatchString(tt.input)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestLawFollowUpCasePattern(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  bool
	}{
		{name: "matches_da_case", input: "2023다12345", want: true},
		{name: "matches_gahap_case", input: "2024가합56789", want: true},
		{name: "no_match_plain", input: "일반 텍스트", want: false},
		{name: "no_match_no_hangul", input: "2023abc12345", want: false},
		{name: "no_match_no_trailing_digits", input: "2023다", want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := lawFollowUpCasePattern.MatchString(tt.input)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestLawCompletionModel(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{ChatModel: "  " + defaultLawCompletionModel + "  "}}
	assert.Equal(t, defaultLawCompletionModel, ctrl.lawCompletionModel())
}

func TestRouteKindConstants(t *testing.T) {
	t.Parallel()

	assert.Equal(t, RouteSearch, RouteKind(0))
	assert.Equal(t, RouteFollowUp, RouteKind(1))
	assert.NotEqual(t, RouteSearch, RouteFollowUp)
}

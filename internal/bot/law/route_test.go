package law

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

func TestParseLawRoute(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name          string
		raw           string
		originalQuery string
		wantKind      RouteKind
		wantMode      lawbot.RetrievalMode
		wantPrimary   string
		wantSearch    string
		wantRelated   []string
		wantCaseMode  lawbot.CaseMode
	}{
		{
			name:          "followup_keyword",
			raw:           "FOLLOWUP",
			originalQuery: "요약해줘",
			wantKind:      RouteFollowUp,
			wantMode:      lawbot.RetrievalModeFollowUp,
		},
		{
			name:          "followup_case_insensitive",
			raw:           "followup",
			originalQuery: "요약해줘",
			wantKind:      RouteFollowUp,
			wantMode:      lawbot.RetrievalModeFollowUp,
		},
		{
			name:          "search_with_primary_and_mode",
			raw:           "MODE ARTICLE\nPRIMARY 민법\nSEARCH 제750조\nCASE SUMMARY",
			originalQuery: "민법 제750조",
			wantKind:      RouteSearch,
			wantMode:      lawbot.RetrievalModeArticle,
			wantPrimary:   "민법",
			wantSearch:    "제750조",
			wantCaseMode:  lawbot.CaseModeSummary,
		},
		{
			name:          "multiple_search_lines_first_wins",
			raw:           "SEARCH 민법 불법행위\nSEARCH 손해배상",
			originalQuery: "민법 손해배상",
			wantKind:      RouteSearch,
			wantSearch:    "민법 불법행위",
		},
		{
			name:          "related_laws",
			raw:           "PRIMARY 민법\nRELATED 상법\nRELATED 형법\nSEARCH 책임",
			originalQuery: "책임 관련 법률",
			wantKind:      RouteSearch,
			wantPrimary:   "민법",
			wantSearch:    "책임",
			wantRelated:   []string{"상법", "형법"},
		},
		{
			name:          "empty_raw",
			raw:           "",
			originalQuery: "테스트",
			wantKind:      RouteSearch,
		},
		{
			name:          "blank_lines_ignored",
			raw:           "\n\n  \nSEARCH 개인정보\n\n",
			originalQuery: "개인정보",
			wantKind:      RouteSearch,
			wantSearch:    "개인정보",
		},
		{
			name:          "mode_law_grep",
			raw:           "MODE LAW_GREP\nSEARCH 동의",
			originalQuery: "동의",
			wantKind:      RouteSearch,
			wantMode:      lawbot.RetrievalModeLawGrep,
			wantSearch:    "동의",
		},
		{
			name:          "mode_law_overview",
			raw:           "MODE LAW_OVERVIEW\nPRIMARY 개인정보보호법",
			originalQuery: "개인정보보호법 개요",
			wantKind:      RouteSearch,
			wantMode:      lawbot.RetrievalModeLawOverview,
			wantPrimary:   "개인정보보호법",
		},
		{
			name:          "case_mode_detail",
			raw:           "SEARCH 배상\nCASE DETAIL",
			originalQuery: "배상 책임",
			wantKind:      RouteSearch,
			wantSearch:    "배상",
			wantCaseMode:  lawbot.CaseModeDetail,
		},
		{
			name:          "case_mode_none",
			raw:           "SEARCH 절차\nCASE NONE",
			originalQuery: "절차",
			wantKind:      RouteSearch,
			wantSearch:    "절차",
			wantCaseMode:  lawbot.CaseModeNone,
		},
		{
			name:          "unknown_lines_ignored",
			raw:           "UNKNOWN field\nSEARCH 민법",
			originalQuery: "민법",
			wantKind:      RouteSearch,
			wantSearch:    "민법",
		},
		{
			name:          "followup_overrides_prior_lines",
			raw:           "SEARCH 민법\nFOLLOWUP",
			originalQuery: "요약해줘",
			wantKind:      RouteFollowUp,
			wantMode:      lawbot.RetrievalModeFollowUp,
		},
		{
			name:          "empty_search_value_skipped",
			raw:           "SEARCH \nSEARCH 민법",
			originalQuery: "민법",
			wantKind:      RouteSearch,
			wantSearch:    "민법",
		},
		{
			name:          "empty_related_skipped",
			raw:           "RELATED   \nRELATED 상법\nSEARCH 테스트",
			originalQuery: "테스트",
			wantKind:      RouteSearch,
			wantRelated:   []string{"상법"},
			wantSearch:    "테스트",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			route := ParseLawRoute(tt.raw, tt.originalQuery)
			assert.Equal(t, tt.wantKind, route.Kind, "RouteKind")

			if tt.wantMode != "" {
				assert.Equal(t, tt.wantMode, route.Plan.Mode, "Mode")
			}

			if tt.wantPrimary != "" {
				assert.Equal(t, tt.wantPrimary, route.Plan.Primary, "Primary")
			}

			if tt.wantSearch != "" {
				assert.Equal(t, tt.wantSearch, route.Plan.Search, "Search")
			}

			if tt.wantCaseMode != "" {
				assert.Equal(t, tt.wantCaseMode, route.Plan.CaseMode, "CaseMode")
			}

			if len(tt.wantRelated) > 0 {
				require.Len(t, route.Plan.Related, len(tt.wantRelated))
				for i, want := range tt.wantRelated {
					assert.Equal(t, want, route.Plan.Related[i], "Related[%d]", i)
				}
			}

			assert.Equal(t, tt.originalQuery, route.Plan.OriginalQuery, "OriginalQuery preserved")
		})
	}
}

func TestAppendLawSearchTerm(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name           string
		initialSearch  string
		value          string
		wantSearch     string
		wantLegacyLen  int
	}{
		{
			name:          "empty_value_skipped",
			initialSearch: "",
			value:         "   ",
			wantSearch:    "",
			wantLegacyLen: 0,
		},
		{
			name:          "first_search_sets_plan",
			initialSearch: "",
			value:         " 민법 ",
			wantSearch:    "민법",
			wantLegacyLen: 1,
		},
		{
			name:          "second_search_appends_legacy_only",
			initialSearch: "민법",
			value:         "상법",
			wantSearch:    "민법",
			wantLegacyLen: 1,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			plan := &lawbot.RetrievalPlan{Search: tt.initialSearch}
			legacy := make([]string, 0)

			appendLawSearchTerm(plan, &legacy, tt.value)

			assert.Equal(t, tt.wantSearch, plan.Search)
			assert.Len(t, legacy, tt.wantLegacyLen)
		})
	}
}

func TestApplyLawPlanLine(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		line         string
		wantMode     lawbot.RetrievalMode
		wantPrimary  string
		wantRelated  []string
		wantSearch   string
		wantCaseMode lawbot.CaseMode
	}{
		{
			name:     "mode_article",
			line:     "MODE ARTICLE",
			wantMode: lawbot.RetrievalModeArticle,
		},
		{
			name:     "mode_case_insensitive",
			line:     "mode law_grep",
			wantMode: lawbot.RetrievalModeLawGrep,
		},
		{
			name:        "primary",
			line:        "PRIMARY 민법",
			wantPrimary: "민법",
		},
		{
			name:        "related",
			line:        "RELATED 상법",
			wantRelated: []string{"상법"},
		},
		{
			name:       "search",
			line:       "SEARCH 제750조",
			wantSearch: "제750조",
		},
		{
			name:         "case_detail",
			line:         "CASE DETAIL",
			wantCaseMode: lawbot.CaseModeDetail,
		},
		{
			name: "unknown_head_no_crash",
			line: "UNKNOWN value",
		},
		{
			name: "head_only_no_value",
			line: "MODE",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			plan := &lawbot.RetrievalPlan{}
			legacy := make([]string, 0)

			applyLawPlanLine(plan, &legacy, tt.line)

			if tt.wantMode != "" {
				assert.Equal(t, tt.wantMode, plan.Mode)
			}

			if tt.wantPrimary != "" {
				assert.Equal(t, tt.wantPrimary, plan.Primary)
			}

			if tt.wantSearch != "" {
				assert.Equal(t, tt.wantSearch, plan.Search)
			}

			if tt.wantCaseMode != "" {
				assert.Equal(t, tt.wantCaseMode, plan.CaseMode)
			}

			if len(tt.wantRelated) > 0 {
				assert.Equal(t, tt.wantRelated, plan.Related)
			}
		})
	}
}

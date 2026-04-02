package lawbot_test

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

func TestBuildLegalContext(t *testing.T) {
	t.Parallel()

	for _, tt := range buildLegalContextTestCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, lawbot.BuildLegalContext(tt.lawName, tt.articles, tt.cases))
		})
	}
}

type buildLegalContextTestCase struct {
	name     string
	lawName  string
	articles []beopmang.Article
	cases    []beopmang.CaseDetail
	want     string
}

func buildLegalContextTestCases() []buildLegalContextTestCase {
	return append(append(buildLegalContextArticleCases(), buildLegalContextCaseOnlyCases()...), buildLegalContextEdgeCases()...)
}

func buildLegalContextArticleCases() []buildLegalContextTestCase {
	return []buildLegalContextTestCase{
		{
			name:     "articles only",
			lawName:  "민법",
			articles: []beopmang.Article{{Label: "제750조", FullText: "제750조(불법행위의 내용) 고의 또는 과실로..."}},
			want:     "<legal_materials>\n<statutes law=\"민법\">\n<article id=\"750\">제750조(불법행위의 내용) 고의 또는 과실로...</article>\n</statutes>\n</legal_materials>",
		},
		{
			name:     "article fulltext and fallback",
			lawName:  "민법",
			articles: []beopmang.Article{{Label: "제1조", FullText: "제1조(법원) 민사에 관하여 법률에 규정이 없으면...", Content: "무시된다"}, {Label: "제2조", Content: "권리의 행사와 의무의 이행은 신의에 좇아 성실히 하여야 한다."}},
			want:     "<legal_materials>\n<statutes law=\"민법\">\n<article id=\"1\">제1조(법원) 민사에 관하여 법률에 규정이 없으면...</article>\n<article id=\"2\">제2조 권리의 행사와 의무의 이행은 신의에 좇아 성실히 하여야 한다.</article>\n</statutes>\n</legal_materials>",
		},
		{
			name:     "article id extraction from label",
			lawName:  "민법",
			articles: []beopmang.Article{{Label: "제750조", Content: "불법행위"}, {Label: "부칙", Content: "시행일"}},
			want:     "<legal_materials>\n<statutes law=\"민법\">\n<article id=\"750\">제750조 불법행위</article>\n<article id=\"부칙\">부칙 시행일</article>\n</statutes>\n</legal_materials>",
		},
		{
			name:     "article escapes xml special characters",
			lawName:  `민법 "특례"`,
			articles: []beopmang.Article{{Label: `부칙"특칙`, FullText: `<script>alert('xss')</script> & "quoted"`}},
			want:     "<legal_materials>\n<statutes law=\"민법 &quot;특례&quot;\">\n<article id=\"부칙&quot;특칙\">&lt;script&gt;alert('xss')&lt;/script&gt; &amp; \"quoted\"</article>\n</statutes>\n</legal_materials>",
		},
	}
}

func buildLegalContextCaseOnlyCases() []buildLegalContextTestCase {
	return []buildLegalContextTestCase{
		{
			name:  "cases only",
			cases: []beopmang.CaseDetail{{CaseNo: "2025다212444", Court: "대법원", DecisionDate: "2025-10-30", CaseName: "손해배상(기)", Summary: "요약", Reasoning: "이유"}},
			want:  "<legal_materials>\n<cases>\n<case id=\"2025다212444\" court=\"대법원\" date=\"2025-10-30\">\n<name>손해배상(기)</name>\n<summary>요약</summary>\n<reasoning>이유</reasoning>\n</case>\n</cases>\n</legal_materials>",
		},
		{
			name: "case with all fields populated",
			cases: []beopmang.CaseDetail{{
				PrecID:       "123",
				CaseNo:       "2025다212444",
				CaseName:     "손해배상(기)",
				DecisionDate: "2025-10-30",
				Court:        "대법원",
				CaseType:     "민사",
				DecisionType: "판결",
				Summary:      "판결 요약",
				Reasoning:    "판결 이유",
				RefArticles:  "민법 제750조",
				RefCases:     "2024다12345",
			}},
			want: "<legal_materials>\n<cases>\n<case id=\"2025다212444\" court=\"대법원\" date=\"2025-10-30\">\n<name>손해배상(기)</name>\n<summary>판결 요약</summary>\n<reasoning>판결 이유</reasoning>\n</case>\n</cases>\n</legal_materials>",
		},
		{
			name: "case escapes xml special characters",
			cases: []beopmang.CaseDetail{{
				CaseNo:       `2025다212444"특수`,
				Court:        `대법원 & 헌재`,
				DecisionDate: `2025-10-30 <특별>`,
				CaseName:     `사건명 </case> 주입`,
				Summary:      `요약 & 보충`,
				Reasoning:    `이유 <검토>`,
			}},
			want: "<legal_materials>\n<cases>\n<case id=\"2025다212444&quot;특수\" court=\"대법원 &amp; 헌재\" date=\"2025-10-30 &lt;특별&gt;\">\n<name>사건명 &lt;/case&gt; 주입</name>\n<summary>요약 &amp; 보충</summary>\n<reasoning>이유 &lt;검토&gt;</reasoning>\n</case>\n</cases>\n</legal_materials>",
		},
	}
}

func buildLegalContextEdgeCases() []buildLegalContextTestCase {
	return []buildLegalContextTestCase{
		{
			name:     "both articles and cases",
			lawName:  "민법",
			articles: []beopmang.Article{{Label: "제750조", FullText: "제750조(불법행위의 내용) 고의 또는 과실로..."}},
			cases:    []beopmang.CaseDetail{{CaseNo: "2025다212444", Court: "대법원", DecisionDate: "2025-10-30", CaseName: "손해배상(기)", Summary: "요약", Reasoning: "이유"}},
			want:     "<legal_materials>\n<statutes law=\"민법\">\n<article id=\"750\">제750조(불법행위의 내용) 고의 또는 과실로...</article>\n</statutes>\n<cases>\n<case id=\"2025다212444\" court=\"대법원\" date=\"2025-10-30\">\n<name>손해배상(기)</name>\n<summary>요약</summary>\n<reasoning>이유</reasoning>\n</case>\n</cases>\n</legal_materials>",
		},
		{
			name: "empty articles and cases",
			want: "<legal_materials>\n</legal_materials>",
		},
	}
}

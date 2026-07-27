package lawbot_test

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
)

func TestBuildLegalContext_SplitsSections(t *testing.T) {
	t.Parallel()

	got := lawbot.BuildLegalContext(
		"민법",
		[]beopmang.Article{{Label: testArticle750, FullText: "제750조(불법행위의 내용) 고의 또는 과실로..."}},
		[]beopmang.CaseDetail{{CaseNo: "2025다212444", Court: "대법원", DecisionDate: "2025-10-30", CaseName: "손해배상(기)", Summary: "요약", Reasoning: "이유"}},
	)

	assert.Equal(t, "<legal_materials>\n<primary_statutes>\n<statutes law=\"민법\">\n<article id=\"750\">제750조(불법행위의 내용) 고의 또는 과실로...</article>\n</statutes>\n</primary_statutes>\n<case_summaries>\n<case id=\"2025다212444\" date=\"2025-10-30\">\n<name>손해배상(기)</name>\n<summary>요약</summary>\n</case>\n</case_summaries>\n<case_details>\n<case id=\"2025다212444\" court=\"대법원\" date=\"2025-10-30\">\n<name>손해배상(기)</name>\n<summary>요약</summary>\n<reasoning>이유</reasoning>\n</case>\n</case_details>\n</legal_materials>", got)
}

func TestBuildLegalContext_EscapesXML(t *testing.T) {
	t.Parallel()

	got := lawbot.BuildLegalContext(
		`민법 "특례"`,
		[]beopmang.Article{{Label: `부칙"특칙`, FullText: `<script>alert('xss')</script> & "quoted"`}},
		[]beopmang.CaseDetail{{CaseNo: `2025다212444"특수`, Court: `대법원 & 헌재`, DecisionDate: `2025-10-30 <특별>`, CaseName: `사건명 </case> 주입`, Summary: `요약 & 보충`, Reasoning: `이유 <검토>`}},
	)

	assert.Contains(t, got, `law="민법 &quot;특례&quot;"`)
	assert.Contains(t, got, `&lt;script&gt;alert('xss')&lt;/script&gt; &amp; "quoted"`)
	assert.Contains(t, got, `court="대법원 &amp; 헌재"`)
	assert.Contains(t, got, `<name>사건명 &lt;/case&gt; 주입</name>`)
	assert.Contains(t, got, `<reasoning>이유 &lt;검토&gt;</reasoning>`)
}

func TestBuildLegalContext_EmptyMaterials(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "<legal_materials>\n</legal_materials>", lawbot.BuildLegalContext("", nil, nil))
}

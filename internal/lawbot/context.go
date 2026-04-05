package lawbot

import (
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

var xmlTextEscaper = strings.NewReplacer(
	"&", "&amp;",
	"<", "&lt;",
	">", "&gt;",
)

var xmlAttrEscaper = strings.NewReplacer(
	"&", "&amp;",
	"<", "&lt;",
	">", "&gt;",
	`"`, "&quot;",
	"'", "&apos;",
)

var legalContextArticleIDPattern = regexp.MustCompile(`제(\d+)조`)

type statuteContext struct {
	lawName  string
	articles []beopmang.Article
}

// BuildLegalContext는 단일 주법령과 판례 상세를 XML 형식의 프롬프트 컨텍스트로 조립한다.
func BuildLegalContext(lawName string, articles []beopmang.Article, caseDetails []beopmang.CaseDetail) string {
	primary := make([]statuteContext, 0, 1)

	if len(articles) > 0 {
		primary = append(primary, statuteContext{lawName: lawName, articles: articles})
	}

	return BuildLegalContexts(primary, nil, caseSummariesFromDetails(caseDetails), caseDetails)
}

// BuildLegalContexts는 법령과 판례 자료를 XML 형식의 프롬프트 컨텍스트로 조립한다.
func BuildLegalContexts(
	primary []statuteContext,
	related []statuteContext,
	caseSummaries []beopmang.CaseSearchResult,
	caseDetails []beopmang.CaseDetail,
) string {
	var b strings.Builder

	b.WriteString("<legal_materials>\n")

	writeStatuteGroup(&b, "primary_statutes", primary)
	writeStatuteGroup(&b, "related_statutes", related)
	writeCaseSummariesSection(&b, caseSummaries)
	writeCaseDetailsSection(&b, caseDetails)

	b.WriteString("</legal_materials>")

	return b.String()
}

func writeStatuteGroup(b *strings.Builder, tag string, statutes []statuteContext) {
	if len(statutes) == 0 {
		return
	}

	b.WriteString("<")
	b.WriteString(tag)
	b.WriteString(">\n")

	for _, statute := range statutes {
		if len(statute.articles) == 0 {
			continue
		}

		writeStatutesSection(b, statute.lawName, statute.articles)
	}

	b.WriteString("</")
	b.WriteString(tag)
	b.WriteString(">\n")
}

func writeStatutesSection(b *strings.Builder, lawName string, articles []beopmang.Article) {
	b.WriteString("<statutes law=\"")
	b.WriteString(escapeXMLAttr(lawName))
	b.WriteString("\">\n")

	for idx := range articles {
		article := &articles[idx]

		b.WriteString("<article id=\"")
		b.WriteString(escapeXMLAttr(extractArticleID(article.Label)))
		b.WriteString("\">")
		b.WriteString(escapeXMLText(buildArticleText(article)))
		b.WriteString("</article>\n")
	}

	b.WriteString("</statutes>\n")
}

func writeCaseSummariesSection(b *strings.Builder, caseSummaries []beopmang.CaseSearchResult) {
	if len(caseSummaries) == 0 {
		return
	}

	b.WriteString("<case_summaries>\n")

	for idx := range caseSummaries {
		caseSummary := &caseSummaries[idx]

		b.WriteString("<case id=\"")
		b.WriteString(escapeXMLAttr(caseSummaryID(caseSummary)))
		b.WriteString("\" date=\"")
		b.WriteString(escapeXMLAttr(caseSummary.DecisionDate))
		b.WriteString("\">\n")
		b.WriteString("<name>")
		b.WriteString(escapeXMLText(caseSummary.CaseName))
		b.WriteString("</name>\n")
		b.WriteString("<summary>")
		b.WriteString(escapeXMLText(caseSummary.Summary))
		b.WriteString("</summary>\n")
		b.WriteString("</case>\n")
	}

	b.WriteString("</case_summaries>\n")
}

func writeCaseDetailsSection(b *strings.Builder, caseDetails []beopmang.CaseDetail) {
	if len(caseDetails) == 0 {
		return
	}

	b.WriteString("<case_details>\n")

	for idx := range caseDetails {
		caseDetail := caseDetails[idx]

		b.WriteString("<case id=\"")
		b.WriteString(escapeXMLAttr(caseDetail.CaseNo))
		b.WriteString("\" court=\"")
		b.WriteString(escapeXMLAttr(caseDetail.Court))
		b.WriteString("\" date=\"")
		b.WriteString(escapeXMLAttr(caseDetail.DecisionDate))
		b.WriteString("\">\n")
		b.WriteString("<name>")
		b.WriteString(escapeXMLText(caseDetail.CaseName))
		b.WriteString("</name>\n")
		b.WriteString("<summary>")
		b.WriteString(escapeXMLText(caseDetail.Summary))
		b.WriteString("</summary>\n")
		b.WriteString("<reasoning>")
		b.WriteString(escapeXMLText(caseDetail.Reasoning))
		b.WriteString("</reasoning>\n")
		b.WriteString("</case>\n")
	}

	b.WriteString("</case_details>\n")
}

func extractArticleID(label string) string {
	matches := legalContextArticleIDPattern.FindStringSubmatch(label)
	if len(matches) < 2 {
		return label
	}

	return matches[1]
}

// escapeXMLText는 XML 텍스트 노드의 특수 문자를 이스케이프한다.
func escapeXMLText(s string) string {
	return xmlTextEscaper.Replace(s)
}

// escapeXMLAttr는 XML 속성값의 특수 문자를 이스케이프한다.
func escapeXMLAttr(s string) string {
	return xmlAttrEscaper.Replace(s)
}

func buildArticleText(article *beopmang.Article) string {
	if strings.TrimSpace(article.FullText) != "" {
		return article.FullText
	}

	return article.Label + " " + article.Content
}

func caseSummariesFromDetails(caseDetails []beopmang.CaseDetail) []beopmang.CaseSearchResult {
	if len(caseDetails) == 0 {
		return nil
	}

	results := make([]beopmang.CaseSearchResult, 0, len(caseDetails))
	for idx := range caseDetails {
		caseDetail := &caseDetails[idx]

		results = append(results, beopmang.CaseSearchResult{
			PrecID:       caseDetail.PrecID,
			CaseNo:       caseDetail.CaseNo,
			CaseName:     caseDetail.CaseName,
			Summary:      caseDetail.Summary,
			DecisionDate: caseDetail.DecisionDate,
		})
	}

	return results
}

func caseSummaryID(caseSummary *beopmang.CaseSearchResult) string {
	if strings.TrimSpace(caseSummary.CaseNo) != "" {
		return caseSummary.CaseNo
	}

	return caseSummary.PrecID
}

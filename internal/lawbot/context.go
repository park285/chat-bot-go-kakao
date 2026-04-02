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

// BuildLegalContext는 법령 조문과 판례를 XML 형식의 프롬프트 컨텍스트로 조립한다.
func BuildLegalContext(lawName string, articles []beopmang.Article, cases []beopmang.CaseDetail) string {
	var b strings.Builder

	b.WriteString("<legal_materials>\n")

	if len(articles) > 0 {
		writeStatutesSection(&b, lawName, articles)
	}

	if len(cases) > 0 {
		writeCasesSection(&b, cases)
	}

	b.WriteString("</legal_materials>")

	return b.String()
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

func writeCasesSection(b *strings.Builder, cases []beopmang.CaseDetail) {
	b.WriteString("<cases>\n")

	for idx := range cases {
		caseDetail := cases[idx]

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

	b.WriteString("</cases>\n")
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

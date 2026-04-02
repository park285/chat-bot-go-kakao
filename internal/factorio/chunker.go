package factorio

import (
	"crypto/sha256"
	"encoding/hex"
	"regexp"
	"strings"

	"github.com/google/uuid"
	"golang.org/x/net/html"
)

const (
	factorioSourceType = "factorio"
	defaultMaxChunkLen = 2000
)

var sectionHeadingPattern = regexp.MustCompile(`(?m)^==\s*(.+?)\s*==$`)

// Section은 문서의 제목과 본문 단위를 표현한다.
type Section struct {
	Heading string
	Body    string
}

// ContentHash는 공백을 정규화한 뒤 SHA256 해시를 반환한다.
func ContentHash(content string) string {
	normalized := normalizeInlineWhitespace(content)
	sum := sha256.Sum256([]byte(normalized))

	return hex.EncodeToString(sum[:])
}

// HTMLToText는 HTML 문서를 일반 텍스트로 정규화한다.
func HTMLToText(rawHTML string) string {
	state := newHTMLTextState()
	z := html.NewTokenizer(strings.NewReader(rawHTML))

	for {
		tokenType := z.Next()
		if tokenType == html.ErrorToken {
			break
		}

		handleHTMLToken(state, z, tokenType)
	}

	return state.render()
}

func handleHTMLToken(state *htmlTextState, z *html.Tokenizer, tokenType html.TokenType) {
	switch tokenType {
	case html.StartTagToken:
		state.handleStartTag(z.Token())
	case html.SelfClosingTagToken:
		token := z.Token()
		state.handleStartTag(token)
		state.handleEndTag(token.Data)
	case html.EndTagToken:
		state.handleEndTag(z.Token().Data)
	case html.TextToken:
		state.handleText(string(z.Text()))
	}
}

type htmlFrame struct {
	tag       string
	remove    bool
	infobox   bool
	row       bool
	cellType  string
	listItem  bool
	lineBreak bool
	icon      bool
	iconText  bool
}

type infoboxRow struct {
	heading string
	body    string
}

type sentenceBoundary struct {
	index int
	width int
}

type htmlTextState struct {
	frames        []htmlFrame
	removeDepth   int
	parts         []string
	currentRow    infoboxRow
	currentRowOn  bool
	currentCell   strings.Builder
	currentCellOn string
	iconDepth     int
	iconName      string
	iconQty       strings.Builder
	iconQtyOn     bool
}

func newHTMLTextState() *htmlTextState {
	return &htmlTextState{
		frames: make([]htmlFrame, 0),
		parts:  make([]string, 0),
	}
}

func (s *htmlTextState) handleStartTag(token html.Token) {
	frame := buildHTMLFrame(token, s.removeDepth > 0, s.insideInfobox(), s.iconDepth > 0)

	s.frames = append(s.frames, frame)

	if frame.remove {
		s.removeDepth++

		return
	}

	s.handleIconStart(frame, token)

	if frame.lineBreak {
		s.appendPart("\n")
	}

	if frame.listItem {
		s.appendPart("\n- ")
	}

	if frame.row {
		s.currentRow = infoboxRow{}
		s.currentRowOn = true
	}

	if frame.cellType != "" {
		s.currentCell.Reset()

		s.currentCellOn = frame.cellType
	}
}

func (s *htmlTextState) handleIconStart(frame htmlFrame, token html.Token) {
	if frame.icon {
		s.iconDepth++

		s.iconName = ""
		s.iconQty.Reset()
	}

	if frame.iconText && s.iconDepth > 0 {
		s.iconQtyOn = true
		s.iconQty.Reset()
	}

	if s.iconDepth > 0 && !s.iconQtyOn && strings.EqualFold(token.Data, "a") {
		s.iconName = titleAttr(token.Attr)
	}
}

func (s *htmlTextState) handleEndTag(tag string) {
	frame, ok := s.popFrame(tag)
	if !ok {
		return
	}

	if frame.remove {
		s.removeDepth--

		return
	}

	s.handleIconEnd(frame)

	if frame.cellType != "" {
		s.finishCell(frame.cellType)
	}

	if frame.row {
		s.finishRow()
	}

	if frame.lineBreak && tag != "br" {
		s.appendPart("\n")
	}
}

func (s *htmlTextState) handleIconEnd(frame htmlFrame) {
	if frame.iconText {
		s.iconQtyOn = false
	}

	if !frame.icon {
		return
	}

	s.emitIconText()

	s.iconDepth--
}

func (s *htmlTextState) emitIconText() {
	text := formatIconText(s.iconName, strings.TrimSpace(s.iconQty.String()))
	if text == "" {
		return
	}

	if s.currentCellOn != "" {
		appendBuilderText(&s.currentCell, text)

		return
	}

	s.appendText(text)
}

func (s *htmlTextState) handleText(text string) {
	if s.removeDepth > 0 {
		return
	}

	normalized := normalizeInlineWhitespace(text)
	if normalized == "" {
		return
	}

	if s.iconQtyOn {
		s.iconQty.WriteString(normalized)

		return
	}

	// 팩토리오 아이콘 내부의 일반 텍스트(alt 등)는 무시한다.
	if s.iconDepth > 0 {
		return
	}

	if s.currentCellOn != "" {
		appendBuilderText(&s.currentCell, normalized)

		return
	}

	s.appendText(normalized)
}

func (s *htmlTextState) finishCell(cellType string) {
	value := strings.TrimSpace(s.currentCell.String())
	if value == "" || !s.currentRowOn {
		resetCurrentCell(s)

		return
	}

	resetCurrentCell(s)

	if cellType == "th" {
		s.currentRow.heading = value

		return
	}

	s.currentRow.body = value
}

func (s *htmlTextState) finishRow() {
	if !s.currentRowOn {
		return
	}

	rowText := renderInfoboxRow(s.currentRow)
	if rowText != "" {
		s.appendPart("\n")
		s.appendPart(rowText)
		s.appendPart("\n")
	}

	s.currentRow = infoboxRow{}
	s.currentRowOn = false
}

func (s *htmlTextState) appendPart(part string) {
	if part == "" {
		return
	}

	s.parts = append(s.parts, part)
}

func (s *htmlTextState) appendText(text string) {
	if text == "" {
		return
	}

	if needsSpaceBetweenParts(s.parts) {
		s.parts = append(s.parts, " ")
	}

	s.parts = append(s.parts, text)
}

func (s *htmlTextState) insideInfobox() bool {
	for i := len(s.frames) - 1; i >= 0; i-- {
		if s.frames[i].infobox {
			return true
		}
	}

	return false
}

func (s *htmlTextState) popFrame(tag string) (htmlFrame, bool) {
	for i := len(s.frames) - 1; i >= 0; i-- {
		if s.frames[i].tag != tag {
			continue
		}

		frame := s.frames[i]

		s.frames = append(s.frames[:i], s.frames[i+1:]...)

		return frame, true
	}

	return htmlFrame{}, false
}

func (s *htmlTextState) render() string {
	joined := strings.Join(s.parts, "")

	return normalizeBlockWhitespace(compactPunctuationSpacing(joined))
}

func buildHTMLFrame(token html.Token, parentRemoved, insideInfobox, insideIcon bool) htmlFrame {
	tag := strings.ToLower(token.Data)
	classes := classSet(token.Attr)
	remove := parentRemoved || shouldRemoveElement(tag, classes)
	icon, iconText := factorioIconFlags(tag, remove, classes)

	return htmlFrame{
		tag:       tag,
		remove:    remove,
		infobox:   !remove && tag == "table" && classes["infobox"],
		row:       !remove && insideInfobox && tag == "tr",
		cellType:  infoboxCellType(tag, remove, insideInfobox),
		listItem:  !remove && tag == "li",
		lineBreak: isLineBreak(tag, remove, insideIcon, icon, iconText),
		icon:      icon,
		iconText:  iconText,
	}
}

func factorioIconFlags(tag string, remove bool, classes map[string]bool) (icon, iconText bool) { //nolint:nonamedreturns // gocritic가 다중 반환값에 이름을 요구한다.
	if remove || tag != "div" {
		return false, false
	}

	return classes["factorio-icon"], classes["factorio-icon-text"]
}

func isLineBreak(tag string, remove, insideIcon, icon, iconText bool) bool {
	if remove || insideIcon || icon || iconText {
		return false
	}

	return isBlockBoundaryTag(tag)
}

func classSet(attrs []html.Attribute) map[string]bool {
	classes := make(map[string]bool)

	for _, attr := range attrs {
		if !strings.EqualFold(attr.Key, "class") {
			continue
		}

		for className := range strings.FieldsSeq(attr.Val) {
			classes[className] = true
		}
	}

	return classes
}

func shouldRemoveElement(tag string, classes map[string]bool) bool {
	if tag == "script" || tag == "style" {
		return true
	}

	for _, className := range []string{"toc", "navbox", "mw-editsection", "catlinks", "printfooter"} {
		if classes[className] {
			return true
		}
	}

	return false
}

func infoboxCellType(tag string, remove, insideInfobox bool) string {
	if remove || !insideInfobox {
		return ""
	}

	if tag == "th" || tag == "td" {
		return tag
	}

	return ""
}

func isBlockBoundaryTag(tag string) bool {
	switch tag {
	case "p", "div", "br", "section", "article", "tr", "ul", "ol", "li":
		return true
	default:
		return false
	}
}

func renderInfoboxRow(row infoboxRow) string {
	heading := strings.TrimSpace(row.heading)
	body := strings.TrimSpace(row.body)

	if heading == "" && body == "" {
		return ""
	}

	if heading == "" {
		return body
	}

	if body == "" {
		return heading
	}

	return heading + ": " + body
}

func appendBuilderText(builder *strings.Builder, text string) {
	if builder.Len() > 0 {
		builder.WriteByte(' ')
	}

	builder.WriteString(text)
}

func resetCurrentCell(state *htmlTextState) {
	state.currentCell.Reset()

	state.currentCellOn = ""
}

func formatIconText(name, qty string) string {
	name = strings.TrimSpace(name)
	if name == "" {
		return ""
	}

	qty = strings.TrimSpace(qty)

	if name == "Time" {
		if qty == "" {
			return ""
		}

		return qty + "s"
	}

	if qty == "" {
		return name
	}

	return qty + "× " + name
}

func titleAttr(attrs []html.Attribute) string {
	for _, attr := range attrs {
		if strings.EqualFold(attr.Key, "title") {
			return attr.Val
		}
	}

	return ""
}

func needsSpaceBetweenParts(parts []string) bool {
	if len(parts) == 0 {
		return false
	}

	last := parts[len(parts)-1]
	if last == "" || last == " " || last == "\n" {
		return false
	}

	if strings.HasSuffix(last, "\n") || strings.HasSuffix(last, "- ") {
		return false
	}

	return true
}

func normalizeInlineWhitespace(text string) string {
	return strings.Join(strings.Fields(text), " ")
}

func compactPunctuationSpacing(text string) string {
	replacer := strings.NewReplacer(" .", ".", " ,", ",", " ;", ";", " :", ":", " !", "!", " ?", "?")

	return replacer.Replace(text)
}

func normalizeBlockWhitespace(text string) string {
	lines := strings.Split(text, "\n")

	parts := make([]string, 0, len(lines))
	for _, line := range lines {
		normalized := normalizeInlineWhitespace(line)
		if normalized == "" {
			continue
		}

		parts = append(parts, normalized)
	}

	return strings.TrimSpace(strings.Join(parts, "\n"))
}

// SplitSections는 == heading == 패턴 기준으로 본문을 섹션으로 분리한다.
func SplitSections(text string) []Section {
	matches := sectionHeadingPattern.FindAllStringSubmatchIndex(text, -1)
	if len(matches) == 0 {
		return sectionsFromBody("", text)
	}

	sections := make([]Section, 0, len(matches)+1)

	sections = appendSectionsForMatches(sections, text, matches)

	return sections
}

func appendSectionsForMatches(sections []Section, text string, matches [][]int) []Section {
	sections = appendSectionIfBody(sections, "", text[:matches[0][0]])

	for idx, match := range matches {
		heading := strings.TrimSpace(text[match[2]:match[3]])
		bodyStart := match[1]

		bodyEnd := len(text)
		if idx+1 < len(matches) {
			bodyEnd = matches[idx+1][0]
		}

		sections = appendSectionIfBody(sections, heading, text[bodyStart:bodyEnd])
	}

	return sections
}

func sectionsFromBody(heading, body string) []Section {
	sections := appendSectionIfBody(nil, heading, body)
	if sections == nil {
		return []Section{}
	}

	return sections
}

func appendSectionIfBody(sections []Section, heading, body string) []Section {
	normalizedBody := strings.TrimSpace(body)
	if normalizedBody == "" {
		return sections
	}

	return append(sections, Section{Heading: strings.TrimSpace(heading), Body: normalizedBody})
}

// SplitLongSection은 최대 길이에 맞춰 긴 본문을 문장 단위로 분할한다.
func SplitLongSection(text string, maxChars int) []string {
	if maxChars <= 0 || len(text) <= maxChars {
		return []string{text}
	}

	sentences := splitSentences(text)
	if len(sentences) == 1 && len(sentences[0]) == len(text) {
		return forceSplitText(text, maxChars)
	}

	return combineSentences(sentences, maxChars)
}

func splitSentences(text string) []string {
	parts := make([]string, 0)

	start := 0
	for start < len(text) {
		boundary := nextSentenceBoundary(text[start:])
		if boundary.index < 0 {
			parts = append(parts, text[start:])

			break
		}

		end := start + boundary.index + boundary.width

		parts = append(parts, text[start:end])
		start = end
	}

	return parts
}

func nextSentenceBoundary(text string) sentenceBoundary {
	spaceIdx := strings.Index(text, ". ")
	newlineIdx := strings.Index(text, ".\n")

	const boundaryWidth = 2

	switch {
	case spaceIdx < 0:
		return sentenceBoundary{index: newlineIdx, width: boundaryWidth}
	case newlineIdx < 0:
		return sentenceBoundary{index: spaceIdx, width: boundaryWidth}
	case spaceIdx < newlineIdx:
		return sentenceBoundary{index: spaceIdx, width: boundaryWidth}
	default:
		return sentenceBoundary{index: newlineIdx, width: boundaryWidth}
	}
}

func combineSentences(sentences []string, maxChars int) []string {
	parts := make([]string, 0)
	current := strings.Builder{}

	for _, sentence := range sentences {
		trimmed := strings.TrimSpace(sentence)
		if trimmed == "" {
			continue
		}

		if len(trimmed) > maxChars {
			parts = flushCurrentPart(parts, &current)
			parts = append(parts, forceSplitText(trimmed, maxChars)...)

			continue
		}

		candidate := joinChunkPart(current.String(), trimmed)
		if current.Len() > 0 && len(candidate) > maxChars {
			parts = append(parts, strings.TrimSpace(current.String()))
			current.Reset()

			candidate = trimmed
		}

		current.Reset()
		current.WriteString(candidate)
	}

	return flushCurrentPart(parts, &current)
}

func flushCurrentPart(parts []string, current *strings.Builder) []string {
	if current.Len() == 0 {
		return parts
	}

	parts = append(parts, strings.TrimSpace(current.String()))
	current.Reset()

	return parts
}

func joinChunkPart(current, next string) string {
	if strings.TrimSpace(current) == "" {
		return next
	}

	return strings.TrimSpace(current) + " " + next
}

func forceSplitText(text string, maxChars int) []string {
	parts := make([]string, 0, (len(text)/maxChars)+1)
	for start := 0; start < len(text); start += maxChars {
		end := min(start+maxChars, len(text))

		parts = append(parts, strings.TrimSpace(text[start:end]))
	}

	return parts
}

// ChunkDocument는 HTML 문서를 저장용 청크 목록으로 변환한다.
func ChunkDocument(pageTitle, rawHTML, sourceKey, sourceURL, revisionID string, tags []string) []Chunk {
	sections := SplitSections(HTMLToText(rawHTML))
	chunks := make([]Chunk, 0)
	index := 0

	for _, section := range sections {
		for _, part := range SplitLongSection(section.Body, defaultMaxChunkLen) {
			if strings.TrimSpace(part) == "" {
				continue
			}

			chunks = append(chunks, newChunk(pageTitle, sourceKey, sourceURL, revisionID, section.Heading, part, tags, index))
			index++
		}
	}

	return chunks
}

func newChunk(pageTitle, sourceKey, sourceURL, revisionID, section, content string, tags []string, index int) Chunk {
	copiedTags := append([]string(nil), tags...)

	return Chunk{
		ID:          uuid.NewString(),
		SourceType:  factorioSourceType,
		SourceKey:   sourceKey,
		SourceURL:   sourceURL,
		PageTitle:   pageTitle,
		Section:     section,
		ChunkIndex:  index,
		Content:     content,
		ContentHash: ContentHash(content),
		Tags:        copiedTags,
		RevisionID:  revisionID,
	}
}

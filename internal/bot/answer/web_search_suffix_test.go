package answer

import (
	"errors"
	"strings"
	"testing"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

type webSearchReplyFixture struct {
	runtime  *stubRuntime
	sessions *stubSessionStore
	capture  *stubMemoryCapture
}

func runHandleAskWithResearcher(t *testing.T, researcher *answerTestResearcher) webSearchReplyFixture {
	t.Helper()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	capture := &stubMemoryCapture{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: testSafeAnswer, Model: testModel}}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: sessions, Memory: &stubMemoryClient{enabled: true}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
		MemoryCapture: capture, LongTermMemoryEnabled: true, ChatModel: testModel, WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	return webSearchReplyFixture{runtime: runtime, sessions: sessions, capture: capture}
}

func TestHandleAskAttachesCitationSuffixToReplyTextOnly(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: testCurrentQuestion},
		evidence: websearch.Evidence{
			Message:   cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: "SANITIZED_RESEARCH_JSON"},
			Citations: []websearch.Citation{{Title: "Official", URL: "https://www.iana.org/domains/reserved"}},
		},
	}

	fixture := runHandleAskWithResearcher(t, researcher)

	want := "safe answer\n\n[웹 검색 적용]\n출처:\n- Official — https://www.iana.org/domains/reserved"
	if len(fixture.runtime.answerSent) != 1 || fixture.runtime.answerSent[0] != want {
		t.Fatalf("answerSent = %#v, want [%q]", fixture.runtime.answerSent, want)
	}

	if fixture.sessions.lastAnswer != testSafeAnswer || fixture.capture.answer != testSafeAnswer {
		t.Fatalf("durable answer: session=%q capture=%q", fixture.sessions.lastAnswer, fixture.capture.answer)
	}
}

func TestHandleAskAttachesSearchFailureSuffixToReplyText(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{
		decision:    websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: testCurrentQuestion},
		researchErr: errors.New("research call failed"),
	}

	fixture := runHandleAskWithResearcher(t, researcher)

	want := "safe answer\n\n[웹 검색 실패: 최신 정보 확인 불가]"
	if len(fixture.runtime.answerSent) != 1 || fixture.runtime.answerSent[0] != want {
		t.Fatalf("answerSent = %#v, want [%q]", fixture.runtime.answerSent, want)
	}

	if fixture.sessions.lastAnswer != testSafeAnswer || fixture.capture.answer != testSafeAnswer {
		t.Fatalf("durable answer: session=%q capture=%q", fixture.sessions.lastAnswer, fixture.capture.answer)
	}
}

func oversizedTestCitation() websearch.Citation {
	return websearch.Citation{
		Title: strings.Repeat("가", websearch.MaxTitleRunes),
		URL:   "https://oversized.example/" + strings.Repeat("a", websearch.MaxURLRunes-len("https://oversized.example/")),
	}
}

func TestFormatCitationSuffixSkipsCitationsExceedingBudget(t *testing.T) {
	t.Parallel()

	fitting := websearch.Citation{Title: "Official", URL: "https://www.iana.org/domains/reserved"}
	suffix := formatCitationSuffix([]websearch.Citation{oversizedTestCitation(), fitting, oversizedTestCitation()})

	if got := utf8.RuneCountInString(suffix); got > maxCitationSuffixRunes {
		t.Fatalf("suffix runes = %d, want <= %d", got, maxCitationSuffixRunes)
	}

	if !strings.Contains(suffix, "\n- Official — https://www.iana.org/domains/reserved") {
		t.Fatalf("suffix = %q", suffix)
	}

	if strings.Contains(suffix, "oversized.example") {
		t.Fatal("oversized citation was not skipped")
	}
}

func TestFormatCitationSuffixReturnsEmptyWhenNoCitationFits(t *testing.T) {
	t.Parallel()

	if suffix := formatCitationSuffix([]websearch.Citation{oversizedTestCitation(), oversizedTestCitation()}); suffix != "" {
		t.Fatalf("suffix = %q, want empty", suffix)
	}
}

func TestFormatCitationSuffixKeepsEntryFillingExactBudget(t *testing.T) {
	t.Parallel()

	const urlBase = "https://example.com/"

	used := utf8.RuneCountInString(citationSuffixHeader + "\n- t — " + urlBase)
	citation := websearch.Citation{Title: "t", URL: urlBase + strings.Repeat("a", maxCitationSuffixRunes-used)}

	if got := utf8.RuneCountInString(formatCitationSuffix([]websearch.Citation{citation})); got != maxCitationSuffixRunes {
		t.Fatalf("suffix runes = %d, want %d", got, maxCitationSuffixRunes)
	}
}

package bot

import (
	"context"
	"strings"
	"testing"
	"unicode/utf8"

	"github.com/park285/iris-client-go/v6/webhook"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

type recordingMarkdownReplyStub struct {
	stubReplier

	commands   []types.MarkdownReplyCommand
	failAt     int
	duplicates int
}

func (s *recordingMarkdownReplyStub) SendMarkdownReply(context.Context, types.MarkdownReplyCommand) error {
	return nil
}

func (s *recordingMarkdownReplyStub) SendMarkdownReplyConfirmed(_ context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	s.commands = append(s.commands, command)
	if s.failAt > 0 && len(s.commands) == s.failAt {
		return irisreply.DeliveryUnknown, nil
	}

	if len(s.commands) <= s.duplicates {
		return irisreply.DeliveryDuplicate, nil
	}

	return irisreply.DeliveryFresh, nil
}

func TestSplitReplyTextKeepsShortTextWhole(t *testing.T) {
	if got := splitReplyText("짧은 답변", 100); len(got) != 1 || got[0] != "짧은 답변" {
		t.Fatalf("splitReplyText() = %#v, want one unchanged part", got)
	}
}

func TestSplitReplyTextPacksLinesWithinLimit(t *testing.T) {
	paragraph := strings.Repeat("가", 30)
	text := strings.Join([]string{paragraph, paragraph, "", paragraph, paragraph, paragraph}, "\n")

	parts := splitReplyText(text, 70)

	if len(parts) < 2 {
		t.Fatalf("splitReplyText() = %d parts, want several", len(parts))
	}

	for i, part := range parts {
		if n := utf8.RuneCountInString(part); n > 70 || strings.TrimSpace(part) == "" {
			t.Fatalf("part %d has %d runes or is blank: %q", i, n, part)
		}
	}

	if got := strings.ReplaceAll(strings.Join(parts, "\n"), "\n", ""); got != strings.ReplaceAll(text, "\n", "") {
		t.Fatalf("joined parts lost content: %q", got)
	}
}

func TestSplitReplyTextReopensCodeFenceAcrossParts(t *testing.T) {
	lines := make([]string, 0, 16)

	lines = append(lines, "설명", "```python")

	for range 12 {
		lines = append(lines, "print('hello world')")
	}

	lines = append(lines, "```", "끝")

	parts := splitReplyText(strings.Join(lines, "\n"), 80)

	if len(parts) < 2 {
		t.Fatalf("splitReplyText() = %d parts, want several", len(parts))
	}

	for i, part := range parts {
		if strings.Count(part, "```")%2 != 0 {
			t.Fatalf("part %d has unbalanced code fences: %q", i, part)
		}

		if utf8.RuneCountInString(part) > 80 {
			t.Fatalf("part %d exceeds limit: %q", i, part)
		}
	}

	if !strings.HasPrefix(parts[1], "```python\n") {
		t.Fatalf("second part = %q, want reopened python fence", parts[1])
	}
}

func TestSplitReplyTextBoundsOverlongFenceLines(t *testing.T) {
	for _, opening := range []string{"```" + strings.Repeat("x", 90), strings.Repeat("`", 90)} {
		text := opening + "\n" + strings.Repeat("코드\n", 60) + "```"

		parts := splitReplyText(text, 100)

		for i, part := range parts {
			if utf8.RuneCountInString(part) > 100 {
				t.Fatalf("opening %q part %d exceeds limit: %q", opening[:5], i, part)
			}
		}

		if len(parts) < 2 {
			t.Fatalf("opening %q gave %d parts, want several", opening[:5], len(parts))
		}
	}
}

func TestSplitReplyTextHardSplitsOverlongLine(t *testing.T) {
	text := strings.Repeat("나", 250)

	parts := splitReplyText(text, 100)

	if len(parts) != 3 || strings.Join(parts, "") != text {
		t.Fatalf("splitReplyText() = %d parts, want 3 exact slices", len(parts))
	}
}

func TestSendStagedAnswerConfirmedSplitsOverlongReply(t *testing.T) {
	replier := &recordingMarkdownReplyStub{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})
	meta := &types.MessageContext{UserID: "12345", SenderName: testCanonicalMentionNickname, RoomType: "OM", CanonicalMessageID: "message:split"}
	body := strings.Repeat(strings.Repeat("다", 1000)+"\n", 30)
	staged := usage.StagedReply{
		RoomID: captureTestRoomID, ThreadID: captureTestThreadID, CanonicalMessageID: "message:split",
		ClientRequestID: "split-request", ReplyText: "@" + testCanonicalMentionNickname + "\n\n" + body,
	}

	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, true)

	if !sent || outcome != botanswer.DeliveryFresh {
		t.Fatalf("sendStagedAnswerConfirmed() = %v, %v, want fresh/true", outcome, sent)
	}

	if len(replier.commands) < 3 {
		t.Fatalf("sent %d parts, want at least 3", len(replier.commands))
	}

	for i, command := range replier.commands {
		want := irisreply.ClientRequestID(&types.MessageContext{CanonicalMessageID: "message:split"}, "answer-part", i)
		if command.ClientRequestID != want || command.RoomID != captureTestRoomID || command.ThreadID != captureTestThreadID {
			t.Fatalf("part %d command = %#v, want id %q in the staged room and thread", i, command, want)
		}

		if utf8.RuneCountInString(command.Markdown) > maxReplyPartRunes {
			t.Fatalf("part %d exceeds %d runes", i, maxReplyPartRunes)
		}

		if (command.Mention != nil) != (i == 0) {
			t.Fatalf("part %d mention = %#v, want mention only on the first part", i, command.Mention)
		}
	}
}

func TestSendStagedAnswerConfirmedReportsFreshWhenRetryDeliversRemainingParts(t *testing.T) {
	for _, tc := range []struct {
		duplicates int
		want       botanswer.DeliveryOutcome
	}{{duplicates: 2, want: botanswer.DeliveryFresh}, {duplicates: 100, want: botanswer.DeliveryDuplicate}} {
		replier := &recordingMarkdownReplyStub{duplicates: tc.duplicates}
		svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
			MarkdownReplier: replier,
		})
		staged := usage.StagedReply{
			RoomID: captureTestRoomID, CanonicalMessageID: "message:split-retry",
			ClientRequestID: "split-retry", ReplyText: strings.Repeat(strings.Repeat("마", 1000)+"\n", 30),
		}

		outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false)

		if !sent || outcome != tc.want {
			t.Fatalf("duplicates=%d: got %v, %v, want %v/true", tc.duplicates, outcome, sent, tc.want)
		}
	}
}

func TestSendStagedAnswerConfirmedRejectsSplitWithoutCanonicalMessageID(t *testing.T) {
	replier := &recordingMarkdownReplyStub{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})
	staged := usage.StagedReply{
		RoomID: captureTestRoomID, ClientRequestID: "split-no-id", ReplyText: strings.Repeat(strings.Repeat("바", 1000)+"\n", 30),
	}

	if _, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false); sent || len(replier.commands) != 0 {
		t.Fatalf("sent=%v after %d parts, want visible failure before sending", sent, len(replier.commands))
	}
}

func TestSendStagedArtifactSplitsOverlongCompanionText(t *testing.T) {
	replier := &recordingMarkdownReplyStub{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})
	companion := usage.StagedReply{
		RoomID: captureTestRoomID, CanonicalMessageID: "message:companion",
		ClientRequestID: irisreply.ClientRequestID(&types.MessageContext{CanonicalMessageID: "message:companion"}, "artifact-summary", 0),
		ReplyText:       strings.Repeat(strings.Repeat("사", 1000)+"\n", 30),
	}

	if _, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, companion, false); !sent || len(replier.commands) < 3 {
		t.Fatalf("sent=%v with %d parts, want the companion split", sent, len(replier.commands))
	}

	seen := map[string]bool{}

	for _, command := range replier.commands {
		if command.ClientRequestID == "" || seen[command.ClientRequestID] {
			t.Fatalf("part id %q is empty or reused", command.ClientRequestID)
		}

		seen[command.ClientRequestID] = true
	}
}

func TestServiceAskDeliversOverlongGeneratedAnswerInParts(t *testing.T) {
	body := strings.TrimSuffix(strings.Repeat(strings.Repeat("아", 999)+"\n", 20), "\n")
	replier := &recordingMarkdownReplyStub{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, body)}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskTestCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if len(replier.commands) < 2 {
		t.Fatalf("sent %d messages, want the 20,000-rune answer split", len(replier.commands))
	}

	joined := make([]string, 0, len(replier.commands))

	for i, command := range replier.commands {
		if utf8.RuneCountInString(command.Markdown) > maxReplyPartRunes {
			t.Fatalf("part %d exceeds %d runes", i, maxReplyPartRunes)
		}

		joined = append(joined, command.Markdown)
	}

	if !strings.Contains(strings.Join(joined, "\n"), body) {
		t.Fatal("delivered parts do not contain the whole generated answer")
	}
}

func TestSendStagedAnswerConfirmedStopsAtFailedPart(t *testing.T) {
	replier := &recordingMarkdownReplyStub{failAt: 2}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		MarkdownReplier: replier,
	})
	staged := usage.StagedReply{
		RoomID: captureTestRoomID, CanonicalMessageID: "message:split-fail",
		ClientRequestID: "split-fail", ReplyText: strings.Repeat(strings.Repeat("라", 1000)+"\n", 30),
	}

	_, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false)

	if sent || len(replier.commands) != 2 {
		t.Fatalf("sent=%v after %d parts, want failure after the second part", sent, len(replier.commands))
	}
}

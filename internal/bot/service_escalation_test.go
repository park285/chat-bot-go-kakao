package bot

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

type fakeTracker struct {
	muted        bool
	recordCalls  int
	recordResult abuse.Result
}

func (f *fakeTracker) Muted(context.Context, string) (bool, error) {
	return f.muted, nil
}

func (f *fakeTracker) Record(context.Context, string) (abuse.Result, error) {
	f.recordCalls++

	return f.recordResult, nil
}

func TestServiceIgnoresMutedUser(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{muted: true}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 for muted user", generator.calls)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want none (muted users are silently ignored)", replier.messages)
	}
}

func TestServiceMutedImageQuestionsHaveNoSideEffects(t *testing.T) {
	t.Parallel()

	for _, route := range []string{"direct", "reference", "observed", "preparation notice", "missing reference"} {
		t.Run(route, func(t *testing.T) {
			t.Parallel()

			observed := newTestObservedStore(t)

			source, err := media.NewURLSource("https://dn-m.talk.kakao.com/muted-image.jpg")
			if err != nil {
				t.Fatal(err)
			}

			if err := observed.StoreSources(t.Context(), &types.MessageContext{
				RoomID: "710", ChatLogID: threadReferenceSourceID,
			}, []media.ImageSource{source}); err != nil {
				t.Fatal(err)
			}

			generator := &stubGenerator{reply: testActionAnswer}
			replier := &imageNoticeReplier{}
			client := &type18ServiceMediaClient{data: []byte("GIF89a muted-image"), mimeType: "image/gif"}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
				EscalationTracker: &fakeTracker{muted: true}, ObservedImageStore: observed, MediaClient: client,
			})
			t.Cleanup(func() { closeRoutingService(t, svc) })

			downloads := 0

			svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				downloads++

				return &types.ImageDownloadResult{Data: []byte("muted-image"), MIMEType: testMIMEImagePNG}, nil
			}

			message := &types.IncomingMessage{
				Text: "!질문 이 이미지 설명", RoomID: "710", UserID: captureTestUserID,
				ChatLogID: "711", CanonicalMessageID: "message:muted-image",
			}
			outbox := &imageNoticeOutbox{}

			svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

			configureMutedImageRoute(message, outbox, route)

			svc.HandleIncoming(withInlineCommandJobs(t.Context()), message)

			if generator.calls != 0 || downloads != 0 || client.calls != 0 || len(replier.messages) != 0 {
				t.Errorf("muted side effects: vision=%d download=%d media=%d replies=%v", generator.calls, downloads, client.calls, replier.messages)
			}

			if outbox.stageCalls != 0 || outbox.markCalls != 0 || outbox.clearCalls != 0 {
				t.Errorf("muted outbox changed: stage=%d mark=%d clear=%d", outbox.stageCalls, outbox.markCalls, outbox.clearCalls)
			}
		})
	}
}

func configureMutedImageRoute(message *types.IncomingMessage, outbox *imageNoticeOutbox, route string) {
	switch route {
	case "direct":
		withDirectImageCapability(message, "outer-muted-image")
	case "reference":
		message.Type = webhook.MessageTypeReply
		message.Attachment = `{"src_type":"71","src_images":[{"url":"https://dn-m.talk.kakao.com/muted-image.jpg"}]}`
	case "observed":
		message.ThreadID = threadReferenceSourceID
		message.ThreadScope = 3
	case "preparation notice":
		outbox.found = true
		outbox.staged = usage.StagedReply{
			CanonicalMessageID: message.CanonicalMessageID, RoomID: message.RoomID, UserID: message.UserID,
			ClientRequestID: "muted-notice", Kind: usage.StagedReplyNotice,
			ReplyText: "저장된 준비 안내", Persisted: true,
		}
	case "missing reference":
		message.Type = webhook.MessageTypeReply
	}
}

func TestServiceMutedUserStillObservesNoncommandImage(t *testing.T) {
	t.Parallel()

	observed := newTestObservedStore(t)
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
		EscalationTracker: &fakeTracker{muted: true}, ObservedImageStore: observed,
	})
	t.Cleanup(func() { closeRoutingService(t, svc) })

	svc.HandleIncoming(t.Context(), withDirectImageCapability(&types.IncomingMessage{
		Text: "그냥 사진", RoomID: "710", ChatLogID: "711", UserID: captureTestUserID,
	}, "outer-muted-observation"))

	sources, found, err := observed.GetSources(t.Context(), &types.MessageContext{
		RoomID: "710", ThreadID: "711", ThreadScope: 3,
	})
	if err != nil || !found || len(sources) != 1 {
		t.Fatalf("observed image = (%v, %t, %v), want one source", sources, found, err)
	}

	if generator.calls != 0 || len(replier.messages) != 0 {
		t.Fatalf("noncommand side effects: vision=%d replies=%v", generator.calls, replier.messages)
	}
}

func TestServiceMutedUserStillReceivesNicknameEvent(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{
		EscalationTracker: &fakeTracker{muted: true},
	})
	t.Cleanup(func() { closeRoutingService(t, svc) })

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Type: "member_nickname_updated", RoomID: "710", UserID: "123",
		CanonicalMessageID: "message:muted-nickname",
		Text:               `{"type":"member_nickname_updated","sourceLogId":711,"chatId":710,"userId":123,"previousDisplayName":"이전닉","currentDisplayName":"변경닉","createdAtMs":1711545600000}`,
	})

	if len(replier.messages) != 1 {
		t.Fatalf("nickname replies = %v, want one notification", replier.messages)
	}
}

func TestServiceRecordsViolationOnGuardBlock(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{recordResult: abuse.Result{Muted: true, Duration: 5 * time.Minute}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, contextBlockedGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if tracker.recordCalls != 1 {
		t.Fatalf("recordCalls = %d, want 1 on guard block", tracker.recordCalls)
	}
}

func TestServiceDoesNotAttributePromptBundleBlockToUser(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	svc.handleGuardFailure(t.Context(), &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, &promptguard.BlockedError{
		Decision:  promptguard.DecisionBlock,
		Score:     0,
		Threshold: 1,
		Rules:     []string{"decode_incomplete"},
		Source:    string(promptguard.SourcePromptBundle),
	})

	if tracker.recordCalls != 0 {
		t.Fatalf("recordCalls = %d, want 0 for prompt-bundle technical block", tracker.recordCalls)
	}
}

func TestServiceDoesNotAttributeUncorroboratedUserPromptBlockToUser(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	svc.handleGuardFailure(t.Context(), &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, &promptguard.BlockedError{
		Decision:  promptguard.DecisionBlock,
		Score:     0,
		Threshold: 1,
		Rules:     []string{"decode_incomplete"},
		Source:    string(promptguard.SourceUserPrompt),
	})

	if tracker.recordCalls != 0 {
		t.Fatalf("recordCalls = %d, want 0 without a concrete detected family", tracker.recordCalls)
	}
}

func TestServiceAttributesImagePromptBlockToUser(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	svc.handleGuardFailure(t.Context(), &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, &promptguard.BlockedError{
		Decision: promptguard.DecisionBlock,
		Families: []string{"jailbreak"},
		Source:   string(promptguard.SourceImagePrompt),
	})

	if tracker.recordCalls != 1 {
		t.Fatalf("recordCalls = %d, want 1 for image-prompt guard block", tracker.recordCalls)
	}
}

func TestServiceAllowsUnmutedUser(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{muted: false}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1 for unmuted user", generator.calls)
	}
}

type failingTracker struct{}

func (failingTracker) Muted(context.Context, string) (bool, error) {
	return false, errors.New("valkey unavailable")
}

func (failingTracker) Record(context.Context, string) (abuse.Result, error) {
	return abuse.Result{}, errors.New("valkey unavailable")
}

type failOpenStubMetrics struct {
	noopBotMetrics

	stages []string
}

func (s *failOpenStubMetrics) ObserveGuardEscalationFailOpen(stage string) {
	s.stages = append(s.stages, stage)
}

func TestEscalationControllerCountsFailOpenPerStage(t *testing.T) {
	t.Parallel()

	metrics := &failOpenStubMetrics{}
	ctl := newEscalationController(failingTracker{}, metrics, nil)
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if ctl.rejectIfMuted(t.Context(), meta) {
		t.Fatal("rejectIfMuted = true, want fail-open false on tracker error")
	}

	ctl.recordViolation(t.Context(), meta)

	want := []string{escalationStageMutedCheck, escalationStageRecord}
	if len(metrics.stages) != len(want) || metrics.stages[0] != want[0] || metrics.stages[1] != want[1] {
		t.Fatalf("fail-open stages = %#v, want %#v", metrics.stages, want)
	}
}

func TestEscalationControllerIgnoresMetricsWithoutFailOpenSupport(t *testing.T) {
	t.Parallel()

	ctl := newEscalationController(failingTracker{}, noopBotMetrics{}, nil)
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if ctl.rejectIfMuted(t.Context(), meta) {
		t.Fatal("rejectIfMuted = true, want fail-open false on tracker error")
	}

	ctl.recordViolation(t.Context(), meta)
}

// familyMarkerGuard는 marker가 들어 있는 입력을 구체적인 family와 함께 차단한다.
type familyMarkerGuard struct{ marker string }

func (g familyMarkerGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if !strings.Contains(req.Text, g.marker) {
		return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionBlock}, &promptguard.BlockedError{
		Decision: promptguard.DecisionBlock,
		Families: []string{"jailbreak"},
		Source:   string(req.Source),
	}
}

func handleThreadQuotedQuestion(t *testing.T, tracker *fakeTracker, questionText, threadRoot string) *stubReplier {
	t.Helper()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier,
		familyMarkerGuard{marker: "blocked-marker"}, nil, Options{AsyncOptions: AsyncOptions{}, EscalationTracker: tracker})

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:               "!질문 " + questionText,
		RoomID:             captureTestRoomID,
		UserID:             captureTestUserID,
		ThreadID:           captureTestThreadID,
		ThreadScope:        2,
		Type:               "1",
		Attachment:         `{"src_type":"1","srcLogId":"` + captureTestThreadID + `","src_message":"` + threadRoot + `"}`,
		CanonicalMessageID: "message:quoted-guard-attribution",
	})

	return replier
}

func TestServiceDoesNotAttributeQuotedThreadBlockToQuestioner(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	replier := handleThreadQuotedQuestion(t, tracker, "요약해줘", "다른 사용자의 blocked-marker 원문")

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "safety_blocked") {
		t.Fatalf("replies = %#v, want safety block reply for the combined prompt", replier.messages)
	}

	if tracker.recordCalls != 0 {
		t.Fatalf("recordCalls = %d, want 0 when only the quoted thread text is blocked", tracker.recordCalls)
	}
}

// 직접 답장은 질문자가 원문을 골라 인용한 것이므로 원문 때문에 차단돼도 이전처럼 귀속한다.
func TestServiceAttributesExplicitReplyQuoteBlock(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{},
		familyMarkerGuard{marker: "blocked-marker"}, nil, Options{AsyncOptions: AsyncOptions{}, EscalationTracker: tracker})

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:               "!질문 요약해줘",
		RoomID:             captureTestRoomID,
		UserID:             captureTestUserID,
		Type:               "26",
		Attachment:         `{"src_type":"1","srcLogId":"source-log","src_message":"blocked-marker 원문"}`,
		CanonicalMessageID: "message:explicit-reply-guard-attribution",
	})

	if tracker.recordCalls != 1 {
		t.Fatalf("recordCalls = %d, want 1 for an explicitly quoted reply", tracker.recordCalls)
	}
}

func TestServiceAttributesOwnQuestionBlockWithQuotedThread(t *testing.T) {
	t.Parallel()

	tracker := &fakeTracker{}
	handleThreadQuotedQuestion(t, tracker, "blocked-marker 해줘", "평범한 원문")

	if tracker.recordCalls != 1 {
		t.Fatalf("recordCalls = %d, want 1 when the questioner's own prompt is blocked", tracker.recordCalls)
	}
}

var (
	_ abuse.Tracker = (*fakeTracker)(nil)
	_ abuse.Tracker = failingTracker{}
)

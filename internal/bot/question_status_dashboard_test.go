package bot

import (
	"context"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type statusQuotaRepo struct {
	used     int
	err      error
	reserves int
}

func (r *statusQuotaRepo) Reserve(context.Context, string, time.Time, int) (quota.ReserveResult, error) {
	r.reserves++

	return quota.ReserveResult{}, nil
}

func (*statusQuotaRepo) Release(context.Context, string, time.Time) error { return nil }

func (r *statusQuotaRepo) GetUsage(context.Context, string, time.Time) (int, error) {
	return r.used, r.err
}

// statusUsageRepo는 exact-reply outbox의 first-writer 저장과 전달 확정 시 usage 확정을 흉내 낸다.
type statusUsageRepo struct {
	daily     usage.DailyUsage
	getErr    error
	stageErrs []error
	staged    map[string]usage.StagedReply
	delivered map[string]int64
	prunes    int
}

func (r *statusUsageRepo) Get(context.Context, string) (usage.DailyUsage, error) {
	return r.daily, r.getErr
}

func (r *statusUsageRepo) LoadReply(_ context.Context, messageID string) (usage.StagedReply, bool, error) {
	staged, found := r.staged[messageID]

	return staged, found, nil
}

func (r *statusUsageRepo) StageReply(_ context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	if len(r.stageErrs) > 0 {
		err := r.stageErrs[0]

		r.stageErrs = r.stageErrs[1:]

		if err != nil {
			return usage.StagedReply{}, err
		}
	}

	if existing, found := r.staged[staged.CanonicalMessageID]; found {
		return existing, nil
	}

	if r.staged == nil {
		r.staged = make(map[string]usage.StagedReply)
	}

	staged.Persisted = true
	r.staged[staged.CanonicalMessageID] = staged

	return staged, nil
}

func (r *statusUsageRepo) MarkReplyDelivered(_ context.Context, messageID string) error {
	staged, found := r.staged[messageID]
	if !found {
		return errors.New("mark question reply delivered: staged reply is missing")
	}

	tokens, err := usage.CanonicalTokens(int64(staged.TotalTokens), int64(staged.InputTokens), int64(staged.OutputTokens))
	if err != nil {
		return fmt.Errorf("canonicalize delivered usage: %w", err)
	}

	staged.Delivered = true
	r.staged[messageID] = staged

	if r.delivered == nil {
		r.delivered = make(map[string]int64)
	}

	if _, exists := r.delivered[messageID]; !exists {
		r.delivered[messageID] = tokens
	}

	return nil
}

func (*statusUsageRepo) ClearReply(context.Context, string) error { return nil }

func (*statusUsageRepo) BlockReply(context.Context, string) error { return nil }

func (r *statusUsageRepo) PruneBefore(context.Context, time.Time, int) (int64, error) {
	r.prunes++

	return 0, nil
}

func TestQuestionStatusDashboardIncludesPersonalizedFieldsAndFullHelp(t *testing.T) {
	messages, err := messageprovider.NewFromYAML(`
bot:
  usage: "all current help categories"
  status:
    dashboard: "{Name}|{Thread}|{Image}|{Usage}|{Help}"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	preferences := &stubUserPreferences{threadReplies: false, threadRepliesSet: true}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})

	svc.messages = messages
	svc.questionStatus = question.State{
		Usage:         &statusUsageRepo{daily: usage.DailyUsage{Tokens: 2500}},
		LookupTimeout: time.Second,
	}

	meta := &types.MessageContext{UserID: captureTestUserID, SenderName: "\n테\t스트\x00", ThreadID: captureTestThreadID, ThreadScope: 2}
	got := questionStatusDashboard(t.Context(), svc, meta)

	for _, want := range []string{"테스트", "OFF", "비활성", "2500 토큰", questionhelp.CurrentCatalog().TextCommand, "!세션 핀 <번호>"} {
		if !strings.Contains(got, want) {
			t.Fatalf("dashboard = %q, want %q", got, want)
		}
	}

	if strings.Contains(got, "all current help categories") {
		t.Fatalf("dashboard = %q, want catalog help instead of message-provider help", got)
	}

	if !meta.ThreadRepliesKnown || meta.ThreadRepliesEnabled {
		t.Fatalf("dashboard route preference = known %v enabled %v, want known OFF", meta.ThreadRepliesKnown, meta.ThreadRepliesEnabled)
	}
}

func TestRepositoryQuestionStatusDashboardUsesCompactPlaintextCard(t *testing.T) {
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	compact := messages.Get("bot.status.dashboard",
		messageprovider.P("Name", "테스트"),
		messageprovider.P("Thread", "OFF"),
		messageprovider.P("Image", "1/3"),
		messageprovider.P("Usage", "2000 토큰"),
		messageprovider.P("Help", "all help categories"),
	)

	for _, want := range []string{"════════════════════", "⭐【AI 현황】", "👤 테스트", "💬", "🎨", "⚡", "아래 명령어 카드"} {
		if !strings.Contains(compact, want) {
			t.Fatalf("compact dashboard = %q, want %q", compact, want)
		}
	}

	if strings.Contains(compact, "all help categories") {
		t.Fatalf("compact dashboard = %q, do not want plaintext help", compact)
	}

	fallback := messages.Get("bot.status.dashboard_with_help",
		messageprovider.P("Name", "테스트"),
		messageprovider.P("Thread", "OFF"),
		messageprovider.P("Image", "1/3"),
		messageprovider.P("Usage", "2000 토큰"),
		messageprovider.P("Help", "all help categories"),
	)
	if !strings.Contains(fallback, "📖 《사용법》") || !strings.Contains(fallback, "all help categories") {
		t.Fatalf("fallback dashboard = %q, want full plaintext help", fallback)
	}

	help := questionhelp.Plaintext()
	if !strings.Contains(help, "이미지 첨부 + !질문") || !strings.Contains(help, "이미지에 답장 + !질문") {
		t.Fatalf("question help = %q, want current image analysis command", help)
	}

	for _, unwanted := range []string{"72시간", "이미지 재사용", "이미지 분석·재사용"} {
		if strings.Contains(help, unwanted) {
			t.Fatalf("question help = %q, do not want unverified guidance %q", help, unwanted)
		}
	}
}

func TestThreadPreferenceFailurePreservesInboundRouteAndStatusIsUnavailable(t *testing.T) {
	preferences := &stubUserPreferences{threadRepliesErr: errors.New("db unavailable")}
	svc := &Service{
		serviceCoreDeps:      &serviceCoreDeps{userPreferences: preferences},
		questionStatus:       question.State{LookupTimeout: time.Second},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}
	meta := &types.MessageContext{ThreadID: captureTestThreadID, ThreadScope: 2, UserID: captureTestUserID}

	loadThreadReplyPreference(t.Context(), svc, meta)

	threadID, scope := meta.OutboundThread()

	if threadID != captureTestThreadID || scope != 2 {
		t.Fatalf("OutboundThread() = (%q,%d), want inbound thread preserved", threadID, scope)
	}

	if got := threadStatus(t.Context(), svc, meta); got != question.StatusUnavailable {
		t.Fatalf("threadStatus() = %q, want %q", got, question.StatusUnavailable)
	}
}

func TestAskUsageLoadsOffPreferenceAndRoutesToRoot(t *testing.T) {
	preferences := &stubUserPreferences{threadRepliesSet: true, threadReplies: false}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: testAskBare, RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	})

	if preferences.threadReplyReads != 1 {
		t.Fatalf("thread preference reads = %d, want 1", preferences.threadReplyReads)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1", len(replier.commands))
	}

	if command := replier.commands[0]; command.ThreadID != "" || command.ThreadScope != 0 {
		t.Fatalf("reply route = (%q,%d), want room root", command.ThreadID, command.ThreadScope)
	}
}

func TestImageStatusUsesRuntimeLimitAndExemption(t *testing.T) {
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	svc := &Service{
		quotaEnforcer: quota.NewEnforcer(&statusQuotaRepo{used: 3}, 7, nil),
		serviceRuntimeConfig: &serviceRuntimeConfig{
			imageQuotaExemptUsers: map[string]struct{}{},
		},
	}

	if got := imageStatus(t.Context(), svc, meta); got != "3/7" {
		t.Fatalf("imageStatus() = %q, want runtime snapshot", got)
	}

	svc.imageQuotaExemptUsers[captureTestUserID] = struct{}{}
	if got := imageStatus(t.Context(), svc, meta); got != "한도 제외" {
		t.Fatalf("imageStatus() = %q, want exemption", got)
	}
}

func TestThreadReplyTogglePersistsAndConfirmsNewRoute(t *testing.T) {
	messages, err := messageprovider.NewFromYAML(`
bot:
  thread:
    disabled: "root replies enabled"
    toggle_failed: "failed"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	preferences := &stubUserPreferences{}
	replier := &stubReplier{}
	svc := &Service{
		serviceCoreDeps:      &serviceCoreDeps{userPreferences: preferences, irisClient: replier, messages: messages},
		questionStatus:       question.State{LookupTimeout: time.Second},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}
	meta := &types.MessageContext{UserID: captureTestUserID, ThreadID: captureTestThreadID, ThreadScope: 2}

	handleThreadReplyToggle(t.Context(), svc, meta, false)

	if preferences.setThreadCalls != 1 || preferences.setThreadReplies || !meta.ThreadRepliesKnown || meta.ThreadRepliesEnabled {
		t.Fatalf("persisted preference = calls %d, set %v, known %v, enabled %v", preferences.setThreadCalls, preferences.setThreadReplies, meta.ThreadRepliesKnown, meta.ThreadRepliesEnabled)
	}

	if len(replier.commands) != 1 || replier.commands[0].ThreadID != "" || replier.commands[0].ThreadScope != 0 {
		t.Fatalf("confirmation route = %#v, want room root", replier.commands)
	}
}

func TestIgnoredAndObservationOnlyMessagesSkipThreadPreferenceRead(t *testing.T) {
	for _, test := range []struct {
		name string
		msg  *types.IncomingMessage
	}{
		{name: "ordinary ignored text", msg: &types.IncomingMessage{Text: "ordinary text", RoomID: captureTestRoomID, UserID: captureTestUserID}},
		{name: "plain observed image", msg: &types.IncomingMessage{Text: "plain image", RoomID: captureTestRoomID, UserID: captureTestUserID, Type: image.ImageMessageType, Attachment: `{"url":"https://example.test/image.jpg"}`}},
		{name: "member identity event", msg: &types.IncomingMessage{Text: "!질문 command-looking event", RoomID: captureTestRoomID, UserID: captureTestUserID, Type: iris.EventTypeMemberNicknameUpdated}},
	} {
		t.Run(test.name, func(t *testing.T) {
			preferences := &stubUserPreferences{threadReadBlock: make(chan struct{})}
			svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
			done := make(chan struct{})

			go func() {
				svc.HandleIncoming(t.Context(), test.msg)
				close(done)
			}()

			select {
			case <-done:
			case <-time.After(time.Second):
				t.Fatal("ignored input blocked on thread preference read")
			}

			if preferences.threadReplyReads != 0 {
				t.Fatalf("thread preference reads = %d, want 0", preferences.threadReplyReads)
			}
		})
	}
}

func TestAcceptedOutboundCommandLoadsThreadPreference(t *testing.T) {
	started := make(chan struct{}, 1)
	release := make(chan struct{})
	preferences := &stubUserPreferences{threadReadStart: started, threadReadBlock: release}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{reply: "ok"}, &stubReplier{}, allowGuard{}, nil, Options{})
	done := make(chan struct{})

	go func() {
		svc.HandleIncoming(t.Context(), &types.IncomingMessage{Text: "!질문 hello", RoomID: captureTestRoomID, UserID: captureTestUserID})
		close(done)
	}()

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("accepted outbound command did not read thread preference")
	}

	select {
	case <-done:
		t.Fatal("accepted command passed preference gate before read completed")
	default:
	}

	close(release)

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("accepted command did not resume after preference read")
	}

	if preferences.threadReplyReads != 1 {
		t.Fatalf("thread preference reads = %d, want 1", preferences.threadReplyReads)
	}
}

func TestThreadReplyToggleConfirmationFailureReportsRetry(t *testing.T) {
	messages, err := messageprovider.NewFromYAML(`
bot:
  thread:
    disabled: "root replies enabled"
    toggle_failed: "failed"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	reports := 0
	svc := &Service{
		serviceCoreDeps: &serviceCoreDeps{userPreferences: &stubUserPreferences{}, irisClient: &stubReplier{err: errors.New("send failed")}, messages: messages},
		questionStatus: question.State{
			LookupTimeout: time.Second,
			ReportFailure: func(context.Context) { reports++ },
		},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}

	handleThreadReplyToggle(t.Context(), svc, &types.MessageContext{UserID: captureTestUserID}, false)

	if reports != 1 {
		t.Fatalf("processing failure reports = %d, want 1", reports)
	}
}

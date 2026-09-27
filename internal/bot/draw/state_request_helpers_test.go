package draw

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type drawTestRuntime struct {
	reserveQuota           func(context.Context, string) (int, *QuotaExceeded, bool, error)
	releaseQuota           func(context.Context, string, QuotaReservation) bool
	finalizeAnswer         func(context.Context, *types.MessageContext, string, string, cliproxy.TokenUsage, string) bool
	sendResponseMention    func(context.Context, *types.MessageContext, string)
	sendReplyWithPolicy    func(context.Context, *types.MessageContext, string, types.ReplyPolicy) bool
	isImageQuotaExemptRoom func(*types.MessageContext) bool
	isImageQuotaExemptUser func(*types.MessageContext) bool
}

var _ Runtime = (*drawTestRuntime)(nil)

func (r *drawTestRuntime) DownloadDrawImage(context.Context, string) (*types.ImageDownloadResult, error) {
	return &types.ImageDownloadResult{}, nil
}

func (r *drawTestRuntime) ReserveQuota(ctx context.Context, userID string) (QuotaReservation, *QuotaExceeded, bool, error) {
	if r.reserveQuota == nil {
		return QuotaReservation{Remaining: -1}, nil, false, nil //nolint:nilnil // quota 미설정 시 (-1,nil,false,nil)은 production 어댑터와 동일한 "no quota" sentinel이다.
	}

	remaining, exceeded, unavailable, err := r.reserveQuota(ctx, userID)

	return QuotaReservation{Remaining: remaining}, exceeded, unavailable, err //nolint:nilnil // 테스트 더블은 주입된 quota error와 상세를 그대로 반환해 호출측 계약을 보존한다.
}

func (r *drawTestRuntime) ReleaseQuota(ctx context.Context, userID string, reservation QuotaReservation) bool {
	if r.releaseQuota != nil {
		return r.releaseQuota(ctx, userID, reservation)
	}

	return true
}

func (r *drawTestRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return context.WithTimeout(ctx, timeout)
}

func (r *drawTestRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r *drawTestRuntime) AcquireUserLock(context.Context, *types.MessageContext, types.LockScope, time.Duration) (func(), bool) {
	return func() {}, true
}

func (r *drawTestRuntime) ImageLockTimeout() time.Duration {
	return drawImageTimeout
}

func (r *drawTestRuntime) RejectIfBanned(*types.MessageContext) bool {
	return false
}

func (r *drawTestRuntime) ResolveActiveSessionUnderLock(context.Context, *types.MessageContext) bool {
	return true
}

func (r *drawTestRuntime) ObserveIgnoredCommand() {}

func (r *drawTestRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	if r.sendReplyWithPolicy == nil {
		return true
	}

	return r.sendReplyWithPolicy(ctx, meta, message, policy)
}

func (r *drawTestRuntime) NotifyDrawQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.SendReplyWithPolicy(ctx, meta, "bot.draw.queue_full", types.ReplyPolicy{FailureLog: failureLog})
}

func (r *drawTestRuntime) SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	if r.sendResponseMention != nil {
		r.sendResponseMention(ctx, meta, failureLog)
	}
}

func (r *drawTestRuntime) HandleGuardFailure(context.Context, *types.MessageContext, error) {}

func (r *drawTestRuntime) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) bool {
	if r.finalizeAnswer == nil {
		return true
	}

	return r.finalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r *drawTestRuntime) LogImageDownloadFailure(string, error, string) {}

func (r *drawTestRuntime) IsImageQuotaExemptRoom(meta *types.MessageContext) bool {
	if r.isImageQuotaExemptRoom == nil {
		return false
	}

	return r.isImageQuotaExemptRoom(meta)
}

func (r *drawTestRuntime) IsImageQuotaExemptUser(meta *types.MessageContext) bool {
	if r.isImageQuotaExemptUser == nil {
		return false
	}

	return r.isImageQuotaExemptUser(meta)
}

type drawTestGuard struct {
	errBySource map[string]error
	calls       []string
}

func (g *drawTestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	source := string(req.Source)

	g.calls = append(g.calls, source+":"+req.Text)

	if err := g.errBySource[source]; err != nil {
		return promptguard.Evaluation{}, err
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type drawTestSessionStore struct {
	sess     session.Session
	err      error
	loads    int
	lastRoom string
	lastUser string
}

func (s *drawTestSessionStore) Load(_ context.Context, roomID, _, userID string) (session.Session, error) {
	s.loads++

	s.lastRoom = roomID
	s.lastUser = userID

	if s.err != nil {
		return session.Session{}, s.err
	}

	return s.sess, nil
}

type drawTestReplySender struct {
	err     error
	calls   int
	command types.ImageReplyCommand
}

func (s *drawTestReplySender) SendImageReply(_ context.Context, command types.ImageReplyCommand) error {
	s.calls++

	s.command = command

	if s.err != nil {
		return s.err
	}

	return nil
}

type drawTestMetrics struct {
	accepted           int
	generationFailures int
	drawAccepted       int
	drawQueueFull      int
}

func (m *drawTestMetrics) ObserveBotAskAccepted() {
	m.accepted++
}

func (m *drawTestMetrics) ObserveBotGenerationFailure() {
	m.generationFailures++
}

func (m *drawTestMetrics) ObserveDrawAccepted() {
	m.drawAccepted++
}

func (m *drawTestMetrics) ObserveDrawQueueFull() {
	m.drawQueueFull++
}

func TestFinalizeDrawStoresStateAndAppendsSessionAnswer(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	var (
		finalizedPrompt string
		finalizedAnswer string
	)

	ctrl := Controller{Deps: Deps{
		Runtime: &drawTestRuntime{
			finalizeAnswer: func(_ context.Context, _ *types.MessageContext, promptText, answer string, _ cliproxy.TokenUsage, _ string) bool {
				finalizedPrompt = promptText
				finalizedAnswer = answer

				return true
			},
		},
		DrawStates: store,
	}}
	request := drawGenerationRequest{
		edit:          &DrawImageEditRequest{Prompt: "make it night", PreviousPrompt: "day", EditCount: 1},
		previousState: &ImageState{Prompt: "day"},
	}
	result := &DrawImageResult{Text: "saved", ImageData: []byte("image"), MIMEType: testImageMimePng}

	ctrl.finalizeDraw(t.Context(), meta, "make it night", result, request)

	stored, ok, err := store.Get(t.Context(), meta)

	stored = requireStoredImageState(t, stored, ok, err, "stored draw state")

	if stored.Prompt != "day\nEdit request: make it night" || stored.EditCount != 2 || !bytes.Equal(stored.Image.Data, []byte("image")) {
		t.Fatalf("stored draw state = %#v, want edit state", stored)
	}

	if finalizedPrompt != "make it night" || finalizedAnswer != "이미지 수정 완료\nsaved" {
		t.Fatalf("finalized = prompt %q answer %q, want session answer", finalizedPrompt, finalizedAnswer)
	}
}

func TestFinalizeDrawLogsSessionFinalizeFailure(t *testing.T) {
	var logs bytes.Buffer

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	ctrl := Controller{Deps: Deps{
		Runtime: &drawTestRuntime{
			finalizeAnswer: func(context.Context, *types.MessageContext, string, string, cliproxy.TokenUsage, string) bool {
				return false
			},
		},
		Logger: slog.New(slog.NewJSONHandler(&logs, nil)),
	}}
	result := &DrawImageResult{Text: "saved", ImageData: []byte("image"), MIMEType: testImageMimePng}

	ctrl.finalizeDraw(t.Context(), meta, "draw a cat", result, drawGenerationRequest{})

	output := logs.String()
	if !strings.Contains(output, `"msg":"draw_session_finalize_failed"`) || !strings.Contains(output, `"room":"`+testRoomID+`"`) {
		t.Fatalf("logs = %s, want draw_session_finalize_failed with room", output)
	}
}

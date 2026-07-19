package answer

import (
	"context"
	"errors"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func (s *stubRuntime) ReportQuestionUsageFailure(context.Context) { s.usageFailureReports++ }

func (s *stubRuntime) HandleQuestionReplyError(_ context.Context, _ *messageContext, err error) {
	s.questionReplyErrors = append(s.questionReplyErrors, err)
	s.usageFailureReports++
}

func (s *stubRuntime) ReportQuestionDeliveryConflict(context.Context, *messageContext) {
	s.usageFailureReports++
}

func (s *stubRuntime) LoadQuestionReply(context.Context, *messageContext) (StagedReply, bool, error) {
	return s.stagedReply, s.stagedReplyFound, s.stagedReplyErr
}

func (s *stubRuntime) StageQuestionReply(_ context.Context, meta *messageContext, staged StagedReply) (StagedReply, error) {
	s.events = append(s.events, "record_usage")

	if s.recordUsageOK != nil && !*s.recordUsageOK {
		return StagedReply{}, errors.New("stage usage")
	}

	staged.UserID = meta.UserID
	staged.RoomID = meta.RoomID
	staged.ActiveSessionID = meta.ActiveSessionID
	staged.SessionThreadID = meta.SessionThreadKey()
	staged.CaptureThreadID = meta.CaptureThreadID()
	staged.MemoryEnabled = meta.MemoryEnabled
	staged.Persisted = true

	return staged, nil
}

func (s *stubRuntime) MarkQuestionReplyDelivered(context.Context, *messageContext, cliproxy.TokenUsage) bool {
	s.events = append(s.events, "finalize_usage")

	return true
}

func (s *stubRuntime) ClearQuestionReply(context.Context, *messageContext) bool {
	s.clearCalls++

	if s.clearOK != nil {
		return *s.clearOK
	}

	return true
}

func (s *stubRuntime) SendAnswerConfirmed(ctx context.Context, meta *messageContext, staged StagedReply) (DeliveryOutcome, bool) {
	s.sentStaged = append(s.sentStaged, staged)

	outcome := s.deliveryOutcome

	if outcome == DeliveryUnknown {
		outcome = DeliveryFresh
	}

	return outcome, s.SendAnswer(ctx, meta, staged.ReplyText)
}

func (s *stubRuntime) SendResponseMention(_ context.Context, _ *messageContext, _ string) {
	s.mentionSent = true
}

package pipeline

import (
	"context"
	"errors"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *stubRuntime) ReportQuestionUsageFailure(context.Context) { s.usageFailureReports++ }

func (s *stubRuntime) HandleQuestionReplyError(_ context.Context, _ *types.MessageContext, err error) {
	s.questionReplyErrors = append(s.questionReplyErrors, err)
	s.usageFailureReports++
}

func (s *stubRuntime) ReportQuestionDeliveryConflict(context.Context, *types.MessageContext) {
	s.usageFailureReports++

	s.deliveryConflicts++
}

func (s *stubRuntime) LoadQuestionReply(context.Context, *types.MessageContext) (contracts.StagedReply, bool, error) {
	return s.stagedReply, s.stagedReplyFound, s.stagedReplyErr
}

func (s *stubRuntime) StageQuestionReply(_ context.Context, meta *types.MessageContext, staged contracts.StagedReply) (contracts.StagedReply, error) {
	s.events = append(s.events, "record_usage")

	if s.recordUsageOK != nil && !*s.recordUsageOK {
		return contracts.StagedReply{}, errors.New("stage usage")
	}

	staged.UserID = meta.UserID
	staged.RoomID = meta.RoomID
	staged.CanonicalMessageID = meta.CanonicalMessageID
	staged.ActiveSessionID = meta.ActiveSessionID
	staged.SessionThreadID = meta.SessionThreadKey()

	return staged, nil
}

func (s *stubRuntime) MarkQuestionReplyDelivered(context.Context, *types.MessageContext) bool {
	s.events = append(s.events, "finalize_usage")

	return true
}

func (s *stubRuntime) ClearQuestionReply(context.Context, *types.MessageContext) bool {
	s.clearCalls++

	if s.clearOK != nil {
		return *s.clearOK
	}

	return true
}

func (s *stubRuntime) SendAnswerConfirmed(_ context.Context, _ *types.MessageContext, staged contracts.StagedReply, mention bool) (contracts.DeliveryOutcome, bool) {
	s.sentStaged = append(s.sentStaged, staged)
	s.events = append(s.events, "send_answer")
	s.answerSent = append(s.answerSent, staged.ReplyText)
	s.mentionSent = mention

	outcome := s.deliveryOutcome

	if outcome == contracts.DeliveryUnknown {
		outcome = contracts.DeliveryFresh
	}

	return outcome, true
}

func (s *stubRuntime) SendResponseMention(_ context.Context, _ *types.MessageContext, _ string) {
	s.responseMentionSent = true
}

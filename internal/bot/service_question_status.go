package bot

import (
	"context"
	"fmt"
	"log/slog"
	"sync"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

// loadUserPreferences는 user_preferences 행을 한 번 읽어 요청한 필드만 meta에 채운다. 조회가 실패하면 어느 필드도
// known으로 표시하지 않아 이후 단계가 기본 정책을 쓴다.
func loadUserPreferences(ctx context.Context, s *Service, meta *types.MessageContext, threadReplies, persona bool) {
	if meta == nil || (!threadReplies && !persona) {
		return
	}

	if s == nil || s.userPreferences == nil {
		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)
	defer cancel()

	prefs, err := s.userPreferences.Preferences(lookupCtx, meta.UserID)
	if err != nil {
		logUserPreferenceLookupFailure(s, meta, err)

		return
	}

	if threadReplies {
		meta.ThreadRepliesEnabled = prefs.ThreadRepliesEnabled
		meta.ThreadRepliesKnown = true
	}

	if persona {
		meta.PersonaID = prefs.PersonaID
		meta.PersonaKnown = true
	}
}

func logUserPreferenceLookupFailure(s *Service, meta *types.MessageContext, err error) {
	if s == nil || s.logger == nil || err == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	s.logger.Warn("user_preference_lookup_failed", slog.String("room", roomID), slog.Any("error", err))
}

func handleThreadReplyToggle(ctx context.Context, s *Service, meta *types.MessageContext, enabled bool) {
	if s == nil {
		return
	}

	if s.userPreferences == nil || meta == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.thread.toggle_failed"), types.ReplyPolicy{FailureLog: "send_thread_toggle_failure_message_failed"})

		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)
	err := s.userPreferences.SetThreadRepliesEnabled(lookupCtx, meta.UserID, enabled)

	cancel()

	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.thread.toggle_failed"), types.ReplyPolicy{FailureLog: "send_thread_toggle_failure_message_failed"})

		return
	}

	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true

	key := "bot.thread.disabled"

	if enabled {
		key = "bot.thread.enabled"
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), types.ReplyPolicy{FailureLog: "send_thread_toggle_confirmation_failed"}) {
		s.questionStatus.ReportProcessingFailure(ctx)
	}
}

func reportQuestionProcessingFailure(ctx context.Context, s *Service) {
	if s == nil {
		webhookinbox.ReportProcessingFailure(ctx)

		return
	}

	s.questionStatus.ReportProcessingFailure(ctx)
}

func questionStatusDashboard(ctx context.Context, s *Service, meta *types.MessageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, true)
}

func questionStatusCompactDashboard(ctx context.Context, s *Service, meta *types.MessageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, false)
}

func renderQuestionStatusDashboard(ctx context.Context, s *Service, meta *types.MessageContext, includeHelp bool) string {
	status := question.StatusSnapshot{Thread: question.StatusUnavailable, Image: question.StatusUnavailable, Usage: question.StatusUnavailable}
	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)

	defer cancel()

	var wg sync.WaitGroup

	wg.Go(func() {
		panicguard.Run(s.logger, goroutinelog.Contract, "question_status_thread", func() {
			status.Thread = threadStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		panicguard.Run(s.logger, goroutinelog.Contract, "question_status_image", func() {
			status.Image = imageStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		panicguard.Run(s.logger, goroutinelog.Contract, "question_status_usage", func() {
			status.Usage = s.questionStatus.UsageStatus(lookupCtx, meta)
		})
	})
	wg.Wait()

	return question.RenderDashboard(s.messages, meta, includeHelp, status)
}

func threadStatus(ctx context.Context, s *Service, meta *types.MessageContext) string {
	if meta == nil {
		return question.StatusUnavailable
	}

	if s == nil || s.userPreferences == nil {
		return question.StatusUnavailable
	}

	prefs, err := s.userPreferences.Preferences(ctx, meta.UserID)
	if err != nil {
		logUserPreferenceLookupFailure(s, meta, err)

		return question.StatusUnavailable
	}

	enabled := prefs.ThreadRepliesEnabled

	// 상태 응답 자체도 저장된 outbound 정책을 따르도록 같은 조회 결과를 재사용한다.
	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true

	return question.OnOff(enabled)
}

func imageStatus(ctx context.Context, s *Service, meta *types.MessageContext) string {
	if s.quotaEnforcer == nil || s.quotaEnforcer.Limit() <= 0 {
		return "비활성"
	}

	if meta == nil {
		return question.StatusUnavailable
	}

	if isImageQuotaExemptRoom(s.imageQuotaExemptRooms, meta) || isImageQuotaExemptUser(s.imageQuotaExemptUsers, meta) {
		return "한도 제외"
	}

	snapshot, err := s.quotaEnforcer.Snapshot(ctx, meta.UserID)
	if err != nil {
		return question.StatusUnavailable
	}

	return fmt.Sprintf("%d/%d", snapshot.Used, snapshot.Limit)
}

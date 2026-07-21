package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

const statusUnavailable = "확인 불가"

type questionStatus struct {
	memory string
	thread string
	image  string
	usage  string
}

func loadThreadReplyPreference(ctx context.Context, s *Service, meta *messageContext) {
	if meta == nil {
		return
	}

	if s == nil || s.memory == nil {
		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)
	defer cancel()

	enabled, err := s.memory.ThreadRepliesEnabled(lookupCtx, meta.UserID)
	if err != nil {
		logThreadReplyPreferenceLookupFailure(s, meta, err)

		return
	}

	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true
}

func logThreadReplyPreferenceLookupFailure(s *Service, meta *messageContext, err error) {
	if s == nil || s.logger == nil || err == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	s.logger.Warn("thread_reply_preference_lookup_failed", slog.String("room", roomID), slog.Any("error", err))
}

func handleThreadReplyToggle(ctx context.Context, s *Service, meta *messageContext, enabled bool) {
	if s == nil {
		return
	}

	if s.memory == nil || meta == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.thread.toggle_failed"), replyPolicy{failureLog: "send_thread_toggle_failure_message_failed"})

		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)
	err := s.memory.SetThreadRepliesEnabled(lookupCtx, meta.UserID, enabled)

	cancel()

	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.thread.toggle_failed"), replyPolicy{failureLog: "send_thread_toggle_failure_message_failed"})

		return
	}

	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true

	key := "bot.thread.disabled"

	if enabled {
		key = "bot.thread.enabled"
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), replyPolicy{failureLog: "send_thread_toggle_confirmation_failed"}) {
		reportQuestionProcessingFailure(ctx, s)
	}
}

func reportQuestionProcessingFailure(ctx context.Context, s *Service) {
	if s != nil && s.questionStatus.reportFailure != nil {
		s.questionStatus.reportFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}

func questionStatusDashboard(ctx context.Context, s *Service, meta *messageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, true)
}

func questionStatusCompactDashboard(ctx context.Context, s *Service, meta *messageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, false)
}

func renderQuestionStatusDashboard(ctx context.Context, s *Service, meta *messageContext, includeHelp bool) string {
	status := questionStatus{memory: statusUnavailable, thread: statusUnavailable, image: statusUnavailable, usage: statusUnavailable}
	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)

	defer cancel()

	var wg sync.WaitGroup

	wg.Go(func() {
		runtimekit.RecoverLogged(s.logger, "question_status_memory", func() {
			status.memory = memoryStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		runtimekit.RecoverLogged(s.logger, "question_status_thread", func() {
			status.thread = threadStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		runtimekit.RecoverLogged(s.logger, "question_status_image", func() {
			status.image = imageStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		runtimekit.RecoverLogged(s.logger, "question_status_usage", func() {
			status.usage = questionUsageStatus(lookupCtx, s, meta)
		})
	})
	wg.Wait()

	name := sanitizedStatusName(meta)
	help := questionHelpPlaintext()
	templateKey := "bot.status.dashboard"

	if includeHelp {
		templateKey = "bot.status.dashboard_with_help"

		if s.messages.Get(templateKey) == templateKey {
			templateKey = "bot.status.dashboard"
		}
	}

	template := s.messages.Get(templateKey)

	if template == templateKey {
		return help
	}

	return s.messages.Get(templateKey,
		messageprovider.P("Name", name),
		messageprovider.P("Memory", status.memory),
		messageprovider.P("Thread", status.thread),
		messageprovider.P("Image", status.image),
		messageprovider.P("Usage", status.usage),
		messageprovider.P("Help", help),
	)
}

func memoryStatus(ctx context.Context, s *Service, meta *messageContext) string {
	if !s.longTermMemoryEnabled {
		return "OFF"
	}

	if s.memory == nil || meta == nil {
		return statusUnavailable
	}

	enabled, err := s.memory.IsMemoryEnabled(ctx, meta.UserID)
	if err != nil {
		return statusUnavailable
	}

	return onOff(enabled)
}

func threadStatus(ctx context.Context, s *Service, meta *messageContext) string {
	if meta == nil {
		return statusUnavailable
	}

	if s == nil || s.memory == nil {
		return statusUnavailable
	}

	enabled, err := s.memory.ThreadRepliesEnabled(ctx, meta.UserID)
	if err != nil {
		logThreadReplyPreferenceLookupFailure(s, meta, err)

		return statusUnavailable
	}

	// 상태 응답 자체도 저장된 outbound 정책을 따르도록 같은 조회 결과를 재사용한다.
	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true

	return onOff(enabled)
}

func imageStatus(ctx context.Context, s *Service, meta *messageContext) string {
	if s.quotaEnforcer == nil {
		return "비활성"
	}

	if meta == nil {
		return statusUnavailable
	}

	if isImageQuotaExemptRoom(s.imageQuotaExemptRooms, meta) || isImageQuotaExemptUser(s.imageQuotaExemptUsers, meta) {
		return "한도 제외"
	}

	snapshot, err := s.quotaEnforcer.Snapshot(ctx, meta.UserID)
	if err != nil {
		return statusUnavailable
	}

	return fmt.Sprintf("%d/%d", snapshot.Used, snapshot.Limit)
}

func questionUsageStatus(ctx context.Context, s *Service, meta *messageContext) string {
	if s.questionStatus.usage == nil || meta == nil {
		return statusUnavailable
	}

	daily, err := s.questionStatus.usage.Get(ctx, meta.UserID)
	if err != nil {
		return statusUnavailable
	}

	return fmt.Sprintf("%d 토큰", daily.Tokens)
}

func onOff(enabled bool) string {
	if enabled {
		return "ON"
	}

	return "OFF"
}

func sanitizedStatusName(meta *messageContext) string {
	if meta == nil {
		return "사용자"
	}

	name := strings.Map(func(r rune) rune {
		if unicode.IsControl(r) {
			return -1
		}

		return r
	}, strings.TrimSpace(plaintext.StripBidiControls(meta.SenderName)))

	if name == "" {
		return "사용자"
	}

	if utf8.RuneCountInString(name) > 40 {
		name = string([]rune(name)[:40])
	}

	return name
}

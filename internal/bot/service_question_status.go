package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"unicode"
	"unicode/utf8"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const statusUnavailable = "확인 불가"

type questionStatus struct {
	thread string
	image  string
	usage  string
}

func loadThreadReplyPreference(ctx context.Context, s *Service, meta *types.MessageContext) {
	if meta == nil {
		return
	}

	if s == nil || s.userPreferences == nil {
		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)
	defer cancel()

	enabled, err := s.userPreferences.ThreadRepliesEnabled(lookupCtx, meta.UserID)
	if err != nil {
		logThreadReplyPreferenceLookupFailure(s, meta, err)

		return
	}

	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true
}

func logThreadReplyPreferenceLookupFailure(s *Service, meta *types.MessageContext, err error) {
	if s == nil || s.logger == nil || err == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	s.logger.Warn("thread_reply_preference_lookup_failed", slog.String("room", roomID), slog.Any("error", err))
}

func handleThreadReplyToggle(ctx context.Context, s *Service, meta *types.MessageContext, enabled bool) {
	if s == nil {
		return
	}

	if s.userPreferences == nil || meta == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.thread.toggle_failed"), types.ReplyPolicy{FailureLog: "send_thread_toggle_failure_message_failed"})

		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)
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
		s.questionStatus.reportProcessingFailure(ctx)
	}
}

func reportQuestionProcessingFailure(ctx context.Context, s *Service) {
	if s == nil {
		webhookinbox.ReportProcessingFailure(ctx)

		return
	}

	s.questionStatus.reportProcessingFailure(ctx)
}

func (d *questionStatusDeps) reportProcessingFailure(ctx context.Context) {
	if d.reportFailure != nil {
		d.reportFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}

func questionStatusDashboard(ctx context.Context, s *Service, meta *types.MessageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, true)
}

func questionStatusCompactDashboard(ctx context.Context, s *Service, meta *types.MessageContext) string {
	return renderQuestionStatusDashboard(ctx, s, meta, false)
}

func renderQuestionStatusDashboard(ctx context.Context, s *Service, meta *types.MessageContext, includeHelp bool) string {
	status := questionStatus{thread: statusUnavailable, image: statusUnavailable, usage: statusUnavailable}
	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.lookupTimeout)

	defer cancel()

	var wg sync.WaitGroup

	wg.Go(func() {
		panicguard.Run(s.logger, panicguard.Goroutine, "question_status_thread", func() {
			status.thread = threadStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		panicguard.Run(s.logger, panicguard.Goroutine, "question_status_image", func() {
			status.image = imageStatus(lookupCtx, s, meta)
		})
	})
	wg.Go(func() {
		panicguard.Run(s.logger, panicguard.Goroutine, "question_status_usage", func() {
			status.usage = s.questionStatus.usageStatus(lookupCtx, meta)
		})
	})
	wg.Wait()

	name := sanitizedStatusName(meta)
	help := questionhelp.Plaintext()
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
		messageprovider.P("Thread", status.thread),
		messageprovider.P("Image", status.image),
		messageprovider.P("Usage", status.usage),
		messageprovider.P("Help", help),
	)
}

func threadStatus(ctx context.Context, s *Service, meta *types.MessageContext) string {
	if meta == nil {
		return statusUnavailable
	}

	if s == nil || s.userPreferences == nil {
		return statusUnavailable
	}

	enabled, err := s.userPreferences.ThreadRepliesEnabled(ctx, meta.UserID)
	if err != nil {
		logThreadReplyPreferenceLookupFailure(s, meta, err)

		return statusUnavailable
	}

	// 상태 응답 자체도 저장된 outbound 정책을 따르도록 같은 조회 결과를 재사용한다.
	meta.ThreadRepliesEnabled = enabled
	meta.ThreadRepliesKnown = true

	return onOff(enabled)
}

func imageStatus(ctx context.Context, s *Service, meta *types.MessageContext) string {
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

func (d *questionStatusDeps) usageStatus(ctx context.Context, meta *types.MessageContext) string {
	if d.usage == nil || meta == nil {
		return statusUnavailable
	}

	daily, err := d.usage.Get(ctx, meta.UserID)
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

func sanitizedStatusName(meta *types.MessageContext) string {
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

package bot

import (
	"context"
	"strings"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const questionHelpCardWindow = time.Minute

type questionHelpCardLimiter struct {
	mu          sync.Mutex
	window      time.Duration
	windowID    int64
	initialized bool
	seen        map[string]struct{}
	now         func() time.Time
}

func newQuestionHelpCardLimiter(window time.Duration) *questionHelpCardLimiter {
	return &questionHelpCardLimiter{window: window, seen: make(map[string]struct{})}
}

func (l *questionHelpCardLimiter) Allow(roomID, userID string) bool {
	if l == nil {
		return false
	}

	window := l.window
	if window <= 0 {
		window = questionHelpCardWindow
	}

	now := time.Now()
	if l.now != nil {
		now = l.now()
	}

	windowID := now.UnixNano() / window.Nanoseconds()
	key := strings.TrimSpace(roomID) + "\x1f" + strings.TrimSpace(userID)

	l.mu.Lock()
	defer l.mu.Unlock()

	if !l.initialized || l.windowID != windowID {
		l.windowID = windowID
		l.initialized = true
		clear(l.seen)
	}

	if _, exists := l.seen[key]; exists {
		return false
	}

	l.seen[key] = struct{}{}

	return true
}

func (s *Service) handleAskUsageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	usePlaintext := parsed.Kind == parse.CommandAskUsageText || isNilDependency(s.imageReplier)
	if !usePlaintext && !allowQuestionHelpCards(s, meta) {
		s.metrics.ObserveQuestionHelpCardsThrottled()

		usePlaintext = true
	}

	if usePlaintext {
		if !s.applyReplyPolicy(sendQuestionHelpText(ctx, s, meta, questionStatusDashboard(ctx, s, meta), "plaintext"), meta, replyPolicy{
			failureLog: "send_usage_message_failed",
			observeSuccess: func(metrics botMetrics) {
				metrics.ObserveBotUsageReply()
			},
		}) {
			reportQuestionProcessingFailure(ctx, s)
		}

		return
	}

	if !s.applyReplyPolicy(sendQuestionHelpText(ctx, s, meta, questionStatusCompactDashboard(ctx, s, meta), "status"), meta, replyPolicy{
		failureLog: "send_usage_message_failed",
	}) {
		reportQuestionProcessingFailure(ctx, s)

		return
	}

	if !s.applyReplyPolicy(sendQuestionHelpCards(ctx, s, meta), meta, replyPolicy{
		failureLog: "send_usage_cards_failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotUsageReply()
		},
	}) {
		reportQuestionProcessingFailure(ctx, s)
	}
}

func allowQuestionHelpCards(s *Service, meta *messageContext) bool {
	if s == nil || meta == nil {
		return false
	}

	return s.questionStatus.helpCards.Allow(meta.RoomID, meta.UserID)
}

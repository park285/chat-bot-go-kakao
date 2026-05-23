package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type (
	chatAnalyticsClient        = chatstats.Analytics
	chatSummaryCursorStore     = chatstats.CursorStore
	chatSummaryScope           = chatstats.Scope
	PostgresChatSummaryCursorStore = chatstats.PostgresCursorStore
)

var (
	NewPostgresChatSummaryCursorStore = chatstats.NewPostgresCursorStore
	MigrateChatSummaryCursorSchema    = chatstats.MigrateCursorSchema
)

func newInMemoryChatSummaryCursorStore() chatstats.CursorStore {
	return chatstats.NewInMemoryCursorStore()
}

func chatstatsMetaFromMessageContext(meta *messageContext) *chatstats.MessageMeta {
	if meta == nil {
		return &chatstats.MessageMeta{}
	}

	m := &chatstats.MessageMeta{
		RoomID:           meta.roomID,
		ThreadID:         meta.threadID,
		UserID:           meta.userID,
		SenderName:       meta.senderName,
		ChatLogID:        meta.chatLogID,
		RoomType:         meta.roomType,
		RoomLinkID:       meta.roomLinkID,
		ObservedThreadID: meta.observedThreadID,
		ThreadScope:      meta.threadScope,
		Mentions:         chatstatsMentionsFromBot(meta.mentions),
	}
	m.SetSessionModel(meta.sessionModel)

	return m
}

func messageContextFromChatstatsMeta(meta *chatstats.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		roomID:           meta.RoomID,
		threadID:         meta.ThreadID,
		userID:           meta.UserID,
		senderName:       meta.SenderName,
		chatLogID:        meta.ChatLogID,
		roomType:         meta.RoomType,
		roomLinkID:       meta.RoomLinkID,
		observedThreadID: meta.ObservedThreadID,
		threadScope:      meta.ThreadScope,
		sessionModel:     meta.SessionModel(),
		mentions:         botMentionsFromChatstats(meta.Mentions),
	}
}

func chatstatsMentionsFromBot(mentions []IncomingMentionTarget) []chatstats.MentionTarget {
	if len(mentions) == 0 {
		return nil
	}

	out := make([]chatstats.MentionTarget, len(mentions))
	for i, m := range mentions {
		out[i] = chatstats.MentionTarget{
			UserID:   m.UserID,
			Nickname: m.Nickname,
			At:       m.At,
			Len:      m.Len,
		}
	}

	return out
}

func botMentionsFromChatstats(mentions []chatstats.MentionTarget) []IncomingMentionTarget {
	if len(mentions) == 0 {
		return nil
	}

	out := make([]IncomingMentionTarget, len(mentions))
	for i, m := range mentions {
		out[i] = IncomingMentionTarget{
			UserID:   m.UserID,
			Nickname: m.Nickname,
			At:       m.At,
			Len:      m.Len,
		}
	}

	return out
}

func newChatstatsController(s *Service) chatstats.Controller {
	if s == nil {
		s = &Service{}
	}
	if s.serviceCoreDeps == nil {
		s.serviceCoreDeps = &serviceCoreDeps{}
	}
	if s.serviceAsyncDeps == nil {
		s.serviceAsyncDeps = &serviceAsyncDeps{}
	}
	if s.serviceFeatureDeps == nil {
		s.serviceFeatureDeps = &serviceFeatureDeps{}
	}
	if s.serviceRuntimeConfig == nil {
		s.serviceRuntimeConfig = &serviceRuntimeConfig{}
	}

	return chatstats.NewController(chatstats.Dependencies{
		Analytics:         s.chatAnalytics,
		Cursors:           s.chatSummaryCursors,
		SummaryPool:       s.chatSummaryPool,
		Generator:         s.generator,
		Messages:          s.messages,
		Prompts:           s.prompts,
		Metrics:           chatstatsMetricsAdapter{s.metrics},
		Logger:            s.logger,
		NicknameHistory:   chatstatsNicknameHistoryAdapter{s: s},
		ProfileHistory:    chatstatsProfileHistoryAdapter{s: s},
		GenerationTimeout: s.generationTimeout,
		RejectIfBanned: func(meta *chatstats.MessageMeta) bool {
			return s.rejectIfBanned(messageContextFromChatstatsMeta(meta))
		},
		SendReplyWithPolicy: func(ctx context.Context, meta *chatstats.MessageMeta, message string, policy chatstats.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, messageContextFromChatstatsMeta(meta), message, replyPolicy{failureLog: policy.FailureLog})
		},
		SendChatAnalyticsError: func(ctx context.Context, meta *chatstats.MessageMeta, detail string) {
			s.sendLoggedFailureReply(ctx, messageContextFromChatstatsMeta(meta), "chat_analytics_failed", detail, "bot.errors.generation_failed", "send chat analytics error failed")
		},
		HandleAnswerBlocked: func(ctx context.Context, meta *chatstats.MessageMeta, err error) {
			s.handleAnswerBlocked(ctx, messageContextFromChatstatsMeta(meta), err)
		},
		ValidateGeneratedAnswer: validateGeneratedAnswer,
		NewGenerationContext:    s.newGenerationContext,
		MentionTargetsWithPromptNames: func(prompt string, targets []chatstats.MentionTarget) []chatstats.MentionTarget {
			botTargets := botMentionsFromChatstats(targets)
			result := incomingMentionTargetsWithPromptNames(prompt, botTargets)

			return chatstatsMentionsFromBot(result)
		},
	})
}

type chatstatsMetricsAdapter struct {
	inner botMetrics
}

func (a chatstatsMetricsAdapter) ObserveBotGenerationFailure() {
	if a.inner != nil {
		a.inner.ObserveBotGenerationFailure()
	}
}

type chatstatsNicknameHistoryAdapter struct {
	s *Service
}

func (a chatstatsNicknameHistoryAdapter) ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error) {
	if a.s == nil || a.s.nicknameHistoryStore == nil {
		return nil, nil
	}

	history, err := a.s.nicknameHistoryStore.ListNicknameHistory(ctx, roomID, userID, limit)
	if err != nil {
		return nil, err
	}

	return chatstatsHistoryFromBot(history), nil
}

type chatstatsProfileHistoryAdapter struct {
	s *Service
}

func (a chatstatsProfileHistoryAdapter) ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error) {
	if a.s == nil || a.s.profileLookup == nil {
		return nil, nil
	}

	history, err := a.s.profileLookup.ListNicknameHistory(ctx, roomID, userID, limit)
	if err != nil {
		return nil, err
	}

	return chatstatsHistoryFromBot(history), nil
}

func chatstatsHistoryFromBot(history []NicknameHistoryEntry) []chatstats.NicknameHistoryEntry {
	if len(history) == 0 {
		return nil
	}

	out := make([]chatstats.NicknameHistoryEntry, len(history))
	for i, h := range history {
		out[i] = chatstats.NicknameHistoryEntry{
			OldNickname: h.OldNickname,
			NewNickname: h.NewNickname,
			Timestamp:   h.Timestamp,
		}
	}

	return out
}

func (s summaryController) handleChatStatsCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	newChatstatsController(s.Service).HandleChatStatsCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
}

func (s summaryController) handleChatSummaryCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	newChatstatsController(s.Service).HandleChatSummaryCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
}

func (s summaryController) handleChatVolumeCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	newChatstatsController(s.Service).HandleChatVolumeCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
}

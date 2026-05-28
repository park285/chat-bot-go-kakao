package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestLawMetaFromMessageContext(t *testing.T) {
	t.Parallel()

	t.Run("nil", func(t *testing.T) {
		t.Parallel()

		require.Equal(t, &law.MessageMeta{}, lawMetaFromMessageContext(nil))
	})

	t.Run("all_fields", func(t *testing.T) {
		t.Parallel()

		meta := richLawAdapterMessageContext()

		got := lawMetaFromMessageContext(meta)

		requireLawMetaMatchesMessageContext(t, got, meta)
	})
}

func TestMessageContextFromLawMeta(t *testing.T) {
	t.Parallel()

	t.Run("nil", func(t *testing.T) {
		t.Parallel()

		require.Equal(t, &messageContext{}, messageContextFromLawMeta(nil))
	})

	t.Run("all_fields", func(t *testing.T) {
		t.Parallel()

		meta := richLawAdapterMeta()

		got := messageContextFromLawMeta(meta)

		requireMessageContextMatchesLawMeta(t, got, meta)
	})
}

func TestSyncLawMeta(t *testing.T) {
	t.Parallel()

	t.Run("syncs_all_fields", func(t *testing.T) {
		t.Parallel()

		oldTemp := 0.1
		dst := &law.MessageMeta{
			RoomID:             "old-room",
			ThreadID:           "old-thread",
			ActiveSessionID:    "old-session",
			ActiveThreadID:     "old-active-thread",
			SessionModel:       "old-model",
			SessionTemperature: &oldTemp,
			ThreadScope:        1,
			ObservedThreadID:   "old-observed-thread",
			ChatLogID:          "old-chat-log",
			RoomType:           "old-room-type",
			RoomLinkID:         "old-room-link",
			UserID:             "old-user",
			SenderName:         "old-sender",
		}
		src := richLawAdapterMessageContext()

		syncLawMeta(dst, src)

		requireLawMetaMatchesMessageContext(t, dst, src)
	})

	t.Run("nil_operands_are_noops", func(t *testing.T) {
		t.Parallel()

		dst := richLawAdapterMeta()
		original := *dst

		syncLawMeta(nil, richLawAdapterMessageContext())
		syncLawMeta(dst, nil)

		require.Equal(t, original, *dst)
	})
}

// dead code: no callers outside law_adapter.go
// Existing TestHandleLaw*, TestRouteLawQuery*, TestBuildLawContext*, and
// TestGenerateLawAnswer* cover these legacy wrapper paths.

func TestLawControllerHandleLawCommand(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t)
	meta := richLawAdapterMessageContext()

	newLawPackageController(h.service).HandleLawCommand(t.Context(), lawMetaFromMessageContext(meta), parse.ParsedCommand{Prompt: testLawArticle})

	assertSingleReply(t, h.replier.messages, testLawAnswer)
	require.Equal(t, 1, h.metrics.askAccepted)
	require.Equal(t, []string{testLawArticle}, h.lawClient.queries)
	require.Equal(t, meta.ActiveSessionID, h.sessions.loadRoom)
	require.Empty(t, h.sessions.loadThread)
	require.Empty(t, h.sessions.loadUser)
	require.True(t, h.sessions.appendManaged)
	require.Equal(t, meta.ActiveSessionID, h.sessions.appendSession)
	require.Equal(t, meta.RoomID, h.sessions.appendRoom)
	require.Equal(t, meta.UserID, h.sessions.appendedUser)
	require.Equal(t, testLawArticle, h.sessions.appendedPrompt)
	require.Equal(t, testLawAnswer, h.sessions.appendedAnswer)
	require.Equal(t, promptCacheKey(meta), h.generator.input.CacheKey)

	require.Len(t, h.replier.commands, 1)
	requireReplyCommandMatchesLawAdapterMeta(t, h.replier.commands[0], meta, testLawAnswer)
}

func TestLawControllerHandleLawTipCommand(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t)
	meta := richLawAdapterMessageContext()

	newLawPackageController(h.service).HandleLawTipCommand(t.Context(), lawMetaFromMessageContext(meta), parse.ParsedCommand{})

	assertSingleReply(t, h.replier.messages, law.LawUsageTip)
	require.Equal(t, 1, h.metrics.askAccepted)
	require.Equal(t, 1, h.metrics.usageReplies)

	require.Len(t, h.replier.commands, 1)
	requireReplyCommandMatchesLawAdapterMeta(t, h.replier.commands[0], meta, law.LawUsageTip)
}

func richLawAdapterMessageContext() *messageContext {
	temp := 0.73

	return &messageContext{
		RoomID:             "room-law-adapter",
		ThreadID:           "thread-law-adapter",
		ActiveSessionID:    "session-law-adapter",
		ActiveThreadID:     "active-thread-law-adapter",
		SessionModel:       "model-law-adapter",
		SessionTemperature: &temp,
		ThreadScope:        2,
		ObservedThreadID:   "observed-thread-law-adapter",
		ChatLogID:          "chat-log-law-adapter",
		RoomType:           "open",
		RoomLinkID:         "room-link-law-adapter",
		UserID:             "user-law-adapter",
		SenderName:         "sender-law-adapter",
	}
}

func richLawAdapterMeta() *law.MessageMeta {
	temp := 0.41

	return &law.MessageMeta{
		RoomID:             "room-law-meta",
		ThreadID:           "thread-law-meta",
		ActiveSessionID:    "session-law-meta",
		ActiveThreadID:     "active-thread-law-meta",
		SessionModel:       "model-law-meta",
		SessionTemperature: &temp,
		ThreadScope:        3,
		ObservedThreadID:   "observed-thread-law-meta",
		ChatLogID:          "chat-log-law-meta",
		RoomType:           "direct",
		RoomLinkID:         "room-link-law-meta",
		UserID:             "user-law-meta",
		SenderName:         "sender-law-meta",
	}
}

func requireLawMetaMatchesMessageContext(t *testing.T, got *law.MessageMeta, want *messageContext) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.True(t, got.SessionTemperature == want.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

func requireMessageContextMatchesLawMeta(t *testing.T, got *messageContext, want *law.MessageMeta) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.True(t, got.SessionTemperature == want.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

func requireReplyCommandMatchesLawAdapterMeta(t *testing.T, got ReplyCommand, meta *messageContext, message string) {
	t.Helper()

	require.Equal(t, meta.RoomID, got.RoomID)
	require.Equal(t, meta.ThreadID, got.ThreadID)
	require.Equal(t, meta.ThreadScope, got.ThreadScope)
	require.Equal(t, replyClientRequestID(meta, "reply", message), got.ClientRequestID)
}

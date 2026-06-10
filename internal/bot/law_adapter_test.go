package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestLawMetaIsMessageContext(t *testing.T) {
	t.Parallel()

	meta := richLawAdapterMessageContext()

	got := meta

	require.Same(t, meta, got)
	requireLawMetaMatchesMessageContext(t, got, meta)
}

func TestLawControllerHandleLawCommand(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t)
	meta := richLawAdapterMessageContext()

	newLawPackageController(h.service).HandleLawCommand(t.Context(), meta, parse.ParsedCommand{Prompt: testLawArticle})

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

	newLawPackageController(h.service).HandleLawTipCommand(t.Context(), meta, parse.ParsedCommand{})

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

func requireLawMetaMatchesMessageContext(t *testing.T, got *law.MessageMeta, want *messageContext) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.Same(t, want.SessionTemperature, got.SessionTemperature)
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

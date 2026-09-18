package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
)

// 별칭이 깨지면(독립 struct로 회귀하면) 아래 대입이 컴파일 단계에서 실패한다.
var _ *types.MessageContext = (*types.MessageContext)(nil)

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

func richLawAdapterMessageContext() *types.MessageContext {
	return &types.MessageContext{
		RoomID:                "room-law-adapter",
		ThreadID:              "thread-law-adapter",
		ActiveSessionID:       "session-law-adapter",
		SessionOriginThreadID: "active-thread-law-adapter",
		ThreadScope:           2,
		ObservedThreadID:      "observed-thread-law-adapter",
		ChatLogID:             "chat-log-law-adapter",
		UserID:                "user-law-adapter",
		SenderName:            "sender-law-adapter",
		CanonicalMessageID:    "message:law-adapter",
	}
}

func requireReplyCommandMatchesLawAdapterMeta(t *testing.T, got types.ReplyCommand, meta *types.MessageContext, message string) {
	t.Helper()
	require.Equal(t, message, got.Message)

	require.Equal(t, meta.RoomID, got.RoomID)
	require.Equal(t, meta.ThreadID, got.ThreadID)
	require.Equal(t, meta.ThreadScope, got.ThreadScope)
	require.Equal(t, irisreply.ClientRequestID(meta, "reply", 0), got.ClientRequestID)
}

func TestServiceLawDepsPreserveOptions(t *testing.T) {
	provider := lawbot.NewProvider(&stubLawClient{}, 1, 0, nil)
	opts := &Options{
		LawProvider:                provider,
		LawSystemPrompt:            "system",
		LawDeveloperPrompt:         "developer",
		LawStructuredSystemPrompt:  "structured",
		LawKeywordSystemPrompt:     "keyword system",
		LawKeywordExtractionPrompt: "keyword extraction",
		LawFollowUpDeveloperPrompt: "follow-up",
		LawNoResultsMsg:            "no results",
	}
	service := &Service{
		serviceCoreDeps:      &serviceCoreDeps{},
		law:                  newServiceLawDeps(opts),
		serviceSessionDeps:   &serviceSessionDeps{},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}

	got := lawDepsVal(service)

	require.Same(t, provider, got.LawProvider)
	require.Equal(t, opts.LawSystemPrompt, got.LawSystemPrompt)
	require.Equal(t, opts.LawDeveloperPrompt, got.LawDeveloperPrompt)
	require.Equal(t, opts.LawStructuredSystemPrompt, got.LawStructuredSystemPrompt)
	require.Equal(t, opts.LawKeywordSystemPrompt, got.LawKeywordSystemPrompt)
	require.Equal(t, opts.LawKeywordExtractionPrompt, got.LawKeywordExtractionPrompt)
	require.Equal(t, opts.LawFollowUpDeveloperPrompt, got.LawFollowUpDeveloperPrompt)
	require.Equal(t, opts.LawNoResultsMsg, got.LawNoResultsMsg)
}

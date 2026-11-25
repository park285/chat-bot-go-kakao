package chatstats

import (
	"context"
	"log/slog"
	"path/filepath"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type incrementalSummaryAnalytics struct {
	orderingSummaryAnalytics

	requests []iris.QueryRecentMessagesRequest
}

func (a *incrementalSummaryAnalytics) QueryRecentMessages(_ context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	a.requests = append(a.requests, req)

	start := int64(511)

	if req.AfterID != nil {
		start = *req.AfterID + 1
	}

	messages := make([]iris.RecentMessage, 0, req.Limit)
	for id := start; id <= 1510 && len(messages) < req.Limit; id++ {
		messages = append(messages, iris.RecentMessage{SequenceID: id, UserID: 7, Message: "대화", CreatedAt: time.Now().Unix()})
	}

	return &iris.RecentMessagesResponse{Messages: messages}, nil
}

func TestIncrementalSummaryKeepsFirstFullPageAndContinuesWithoutGaps(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "1", UserID: "7"}
	scope := ScopeFromMeta(meta)
	cursors := newFakeCursorStore()
	require.NoError(t, cursors.Store(t.Context(), scope, 10))

	analytics := &incrementalSummaryAnalytics{}
	controller := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: analytics, Cursors: cursors}}

	first, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, first, 1000)
	require.Equal(t, int64(11), first[0].SequenceID)
	require.Equal(t, int64(1010), first[len(first)-1].SequenceID)
	require.Len(t, analytics.requests, 1, "full incremental page must not be replaced by latest page")

	require.NoError(t, cursors.Store(t.Context(), scope, maxChatSummaryMessageID(first)))

	second, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, second, 500)
	require.Equal(t, int64(1011), second[0].SequenceID)
	require.Equal(t, int64(1510), second[len(second)-1].SequenceID)
}

type fixedSummaryAnalytics struct {
	orderingSummaryAnalytics

	messages []iris.RecentMessage
}

func (a *fixedSummaryAnalytics) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{Messages: a.messages}, nil
}

func TestSummaryInputDropsCommandCatalogProgressAndPreviousSummary(t *testing.T) {
	t.Parallel()

	productionMessages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "..", "configs", "messages.ko.yml"))
	require.NoError(t, err)

	customMessages, err := messageprovider.NewFromYAML(`
bot:
  chat_summary:
    progress: "요약 준비 중"
`)
	require.NoError(t, err)

	now := time.Now().Unix()
	texts := []string{
		"!요약", " !요약 ", "!요약 해줘", "채팅 요약 중...", "요약 준비 중",
		RenderChatSummaryReply(3, "이전 요약"), "✅ 채팅량", "대화",
	}

	messages := make([]iris.RecentMessage, 0, len(texts))
	for index, text := range texts {
		messages = append(messages, iris.RecentMessage{SequenceID: int64(index + 1), UserID: 7, Message: text, CreatedAt: now})
	}

	for name, test := range map[string]struct {
		messages *messageprovider.Provider
		want     []string
	}{
		"production catalog": {messages: productionMessages, want: []string{"!요약 해줘", "요약 준비 중", "✅ 채팅량", "대화"}},
		"changed catalog":    {messages: customMessages, want: []string{"!요약 해줘", "채팅 요약 중...", "✅ 채팅량", "대화"}},
	} {
		meta := &types.MessageContext{RoomID: "1", UserID: "7"}
		controller := Controller{Deps: Deps{
			Logger:    slog.New(slog.DiscardHandler),
			Analytics: &fixedSummaryAnalytics{messages: messages},
			Cursors:   newFakeCursorStore(),
			Messages:  test.messages,
		}}

		kept, _, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, ScopeFromMeta(meta))
		require.NoError(t, err, name)

		got := make([]string, 0, len(kept))
		for _, message := range kept {
			got = append(got, message.Message)
		}

		require.Equal(t, test.want, got, name)
	}
}

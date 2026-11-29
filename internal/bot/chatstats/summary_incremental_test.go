package chatstats

import (
	"context"
	"log/slog"
	"path/filepath"
	"slices"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type irisOrderedSummaryAnalytics struct {
	orderingSummaryAnalytics

	messages []iris.RecentMessage
	requests []iris.QueryRecentMessagesRequest
}

func newIrisOrderedSummaryAnalytics(lastID int64, trigger string) *irisOrderedSummaryAnalytics {
	now := time.Now().Unix()
	messages := make([]iris.RecentMessage, 0, lastID+1)

	for id := int64(1); id <= lastID; id++ {
		messages = append(messages, iris.RecentMessage{SequenceID: id, UserID: 7, Message: "대화", CreatedAt: now})
	}

	messages = append(messages, iris.RecentMessage{SequenceID: lastID + 1, UserID: 7, Message: trigger, CreatedAt: now})

	return &irisOrderedSummaryAnalytics{messages: messages}
}

func (a *irisOrderedSummaryAnalytics) QueryRecentMessages(_ context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	a.requests = append(a.requests, req)

	page := make([]iris.RecentMessage, 0, req.Limit)

	if req.AfterID != nil {
		for _, msg := range a.messages {
			if msg.SequenceID > *req.AfterID && len(page) < req.Limit {
				page = append(page, msg)
			}
		}

		return &iris.RecentMessagesResponse{Messages: page}, nil
	}

	for _, msg := range slices.Backward(a.messages) {
		if len(page) < req.Limit {
			page = append(page, msg)
		}
	}

	return &iris.RecentMessagesResponse{Messages: page}, nil
}

func TestSummaryAfterCursorUsesNewestMessagesWhenBacklogExceedsPage(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "1", UserID: "7"}
	scope := ScopeFromMeta(meta)
	cursors := newFakeCursorStore()
	require.NoError(t, cursors.Store(t.Context(), scope, 10))

	analytics := newIrisOrderedSummaryAnalytics(1510, "!요약")
	controller := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: analytics, Cursors: cursors}}

	first, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, first, 999)
	require.Equal(t, int64(512), first[0].SequenceID)
	require.Equal(t, int64(1510), first[len(first)-1].SequenceID)

	require.NoError(t, cursors.Store(t.Context(), scope, maxChatSummaryMessageID(first)))

	second, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Empty(t, second)
}

func TestSummaryAfterCursorKeepsOnlyMessagesNewerThanCursor(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "1", UserID: "7"}
	scope := ScopeFromMeta(meta)
	cursors := newFakeCursorStore()
	require.NoError(t, cursors.Store(t.Context(), scope, 1400))

	controller := Controller{Deps: Deps{
		Logger:    slog.New(slog.DiscardHandler),
		Analytics: newIrisOrderedSummaryAnalytics(1510, "!요약"),
		Cursors:   cursors,
	}}

	messages, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, messages, 110)
	require.Equal(t, int64(1401), messages[0].SequenceID)
	require.Equal(t, int64(1510), messages[len(messages)-1].SequenceID)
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

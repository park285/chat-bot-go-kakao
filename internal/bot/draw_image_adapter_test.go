package bot

import (
	"context"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestDrawMetaFromMessageContext(t *testing.T) {
	meta := newAdapterMessageContextFixture("source", 0.42)

	got := drawMetaFromMessageContext(meta)

	assertDrawMetaMatchesMessageContext(t, got, meta)
}

func TestMessageContextFromDrawMeta(t *testing.T) {
	meta := newAdapterDrawMetaFixture("source", 0.42)

	got := messageContextFromDrawMeta(meta)

	assertMessageContextMatchesDrawMeta(t, got, meta)
}

func TestSyncDrawMeta(t *testing.T) {
	src := newAdapterMessageContextFixture("source", 0.42)
	dst := newAdapterDrawMetaFixture("stale", 0.99)

	syncDrawMeta(dst, src)

	assertDrawMetaMatchesMessageContext(t, dst, src)
}

func TestImageMetaFromMessageContext(t *testing.T) {
	meta := newAdapterMessageContextFixture("source", 0.42)

	got := imageMetaFromMessageContext(meta)

	assertImageMetaMatchesMessageContext(t, got, meta)
}

func TestMessageContextFromImageMeta(t *testing.T) {
	meta := newAdapterImageMetaFixture("source", 0.42)

	got := messageContextFromImageMeta(meta)

	assertMessageContextMatchesImageMeta(t, got, meta)
}

func TestSyncImageMeta(t *testing.T) {
	src := newAdapterMessageContextFixture("source", 0.42)
	dst := newAdapterImageMetaFixture("stale", 0.99)

	syncImageMeta(dst, src)

	assertImageMetaMatchesMessageContext(t, dst, src)
}

func TestDrawControllerDelegation(t *testing.T) {
	ctx := context.Background()
	meta := newAdapterMessageContextFixture("draw", 0.42)
	parsed := parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "draw prompt"}
	legacyService, legacyReplier := newAdapterDelegationService(t)
	packageService, packageReplier := newAdapterDelegationService(t)

	newDrawPackageController(legacyService).HandleDrawImageCommand(ctx, drawMetaFromMessageContext(meta), parsed)
	newDrawPackageController(packageService).HandleDrawImageCommand(ctx, drawMetaFromMessageContext(meta), parsed)

	require.Equal(t, legacyReplier.commands, packageReplier.commands)
}

func TestImageControllerDelegation(t *testing.T) {
	ctx := context.Background()
	meta := newAdapterMessageContextFixture("image", 0.42)
	parsed := parse.ParsedCommand{Accepted: true, Kind: parse.CommandAskImage, Prompt: "image prompt"}
	legacyService, legacyReplier := newAdapterDelegationService(t)
	packageService, packageReplier := newAdapterDelegationService(t)

	newImagePackageController(legacyService).HandleAskImageCommand(ctx, imageMetaFromMessageContext(meta), parsed)
	newImagePackageController(packageService).HandleAskImageCommand(ctx, imageMetaFromMessageContext(meta), parsed)

	require.Equal(t, legacyReplier.commands, packageReplier.commands)
}

func newAdapterMessageContextFixture(prefix string, temperature float64) *messageContext {
	return &messageContext{
		RoomID:             prefix + "-room",
		ThreadID:           prefix + "-thread",
		ActiveSessionID:    prefix + "-active-session",
		ActiveThreadID:     prefix + "-active-thread",
		SessionModel:       prefix + "-model",
		SessionTemperature: &temperature,
		ThreadScope:        7,
		ObservedThreadID:   prefix + "-observed-thread",
		ChatLogID:          prefix + "-chat-log",
		RoomType:           "OD",
		RoomLinkID:         prefix + "-room-link",
		UserID:             prefix + "-user",
		SenderName:         prefix + "-sender",
		Mentions: []IncomingMentionTarget{{
			UserID:   prefix + "-mentioned-user",
			Nickname: prefix + "-mentioned-nickname",
			At:       []int{1, 3},
			Len:      2,
		}},
		MemoryEnabled: true,
	}
}

func newAdapterDrawMetaFixture(prefix string, temperature float64) *draw.MessageMeta {
	return &draw.MessageMeta{
		RoomID:             prefix + "-room",
		ThreadID:           prefix + "-thread",
		ActiveSessionID:    prefix + "-active-session",
		ActiveThreadID:     prefix + "-active-thread",
		SessionModel:       prefix + "-model",
		SessionTemperature: &temperature,
		ThreadScope:        7,
		ObservedThreadID:   prefix + "-observed-thread",
		ChatLogID:          prefix + "-chat-log",
		RoomType:           "OD",
		RoomLinkID:         prefix + "-room-link",
		UserID:             prefix + "-user",
		SenderName:         prefix + "-sender",
	}
}

func newAdapterImageMetaFixture(prefix string, temperature float64) *image.MessageMeta {
	return &image.MessageMeta{
		RoomID:             prefix + "-room",
		ThreadID:           prefix + "-thread",
		ActiveSessionID:    prefix + "-active-session",
		ActiveThreadID:     prefix + "-active-thread",
		SessionModel:       prefix + "-model",
		SessionTemperature: &temperature,
		ThreadScope:        7,
		ObservedThreadID:   prefix + "-observed-thread",
		ChatLogID:          prefix + "-chat-log",
		RoomType:           "OD",
		RoomLinkID:         prefix + "-room-link",
		UserID:             prefix + "-user",
		SenderName:         prefix + "-sender",
	}
}

func newAdapterDelegationService(t *testing.T) (*Service, *stubReplier) {
	t.Helper()

	replier := &stubReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: replier,
		messages:   testMessages(t),
		metrics:    newBotMetrics(nil),
	})
	svc.imageThreadGraftReady = true

	return svc, replier
}

func assertDrawMetaMatchesMessageContext(t *testing.T, got *draw.MessageMeta, want *messageContext) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.Equal(t, want.SessionTemperature, got.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

func assertMessageContextMatchesDrawMeta(t *testing.T, got *messageContext, want *draw.MessageMeta) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.Equal(t, want.SessionTemperature, got.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

func assertImageMetaMatchesMessageContext(t *testing.T, got *image.MessageMeta, want *messageContext) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.Equal(t, want.SessionTemperature, got.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

func assertMessageContextMatchesImageMeta(t *testing.T, got *messageContext, want *image.MessageMeta) {
	t.Helper()

	require.NotNil(t, got)
	require.Equal(t, want.RoomID, got.RoomID)
	require.Equal(t, want.ThreadID, got.ThreadID)
	require.Equal(t, want.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, want.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, want.SessionModel, got.SessionModel)
	require.Equal(t, want.SessionTemperature, got.SessionTemperature)
	require.Equal(t, want.ThreadScope, got.ThreadScope)
	require.Equal(t, want.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, want.ChatLogID, got.ChatLogID)
	require.Equal(t, want.RoomType, got.RoomType)
	require.Equal(t, want.RoomLinkID, got.RoomLinkID)
	require.Equal(t, want.UserID, got.UserID)
	require.Equal(t, want.SenderName, got.SenderName)
}

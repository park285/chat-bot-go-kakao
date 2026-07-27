package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 별칭이 깨지면(독립 struct로 회귀하면) 아래 대입이 컴파일 단계에서 실패한다.
var (
	_ *types.MessageContext = (*types.MessageContext)(nil)
	_ *types.MessageContext = (*types.MessageContext)(nil)
)

func TestDrawControllerDelegation(t *testing.T) {
	ctx := t.Context()
	meta := newAdapterMessageContextFixture("draw", 0.42)
	parsed := parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "draw prompt"}
	legacyService, legacyReplier := newAdapterDelegationService(t)
	packageService, packageReplier := newAdapterDelegationService(t)

	newDrawPackageController(legacyService).HandleDrawImageCommand(ctx, meta, parsed)
	newDrawPackageController(packageService).HandleDrawImageCommand(ctx, meta, parsed)

	require.Equal(t, legacyReplier.commands, packageReplier.commands)
}

func TestImageControllerDelegation(t *testing.T) {
	ctx := t.Context()
	meta := newAdapterMessageContextFixture("image", 0.42)
	parsed := parse.ParsedCommand{Accepted: true, Kind: parse.CommandAskImage, Prompt: "image prompt"}
	legacyService, legacyReplier := newAdapterDelegationService(t)
	packageService, packageReplier := newAdapterDelegationService(t)

	newImagePackageController(legacyService).HandleAskImageCommand(ctx, meta, parsed)
	newImagePackageController(packageService).HandleAskImageCommand(ctx, meta, parsed)

	require.Equal(t, legacyReplier.commands, packageReplier.commands)
}

func newAdapterMessageContextFixture(prefix string, temperature float64) *types.MessageContext {
	return &types.MessageContext{
		RoomID:             prefix + "-room",
		ThreadID:           prefix + "-thread",
		ActiveSessionID:    prefix + "-active-session",
		ActiveThreadID:     prefix + "-active-thread",
		SessionModel:       prefix + "-model",
		SessionTemperature: &temperature,
		ThreadScope:        7,
		ObservedThreadID:   prefix + "-observed-thread",
		ChatLogID:          prefix + "-chat-log",
		UserID:             prefix + "-user",
		SenderName:         prefix + "-sender",
		Mentions: []types.IncomingMentionTarget{{
			UserID:   prefix + "-mentioned-user",
			Nickname: prefix + "-mentioned-nickname",
			At:       []int{1, 3},
			Len:      2,
		}},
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

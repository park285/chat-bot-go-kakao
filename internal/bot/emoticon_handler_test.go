package bot

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/emoticon"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	testEmoticonRoomID = "emoticon-room-1"
	testEmoticonUser1  = "emoticon-user-1"
	testEmoticonUser2  = "emoticon-user-2"
)

type stubEmoticonReplier struct {
	replies []types.ReplyCommand
}

func (s *stubEmoticonReplier) SendReplyConfirmed(_ context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	s.replies = append(s.replies, command)

	return irisreply.DeliveryFresh, nil
}

func (s *stubEmoticonReplier) SendFileReplyConfirmed(_ context.Context, _ types.FileReplyCommand) (irisreply.DeliveryOutcome, error) {
	return irisreply.DeliveryFresh, nil
}

type stubEmoticonImageReplier struct {
	images []types.ImageReplyCommand
	err    error
}

func (s *stubEmoticonImageReplier) SendImageReply(_ context.Context, command types.ImageReplyCommand) error {
	if s.err != nil {
		return s.err
	}

	s.images = append(s.images, command)

	return nil
}

func writeTestEmoticonPack(t *testing.T, baseDir string) {
	t.Helper()

	packDir := filepath.Join(baseDir, emoticon.PackPackcon)
	require.NoError(t, os.MkdirAll(filepath.Join(packDir, "images"), 0o750))

	jpegBytes := []byte{0xff, 0xd8, 0xff, 0xe0, 0x00, 0x10, 'J', 'F', 'I', 'F', 0x00, 0x01, 0xff, 0xd9}
	pngBytes := []byte{0x89, 'P', 'N', 'G', '\r', '\n', 0x1a, '\n', 0x00}

	require.NoError(t, os.WriteFile(filepath.Join(packDir, "images", "001.jpg"), append(append([]byte{}, jpegBytes...), 1), 0o600))
	require.NoError(t, os.WriteFile(filepath.Join(packDir, "images", "002.jpg"), append(append([]byte{}, jpegBytes...), 2), 0o600))
	require.NoError(t, os.WriteFile(filepath.Join(packDir, "images", "003.png"), pngBytes, 0o600))

	manifest := emoticon.Manifest{
		Version: 1,
		Pack:    emoticon.PackPackcon,
		Command: "팩콘",
		Categories: []emoticon.CategorySpec{
			{Name: "욕설", Aliases: []string{"욕"}},
			{Name: "협박"},
		},
		Items: []emoticon.ItemSpec{
			{Key: "썰스", Category: "욕설", File: "images/001.jpg"},
			{Key: "썰스", Category: "욕설", File: "images/002.jpg"},
			{Key: "죽어", Category: "협박", File: "images/003.png"},
		},
	}

	raw, err := jsonv2.Marshal(manifest)
	require.NoError(t, err)
	require.NoError(t, os.WriteFile(filepath.Join(packDir, "manifest.json"), raw, 0o600))
}

func newTestEmoticonService(baseDir string, replier *stubEmoticonReplier, imgReplier *stubEmoticonImageReplier) *Service {
	svc := &Service{
		serviceCoreDeps: &serviceCoreDeps{
			irisClient: replier,
			logger:     slog.New(slog.DiscardHandler),
		},
		serviceAsyncDeps:    &serviceAsyncDeps{},
		imageReplier:        imgReplier,
		emoticons:           emoticon.NewStore(baseDir),
		emoticonRateLimiter: emoticon.NewUserRateLimiter(emoticon.DefaultUserRateLimit, emoticon.DefaultUserRateWindow),
	}

	svc.commands = newCommandRouter(svc)

	return svc
}

func TestEmoticonCommandImageDeliveryAndRateLimit(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestEmoticonPack(t, baseDir)

	replier := &stubEmoticonReplier{}
	imgReplier := &stubEmoticonImageReplier{}
	svc := newTestEmoticonService(baseDir, replier, imgReplier)

	metaUser1 := &types.MessageContext{
		CanonicalMessageID: "msg:1",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser1,
	}

	parsed := parse.ParseCommand("!팩콘 죽어")
	require.True(t, parsed.Accepted)
	require.True(t, svc.commands.dispatch(t.Context(), metaUser1, parsed))
	require.Len(t, imgReplier.images, 1)
	require.Equal(t, testEmoticonRoomID, imgReplier.images[0].RoomID)
	require.Equal(t, "image/png", imgReplier.images[0].MIMEType)
	require.NotEmpty(t, imgReplier.images[0].ClientRequestID)

	metaUser1Second := &types.MessageContext{
		CanonicalMessageID: "msg:2",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser1,
	}
	require.True(t, svc.commands.dispatch(t.Context(), metaUser1Second, parse.ParseCommand("!팩콘 욕")))
	require.Len(t, imgReplier.images, 2)
	require.Equal(t, "image/jpeg", imgReplier.images[1].MIMEType)

	metaUser1Third := &types.MessageContext{
		CanonicalMessageID: "msg:3",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser1,
	}
	require.True(t, svc.commands.dispatch(t.Context(), metaUser1Third, parse.ParseCommand("!팩콘")))
	require.Len(t, imgReplier.images, 2)
	require.Len(t, replier.replies, 1)
	require.Contains(t, replier.replies[0].Message, "팩콘은 1분에 2장까지 보낼 수 있습니다.")

	metaUser2 := &types.MessageContext{
		CanonicalMessageID: "msg:4",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser2,
	}
	require.True(t, svc.commands.dispatch(t.Context(), metaUser2, parse.ParseCommand("!팩콘 썰스")))
	require.Len(t, imgReplier.images, 3)
}

func TestEmoticonCommandCatalogCategoryAndErrors(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestEmoticonPack(t, baseDir)

	replier := &stubEmoticonReplier{}
	imgReplier := &stubEmoticonImageReplier{}
	svc := newTestEmoticonService(baseDir, replier, imgReplier)

	meta := &types.MessageContext{
		CanonicalMessageID: "msg:cat",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser1,
	}

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 목록")))
	require.Len(t, replier.replies, 1)
	require.Contains(t, replier.replies[0].Message, "[팩콘 목록] 총 3장 · 2개 키")
	require.Contains(t, replier.replies[0].Message, "발송 제한: 인당 1분 최대 2장")
	require.Contains(t, replier.replies[0].Message, strings.Repeat(emoticonZeroWidthSpace, emoticonSeeMorePadding))
	require.Empty(t, imgReplier.images)

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 도움")))
	require.Len(t, replier.replies, 2)
	require.Contains(t, replier.replies[1].Message, "[팩콘 목록] 총 3장 · 2개 키")

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 욕 목록")))
	require.Len(t, replier.replies, 3)
	require.Contains(t, replier.replies[2].Message, "[팩콘 · 욕설 · 욕] 2장")
	require.Contains(t, replier.replies[2].Message, "썰스(2)")

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 없는키")))
	require.Len(t, replier.replies, 4)
	require.Contains(t, replier.replies[3].Message, "등록되지 않은 팩콘 키입니다: '없는키'")
	require.Contains(t, replier.replies[3].Message, "!팩콘 목록")

	emptySvc := newTestEmoticonService(t.TempDir(), replier, imgReplier)
	require.True(t, emptySvc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘")))
	require.Len(t, replier.replies, 5)
	require.Equal(t, "이모티콘 데이터가 아직 준비되지 않았습니다.", replier.replies[4].Message)
}

func TestEmoticonCommandRateLimitWindowAllowsResetAndErrors(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestEmoticonPack(t, baseDir)

	replier := &stubEmoticonReplier{}
	imgReplier := &stubEmoticonImageReplier{}
	svc := newTestEmoticonService(baseDir, replier, imgReplier)
	now := time.Date(2026, time.December, 3, 19, 0, 0, 0, time.UTC)

	svc.emoticonRateLimiter = emoticon.NewUserRateLimiterWithClock(1, time.Minute, func() time.Time {
		return now
	})

	meta := &types.MessageContext{
		CanonicalMessageID: "msg:rl",
		RoomID:             testEmoticonRoomID,
		UserID:             testEmoticonUser1,
	}

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 죽어")))
	require.Len(t, imgReplier.images, 1)

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 죽어")))
	require.Len(t, imgReplier.images, 1)
	require.Len(t, replier.replies, 1)
	require.Contains(t, replier.replies[0].Message, "팩콘은 1분에 1장까지 보낼 수 있습니다.")

	now = now.Add(time.Minute + time.Second)

	require.True(t, svc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 죽어")))
	require.Len(t, imgReplier.images, 2)

	nilReplierSvc := newTestEmoticonService(baseDir, replier, nil)
	require.True(t, nilReplierSvc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 죽어")))
	require.Equal(t, "현재 이모티콘 전송 기능을 사용할 수 없습니다.", replier.replies[len(replier.replies)-1].Message)

	failImgReplier := &stubEmoticonImageReplier{err: errors.New("iris send failed")}
	failSvc := newTestEmoticonService(baseDir, replier, failImgReplier)
	require.True(t, failSvc.commands.dispatch(t.Context(), meta, parse.ParseCommand("!팩콘 죽어")))
	require.Equal(t, "이모티콘을 전송하지 못했습니다. 잠시 후 다시 시도해주세요.", replier.replies[len(replier.replies)-1].Message)
}

func TestEmoticonWarmupCloseContextJoinsCleanly(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestEmoticonPack(t, baseDir)

	svc := newTestEmoticonService(baseDir, &stubEmoticonReplier{}, &stubEmoticonImageReplier{})
	svc.startEmoticonWarmup()

	closeCtx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

	require.NoError(t, svc.CloseContext(closeCtx))

	select {
	case <-svc.emoticonWarmDone:
	default:
		t.Fatal("expected emoticon warmup goroutine to finish before CloseContext returns")
	}
}

func TestEmoticonCommandAlwaysRepliesToRoot(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestEmoticonPack(t, baseDir)

	replier := &stubEmoticonReplier{}
	imgReplier := &stubEmoticonImageReplier{}
	svc := newTestEmoticonService(baseDir, replier, imgReplier)

	graftedMeta := &types.MessageContext{
		CanonicalMessageID:   "msg:grafted",
		ChatLogID:            "1234567890",
		RoomID:               testEmoticonRoomID,
		UserID:               testEmoticonUser1,
		ThreadRepliesEnabled: true,
		ThreadRepliesKnown:   true,
	}
	normalizeMessageThreadContext(graftedMeta)
	require.Equal(t, "1234567890", graftedMeta.ThreadID)
	require.True(t, graftedMeta.ThreadFromChatLogGraft)

	require.True(t, svc.commands.dispatch(t.Context(), graftedMeta, parse.ParseCommand("!팩콘 죽어")))
	require.Len(t, imgReplier.images, 1)
	require.Empty(t, imgReplier.images[0].ThreadID)
	require.Equal(t, "1234567890", graftedMeta.ThreadID)
	require.Equal(t, 2, graftedMeta.ThreadScope)
	require.True(t, graftedMeta.ThreadFromChatLogGraft)
	require.True(t, graftedMeta.ThreadRepliesEnabled)
	require.True(t, graftedMeta.ThreadRepliesKnown)

	threadedMeta := &types.MessageContext{
		CanonicalMessageID:   "msg:threaded",
		RoomID:               testEmoticonRoomID,
		UserID:               testEmoticonUser1,
		ThreadID:             "9876543210",
		ThreadScope:          2,
		ThreadRepliesEnabled: true,
		ThreadRepliesKnown:   true,
	}

	require.True(t, svc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘 욕")))
	require.Len(t, imgReplier.images, 2)
	require.Empty(t, imgReplier.images[1].ThreadID)

	require.True(t, svc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘")))
	require.True(t, svc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘 목록")))
	require.True(t, svc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘 욕 목록")))
	require.True(t, svc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘 없는키")))

	failSvc := newTestEmoticonService(baseDir, replier, &stubEmoticonImageReplier{err: errors.New("iris send failed")})
	require.True(t, failSvc.commands.dispatch(t.Context(), threadedMeta, parse.ParseCommand("!팩콘 죽어")))

	require.Len(t, replier.replies, 5)

	for index, reply := range replier.replies {
		require.Emptyf(t, reply.ThreadID, "reply[%d] must target room root", index)
	}

	require.Equal(t, "9876543210", threadedMeta.ThreadID)
	require.Equal(t, 2, threadedMeta.ThreadScope)
	require.False(t, threadedMeta.ThreadFromChatLogGraft)
	require.True(t, threadedMeta.ThreadRepliesEnabled)
	require.True(t, threadedMeta.ThreadRepliesKnown)
	require.False(t, shouldLoadThreadReplyPreference(parse.ParseCommand("!팩콘 죽어")))
}

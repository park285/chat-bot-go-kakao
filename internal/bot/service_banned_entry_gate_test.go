package bot

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"

	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 금지 사용자의 수락된 명령은 경로와 관계없이 사용자 설정·저장된 준비 안내 조회 전에 한 번만 거절되고,
// 수신 로그와 직접 첨부한 이미지의 관찰 저장은 그대로 남는다.
func TestBannedUserCommandRejectedOnceBeforeLookups(t *testing.T) {
	t.Parallel()

	for _, route := range append([]string{"command"}, guardedImageRoutes...) {
		t.Run(route, func(t *testing.T) {
			t.Parallel()

			observed := newBannedRouteObservedStore(t)
			generator := &stubGenerator{reply: testActionAnswer}
			replier := &imageNoticeReplier{}
			preferences := &stubUserPreferences{}
			metrics := &stubMetrics{}
			client := &type18ServiceMediaClient{data: []byte("banned-image"), mimeType: testMIMEImagePNG}
			svc := newTestService(t, &stubSessionStore{}, preferences, generator, replier, allowGuard{}, metrics, Options{
				BannedUserIDs: []string{testBannedUser}, ObservedImageStore: observed, MediaClient: client,
			})
			t.Cleanup(func() { closeRoutingService(t, svc) })

			var logs bytes.Buffer

			svc.logger = slog.New(slog.NewJSONHandler(&logs, nil))
			svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				t.Error("banned request downloaded an image")

				return nil, context.Canceled
			}

			message := &types.IncomingMessage{
				Text: "!질문 이 이미지 설명", RoomID: "710", UserID: testBannedUser,
				ChatLogID: "711", CanonicalMessageID: "message:banned-image",
			}
			outbox := &imageNoticeOutbox{}

			svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

			if route != "command" {
				configureMutedImageRoute(message, outbox, route)
			}

			svc.HandleIncoming(t.Context(), message)

			if generator.calls != 0 || client.calls != 0 || len(replier.commands) != 0 {
				t.Errorf("banned side effects: vision=%d media=%d replies=%v", generator.calls, client.calls, replier.commands)
			}

			if preferences.preferenceReads != 0 || outbox.loadCalls != 0 || outbox.stageCalls != 0 {
				t.Errorf("lookups before ban = (preferences=%d load=%d stage=%d), want none", preferences.preferenceReads, outbox.loadCalls, outbox.stageCalls)
			}

			assertBannedRejectionObservedOnce(t, logs.String(), metrics.ignored)
			assertBannedAttachmentObserved(t, observed, message.Type == webhook.MessageTypePhoto)
		})
	}
}

func newBannedRouteObservedStore(t *testing.T) *imageobserved.ValkeyStore {
	t.Helper()

	observed := newTestObservedStore(t)

	source, err := media.NewURLSource("https://dn-m.talk.kakao.com/banned-image.jpg")
	if err != nil {
		t.Fatal(err)
	}

	if err := observed.StoreSources(t.Context(), &types.MessageContext{
		RoomID: "710", ChatLogID: threadReferenceSourceID,
	}, []media.ImageSource{source}); err != nil {
		t.Fatal(err)
	}

	return observed
}

func assertBannedRejectionObservedOnce(t *testing.T, logs string, ignored int) {
	t.Helper()

	banLogs := strings.Count(logs, `"msg":"bot_ask_rejected_banned_user"`)
	receivedLogs := strings.Count(logs, `"msg":"bot_message_received"`)

	if ignored != 1 || banLogs != 1 || receivedLogs != 1 {
		t.Errorf("ban rejection = (ignored=%d, ban logs=%d, received logs=%d), want exactly one each", ignored, banLogs, receivedLogs)
	}
}

func assertBannedAttachmentObserved(t *testing.T, observed *imageobserved.ValkeyStore, attached bool) {
	t.Helper()

	sources, found, err := observed.GetSources(t.Context(), &types.MessageContext{RoomID: "710", ThreadID: "711", ThreadScope: 3})
	if err != nil {
		t.Fatalf("GetSources() error = %v", err)
	}

	if found != attached || (attached && len(sources) != 1) {
		t.Errorf("observed attachment = (%v, %t), want stored=%t", sources, found, attached)
	}
}

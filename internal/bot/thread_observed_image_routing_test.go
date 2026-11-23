package bot

import (
	"context"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestThreadQuestionUsesObservedImageBeforeMissingTextNotice(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name       string
		attachment string
		roomID     string
		wantImage  bool
		expired    bool
	}{
		{name: "observed root", roomID: captureTestRoomID, wantImage: true},
		{name: "other room", roomID: "different-room"},
		{name: "expired image", roomID: captureTestRoomID, expired: true},
		{name: "malformed reference", roomID: captureTestRoomID, attachment: `{`},
		{name: "mismatched reference", roomID: captureTestRoomID, attachment: `{"src_type":"1","srcLogId":"other-thread","src_message":"원문"}`},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			observed := seedObservedThreadRoot(t, test.expired)

			generator := &stubGenerator{reply: testActionAnswer}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{ObservedImageStore: observed})
			t.Cleanup(func() { require.NoError(t, svc.Close()) })

			outbox := &imageNoticeOutbox{}

			svc.questionStatus.Usage = outbox

			downloads := 0

			svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
				downloads++

				return &types.ImageDownloadResult{Data: []byte("observed-root"), MIMEType: testMIMEImagePNG}, nil
			}

			svc.HandleIncoming(t.Context(), &types.IncomingMessage{
				Text: "!질문 이 이미지 설명", RoomID: test.roomID, UserID: captureTestUserID,
				Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3,
				Attachment: test.attachment, CanonicalMessageID: "message:observed-thread",
			})

			if test.wantImage {
				require.Equal(t, 1, generator.calls)
				require.Len(t, generator.input.InputImages, 1)
				assert.Equal(t, "observed-root", string(generator.input.InputImages[0].Data))
				assert.Equal(t, 1, downloads)

				return
			}

			assert.Zero(t, generator.calls)
			assert.Zero(t, downloads)
			assert.Equal(t, 1, outbox.stageCalls)
		})
	}
}

func seedObservedThreadRoot(t *testing.T, expired bool) imageobserved.Repository {
	t.Helper()

	now := time.Now()

	var observed imageobserved.Repository = newTestObservedStore(t)

	if expired {
		store := imageobserved.NewPostgresStore(migrateddb.New(t), imageobserved.TTL)
		store.SetNow(func() time.Time { return now })

		observed = store
	}

	source, err := media.NewURLSource("https://dn-m.talk.kakao.com/thread-root.jpg")
	require.NoError(t, err)
	require.NoError(t, observed.StoreSources(t.Context(), &types.MessageContext{
		RoomID: captureTestRoomID, ChatLogID: threadReferenceSourceID,
	}, []media.ImageSource{source}))

	if expired {
		now = now.Add(imageobserved.TTL + time.Second)
	}

	return observed
}

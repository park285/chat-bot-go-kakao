package draw

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDrawStateRejectsOversizedImageBeforeDatabase(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name string
		size int
	}{
		{"raw image", 129},
		{"encoded expansion", 120},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			store := NewPostgresDrawStateStore(nil, time.Hour, nil)

			store.limits.maxImageBytes = 128
			store.limits.maxEncodedRecordBytes = 160

			err := store.Store(t.Context(), &ImageState{
				Image: types.ImageDownloadResult{Data: make([]byte, test.size), MIMEType: testImageMimePng},
			}, &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
			if !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("Store(): %v, want size limit", err)
			}
		})
	}
}

func TestDrawStateEnforcesPerUserAndGlobalCapacity(t *testing.T) {
	for _, limit := range []string{"records", "encoded bytes"} {
		t.Run(limit, func(t *testing.T) {
			store := newTestDrawStateStore(t)
			now := time.Now().UTC()

			store.now = func() time.Time { return now }

			state := transactionTestImageState()
			meta := &types.MessageContext{RoomID: "r1", UserID: "u1"}

			p, err := prepareDrawStateRecord(state, meta, now, store.ttl, store.limits)
			if err != nil {
				t.Fatal(err)
			}

			if limit == "records" {
				store.limits.maxUserRecords = 1
				store.limits.maxRecords = 2
			} else {
				store.limits.maxUserEncodedBytes = len(p.raw)
				store.limits.maxTotalEncodedBytes = 2 * len(p.raw)
			}

			for _, step := range []struct {
				room, user string
				want       error
			}{
				{"r1", "u1", nil},
				{"r2", "u1", ErrDrawStateLimitExceeded},
				{"r1", "u1", nil},
				{"r2", "u2", nil},
				{"r3", "u3", ErrDrawStateLimitExceeded},
			} {
				err := store.Store(t.Context(), state, &types.MessageContext{RoomID: step.room, UserID: step.user})
				if !errors.Is(err, step.want) {
					t.Fatalf("Store(): %v, want %v", err, step.want)
				}
			}
		})
	}
}

func TestGeneratedDrawImageRejectedBeforeStateEncoding(t *testing.T) {
	t.Parallel()

	if err := validateGeneratedDrawImage(&DrawImageResult{ImageData: make([]byte, media.MaxImageBytes+1)}); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("validateGeneratedDrawImage() error = %v, want ErrDrawStateLimitExceeded", err)
	}
}

func TestPostgresDrawStateRejectsTTLAbovePolicyMaximum(t *testing.T) {
	t.Parallel()

	store := NewPostgresDrawStateStore(nil, drawStateTTL+time.Second, nil)
	if err := store.Store(t.Context(), transactionTestImageState(), openChatObservedThreadMeta()); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("Store() error = %v, want TTL policy rejection", err)
	}
}

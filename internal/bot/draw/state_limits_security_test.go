package draw

import (
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDrawStateBackendsEnforceRawAndEncodedRecordLimits(t *testing.T) {
	t.Parallel()

	limits := defaultDrawStateLimits()

	limits.maxImageBytes = 128
	limits.maxEncodedRecordBytes = 160

	for _, backend := range newDrawStateLimitBackends(t, limits) {
		t.Run(backend.name+"/raw image", func(t *testing.T) {
			t.Parallel()

			err := backend.store.Store(t.Context(), &ImageState{
				Image: types.ImageDownloadResult{Data: make([]byte, limits.maxImageBytes+1), MIMEType: testImageMimePng},
			}, &types.MessageContext{RoomID: "room-raw", UserID: "user-raw"})
			if !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("Store() error = %v, want ErrDrawStateLimitExceeded", err)
			}
		})

		t.Run(backend.name+"/encoded expansion", func(t *testing.T) {
			t.Parallel()

			err := backend.store.Store(t.Context(), &ImageState{
				Image: types.ImageDownloadResult{Data: make([]byte, 120), MIMEType: testImageMimePng},
			}, &types.MessageContext{RoomID: "room-encoded", UserID: "user-encoded"})
			if !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("Store() error = %v, want encoded-size limit error", err)
			}
		})
	}
}

func TestDrawStateBackendsEnforceUserAndGlobalAggregates(t *testing.T) {
	t.Parallel()

	base := defaultDrawStateLimits()

	base.maxImageBytes = 1024
	base.maxEncodedRecordBytes = 4096
	base.maxUserRecords = 1
	base.maxRecords = 2
	base.maxUserEncodedBytes = 4096
	base.maxTotalEncodedBytes = 8192

	for _, backend := range newDrawStateLimitBackends(t, base) {
		t.Run(backend.name, func(t *testing.T) {
			t.Parallel()

			state := &ImageState{Image: types.ImageDownloadResult{Data: []byte("image"), MIMEType: testImageMimePng}}
			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: testRoomID, UserID: testUserID}); err != nil {
				t.Fatalf("first Store(): %v", err)
			}

			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: "room-2", UserID: testUserID}); !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("same-user Store() error = %v, want user aggregate limit", err)
			}

			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: "room-2", UserID: "user-2"}); err != nil {
				t.Fatalf("second user Store(): %v", err)
			}

			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: "room-3", UserID: "user-3"}); !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("global Store() error = %v, want global cardinality limit", err)
			}
		})
	}
}

func TestDrawStateBackendsEnforceAggregateEncodedBytes(t *testing.T) {
	t.Parallel()

	state := &ImageState{Image: types.ImageDownloadResult{Data: []byte("image-payload"), MIMEType: testImageMimePng}}
	meta := &types.MessageContext{RoomID: "room-a", UserID: "user-a"}

	prepared, err := prepareDrawStateRecord(state, meta, time.Now(), drawStateTTL, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("prepare fixture: %v", err)
	}

	limits := defaultDrawStateLimits()

	limits.maxUserRecords = 10
	limits.maxRecords = 10
	limits.maxUserEncodedBytes = len(prepared.raw) + len(prepared.raw)/2
	limits.maxTotalEncodedBytes = len(prepared.raw) + len(prepared.raw)/2

	for _, backend := range newDrawStateLimitBackends(t, limits) {
		t.Run(backend.name, func(t *testing.T) {
			t.Parallel()

			if err := backend.store.Store(t.Context(), state, meta); err != nil {
				t.Fatalf("first Store(): %v", err)
			}

			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: "room-b", UserID: "user-a"}); !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("per-user bytes error = %v, want ErrDrawStateLimitExceeded", err)
			}

			if err := backend.store.Store(t.Context(), state, &types.MessageContext{RoomID: "room-b", UserID: "user-b"}); !errors.Is(err, ErrDrawStateLimitExceeded) {
				t.Fatalf("global bytes error = %v, want ErrDrawStateLimitExceeded", err)
			}
		})
	}
}

func TestGeneratedDrawImageRejectedBeforeStateEncoding(t *testing.T) {
	t.Parallel()

	limits := defaultDrawStateLimits()

	limits.maxImageBytes = 4

	if err := validateGeneratedDrawImage(&DrawImageResult{ImageData: []byte("12345")}, limits); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("validateGeneratedDrawImage() error = %v, want ErrDrawStateLimitExceeded", err)
	}
}

func TestValkeyDrawStateRejectsTTLAbovePolicyMaximum(t *testing.T) {
	t.Parallel()

	limits := defaultDrawStateLimits()
	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("new Valkey client: %v", err)
	}

	t.Cleanup(client.Close)

	store := NewValkeyDrawStateStore(client, limits.maxTTL+time.Second, slog.Default())

	err = store.Store(t.Context(), &ImageState{Image: types.ImageDownloadResult{Data: []byte("image")}}, &types.MessageContext{
		RoomID: testRoomID,
		UserID: testUserID,
	})

	if !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("Store() error = %v, want TTL policy rejection", err)
	}
}

type drawStateLimitBackend struct {
	name  string
	store StateRepository
}

func newDrawStateLimitBackends(t *testing.T, limits drawStateLimits) []drawStateLimitBackend {
	t.Helper()

	memory := newInMemoryDrawStateStore()

	memory.limits = limits

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:       []string{server.Addr()},
		DisableCache:      true,
		ForceSingleClient: true,
	})
	if err != nil {
		t.Fatalf("new Valkey client: %v", err)
	}

	t.Cleanup(client.Close)

	valkeyStore := NewValkeyDrawStateStore(client, time.Hour, slog.Default())

	valkeyStore.limits = limits

	return []drawStateLimitBackend{
		{name: "memory", store: memory},
		{name: "valkey", store: valkeyStore},
	}
}

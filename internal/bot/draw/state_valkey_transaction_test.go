package draw

import (
	"bytes"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/alicebob/miniredis/v2/server"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestValkeyDrawStateStoreStoreOpenChatAliasesCommitIdenticalRecordWithTTL(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini)
	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state keys: %v", err)
	}

	if storeErr := store.Store(t.Context(), transactionTestImageState(), meta); storeErr != nil {
		t.Fatalf("Store(): %v", storeErr)
	}

	first, err := client.Do(t.Context(), client.B().Get().Key(keys[0]).Build()).AsBytes()
	if err != nil {
		t.Fatalf("read first alias: %v", err)
	}

	for _, key := range keys[1:] {
		raw, readErr := client.Do(t.Context(), client.B().Get().Key(key).Build()).AsBytes()
		if readErr != nil {
			t.Fatalf("read alias %q: %v", key, readErr)
		}

		if !bytes.Equal(raw, first) {
			t.Errorf("alias %q raw record differs from first alias", key)
		}
	}

	for _, key := range keys {
		ttl, ttlErr := client.Do(t.Context(), client.B().Pttl().Key(key).Build()).AsInt64()
		if ttlErr != nil {
			t.Fatalf("read alias %q TTL: %v", key, ttlErr)
		}

		if ttl <= 0 || ttl > int64(time.Hour/time.Millisecond) {
			t.Errorf("alias %q TTL = %dms, want within (0, %dms]", key, ttl, time.Hour/time.Millisecond)
		}
	}
}

func TestValkeyDrawStateStoreStoreOpenChatAliasesCapacityDenialDoesNotMutateAliases(t *testing.T) {
	mini := miniredis.RunT(t)
	multiStarted := false

	mini.Server().SetPreHook(func(_ *server.Peer, command string, _ ...string) bool {
		if command == "MULTI" {
			multiStarted = true
		}

		return false
	})

	store, _ := newTransactionTestStore(t, mini)

	store.limits.maxRecords = 1

	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state keys: %v", err)
	}

	err = store.Store(t.Context(), transactionTestImageState(), meta)
	if !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("Store() error = %v, want ErrDrawStateLimitExceeded", err)
	}

	if multiStarted {
		t.Error("Store() started a transaction after capacity denial")
	}

	for _, key := range keys {
		if mini.Exists(key) {
			t.Errorf("Store() mutated alias %q after capacity denial", key)
		}
	}
}

func TestValkeyDrawStateStoreStoreOpenChatAliasesTransactionAbortDoesNotMutateAliases(t *testing.T) {
	mini := miniredis.RunT(t)
	mini.Server().SetPreHook(func(peer *server.Peer, command string, _ ...string) bool {
		if command == "EXEC" {
			peer.WriteError("EXECABORT injected transaction abort")
			peer.Close()

			return true
		}

		return false
	})

	store, _ := newTransactionTestStore(t, mini)
	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state keys: %v", err)
	}

	if len(keys) != 2 {
		t.Fatalf("store key count = %d, want 2", len(keys))
	}

	err = store.Store(t.Context(), transactionTestImageState(), meta)
	if err == nil {
		t.Error("Store() error = nil, want transaction abort")
	}

	for _, key := range keys {
		if mini.Exists(key) {
			t.Errorf("Store() mutated alias %q after transaction abort", key)
		}
	}
}

func TestValkeyDrawStateStoreStoreSecondAliasQueueFailureDoesNotMutateAliases(t *testing.T) {
	mini := miniredis.RunT(t)
	inTransaction := false
	queuedSets := 0

	mini.Server().SetPreHook(func(peer *server.Peer, command string, _ ...string) bool {
		switch command {
		case "MULTI":
			inTransaction = true
		case "SET":
			if inTransaction {
				queuedSets++
				if queuedSets != 2 {
					return false
				}

				peer.WriteError("ERR injected second alias queue failure")

				return true
			}
		case "EXEC":
			if inTransaction {
				peer.WriteError("EXECABORT injected transaction abort")
				peer.Close()

				return true
			}
		}

		return false
	})

	store, _ := newTransactionTestStore(t, mini)
	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state keys: %v", err)
	}

	if err := store.Store(t.Context(), transactionTestImageState(), meta); err == nil {
		t.Fatal("Store() error = nil, want second alias queue failure")
	}

	if queuedSets != 2 {
		t.Fatalf("queued SET count = %d, want 2", queuedSets)
	}

	for _, key := range keys {
		if mini.Exists(key) {
			t.Errorf("Store() mutated alias %q after second alias queue failure", key)
		}
	}
}

func TestValkeyDrawStateStoreStoreRejectsMalformedOrFailedExecResults(t *testing.T) {
	for _, test := range []struct {
		name      string
		writeExec func(*server.Peer)
	}{
		{
			name: "missing SET result",
			writeExec: func(peer *server.Peer) {
				peer.WriteLen(1)
				peer.WriteOK()
			},
		},
		{
			name: "failed SET result",
			writeExec: func(peer *server.Peer) {
				peer.WriteLen(2)
				peer.WriteOK()
				peer.WriteError("ERR injected SET execution failure")
			},
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			mini := miniredis.RunT(t)
			mini.Server().SetPreHook(func(peer *server.Peer, command string, _ ...string) bool {
				if command != "EXEC" {
					return false
				}

				test.writeExec(peer)
				peer.Close()

				return true
			})

			store, _ := newTransactionTestStore(t, mini)
			meta := openChatObservedThreadMeta()

			keys, err := drawStateStoreKeys(meta)
			if err != nil {
				t.Fatalf("resolve state keys: %v", err)
			}

			if err := store.Store(t.Context(), transactionTestImageState(), meta); err == nil {
				t.Fatal("Store() error = nil, want malformed EXEC result error")
			}

			for _, key := range keys {
				if mini.Exists(key) {
					t.Errorf("Store() mutated alias %q after malformed EXEC result", key)
				}
			}
		})
	}
}

func TestValidateDrawStateTransactionResponsesRejectShortSlices(t *testing.T) {
	if err := validateDrawStateTransactionStart(nil, 2); err == nil {
		t.Fatal("validateDrawStateTransactionStart(nil) error = nil, want response count error")
	}

	if err := validateDrawStateTransactionQueue(nil, []string{"first"}); err == nil {
		t.Fatal("validateDrawStateTransactionQueue(nil) error = nil, want response count error")
	}
}

func newTransactionTestStore(t *testing.T, mini *miniredis.Miniredis) (*ValkeyDrawStateStore, valkey.Client) {
	t.Helper()

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:       []string{mini.Addr()},
		DisableCache:      true,
		ForceSingleClient: true,
	})
	if err != nil {
		t.Fatalf("new Valkey client: %v", err)
	}

	t.Cleanup(client.Close)

	return NewValkeyDrawStateStore(client, time.Hour, slog.Default()), client
}

func openChatObservedThreadMeta() *types.MessageContext {
	return &types.MessageContext{
		RoomID:           "open-room",
		UserID:           "open-user",
		RoomType:         "OD",
		ObservedThreadID: "observed-thread",
	}
}

func transactionTestImageState() *ImageState {
	return &ImageState{Image: types.ImageDownloadResult{Data: []byte("image"), MIMEType: testImageMimePng}}
}

// newTestDrawStateStore는 테스트마다 독립된 miniredis 위의 Valkey 그림 상태 저장소를 만든다.
func newTestDrawStateStore(t *testing.T) *ValkeyDrawStateStore {
	t.Helper()

	store, _ := newTransactionTestStore(t, miniredis.RunT(t))

	return store
}

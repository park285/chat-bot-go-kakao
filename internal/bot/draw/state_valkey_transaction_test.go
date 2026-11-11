package draw

import (
	"bytes"
	"errors"
	"log/slog"
	"strconv"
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

	keys, err := drawStateKeys(meta)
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

		expiresAt, scoreErr := mini.ZScore(drawStateIndexExpiryKey, key)
		if scoreErr != nil || expiresAt < float64(time.Now().UnixMilli()) || expiresAt > float64(time.Now().Add(time.Hour).UnixMilli()) {
			t.Errorf("alias %q index expiry = %v, %v; want the alias TTL deadline", key, expiresAt, scoreErr)
		}

		if size := mini.HGet(drawStateIndexBytesKey, key); size != strconv.Itoa(len(first)) {
			t.Errorf("alias %q index bytes = %q, want %d", key, size, len(first))
		}
	}

	if !mini.Exists(drawStateIndexReadyKey) {
		t.Error("Store() left the draw state index without its rebuilt marker")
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

	markDrawStateIndexReady(t, mini)

	store, _ := newTransactionTestStore(t, mini)

	store.limits.maxRecords = 1

	meta := openChatObservedThreadMeta()

	keys, err := drawStateKeys(meta)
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

	assertDrawStateIndexEmpty(t, mini)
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

	markDrawStateIndexReady(t, mini)

	store, _ := newTransactionTestStore(t, mini)
	meta := openChatObservedThreadMeta()

	keys, err := drawStateKeys(meta)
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

	assertDrawStateIndexEmpty(t, mini)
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

	markDrawStateIndexReady(t, mini)

	store, _ := newTransactionTestStore(t, mini)
	meta := openChatObservedThreadMeta()

	keys, err := drawStateKeys(meta)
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

	assertDrawStateIndexEmpty(t, mini)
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
				peer.WriteLen(4)
				peer.WriteOK()
				peer.WriteError("ERR injected SET execution failure")
				peer.WriteInt(2)
				peer.WriteInt(2)
			},
		},
		{
			name: "failed index result",
			writeExec: func(peer *server.Peer) {
				peer.WriteLen(4)
				peer.WriteOK()
				peer.WriteOK()
				peer.WriteError("ERR injected index execution failure")
				peer.WriteInt(2)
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

			markDrawStateIndexReady(t, mini)

			store, _ := newTransactionTestStore(t, mini)
			meta := openChatObservedThreadMeta()

			keys, err := drawStateKeys(meta)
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

			assertDrawStateIndexEmpty(t, mini)
		})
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

// markDrawStateIndexReady는 재구성 MULTI 없이 저장 MULTI 하나만 관찰하도록 빈 인덱스를 준비된 상태로 둔다.
func markDrawStateIndexReady(t *testing.T, mini *miniredis.Miniredis) {
	t.Helper()

	if err := mini.Set(drawStateIndexReadyKey, "1"); err != nil {
		t.Fatalf("mark draw state index ready: %v", err)
	}
}

func assertDrawStateIndexEmpty(t *testing.T, mini *miniredis.Miniredis) {
	t.Helper()

	for _, key := range []string{drawStateIndexExpiryKey, drawStateIndexBytesKey} {
		if mini.Exists(key) {
			t.Errorf("Store() mutated draw state index %q without committing the record", key)
		}
	}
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

func newTestDrawStateStore(t *testing.T) *ValkeyDrawStateStore {
	t.Helper()

	store, _ := newTransactionTestStore(t, miniredis.RunT(t))

	return store
}

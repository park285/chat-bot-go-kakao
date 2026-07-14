package draw

import (
	"errors"
	"log/slog"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func TestDrawStateStoreKeysUseTaggedAliasesAndLookupFallsBackToLegacy(t *testing.T) {
	meta := openChatObservedThreadMeta()

	storeKeys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state store keys: %v", err)
	}

	wantStore := []string{
		"bot:draw:state:{open-room:open-user}:thread:observed-thread:open-user",
		"bot:draw:state:{open-room:open-user}:anchor:observed-thread:open-user",
	}
	if !reflect.DeepEqual(storeKeys, wantStore) {
		t.Fatalf("drawStateStoreKeys() = %#v, want %#v", storeKeys, wantStore)
	}

	for _, key := range storeKeys {
		if tag := drawStateKeyHashTagForTest(key); tag != "open-room:open-user" {
			t.Errorf("key %q hash tag = %q, want room+user tag", key, tag)
		}
	}

	lookupKeys, err := drawStateLookupScopes(meta)
	if err != nil {
		t.Fatalf("resolve state lookup keys: %v", err)
	}

	wantLookup := append(append([]string(nil), wantStore...),
		"bot:draw:state:open-room:thread:observed-thread:open-user",
		"bot:draw:state:open-room:anchor:observed-thread:open-user",
	)
	if !reflect.DeepEqual(lookupKeys, wantLookup) {
		t.Fatalf("drawStateLookupScopes() = %#v, want %#v", lookupKeys, wantLookup)
	}
}

func drawStateKeyHashTagForTest(key string) string {
	start := strings.IndexByte(key, '{')
	if start < 0 {
		return ""
	}

	end := strings.IndexByte(key[start+1:], '}')
	if end < 0 {
		return ""
	}

	return key[start+1 : start+1+end]
}

func TestDrawStateClusterBindingKeyUsesFirstAliasOnlyInClusterMode(t *testing.T) {
	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state store keys: %v", err)
	}

	if len(keys) != 2 {
		t.Fatalf("store key count = %d, want 2", len(keys))
	}

	if firstTag, secondTag := drawStateKeyHashTagForTest(keys[0]), drawStateKeyHashTagForTest(keys[1]); firstTag == "" || firstTag != secondTag {
		t.Fatalf("alias hash tags = (%q, %q), want identical non-empty tags", firstTag, secondTag)
	}

	for _, test := range []struct {
		name string
		mode valkey.ClientMode
		keys []string
		want string
	}{
		{name: "single key standalone", mode: valkey.ClientModeStandalone, keys: keys[:1]},
		{name: "multiple keys standalone", mode: valkey.ClientModeStandalone, keys: keys},
		{name: "single key cluster", mode: valkey.ClientModeCluster, keys: keys[:1], want: keys[0]},
		{name: "multiple keys cluster", mode: valkey.ClientModeCluster, keys: keys, want: keys[0]},
	} {
		t.Run(test.name, func(t *testing.T) {
			if got := drawStateClusterBindingKey(test.mode, test.keys); got != test.want {
				t.Fatalf("drawStateClusterBindingKey() = %q, want %q", got, test.want)
			}
		})
	}
}

func TestValkeyDrawStateStoreGetFallsBackToLegacy(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)
	meta := openChatObservedThreadMeta()
	legacy := &ImageState{Prompt: "legacy", Image: DrawImageBlob{Data: []byte("legacy"), MIMEType: testImageMimePng}}

	prepared, err := prepareDrawStateRecord(legacy, meta, time.Now(), time.Hour, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	if seedErr := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(prepared.raw)).Px(time.Hour).Build()).Error(); seedErr != nil {
		t.Fatalf("seed legacy state: %v", seedErr)
	}

	got, found, err := store.Get(t.Context(), meta)
	if err != nil {
		t.Fatalf("Get(): %v", err)
	}

	if !found || got == nil || got.Prompt != legacy.Prompt {
		t.Fatalf("Get() = (%#v, %t), want legacy state", got, found)
	}
}

func TestValkeyDrawStateStoreGetSelectsNewerLegacyState(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)
	meta := openChatObservedThreadMeta()

	if storeErr := store.Store(t.Context(), &ImageState{Prompt: "tagged", Image: transactionTestImageState().Image}, meta); storeErr != nil {
		t.Fatalf("store tagged state: %v", storeErr)
	}

	legacy := &ImageState{Prompt: "legacy", Image: transactionTestImageState().Image}

	prepared, err := prepareDrawStateRecord(legacy, meta, time.Now(), time.Hour, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	if seedErr := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(prepared.raw)).Px(time.Hour).Build()).Error(); seedErr != nil {
		t.Fatalf("seed legacy state: %v", seedErr)
	}

	got, found, err := store.Get(t.Context(), meta)
	if err != nil {
		t.Fatalf("Get(): %v", err)
	}

	if !found || got == nil || got.Prompt != "legacy" {
		t.Fatalf("Get() = (%#v, %t), want newer legacy state", got, found)
	}
}

func TestValkeyDrawStateStoreLegacyAliasesCountTowardCapacity(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)

	store.limits.maxRecords = 2
	store.limits.maxUserRecords = 2

	meta := openChatObservedThreadMeta()
	state := transactionTestImageState()

	prepared, err := prepareDrawStateRecord(state, meta, time.Now(), time.Hour, store.limits)
	if err != nil {
		t.Fatalf("prepare state: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	for _, key := range legacyKeys {
		if err := client.Do(t.Context(), client.B().Set().Key(key).Value(string(prepared.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed legacy alias %q: %v", key, err)
		}
	}

	if err := store.Store(t.Context(), state, meta); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("Store() error = %v, want ErrDrawStateLimitExceeded", err)
	}
}

func TestInMemoryDrawStateStoreLegacyAliasesCountTowardCapacity(t *testing.T) {
	store := newInMemoryDrawStateStore()

	store.limits.maxRecords = 2
	store.limits.maxUserRecords = 2

	meta := openChatObservedThreadMeta()
	state := transactionTestImageState()

	prepared, err := prepareDrawStateRecord(state, meta, time.Now(), time.Hour, store.limits)
	if err != nil {
		t.Fatalf("prepare state: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	for _, key := range legacyKeys {
		store.items[key] = &prepared.record
	}

	if err := store.Store(t.Context(), state, meta); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatalf("Store() error = %v, want ErrDrawStateLimitExceeded", err)
	}
}

func TestValkeyDrawStateStoreClusterShapedClientStoresTaggedAliases(t *testing.T) {
	mini := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{mini.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("new cluster-shaped Valkey client: %v", err)
	}

	t.Cleanup(client.Close)

	if client.Mode() != valkey.ClientModeCluster {
		t.Fatalf("client mode = %q, want %q", client.Mode(), valkey.ClientModeCluster)
	}

	store := NewValkeyDrawStateStore(client, time.Hour, slog.Default())
	meta := openChatObservedThreadMeta()

	if err := store.Store(t.Context(), transactionTestImageState(), meta); err != nil {
		t.Fatalf("Store(): %v", err)
	}
}

func TestValkeyDrawStateStoreScansAllKnownNodesWithoutDoubleCounting(t *testing.T) {
	clientA := newDrawStateNodeTestClient(t, miniredis.RunT(t))
	clientB := newDrawStateNodeTestClient(t, miniredis.RunT(t))

	meta := openChatObservedThreadMeta()

	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		t.Fatalf("resolve state store keys: %v", err)
	}

	for i, key := range keys {
		client := []valkey.Client{clientA, clientB}[i]
		if seedErr := client.Do(t.Context(), client.B().Set().Key(key).Value("state").Px(time.Hour).Build()).Error(); seedErr != nil {
			t.Fatalf("seed state key %q on node %d: %v", key, i, seedErr)
		}
	}

	store := NewValkeyDrawStateStore(drawStateNodesClient{
		Client: clientA,
		nodes: map[string]valkey.Client{
			"primary-a":         clientA,
			"primary-a-replica": clientA,
			"primary-b":         clientB,
		},
	}, time.Hour, slog.Default())

	got, err := store.scanStateKeys(t.Context(), nil, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("scanStateKeys(): %v", err)
	}

	if len(got) != len(keys) {
		t.Fatalf("scanStateKeys() = %#v, want %d deduplicated keys", got, len(keys))
	}

	seen := make(map[string]struct{}, len(got))
	for _, key := range got {
		seen[key] = struct{}{}
	}

	for _, key := range keys {
		if _, ok := seen[key]; !ok {
			t.Errorf("scanStateKeys() missing key %q", key)
		}
	}
}

func newDrawStateNodeTestClient(t *testing.T, mini *miniredis.Miniredis) valkey.Client {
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

	return client
}

type drawStateNodesClient struct {
	valkey.Client

	nodes map[string]valkey.Client
}

func (c drawStateNodesClient) Nodes() map[string]valkey.Client {
	return c.nodes
}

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

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDrawStateStoresFailClosedWhenCanonicalCandidateIsInvalid(t *testing.T) {
	t.Parallel()

	meta := openChatObservedThreadMeta()

	taggedKeys, err := drawStateTaggedScopes(meta)
	if err != nil {
		t.Fatalf("resolve tagged keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		t.Parallel()

		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		if err := client.Do(t.Context(), client.B().Set().Key(taggedKeys[0]).Value(`{"prompt":`).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed malformed state: %v", err)
		}

		got, found, err := store.Get(t.Context(), meta)
		if got != nil || found || !errors.Is(err, ErrNoValidDrawStateCandidate) {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, ErrNoValidDrawStateCandidate", got, found, err)
		}
	})

	t.Run("memory", func(t *testing.T) {
		t.Parallel()

		store := newInMemoryDrawStateStore()

		store.items[taggedKeys[0]] = &drawStateRecord{StoredAt: time.Now().Add(3 * time.Minute)}

		got, found, err := store.Get(t.Context(), meta)
		if got != nil || found || !errors.Is(err, ErrNoValidDrawStateCandidate) {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, ErrNoValidDrawStateCandidate", got, found, err)
		}
	})
}

func TestDrawStateStoreAndLookupUseTaggedKeysOnly(t *testing.T) {
	t.Parallel()

	meta := openChatObservedThreadMeta()
	want := []string{
		"bot:draw:state:{open-room:open-user}:thread:observed-thread:open-user",
		"bot:draw:state:{open-room:open-user}:anchor:observed-thread:open-user",
	}

	for name, resolve := range map[string]func(*types.MessageContext) ([]string, error){
		"store":  drawStateStoreKeys,
		"lookup": drawStateLookupScopes,
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			keys, err := resolve(meta)
			if err != nil {
				t.Fatalf("resolve keys: %v", err)
			}

			if !reflect.DeepEqual(keys, want) {
				t.Fatalf("keys = %#v, want %#v", keys, want)
			}
		})
	}
}

func TestDrawStateLookupIgnoresUntaggedKey(t *testing.T) {
	t.Parallel()

	meta := openChatObservedThreadMeta()
	oldKey := "bot:draw:state:open-room:thread:observed-thread:open-user"

	prepared, err := prepareDrawStateRecord(
		&ImageState{Prompt: "must-not-load", Image: transactionTestImageState().Image},
		meta,
		time.Now(),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare draw state: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		t.Parallel()

		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		if err := client.Do(t.Context(), client.B().Set().Key(oldKey).Value(string(prepared.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed untagged state: %v", err)
		}

		got, found, err := store.Get(t.Context(), meta)
		if err != nil || found || got != nil {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, nil", got, found, err)
		}
	})

	t.Run("memory", func(t *testing.T) {
		t.Parallel()

		store := newInMemoryDrawStateStore()

		store.items[oldKey] = &prepared.record

		got, found, err := store.Get(t.Context(), meta)
		if err != nil || found || got != nil {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, nil", got, found, err)
		}
	})
}

func TestDrawStateCapacityScanIgnoresUntaggedKey(t *testing.T) {
	t.Parallel()

	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)
	oldKey := "bot:draw:state:open-room:thread:observed-thread:open-user"

	if err := client.Do(t.Context(), client.B().Set().Key(oldKey).Value("opaque").Px(time.Hour).Build()).Error(); err != nil {
		t.Fatalf("seed untagged state: %v", err)
	}

	keys, err := store.scanStateKeys(t.Context(), nil, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("scanStateKeys() error = %v", err)
	}

	if len(keys) != 0 {
		t.Fatalf("scanStateKeys() = %#v, want no canonical keys", keys)
	}
}

func TestDrawStateTaggedAliasesShareClusterHashTag(t *testing.T) {
	t.Parallel()

	keys, err := drawStateStoreKeys(openChatObservedThreadMeta())
	if err != nil {
		t.Fatalf("resolve store keys: %v", err)
	}

	if len(keys) != 2 {
		t.Fatalf("store key count = %d, want 2", len(keys))
	}

	first := drawStateKeyHashTagForTest(keys[0])
	second := drawStateKeyHashTagForTest(keys[1])

	if first == "" || first != second {
		t.Fatalf("alias hash tags = (%q, %q), want identical non-empty tags", first, second)
	}

	mini := miniredis.RunT(t)
	store, _ := newTransactionTestStore(t, mini, time.Hour)

	store.logger = slog.Default()

	if err := store.Store(t.Context(), transactionTestImageState(), openChatObservedThreadMeta()); err != nil {
		t.Fatalf("Store(): %v", err)
	}
}

func TestDrawStateCanonicalClusterBindingKeyUsesFirstAlias(t *testing.T) {
	t.Parallel()

	keys, err := drawStateStoreKeys(openChatObservedThreadMeta())
	if err != nil {
		t.Fatalf("resolve store keys: %v", err)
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
			t.Parallel()

			if got := drawStateClusterBindingKey(test.mode, test.keys); got != test.want {
				t.Fatalf("drawStateClusterBindingKey() = %q, want %q", got, test.want)
			}
		})
	}
}

func TestValkeyDrawStateStoreClusterShapedClientStoresCanonicalAliases(t *testing.T) {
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

	if err := store.Store(t.Context(), transactionTestImageState(), openChatObservedThreadMeta()); err != nil {
		t.Fatalf("Store(): %v", err)
	}
}

func TestValkeyDrawStateStoreScansAllKnownNodesWithoutDoubleCountingCanonicalKeys(t *testing.T) {
	clientA := newCanonicalDrawStateNodeTestClient(t, miniredis.RunT(t))
	clientB := newCanonicalDrawStateNodeTestClient(t, miniredis.RunT(t))

	keys, err := drawStateStoreKeys(openChatObservedThreadMeta())
	if err != nil {
		t.Fatalf("resolve state store keys: %v", err)
	}

	for i, key := range keys {
		client := []valkey.Client{clientA, clientB}[i]

		if seedErr := client.Do(t.Context(), client.B().Set().Key(key).Value("state").Px(time.Hour).Build()).Error(); seedErr != nil {
			t.Fatalf("seed state key %q on node %d: %v", key, i, seedErr)
		}
	}

	store := NewValkeyDrawStateStore(canonicalDrawStateNodesClient{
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

func newCanonicalDrawStateNodeTestClient(t *testing.T, mini *miniredis.Miniredis) valkey.Client {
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

type canonicalDrawStateNodesClient struct {
	valkey.Client

	nodes map[string]valkey.Client
}

func (c canonicalDrawStateNodesClient) Nodes() map[string]valkey.Client {
	return c.nodes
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

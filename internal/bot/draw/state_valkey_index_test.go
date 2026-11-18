package draw

import (
	"errors"
	"log/slog"
	"math"
	"strconv"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

const drawStateIndexValkeyDB = 1

func TestValkeyDrawStateIndexRebuildsOnlyWithoutMarker(t *testing.T) {
	limits := defaultDrawStateLimits()

	limits.maxRecords = 4

	store, client := newRealValkeyDrawStateStore(t, time.Hour, limits)

	seedUnindexedDrawState(t, store, client, "user-1")
	seedUnindexedDrawState(t, store, client, "user-2")
	storeSingleDrawState(t, store, "user-3", nil)

	if got := drawStateIndexSize(t, client); got != 3 {
		t.Fatalf("rebuilt index entries = %d, want 2 existing records and 1 new record", got)
	}

	for _, user := range []string{"user-1", "user-2"} {
		expiresAt, err := client.Do(t.Context(), client.B().Zscore().Key(drawStateIndexExpiryKey).Member(singleDrawStateKey(t, user)).Build()).AsFloat64()
		if err != nil || expiresAt <= float64(time.Now().UnixMilli()) || expiresAt > float64(time.Now().Add(time.Hour).UnixMilli()) {
			t.Fatalf("rebuilt %s expiry = %v, %v; want its remaining Valkey TTL", user, expiresAt, err)
		}
	}

	seedUnindexedDrawState(t, store, client, "user-4")
	storeSingleDrawState(t, store, "user-5", nil)
	storeSingleDrawState(t, store, "user-6", ErrDrawStateLimitExceeded)

	if err := client.Do(t.Context(), client.B().Del().Key(drawStateIndexReadyKey).Build()).Error(); err != nil {
		t.Fatalf("drop draw state index marker: %v", err)
	}

	storeSingleDrawState(t, store, "user-6", ErrDrawStateLimitExceeded)

	if got := drawStateIndexSize(t, client); got != 5 {
		t.Fatalf("index entries after marker loss = %d, want every live record rebuilt", got)
	}
}

func TestValkeyDrawStateIndexPrunesExpiredRecords(t *testing.T) {
	limits := defaultDrawStateLimits()

	limits.maxRecords = 1
	limits.maxTTL = time.Duration(math.MaxInt64)

	if deadline, ok := t.Deadline(); ok {
		limits.maxTTL = time.Until(deadline.Add(time.Millisecond))
	}

	store, client := newRealValkeyDrawStateStore(t, limits.maxTTL, limits)
	now := time.Date(2026, time.November, 11, 9, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	storeSingleDrawState(t, store, "user-expiring", nil)

	expiringKey := singleDrawStateKey(t, "user-expiring")

	expiresAt, err := client.Do(t.Context(), client.B().Zscore().Key(drawStateIndexExpiryKey).Member(expiringKey).Build()).AsFloat64()
	if err != nil {
		t.Fatalf("read indexed expiry: %v", err)
	}

	ttl, err := client.Do(t.Context(), client.B().Pttl().Key(expiringKey).Build()).AsInt64()
	if err != nil || ttl <= 0 || expiresAt != float64(now.Add(store.ttl).UnixMilli()) {
		t.Fatalf("draw state TTL = %d, indexed expiry = %v, error = %v", ttl, expiresAt, err)
	}

	storeSingleDrawState(t, store, "user-next", ErrDrawStateLimitExceeded)

	if expired, err := client.Do(t.Context(), client.B().Pexpireat().Key(expiringKey).MillisecondsTimestamp(1).Build()).AsBool(); err != nil || !expired {
		t.Fatalf("expire draw state = %t, %v", expired, err)
	}

	now = time.UnixMilli(int64(expiresAt) + 1)

	storeSingleDrawState(t, store, "user-next", nil)

	if err := client.Do(t.Context(), client.B().Hget().Key(drawStateIndexBytesKey).Field(expiringKey).Build()).Error(); !valkey.IsValkeyNil(err) {
		t.Fatalf("expired record size entry error = %v, want removed", err)
	}

	if err := client.Do(t.Context(), client.B().Zscore().Key(drawStateIndexExpiryKey).Member(expiringKey).Build()).Error(); !valkey.IsValkeyNil(err) {
		t.Fatalf("expired record expiry entry error = %v, want removed", err)
	}

	if got := drawStateIndexSize(t, client); got != 1 {
		t.Fatalf("index entries = %d, want only the live record", got)
	}
}

func TestValkeyDrawStateIndexEnforcesLimitBoundaries(t *testing.T) {
	const (
		boundaryOwner = "owner-a"
		boundaryRoom  = "space-1"
	)

	fixedNow := time.Date(2026, time.November, 11, 9, 0, 0, 0, time.UTC)

	prepared, err := prepareDrawStateRecord(transactionTestImageState(), singleDrawStateMeta(boundaryOwner, boundaryRoom), fixedNow, time.Hour, defaultDrawStateLimits())
	if err != nil {
		t.Fatalf("prepare fixture: %v", err)
	}

	recordBytes := len(prepared.raw)

	for _, test := range []struct {
		name   string
		limits func(*drawStateLimits)
	}{
		{name: "records", limits: func(limits *drawStateLimits) {
			limits.maxUserRecords = 2
			limits.maxRecords = 3
		}},
		{name: "encoded bytes", limits: func(limits *drawStateLimits) {
			limits.maxUserEncodedBytes = 2 * recordBytes
			limits.maxTotalEncodedBytes = 3 * recordBytes
		}},
	} {
		t.Run(test.name, func(t *testing.T) {
			limits := defaultDrawStateLimits()
			test.limits(&limits)

			store, _ := newRealValkeyDrawStateStore(t, time.Hour, limits)

			store.now = func() time.Time { return fixedNow }

			for _, step := range []struct {
				user, room string
				want       error
			}{
				{user: boundaryOwner, room: boundaryRoom},
				{user: boundaryOwner, room: "space-2"},
				{user: boundaryOwner, room: "space-3", want: ErrDrawStateLimitExceeded},
				{user: boundaryOwner, room: boundaryRoom},
				{user: "owner-b", room: boundaryRoom},
				{user: "owner-c", room: boundaryRoom, want: ErrDrawStateLimitExceeded},
			} {
				err := store.Store(t.Context(), transactionTestImageState(), singleDrawStateMeta(step.user, step.room))
				if !errors.Is(err, step.want) || (step.want == nil && err != nil) {
					t.Fatalf("Store(%s, %s) error = %v, want %v", step.user, step.room, err, step.want)
				}
			}
		})
	}
}

func newRealValkeyDrawStateStore(t *testing.T, ttl time.Duration, limits drawStateLimits) (*ValkeyDrawStateStore, valkey.Client) {
	t.Helper()

	client := valkeytest.NewExclusiveDBClient(t, drawStateIndexValkeyDB)
	store := NewValkeyDrawStateStore(client, ttl, slog.Default())

	store.limits = limits

	return store, client
}

func singleDrawStateMeta(user, room string) *types.MessageContext {
	return &types.MessageContext{RoomID: room, UserID: user, ThreadID: "thread"}
}

func singleDrawStateKey(t *testing.T, user string) string {
	t.Helper()

	keys, err := drawStateKeys(singleDrawStateMeta(user, "room-"+user))
	if err != nil || len(keys) != 1 {
		t.Fatalf("resolve single draw state key = %v, %v", keys, err)
	}

	return keys[0]
}

func storeSingleDrawState(t *testing.T, store *ValkeyDrawStateStore, user string, want error) {
	t.Helper()

	err := store.Store(t.Context(), transactionTestImageState(), singleDrawStateMeta(user, "room-"+user))
	if !errors.Is(err, want) || (want == nil && err != nil) {
		t.Fatalf("Store(%s) error = %v, want %v", user, err, want)
	}
}

func seedUnindexedDrawState(t *testing.T, store *ValkeyDrawStateStore, client valkey.Client, user string) {
	t.Helper()

	prepared, err := prepareDrawStateRecord(transactionTestImageState(), singleDrawStateMeta(user, "room-"+user), time.Now(), store.ttl, store.limits)
	if err != nil {
		t.Fatalf("prepare unindexed %s: %v", user, err)
	}

	if err := client.Do(t.Context(), client.B().Set().Key(prepared.keys[0]).Value(string(prepared.raw)).Px(store.ttl).Build()).Error(); err != nil {
		t.Fatalf("seed unindexed %s: %v", user, err)
	}
}

func drawStateIndexSize(t *testing.T, client valkey.Client) int {
	t.Helper()

	sizes, err := client.Do(t.Context(), client.B().Hgetall().Key(drawStateIndexBytesKey).Build()).AsStrMap()
	if err != nil {
		t.Fatalf("read draw state index: %v", err)
	}

	expiries, err := client.Do(t.Context(), client.B().Zcard().Key(drawStateIndexExpiryKey).Build()).AsInt64()
	if err != nil {
		t.Fatalf("read draw state index expiries: %v", err)
	}

	if int64(len(sizes)) != expiries {
		t.Fatalf("index sizes=%d expiries=%d, want the same members", len(sizes), expiries)
	}

	for key, size := range sizes {
		if _, parseErr := strconv.Atoi(size); parseErr != nil {
			t.Fatalf("index size for %q = %q, want byte count", key, size)
		}
	}

	return len(sizes)
}

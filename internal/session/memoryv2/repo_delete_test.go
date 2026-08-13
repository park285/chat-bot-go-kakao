package memoryv2

import (
	"testing"
	"time"
)

func TestDeleteSessionDeletesAllSessionKeys(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-delete"

	if err := client.Do(t.Context(), client.B().Set().Key(StateKey(sid)).Value("{}").Build()).Error(); err != nil {
		t.Fatalf("Set(state) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Set().Key(PinnedKey(sid)).Value("1").Build()).Error(); err != nil {
		t.Fatalf("Set(pinned) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Rpush().Key(RecentKey(sid)).Element("a").Build()).Error(); err != nil {
		t.Fatalf("Rpush(recent) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Hset().Key(RecentMetaKey(sid)).FieldValue().FieldValue("turn_seq", "1").Build()).Error(); err != nil {
		t.Fatalf("Hset(recent_meta) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Hset().Key(MetaKey(sid)).FieldValue().FieldValue("summary_version", "1").Build()).Error(); err != nil {
		t.Fatalf("Hset(meta) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Xadd().Key(SegmentsKey(sid)).Id("*").FieldValue().FieldValue("k", "v").Build()).Error(); err != nil {
		t.Fatalf("Xadd(segments) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Sadd().Key(AppliedExchangesKey(sid)).Member("message:delete").Build()).Error(); err != nil {
		t.Fatalf("Sadd(applied exchanges) error = %v", err)
	}

	if err := repo.DeleteSessionBundle(t.Context(), sid); err != nil {
		t.Fatalf("DeleteSessionBundle() error = %v", err)
	}

	for _, key := range SessionBundleKeys(sid) {
		exists, err := client.Do(t.Context(), client.B().Exists().Key(key).Build()).AsInt64()
		if err != nil {
			t.Fatalf("Exists(%q) error = %v", key, err)
		}

		if exists != 0 {
			t.Fatalf("Exists(%q) = %d, want 0", key, exists)
		}
	}

	// 이 경로의 유일한 프로덕션 호출자는 Store.Reset(!초기화)이다. 여기서 pin 마커까지 지우면
	// PG의 pinned=true는 남아 재핀 명령이 조기 반환하므로, 핀된 세션이 TTL 뒤 조용히 사라진다.
	// 진짜 세션 삭제는 catalog가 자기 키 목록으로 pin 마커를 따로 지운다.
	pinned, err := client.Do(t.Context(), client.B().Exists().Key(PinnedKey(sid)).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(pinned) error = %v", err)
	}

	if pinned != 1 {
		t.Fatal("DeleteSessionBundle() removed the pin marker; a reset would strip pin protection")
	}
}

func TestDeleteSessionWaitsForSessionLock(t *testing.T) {
	t.Parallel()

	repo, _, _ := newTestRepository(t)
	sid := "sid-delete-lock"

	repo.sessionLocks.Lock(sid)

	locked := true

	defer func() {
		if locked {
			repo.sessionLocks.Unlock(sid)
		}
	}()

	done := make(chan error, 1)

	go func() {
		done <- repo.DeleteSessionBundle(t.Context(), sid)
	}()

	select {
	case err := <-done:
		t.Fatalf("DeleteSession completed while session lock is held: %v", err)
	case <-time.After(50 * time.Millisecond):
	}

	repo.sessionLocks.Unlock(sid)

	locked = false

	select {
	case err := <-done:
		if err != nil {
			t.Fatalf("DeleteSessionBundle() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("DeleteSession did not complete after session lock release")
	}
}

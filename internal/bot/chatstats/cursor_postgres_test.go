package chatstats

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestPostgresCursorStoreStoreMonotonic(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	pool := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}

	store := NewPostgresCursorStore(pool)
	scope := Scope{RoomID: "room", UserID: "user"}

	if err := store.Store(ctx, scope, 100); err != nil {
		t.Fatalf("store initial cursor: %v", err)
	}

	if err := store.Store(ctx, scope, 90); err != nil {
		t.Fatalf("store stale cursor: %v", err)
	}

	got, ok, err := store.Load(ctx, scope)
	if err != nil || !ok || got != 100 {
		t.Fatalf("load after stale cursor got=%d ok=%v err=%v, want 100/true/nil", got, ok, err)
	}

	if err = store.Store(ctx, scope, 110); err != nil {
		t.Fatalf("store newer cursor: %v", err)
	}

	got, ok, err = store.Load(ctx, scope)
	if err != nil || !ok || got != 110 {
		t.Fatalf("load after newer cursor got=%d ok=%v err=%v, want 110/true/nil", got, ok, err)
	}

	if err = store.Rebase(ctx, scope, 80); err != nil {
		t.Fatalf("rebase cursor: %v", err)
	}

	got, ok, err = store.Load(ctx, scope)
	if err != nil || !ok || got != 80 {
		t.Fatalf("load after rebase got=%d ok=%v err=%v, want 80/true/nil", got, ok, err)
	}
}

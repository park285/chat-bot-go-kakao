package userprefs

import (
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestPreferencesPersistAfterLongTermMemoryRemovalIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool, err := pgxpool.New(t.Context(), tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	store := NewStore(pool)

	enabled, err := threadRepliesOf(t.Context(), store, "user-1")
	if err != nil || !enabled {
		t.Fatalf("default thread preference = %v, %v; want true, nil", enabled, err)
	}

	if setErr := store.SetThreadRepliesEnabled(t.Context(), "user-1", false); setErr != nil {
		t.Fatalf("SetThreadRepliesEnabled() error = %v", setErr)
	}

	enabled, err = threadRepliesOf(t.Context(), store, "user-1")
	if err != nil || enabled {
		t.Fatalf("stored thread preference = %v, %v; want false, nil", enabled, err)
	}
}

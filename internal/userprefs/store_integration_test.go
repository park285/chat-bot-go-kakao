package userprefs

import (
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

func TestPreferencesPersistAfterLongTermMemoryRemovalIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool, err := pgxpool.New(t.Context(), tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	store := NewStore(pool)

	enabled, err := store.ThreadRepliesEnabled(t.Context(), "user-1")
	if err != nil || !enabled {
		t.Fatalf("default thread preference = %v, %v; want true, nil", enabled, err)
	}

	if setErr := store.SetThreadRepliesEnabled(t.Context(), "user-1", false); setErr != nil {
		t.Fatalf("SetThreadRepliesEnabled() error = %v", setErr)
	}

	temperature := 0.7
	if setErr := store.SetChatSettings(t.Context(), "user-1", ChatSettings{Model: "model-a", Temperature: &temperature}); setErr != nil {
		t.Fatalf("SetChatSettings() error = %v", setErr)
	}

	enabled, err = store.ThreadRepliesEnabled(t.Context(), "user-1")
	if err != nil || enabled {
		t.Fatalf("stored thread preference = %v, %v; want false, nil", enabled, err)
	}

	settings, err := store.GetChatSettings(t.Context(), "user-1")
	if err != nil {
		t.Fatalf("GetChatSettings() error = %v", err)
	}

	if settings.Model != "model-a" || settings.Temperature == nil || *settings.Temperature != temperature {
		t.Fatalf("GetChatSettings() = %#v, want persisted model and temperature", settings)
	}
}

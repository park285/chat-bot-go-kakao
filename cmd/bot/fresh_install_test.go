package main

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestRunFreshInstallRecordsOriginOnce(t *testing.T) {
	cfg := &config.Config{}

	cfg.StateDBPath = statedbtest.Path(t)

	if code := runFreshInstall(t.Context(), cfg); code != 0 {
		t.Fatalf("runFreshInstall() = %d, want 0", code)
	}

	if code := runFreshInstall(t.Context(), cfg); code != 1 {
		t.Fatalf("second runFreshInstall() = %d, want 1", code)
	}

	db, err := statedb.Open(t.Context(), cfg.StateDBPath, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatal(err)
	}

	origin, err := statedb.ReadOrigin(t.Context(), db)
	if closeErr := db.Close(t.Context()); closeErr != nil {
		t.Fatal(closeErr)
	}

	if err != nil || origin.Disposition != "fresh" || origin.SourceTargetID.Valid {
		t.Fatalf("ReadOrigin() = %+v, %v, want fresh origin without source target", origin, err)
	}
}

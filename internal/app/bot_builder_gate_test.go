package app

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

// TestBuildChatSummaryCursorStore_BootstrapGate는 DATABASE_BOOTSTRAP_ENABLED 값과 무관하게
// runtime이 schema를 만들지 않는다는 계약을 검증한다.
func TestBuildChatSummaryCursorStore_BootstrapGate(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	cfg.DatabaseBootstrapEnabled = false

	in := &botBuildInput{QuotaDB: db, Cfg: cfg}

	if store := buildChatSummaryCursorStore(ctx, in); store == nil {
		t.Fatal("gate=false: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chat_summary_cursors"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=false: chat_summary_cursors should NOT be created by inline DDL")
	}

	cfg.DatabaseBootstrapEnabled = true

	if store := buildChatSummaryCursorStore(ctx, in); store == nil {
		t.Fatal("gate=true: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chat_summary_cursors"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=true: chat_summary_cursors should NOT be created by runtime")
	}
}

// TestBuildQuotaEnforcer_BootstrapGate는 image_quota_usage를 runtime이 만들지 않는다는
// 계약을 검증한다.
func TestBuildQuotaEnforcer_BootstrapGate(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	cfg.ImageQuotaDaily = 10
	cfg.DatabaseBootstrapEnabled = false

	in := &botBuildInput{QuotaDB: db, Cfg: cfg, Logger: slog.Default()}

	if _, err := buildQuotaEnforcer(ctx, in); err != nil {
		t.Fatalf("gate=false: buildQuotaEnforcer error = %v", err)
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "image_quota_usage"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=false: image_quota_usage should NOT be created by inline DDL")
	}

	cfg.DatabaseBootstrapEnabled = true

	if _, err := buildQuotaEnforcer(ctx, in); err != nil {
		t.Fatalf("gate=true: buildQuotaEnforcer error = %v", err)
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "image_quota_usage"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=true: image_quota_usage should NOT be created by runtime")
	}
}

// TestBuildObservedRoomStore_BootstrapGate는 observed room store가 runtime DDL을 실행하지
// 않는다는 계약을 검증한다.
func TestBuildObservedRoomStore_BootstrapGate(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	cfg.DatabaseBootstrapEnabled = false

	in := &botBuildInput{QuotaDB: db, Cfg: cfg}

	if store := buildObservedRoomStore(ctx, in); store == nil {
		t.Fatal("gate=false: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chatbotgo_observed_rooms"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=false: chatbotgo_observed_rooms should NOT be created by inline DDL")
	}

	cfg.DatabaseBootstrapEnabled = true

	if store := buildObservedRoomStore(ctx, in); store == nil {
		t.Fatal("gate=true: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chatbotgo_observed_rooms"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=true: chatbotgo_observed_rooms should NOT be created by runtime")
	}
}

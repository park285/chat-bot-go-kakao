package app

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

// TestBuildChatSummaryCursorStore_BootstrapGate는 DATABASE_BOOTSTRAP_ENABLED 게이트가
// 인라인 startup-DDL을 제어함을 검증한다: false면 마이그레이션을 건너뛰어 테이블을
// 만들지 않고(=db-migrate가 prod에서 적용), true면 인라인 DDL을 적용한다.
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
	} else if !exists {
		t.Error("gate=true: chat_summary_cursors should be created by inline DDL")
	}
}

// TestBuildQuotaEnforcer_BootstrapGate는 image_quota_usage 인라인 DDL이 게이트로
// 제어됨을 검증한다.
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
	} else if !exists {
		t.Error("gate=true: image_quota_usage should be created by inline DDL")
	}
}

// TestBuildNicknameHistoryStore_BootstrapGate는 chatbotgo_observed_rooms 인라인 DDL이
// 게이트로 제어됨을 검증한다.
func TestBuildNicknameHistoryStore_BootstrapGate(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	cfg.DatabaseBootstrapEnabled = false

	in := &botBuildInput{QuotaDB: db, Cfg: cfg}

	if store := buildNicknameHistoryStore(ctx, in); store == nil {
		t.Fatal("gate=false: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chatbotgo_observed_rooms"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("gate=false: chatbotgo_observed_rooms should NOT be created by inline DDL")
	}

	cfg.DatabaseBootstrapEnabled = true

	if store := buildNicknameHistoryStore(ctx, in); store == nil {
		t.Fatal("gate=true: expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, db, "public", "chatbotgo_observed_rooms"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if !exists {
		t.Error("gate=true: chatbotgo_observed_rooms should be created by inline DDL")
	}
}

package app

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

// TestBuildChatSummaryCursorStore_NoRuntimeDDL는 runtime이 schema를 만들지 않는다는 계약을 검증한다.
func TestBuildChatSummaryCursorStore_NoRuntimeDDL(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	in := &botBuildInput{QuotaPool: pool, Cfg: cfg}

	if store := buildChatSummaryCursorStore(ctx, in); store == nil {
		t.Fatal("expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, pool, "public", "chat_summary_cursors"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("chat_summary_cursors should NOT be created by runtime")
	}
}

// TestBuildQuotaEnforcer_NoRuntimeDDL는 image_quota_usage를 runtime이 만들지 않는다는
// 계약을 검증한다.
func TestBuildQuotaEnforcer_NoRuntimeDDL(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	cfg.ImageQuotaDaily = 10

	in := &botBuildInput{QuotaPool: pool, Cfg: cfg, Logger: slog.Default()}

	if _, err := buildQuotaEnforcer(ctx, in); err != nil {
		t.Fatalf("buildQuotaEnforcer error = %v", err)
	}

	if exists, err := dbtest.TableExists(ctx, pool, "public", "image_quota_usage"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("image_quota_usage should NOT be created by runtime")
	}
}

// TestBuildObservedRoomStore_NoRuntimeDDL는 observed room store가 runtime DDL을 실행하지
// 않는다는 계약을 검증한다.
func TestBuildObservedRoomStore_NoRuntimeDDL(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	cfg := &config.Config{}

	in := &botBuildInput{QuotaPool: pool, Cfg: cfg}

	if store := buildObservedRoomStore(ctx, in); store == nil {
		t.Fatal("expected store, got nil")
	}

	if exists, err := dbtest.TableExists(ctx, pool, "public", "chatbotgo_observed_rooms"); err != nil {
		t.Fatalf("table exists check: %v", err)
	} else if exists {
		t.Error("chatbotgo_observed_rooms should NOT be created by runtime")
	}
}

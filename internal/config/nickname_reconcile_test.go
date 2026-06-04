package config

import (
	"testing"
	"time"
)

func TestApplyBotIrisEnvConfigLoadsNicknameReconcileSettings(t *testing.T) {
	cfg := &Config{}

	t.Setenv("NICKNAME_HISTORY_RECONCILE_INTERVAL", "1h")
	t.Setenv("NICKNAME_HISTORY_RECONCILE_ROOMS", "room-1, room-2 ,,room-3")

	applyBotIrisEnvConfig(cfg)

	if cfg.NicknameReconcileInterval != time.Hour {
		t.Fatalf("NicknameReconcileInterval = %v, want 1h", cfg.NicknameReconcileInterval)
	}

	wantRooms := []string{"room-1", "room-2", "room-3"}
	if len(cfg.NicknameReconcileRooms) != len(wantRooms) {
		t.Fatalf("NicknameReconcileRooms = %#v, want %#v", cfg.NicknameReconcileRooms, wantRooms)
	}

	for i := range wantRooms {
		if cfg.NicknameReconcileRooms[i] != wantRooms[i] {
			t.Fatalf("NicknameReconcileRooms = %#v, want %#v", cfg.NicknameReconcileRooms, wantRooms)
		}
	}
}

func TestApplyBotIrisEnvConfigDefaultsNicknameReconcileOff(t *testing.T) {
	cfg := &Config{}

	applyBotIrisEnvConfig(cfg)

	if cfg.NicknameReconcileInterval != 0 {
		t.Fatalf("NicknameReconcileInterval = %v, want 0", cfg.NicknameReconcileInterval)
	}

	if len(cfg.NicknameReconcileRooms) != 0 {
		t.Fatalf("NicknameReconcileRooms = %#v, want empty", cfg.NicknameReconcileRooms)
	}
}

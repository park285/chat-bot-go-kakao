package config

import "testing"

func TestCB05BannedRoomIDsParsedFromEnv_c1d90ea4(t *testing.T) {
	t.Setenv("BANNED_ROOM_IDS", "room-x, room-y ,room-z")

	cfg := &Config{}
	applySharedAdminEnvConfig(cfg)

	want := []string{"room-x", "room-y", "room-z"}
	if len(cfg.BannedRoomIDs) != len(want) {
		t.Fatalf("BannedRoomIDs = %#v, want %#v", cfg.BannedRoomIDs, want)
	}

	for i := range want {
		if cfg.BannedRoomIDs[i] != want[i] {
			t.Fatalf("BannedRoomIDs[%d] = %q, want %q", i, cfg.BannedRoomIDs[i], want[i])
		}
	}
}

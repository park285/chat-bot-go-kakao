package abuse

import (
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func newTrackerHarness(t *testing.T, policy Policy) (*ValkeyTracker, *miniredis.Miniredis) {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	return NewValkeyTracker(client, policy), server
}

func TestValkeyTracker_EscalatesAfterThreshold(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 3, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, _ := newTrackerHarness(t, policy)
	ctx := t.Context()

	for i := 1; i <= 2; i++ {
		res, err := tracker.Record(ctx, "room/user")
		if err != nil {
			t.Fatalf("Record(%d) error = %v", i, err)
		}

		if res.Muted {
			t.Fatalf("Record(%d) muted = true, want false before threshold", i)
		}
	}

	res, err := tracker.Record(ctx, "room/user")
	if err != nil {
		t.Fatalf("Record(3) error = %v", err)
	}

	if !res.Muted || res.Duration != 5*time.Minute {
		t.Fatalf("Record(3) = %+v, want muted with 5m", res)
	}

	muted, err := tracker.Muted(ctx, "room/user")
	if err != nil {
		t.Fatalf("Muted() error = %v", err)
	}

	if !muted {
		t.Fatal("Muted() = false, want true after escalation")
	}
}

func TestValkeyTracker_SecondEscalationDoublesMute(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 2, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, server := newTrackerHarness(t, policy)

	mustEscalate(t, tracker, "room/user", 5*time.Minute)

	// mute·window 만료를 시뮬레이션해 다음 라운드로 진입
	server.FastForward(2 * time.Hour)

	res := mustEscalate(t, tracker, "room/user", 10*time.Minute)
	if res.Duration != 10*time.Minute {
		t.Fatalf("second escalation duration = %v, want 10m", res.Duration)
	}
}

func TestValkeyTracker_SeparateKeysIsolated(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 2, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, _ := newTrackerHarness(t, policy)
	ctx := t.Context()

	if _, err := tracker.Record(ctx, "room/userA"); err != nil {
		t.Fatalf("Record error = %v", err)
	}

	muted, err := tracker.Muted(ctx, "room/userB")
	if err != nil {
		t.Fatalf("Muted error = %v", err)
	}

	if muted {
		t.Fatal("userB muted by userA violation")
	}
}

func mustEscalate(t *testing.T, tracker *ValkeyTracker, key string, want time.Duration) Result {
	t.Helper()

	var last Result

	for range 2 {
		res, err := tracker.Record(t.Context(), key)
		if err != nil {
			t.Fatalf("Record error = %v", err)
		}

		last = res
		if res.Muted {
			break
		}
	}

	if !last.Muted || last.Duration != want {
		t.Fatalf("escalation result = %+v, want muted %v", last, want)
	}

	return last
}

func TestValkeyTracker_RecordRestoresMissingViolationTTL(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 10, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, server := newTrackerHarness(t, policy)

	// 앞선 PEXPIRE 실패로 TTL 없이 남은 카운터를 흉내 낸다.
	if err := server.Set(guardKey(violationKeyPrefix, "room/user"), "4"); err != nil {
		t.Fatalf("seed violation counter: %v", err)
	}

	if _, err := tracker.Record(t.Context(), "room/user"); err != nil {
		t.Fatalf("Record() error = %v", err)
	}

	if ttl := server.TTL(guardKey(violationKeyPrefix, "room/user")); ttl <= 0 || ttl > time.Minute {
		t.Fatalf("violation TTL = %v, want restored window TTL", ttl)
	}

	// 이미 TTL이 있는 카운터는 NX로 연장되지 않는다.
	server.FastForward(30 * time.Second)

	if _, err := tracker.Record(t.Context(), "room/user"); err != nil {
		t.Fatalf("second Record() error = %v", err)
	}

	if ttl := server.TTL(guardKey(violationKeyPrefix, "room/user")); ttl > 30*time.Second {
		t.Fatalf("violation TTL = %v, want unchanged window (<= 30s)", ttl)
	}
}

func TestValkeyTracker_EscalationSetsBoundedMuteAndStageTTL(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 1, BaseMute: 20 * time.Minute, MaxMute: 30 * time.Minute}
	tracker, server := newTrackerHarness(t, policy)

	for _, want := range []time.Duration{20 * time.Minute, 30 * time.Minute, 30 * time.Minute} {
		res, err := tracker.Record(t.Context(), "room/user")
		if err != nil {
			t.Fatalf("Record() error = %v", err)
		}

		if !res.Muted || res.Duration != want {
			t.Fatalf("Record() = %+v, want muted for %v", res, want)
		}

		if ttl := server.TTL(guardKey(muteKeyPrefix, "room/user")); ttl != want {
			t.Fatalf("mute TTL = %v, want %v", ttl, want)
		}

		if server.Exists(guardKey(violationKeyPrefix, "room/user")) {
			t.Fatal("violation counter survived escalation")
		}

		if ttl := server.TTL(guardKey(muteCountKeyPrefix, "room/user")); ttl <= 0 {
			t.Fatalf("mute stage TTL = %v, want positive", ttl)
		}
	}
}

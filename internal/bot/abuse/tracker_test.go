package abuse

import (
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func newTrackerHarness(t *testing.T, policy Policy) (*PostgresTracker, *pgxpool.Pool) {
	t.Helper()

	pool := migrateddb.New(t)

	return NewPostgresTracker(pool, policy), pool
}

func TestPostgresTracker_EscalatesAfterThreshold(t *testing.T) {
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

func TestPostgresTracker_SecondEscalationDoublesMute(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 2, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, pool := newTrackerHarness(t, policy)

	mustEscalate(t, tracker, "room/user", 5*time.Minute)

	if _, err := pool.Exec(t.Context(), `UPDATE public.chatbot_abuse_state SET expires_at = expires_at - interval '2 hours'`); err != nil {
		t.Fatal(err)
	}

	res := mustEscalate(t, tracker, "room/user", 10*time.Minute)
	if res.Duration != 10*time.Minute {
		t.Fatalf("second escalation duration = %v, want 10m", res.Duration)
	}
}

func TestPostgresTracker_SeparateKeysIsolated(t *testing.T) {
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

func mustEscalate(t *testing.T, tracker *PostgresTracker, key string, want time.Duration) Result {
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

func TestPostgresTracker_RecordRestoresMissingViolationTTL(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 10, BaseMute: 5 * time.Minute, MaxMute: time.Hour}
	tracker, pool := newTrackerHarness(t, policy)

	ctx := t.Context()
	if _, err := pool.Exec(ctx, `INSERT INTO public.chatbot_abuse_state (subject, kind, value) VALUES ('room/user', 'vio', 4)`); err != nil {
		t.Fatal(err)
	}

	if _, err := tracker.Record(ctx, "room/user"); err != nil {
		t.Fatal(err)
	}

	var restored bool

	if err := pool.QueryRow(ctx, `SELECT value = 5 AND expires_at BETWEEN clock_timestamp() AND clock_timestamp() + interval '1 minute' FROM public.chatbot_abuse_state`).Scan(&restored); err != nil || !restored {
		t.Fatalf("restored = %v, %v", restored, err)
	}

	var shortened, after time.Time

	if err := pool.QueryRow(ctx, `UPDATE public.chatbot_abuse_state SET expires_at = expires_at - interval '30 seconds' RETURNING expires_at`).Scan(&shortened); err != nil {
		t.Fatal(err)
	}

	if _, err := tracker.Record(ctx, "room/user"); err != nil {
		t.Fatal(err)
	}

	if err := pool.QueryRow(ctx, `SELECT expires_at FROM public.chatbot_abuse_state`).Scan(&after); err != nil || !shortened.Equal(after) {
		t.Fatalf("fixed window changed: %s -> %s (%v)", shortened, after, err)
	}
}

func TestPostgresTracker_EscalationSetsBoundedMuteAndStageTTL(t *testing.T) {
	t.Parallel()

	policy := Policy{Window: time.Minute, Threshold: 1, BaseMute: 20 * time.Minute, MaxMute: 30 * time.Minute}
	tracker, pool := newTrackerHarness(t, policy)

	for _, want := range []time.Duration{20 * time.Minute, 30 * time.Minute, 30 * time.Minute} {
		res, err := tracker.Record(t.Context(), "room/user")
		if err != nil {
			t.Fatalf("Record() error = %v", err)
		}

		if !res.Muted || res.Duration != want {
			t.Fatalf("Record() = %+v, want muted for %v", res, want)
		}

		var (
			stageTTL, muteTTL float64
			vioCount          int
		)

		err = pool.QueryRow(t.Context(), `SELECT extract(epoch FROM (max(expires_at) FILTER (WHERE kind='mc') - clock_timestamp())),
			extract(epoch FROM (max(expires_at) FILTER (WHERE kind='mute') - clock_timestamp())), count(*) FILTER (WHERE kind='vio')
			FROM public.chatbot_abuse_state`).Scan(&stageTTL, &muteTTL, &vioCount)

		if err != nil || vioCount != 0 || muteTTL <= 0 || muteTTL > want.Seconds() || stageTTL <= 0 || stageTTL > (4*policy.MaxMute).Seconds() {
			t.Fatalf("state: stage ttl=%f mute ttl=%f violation count=%d err=%v", stageTTL, muteTTL, vioCount, err)
		}
	}
}

func TestConcurrentViolationsPreserveThresholdAndStage(t *testing.T) {
	t.Parallel()

	tracker, pool := newTrackerHarness(t, Policy{Window: time.Hour, Threshold: 4, BaseMute: time.Minute, MaxMute: time.Hour})

	const calls = 17

	results := make([]Result, calls)
	errs := make([]error, calls)

	var group sync.WaitGroup

	for i := range calls {
		group.Go(func() {
			results[i], errs[i] = tracker.Record(t.Context(), "test/subject")
		})
	}

	group.Wait()

	var escalations int

	for i := range results {
		if errs[i] != nil {
			t.Fatal(errs[i])
		}

		if results[i].Muted {
			escalations++
		}
	}

	var vio, stage int

	err := pool.QueryRow(t.Context(), `SELECT max(value) FILTER (WHERE kind='vio'), max(value) FILTER (WHERE kind='mc') FROM public.chatbot_abuse_state`).Scan(&vio, &stage)

	if err != nil || escalations != 4 || stage != 4 || vio != 1 {
		t.Fatalf("escalations=%d stored stage=%d remaining violations=%d err=%v", escalations, stage, vio, err)
	}
}

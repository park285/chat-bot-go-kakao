package app

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestEscalationBuilderUsesMetadataDatabaseWithoutCache(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	cfg := &config.Config{}
	in := &botBuildInput{Cfg: cfg}

	if tracker := buildEscalationTracker(in); tracker != nil {
		t.Fatal("disabled escalation returned a tracker")
	}

	cfg.GuardEscalationEnabled = true
	cfg.GuardEscalationThreshold = 1
	cfg.GuardEscalationWindow = time.Minute
	cfg.GuardEscalationBaseMute = time.Minute
	cfg.GuardEscalationMaxMute = time.Hour

	tracker := buildEscalationTracker(in)
	if tracker == nil {
		t.Fatal("enabled escalation guard built no tracker")
	}

	if _, err := tracker.Muted(ctx, "test/unit"); !errors.Is(err, abuse.ErrBackendUnavailable) {
		t.Fatalf("missing database error = %v", err)
	}

	in.MetadataPool = migrateddb.New(t)

	recorder := buildEscalationTracker(in)
	if recorder == nil {
		t.Fatal("enabled escalation guard built no tracker")
	}

	if result, err := recorder.Record(ctx, "test/unit"); err != nil || !result.Muted {
		t.Fatalf("record without cache: %+v, %v", result, err)
	}

	rebuilt := buildEscalationTracker(in)
	if rebuilt == nil {
		t.Fatal("enabled escalation guard built no tracker")
	}

	if muted, err := rebuilt.Muted(ctx, "test/unit"); err != nil || !muted {
		t.Fatalf("mute after rebuilding bot: %v, %v", muted, err)
	}
}

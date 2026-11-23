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

	if _, err := tracker.Muted(ctx, "test/unit"); !errors.Is(err, abuse.ErrBackendUnavailable) {
		t.Fatalf("missing database error = %v", err)
	}

	in.MetadataPool = migrateddb.New(t)
	if result, err := buildEscalationTracker(in).Record(ctx, "test/unit"); err != nil || !result.Muted {
		t.Fatalf("record without cache: %+v, %v", result, err)
	}

	if muted, err := buildEscalationTracker(in).Muted(ctx, "test/unit"); err != nil || !muted {
		t.Fatalf("mute after rebuilding bot: %v, %v", muted, err)
	}
}

package mentioninbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestNewPruneLoopRejectsSettingsThatWouldNotPrune(t *testing.T) {
	repository := mentioninbox.NewStateRepository(statedbtest.Open(t), nil)

	for _, test := range []struct {
		name       string
		repository *mentioninbox.StateRepository
		retention  time.Duration
		interval   time.Duration
		batchSize  int
	}{
		{name: "nil repository", repository: nil, retention: time.Hour, interval: time.Hour, batchSize: 1},
		{name: "repository without state database", repository: mentioninbox.NewStateRepository(nil, nil), retention: time.Hour, interval: time.Hour, batchSize: 1},
		{name: "zero retention", repository: repository, retention: 0, interval: time.Hour, batchSize: 1},
		{name: "negative retention", repository: repository, retention: -time.Hour, interval: time.Hour, batchSize: 1},
		{name: "zero interval", repository: repository, retention: time.Hour, interval: 0, batchSize: 1},
		{name: "zero batch size", repository: repository, retention: time.Hour, interval: time.Hour, batchSize: 0},
	} {
		t.Run(test.name, func(t *testing.T) {
			if _, err := mentioninbox.NewPruneLoop(test.repository, test.retention, test.interval, test.batchSize, nil); err == nil {
				t.Fatal("NewPruneLoop() error = nil")
			}
		})
	}
}

func TestStateRepositoryPruneRejectsNonPositiveBatchSize(t *testing.T) {
	repository := mentioninbox.NewStateRepository(statedbtest.Open(t), nil)

	if _, err := repository.Prune(t.Context(), time.Now(), 0); err == nil {
		t.Fatal("Prune() error = nil for batch size 0")
	}
}

func TestNewAdmissionRecorderRejectsNonPositiveRetention(t *testing.T) {
	for _, retention := range []time.Duration{0, -time.Hour} {
		if _, err := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{Enabled: true, Retention: retention}, nil); err == nil {
			t.Fatalf("NewAdmissionRecorder() error = nil for retention %s", retention)
		}
	}
}

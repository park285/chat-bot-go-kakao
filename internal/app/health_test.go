package app

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

type boolCloserStub bool

func (s boolCloserStub) Ping(context.Context) error {
	if s {
		return nil
	}

	return errors.New("iris not ready")
}

func (s boolCloserStub) Close() error {
	return nil
}

func TestAppDependencyStatusMapsFields(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name              string
		irisFallbackReady bool
		wantIris          bool
		wantProblems      []string
	}{
		{
			name:              "iris fallback ready",
			irisFallbackReady: true,
			wantIris:          true,
			wantProblems:      []string{"valkey"},
		},
		{
			name:              "iris fallback fails",
			irisFallbackReady: false,
			wantIris:          false,
			wantProblems:      []string{"valkey", "iris"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			app := &App{
				cfg:        &config.Config{},
				irisClient: boolCloserStub(tt.irisFallbackReady),
			}

			status := app.dependencyStatus(t.Context())

			if status.Deps.Iris != tt.wantIris {
				t.Fatalf("Deps.Iris = %t, want %t", status.Deps.Iris, tt.wantIris)
			}

			if status.Deps.Postgres {
				t.Fatal("Deps.Postgres = true, want false (memory disabled)")
			}

			if status.Deps.Valkey {
				t.Fatal("Deps.Valkey = true, want false (nil client)")
			}

			if status.Deps.QuotaDB {
				t.Fatal("Deps.QuotaDB = true, want false (nil quotaPool)")
			}

			if !equalStringSlices(status.Problems, tt.wantProblems) {
				t.Fatalf("Problems = %#v, want %#v", status.Problems, tt.wantProblems)
			}
		})
	}
}

func equalStringSlices(got, want []string) bool {
	if len(got) != len(want) {
		return false
	}

	for i := range got {
		if got[i] != want[i] {
			return false
		}
	}

	return true
}

func TestReadyStatusText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		problems []string
		want     string
	}{
		{name: "no problems", problems: nil, want: "ready"},
		{name: "with problems", problems: []string{"iris"}, want: "degraded"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := runtimekit.ReadyStatusText(tt.problems); got != tt.want {
				t.Fatalf("runtimekit.ReadyStatusText(%v) = %q, want %q", tt.problems, got, tt.want)
			}
		})
	}
}

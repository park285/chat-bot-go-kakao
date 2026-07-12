package app

import (
	"bytes"
	"context"
	"fmt"
	"log/slog"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/workerconfig"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const workerProfileDriftInterval = time.Minute

type workerProfileDiagnosticsClient interface {
	GetRuntimeDiagnostics(context.Context) (json.RawMessage, error)
}

func (a *App) observeWorkerProfile(ctx context.Context, observedAt time.Time) error {
	if a == nil || a.cfg == nil || a.metrics == nil {
		return nil
	}

	client, ok := a.irisClient.(workerProfileDiagnosticsClient)
	if !ok {
		return nil
	}

	raw, err := client.GetRuntimeDiagnostics(ctx)
	if err != nil {
		return fmt.Errorf("get Iris runtime diagnostics: %w", err)
	}

	envelope, err := workerconfig.DecodeRuntimeWorkerProfileEnvelope(bytes.NewReader(raw))
	if err != nil {
		return fmt.Errorf("decode Iris worker profile envelope: %w", err)
	}

	expectedHash := a.cfg.IrisPipelineProfileHash
	observedHash := envelope.ProducerHash
	a.metrics.ObserveWorkerProfile(expectedHash, observedHash, observedAt)

	if expectedHash != observedHash && a.logger != nil {
		a.logger.Warn("iris_worker_profile_drift",
			slog.String("startup_hash", expectedHash),
			slog.String("observed_hash", observedHash),
			slog.String("profile_id", envelope.ProfileID),
			slog.Int("profile_version", envelope.ProfileVersion),
		)
	}

	return nil
}

func (a *App) startWorkerProfileDriftLoop(parent context.Context) {
	if a == nil || a.cfg == nil || a.metrics == nil || a.cfg.IrisPipelineProfileHash == "" {
		return
	}

	if _, ok := a.irisClient.(workerProfileDiagnosticsClient); !ok {
		return
	}

	ctx, cancel := context.WithCancel(parent)

	a.stopWorkerProfileDrift = cancel
	a.workerProfileDriftDone = make(chan struct{})

	go runtimekit.RecoverLogged(a.logger, "worker_profile_drift_loop", func() {
		defer close(a.workerProfileDriftDone)

		ticker := time.NewTicker(workerProfileDriftInterval)

		defer ticker.Stop()

		for {
			probeCtx, probeCancel := context.WithTimeout(ctx, 5*time.Second)
			err := a.observeWorkerProfile(probeCtx, time.Now())

			probeCancel()

			if err != nil && ctx.Err() == nil && a.logger != nil {
				a.logger.Warn("iris_worker_profile_observation_failed", slog.Any("error", err))
			}

			select {
			case <-ctx.Done():
				return
			case <-ticker.C:
			}
		}
	})
}

func (a *App) stopWorkerProfileDriftLoop(ctx context.Context) {
	if a == nil || a.stopWorkerProfileDrift == nil {
		return
	}

	a.stopWorkerProfileDrift()

	if a.workerProfileDriftDone == nil {
		return
	}

	select {
	case <-a.workerProfileDriftDone:
	case <-ctx.Done():
		if a.logger != nil {
			a.logger.Warn("worker_profile_drift_stop_timeout", slog.Any("error", ctx.Err()))
		}
	}
}

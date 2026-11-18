package app

import (
	"context"
	"time"
)

const (
	valkeySampleInterval = 15 * time.Second
	valkeySampleTimeout  = 2 * time.Second
)

func (a *App) startValkeySampler(ctx context.Context) {
	if a == nil || a.valkeyClient == nil || a.metrics == nil || a.valkeySampler != nil {
		return
	}

	a.valkeySampler = startBackgroundLoop(ctx, a.logger, "valkey_observation_sampler", a.runValkeySampler)
}

func (a *App) runValkeySampler(ctx context.Context) {
	defer a.metrics.ObserveValkeyUnavailable()

	ticker := time.NewTicker(valkeySampleInterval)
	defer ticker.Stop()

	a.sampleValkeyOnce(ctx)

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			a.sampleValkeyOnce(ctx)
		}
	}
}

func (a *App) sampleValkeyOnce(ctx context.Context) {
	queryCtx, cancel := context.WithTimeout(ctx, valkeySampleTimeout)
	defer cancel()

	nodes := a.valkeyClient.Nodes()
	if len(nodes) != 1 {
		a.metrics.ObserveValkeyUnavailable()

		return
	}

	for endpoint, node := range nodes {
		info, err := node.Do(queryCtx, node.B().Info().Section("memory", "stats", "errorstats", "persistence").Build()).ToString()
		if err == nil {
			err = a.metrics.ObserveValkeyInfo(info, endpoint, time.Now())
		} else {
			a.metrics.ObserveValkeyUnavailable()
		}

		if err != nil && ctx.Err() == nil && a.logger != nil {
			a.logger.Warn("valkey_observation_unavailable")
		}
	}
}

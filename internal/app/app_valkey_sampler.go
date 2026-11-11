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

// runValkeySampler는 종료(panic 포함) 시 현재 관측을 unavailable로 전환한다.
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

	// 노드와 INFO를 같은 연결에서 얻어 전환 중에도 RSS를 다른 노드의 한도와 연결하지 않는다.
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

		// 서버 오류와 INFO 원문은 기록하지 않으며 worker 결과에도 반영하지 않는다.
		if err != nil && ctx.Err() == nil && a.logger != nil {
			a.logger.Warn("valkey_observation_unavailable")
		}
	}
}

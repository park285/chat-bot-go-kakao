package app

import (
	"context"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

const (
	valkeySampleInterval = 15 * time.Second
	valkeySampleTimeout  = 2 * time.Second
)

func (a *App) startValkeySampler(ctx context.Context) {
	if a == nil || a.valkeyClient == nil || a.metrics == nil || a.valkeySampleDone != nil {
		return
	}

	sampleCtx, cancel := context.WithCancel(ctx)

	a.stopValkeySample = cancel
	a.valkeySampleDone = make(chan struct{})

	go func() {
		defer close(a.valkeySampleDone)
		defer a.metrics.ObserveValkeyUnavailable()

		panicguard.Run(a.logger, goroutinelog.Contract, "valkey_observation_sampler", func() {
			ticker := time.NewTicker(valkeySampleInterval)
			defer ticker.Stop()

			a.sampleValkeyOnce(sampleCtx)

			for {
				select {
				case <-sampleCtx.Done():
					return
				case <-ticker.C:
					a.sampleValkeyOnce(sampleCtx)
				}
			}
		})
	}()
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

func (a *App) stopValkeySampler(ctx context.Context) error {
	if a.stopValkeySample != nil {
		a.stopValkeySample()
	}

	if a.valkeySampleDone == nil {
		return nil
	}

	// 이미 종료된 sampler는 취소된 종료 context에서도 안전하게 회수한다.
	select {
	case <-a.valkeySampleDone:
		return nil
	default:
	}

	select {
	case <-a.valkeySampleDone:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("stop valkey sampler: %w", ctx.Err())
	}
}

package memoryapp

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

type appDependencyStatus struct {
	deps     admin.DependencyStatus
	problems []string
}

func memoryReadyDependencyPayload(deps admin.DependencyStatus) any {
	return map[string]bool{
		"valkey":   deps.Valkey,
		"postgres": deps.Postgres,
	}
}

func (a *App) dependencyStatus(ctx context.Context) appDependencyStatus {
	status := runtimekit.EvaluateDependencyStatus(ctx,
		runtimekit.NewValkeyDependencyCheck(a.valkeyClient),
		runtimekit.NewErrorPingDependencyCheck("postgres", a.store, func(report *admin.DependencyStatus) { report.Postgres = true }),
	)

	for _, consumer := range a.consumers {
		if consumer == nil {
			continue
		}

		if !consumer.IsHealthy(2 * time.Minute) {
			status.Problems = append(status.Problems, "memory capture consumer unhealthy")

			break
		}
	}

	return appDependencyStatus{deps: status.Deps, problems: status.Problems}
}

func (a *App) cachedDependencyStatus(ctx context.Context) appDependencyStatus {
	status := runtimekit.CachedDependencyStatus(ctx, a.readyCache, func(ctx context.Context) runtimekit.DependencyStatusSnapshot {
		deps := a.dependencyStatus(ctx)
		return runtimekit.DependencyStatusSnapshot{Deps: deps.deps, Problems: deps.problems}
	})

	return appDependencyStatus{deps: status.Deps, problems: status.Problems}
}

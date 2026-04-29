package app

import (
	"context"
	"net/http"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

type (
	ReadyStatusCache         = runtimekit.ReadyStatusCache
	DependencyCheck          = runtimekit.DependencyCheck
	HealthRoutesOptions      = runtimekit.HealthRoutesOptions
	DependencyStatusSnapshot = runtimekit.DependencyStatusSnapshot
)

func NewReadyStatusCache(ttl time.Duration) *ReadyStatusCache {
	return runtimekit.NewReadyStatusCache(ttl)
}

func newReadyStatusCache(ttl time.Duration) *ReadyStatusCache {
	return NewReadyStatusCache(ttl)
}

func NewDependencyCheck(name string, ok func(context.Context) bool, mark func(*admin.DependencyStatus)) DependencyCheck {
	return runtimekit.NewDependencyCheck(name, ok, mark)
}

func NewBoolPingDependencyCheck(name string, pinger interface{ Ping(context.Context) bool }, mark func(*admin.DependencyStatus)) DependencyCheck {
	return runtimekit.NewBoolPingDependencyCheck(name, pinger, mark)
}

func NewErrorPingDependencyCheck(name string, pinger interface{ Ping(context.Context) error }, mark func(*admin.DependencyStatus)) DependencyCheck {
	return runtimekit.NewErrorPingDependencyCheck(name, pinger, mark)
}

func NewValkeyDependencyCheck(client valkey.Client) DependencyCheck {
	return runtimekit.NewValkeyDependencyCheck(client)
}

func EvaluateDependencyStatus(ctx context.Context, checks ...DependencyCheck) DependencyStatusSnapshot {
	return runtimekit.EvaluateDependencyStatus(ctx, checks...)
}

func CachedDependencyStatus(ctx context.Context, cache *ReadyStatusCache, load func(context.Context) DependencyStatusSnapshot) DependencyStatusSnapshot {
	return runtimekit.CachedDependencyStatus(ctx, cache, load)
}

func RegisterHealthRoutes(mux *http.ServeMux, opts HealthRoutesOptions) {
	runtimekit.RegisterHealthRoutes(mux, opts)
}

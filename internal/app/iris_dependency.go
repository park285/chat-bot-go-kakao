package app

import (
	"context"
)

func (a *App) irisDependencyReady(ctx context.Context) bool {
	if a == nil || a.irisClient == nil {
		return false
	}

	return a.irisClient.Ping(ctx)
}

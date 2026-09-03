package app

import (
	"context"
	"sync/atomic"
	"testing"
)

type stubAppIrisClient struct {
	pings atomic.Int32
	ready bool
}

func (c *stubAppIrisClient) Ping(context.Context) bool {
	c.pings.Add(1)

	return c.ready
}

func (c *stubAppIrisClient) Close() error {
	return nil
}

func TestIrisDependencyReadyUsesStartupClient(t *testing.T) {
	t.Parallel()

	stub := &stubAppIrisClient{ready: true}
	app := &App{irisClient: stub}

	if !app.irisDependencyReady(t.Context()) {
		t.Fatal("irisDependencyReady() = false, want true from reused client")
	}

	if got := stub.pings.Load(); got != 1 {
		t.Fatalf("reused client pings = %d, want 1", got)
	}

}

func TestIrisDependencyReadyFailsClosedWithoutStartupClient(t *testing.T) {
	t.Parallel()

	if (&App{}).irisDependencyReady(t.Context()) {
		t.Fatal("irisDependencyReady() = true without startup client")
	}
}

func TestEvaluateBotDependencyStatusWithIrisReady(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	status := evaluateBotDependencyStatusWithIrisReady(t.Context(), nil, nil, func(context.Context) bool {
		irisHits.Add(1)

		return true
	}, nil)

	if !status.Deps.Iris {
		t.Fatal("Deps.Iris = false, want true")
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready checks = %d, want 1", got)
	}
}

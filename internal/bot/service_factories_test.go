package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"
)

func TestManagedPoolSatisfiesManagedTaskQueue(t *testing.T) {
	t.Parallel()

	var _ managedTaskQueue = (*workerpool.ManagedPool)(nil)
}

func TestNewCapturePoolUsesManagedRuntime(t *testing.T) {
	t.Parallel()

	pool := newCapturePool(withDefaultOptions(&Options{}))
	managed, ok := any(pool).(*workerpool.ManagedPool)

	if !ok {
		t.Fatalf("newCapturePool() = %T, want *workerpool.ManagedPool", pool)
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)

	defer cancel()

	if err := managed.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}
}

func TestNewDrawPoolUsesManagedRuntime(t *testing.T) {
	t.Parallel()

	pool := newDrawPool(withDefaultOptions(&Options{}))
	managed, ok := any(pool).(*workerpool.ManagedPool)

	if !ok {
		t.Fatalf("newDrawPool() = %T, want *workerpool.ManagedPool", pool)
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)

	defer cancel()

	if err := managed.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}
}

func TestNewChatSummaryPoolUsesManagedRuntime(t *testing.T) {
	t.Parallel()

	pool := newChatSummaryPool(withDefaultOptions(&Options{}))
	managed, ok := any(pool).(*workerpool.ManagedPool)

	if !ok {
		t.Fatalf("newChatSummaryPool() = %T, want *workerpool.ManagedPool", pool)
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)

	defer cancel()

	if err := managed.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}
}

package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func TestManagedPoolSatisfiesManagedTaskQueue(t *testing.T) {
	t.Parallel()

	var _ managedTaskQueue = (*workerpool.ManagedPool)(nil)
}

func TestNewDrawPoolUsesManagedRuntime(t *testing.T) {
	t.Parallel()

	opts := cloneServiceOptions(&Options{})
	applyTestWorkerOptions(opts)

	pool, err := newDrawPool(opts)
	if err != nil {
		t.Fatal(err)
	}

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

	opts := cloneServiceOptions(&Options{})
	applyTestWorkerOptions(opts)

	pool, err := newChatSummaryPool(opts)
	if err != nil {
		t.Fatal(err)
	}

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

package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

// registry가 세 lane의 executor/queue/totals를 각각 읽는 실제 호출량(9회)을 측정한다.
func BenchmarkWorkerDiagnosticsCollection(b *testing.B) {
	pools := make([]*workerpool.ManagedPool, 3)
	for i := range pools {
		pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
			Workers: 1, QueueSize: 1, FinalizeTimeout: time.Second,
			FinalizeConcurrency: 1, FinalizeQueueSize: 2,
		})
		if err != nil {
			b.Fatal(err)
		}

		pools[i] = pool

		b.Cleanup(func() {
			ctx, cancel := context.WithTimeout(context.WithoutCancel(b.Context()), time.Second)
			defer cancel()

			if err := pool.CloseContext(ctx); err != nil {
				b.Error(err)
			}
		})
	}

	source := &serviceAsyncDeps{commandPool: pools[0], drawPool: pools[1], chatSummaryPool: pools[2]}

	b.ReportAllocs()

	for b.Loop() {
		for range 9 {
			if len(source.WorkerPoolSnapshots()) != 3 {
				b.Fatal("all lanes must be present")
			}
		}
	}
}

package app

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type measuredWorkerPools struct {
	profileTestPools

	pools           map[string]*workerpool.ManagedPool
	botCalls        int
	compactionCalls int
}

func (p *measuredWorkerPools) WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot {
	p.botCalls++

	snapshots := make(map[string]workerpool.ManagedSnapshot, 3)

	for _, name := range []string{"command", "draw", "summary"} {
		snapshots[name] = p.pools[name].Snapshot()
	}

	return snapshots
}

func (p *measuredWorkerPools) CompactionPoolSnapshot() (workerpool.ManagedSnapshot, bool) {
	p.compactionCalls++
	return p.pools["compaction"].Snapshot(), true
}

// 실제 registry 수집 전체를 측정한다. Inbox는 I/O 없는 고정 snapshot이며 메모리 pool은 실제 구현이다.
func BenchmarkStackWorkerRegistryCollection(b *testing.B) {
	cfg := &config.Config{}
	applyTestWorkerProfile(cfg)

	source := &measuredWorkerPools{pools: make(map[string]*workerpool.ManagedPool, 4)}

	for _, name := range []string{"command", "draw", "summary", "compaction"} {
		pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
			Workers: 1, QueueSize: 1, FinalizeTimeout: time.Second,
			FinalizeConcurrency: 1, FinalizeQueueSize: 2,
		})
		if err != nil {
			b.Fatal(err)
		}

		source.pools[name] = pool

		b.Cleanup(func() {
			ctx, cancel := context.WithTimeout(context.WithoutCancel(b.Context()), time.Second)
			defer cancel()

			if err := pool.CloseContext(ctx); err != nil {
				b.Error(err)
			}
		})
	}

	registry, _, err := buildStackWorkerRegistry(cfg, source, source, source)
	if err != nil {
		b.Fatal(err)
	}

	source.botCalls, source.compactionCalls = 0, 0

	b.ReportAllocs()

	for b.Loop() {
		if _, err := registry.Diagnostics(time.Now()); err != nil {
			b.Fatal(err)
		}
	}

	b.ReportMetric(float64(source.botCalls*3)/float64(b.N), "bot-pool-snapshots/op")
	b.ReportMetric(float64(source.compactionCalls)/float64(b.N), "compaction-snapshots/op")
}

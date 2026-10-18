package bot

import (
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func (s *serviceAsyncDeps) WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot {
	snapshots := make(map[string]workerpool.ManagedSnapshot, 3)

	if s == nil {
		return snapshots
	}

	for lane, pool := range map[string]managedTaskQueue{
		config.WorkerCommand: s.commandPool,
		config.WorkerDraw:    s.drawPool,
		config.WorkerSummary: s.chatSummaryPool,
	} {
		managed, ok := pool.(*workerpool.ManagedPool)
		if ok && managed != nil {
			snapshots[lane] = managed.Snapshot()
		}
	}

	return snapshots
}

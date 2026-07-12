package bot

import "github.com/park285/shared-go/pkg/workerpool"

func (s *serviceAsyncDeps) WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot {
	snapshots := make(map[string]workerpool.ManagedSnapshot, 4)

	if s == nil {
		return snapshots
	}

	for lane, pool := range map[string]managedTaskQueue{
		"command": s.commandPool,
		"draw":    s.drawPool,
		"summary": s.chatSummaryPool,
		"capture": s.indexPool,
	} {
		managed, ok := pool.(*workerpool.ManagedPool)
		if ok && managed != nil {
			snapshots[lane] = managed.Snapshot()
		}
	}

	return snapshots
}

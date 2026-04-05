package bot

import "sync"

// summaryTaskQueue는 비동기 세션 압축 작업을 실행하는 worker pool 인터페이스이다.
type summaryTaskQueue interface {
	TrySubmit(task func()) bool
	StopAndWait()
}

type summaryWorkerPool struct {
	mu       sync.RWMutex
	queue    chan func()
	closed   bool
	workerWG sync.WaitGroup
	stopOnce sync.Once
}

func newSummaryPool(workers, queueSize int) *summaryWorkerPool {
	pool := &summaryWorkerPool{
		queue: make(chan func(), queueSize),
	}

	for range workers {
		pool.workerWG.Add(1)

		go pool.worker()
	}

	return pool
}

func (p *summaryWorkerPool) TrySubmit(task func()) bool {
	if p == nil || task == nil {
		return false
	}

	p.mu.RLock()
	defer p.mu.RUnlock()

	if p.closed {
		return false
	}

	select {
	case p.queue <- task:
		return true
	default:
		return false
	}
}

func (p *summaryWorkerPool) StopAndWait() {
	if p == nil {
		return
	}

	p.stopOnce.Do(func() {
		p.mu.Lock()
		p.closed = true
		close(p.queue)
		p.mu.Unlock()
	})

	p.workerWG.Wait()
}

func (p *summaryWorkerPool) worker() {
	defer p.workerWG.Done()

	for task := range p.queue {
		if task == nil {
			continue
		}

		task()
	}
}

type noopSummaryQueue struct{}

func (noopSummaryQueue) TrySubmit(func()) bool { return false }

func (noopSummaryQueue) StopAndWait() {}

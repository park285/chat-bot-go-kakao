package bot

import "sync"

type captureTaskQueue interface {
	TrySubmit(task func()) bool
	StopAndWait()
}

type captureWorkerPool struct {
	mu       sync.RWMutex
	queue    chan func()
	closed   bool
	workerWG sync.WaitGroup
	stopOnce sync.Once
}

func newCaptureWorkerPool(workers, queueSize int) *captureWorkerPool {
	pool := &captureWorkerPool{
		queue: make(chan func(), queueSize),
	}

	for range workers {
		pool.workerWG.Add(1)

		go pool.worker()
	}

	return pool
}

func (p *captureWorkerPool) TrySubmit(task func()) bool {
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

func (p *captureWorkerPool) StopAndWait() {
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

func (p *captureWorkerPool) worker() {
	defer p.workerWG.Done()

	for task := range p.queue {
		if task == nil {
			continue
		}

		task()
	}
}

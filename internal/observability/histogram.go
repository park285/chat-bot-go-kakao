package observability

import "sync"

type histogram struct {
	mu          sync.Mutex
	upperBounds []float64
	counts      []uint64
	sum         float64
	total       uint64
}

func newHistogram(buckets []float64) *histogram {
	bounds := make([]float64, len(buckets))
	copy(bounds, buckets)

	return &histogram{
		upperBounds: bounds,
		counts:      make([]uint64, len(bounds)),
	}
}

func (h *histogram) observe(v float64) {
	h.mu.Lock()
	defer h.mu.Unlock()

	h.sum += v
	h.total++

	for i, ub := range h.upperBounds {
		if v <= ub {
			h.counts[i]++
		}
	}
}

type histogramSnapshot struct {
	upperBounds []float64
	cumulative  []uint64
	sum         float64
	total       uint64
}

func (h *histogram) snapshot() histogramSnapshot {
	h.mu.Lock()
	defer h.mu.Unlock()

	cumulative := make([]uint64, len(h.counts))
	copy(cumulative, h.counts)

	bounds := make([]float64, len(h.upperBounds))
	copy(bounds, h.upperBounds)

	return histogramSnapshot{
		upperBounds: bounds,
		cumulative:  cumulative,
		sum:         h.sum,
		total:       h.total,
	}
}

package agentmemory

import (
	"cmp"
	"math"
	"slices"
	"time"
)

const (
	defaultFreshnessHalfLife = 30 * 24 * time.Hour
	queryTextWeight          = 0.60
	queryImportanceWeight    = 0.20
	queryFreshnessWeight     = 0.20
)

type rankCandidate struct {
	record Record
	text   float64
}

type rankOptions struct {
	Limit             int
	QueryPresent      bool
	Now               time.Time
	FreshnessHalfLife time.Duration
}

func rankCandidates(candidates []rankCandidate, opts rankOptions) []Record {
	if len(candidates) == 0 {
		return nil
	}

	opts = opts.normalized()

	records := make([]Record, 0, len(candidates))

	for i := range candidates {
		candidate := &candidates[i]
		record := candidate.record
		freshness := freshnessScore(recordTime(record), opts.Now, opts.FreshnessHalfLife)

		if opts.QueryPresent {
			record.Score = weightedScore(
				clamp01(candidate.text), queryTextWeight,
				clamp01(record.Importance), queryImportanceWeight,
				freshness, queryFreshnessWeight,
			)
		} else {
			record.Score = freshness
		}

		records = append(records, record)
	}

	slices.SortFunc(records, func(a, b Record) int {
		if scoreCmp := cmp.Compare(b.Score, a.Score); scoreCmp != 0 {
			return scoreCmp
		}

		if timeCmp := recordTime(b).Compare(recordTime(a)); timeCmp != 0 {
			return timeCmp
		}

		return cmp.Compare(a.ID, b.ID)
	})

	if opts.Limit < len(records) {
		return records[:opts.Limit]
	}

	return records
}

func (o rankOptions) normalized() rankOptions {
	if o.Limit <= 0 {
		o.Limit = 1
	}

	if o.Now.IsZero() {
		o.Now = time.Now().UTC()
	}

	if o.FreshnessHalfLife <= 0 {
		o.FreshnessHalfLife = defaultFreshnessHalfLife
	}

	return o
}

func weightedScore(a, aw, b, bw, c, cw float64) float64 {
	total := aw + bw + cw
	if total <= 0 {
		return a
	}

	return (a*aw + b*bw + c*cw) / total
}

func freshnessScore(ts, now time.Time, halfLife time.Duration) float64 {
	if ts.IsZero() {
		return 0
	}

	if now.IsZero() {
		now = time.Now().UTC()
	}

	if halfLife <= 0 {
		halfLife = defaultFreshnessHalfLife
	}

	age := now.Sub(ts)
	if age <= 0 {
		return 1
	}

	return math.Pow(0.5, float64(age)/float64(halfLife))
}

func recordTime(record Record) time.Time {
	if !record.UpdatedAt.IsZero() {
		return record.UpdatedAt
	}

	return record.CreatedAt
}

func clamp01(v float64) float64 {
	switch {
	case v < 0:
		return 0
	case v > 1:
		return 1
	default:
		return v
	}
}

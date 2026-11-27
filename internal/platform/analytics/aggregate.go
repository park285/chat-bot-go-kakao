package analytics

import (
	"cmp"
	"database/sql"
	"errors"
	"maps"
	"math"
	"math/big"
	"slices"
	"strconv"
	"strings"
	"time"
)

const (
	dateBinOriginMS        = 946684800000
	numericMinSigDigits    = 16
	numericMaxDisplayScale = 1000
	numericBaseDigits      = 4
	nanoUSDPerUSD          = 1000000000
	groupRowLimit          = 65
	requestKind            = "requests"
	callKind               = "calls"
)

var errAnalyticsRange = errors.New("analytics total exceeds int64")

type observationRow struct {
	provider     string
	model        string
	operation    string
	startedAt    int64
	durationMS   int64
	outcome      string
	reported     bool
	input        int64
	output       int64
	cachedInput  int64
	cacheWrite   int64
	reasoning    int64
	cost         sql.NullInt64
	complete     bool
	priceVersion string
	search       int64
}

type priceWindow struct {
	price   tokenPrice
	since   int64
	until   int64
	bounded bool
}

type groupKey struct {
	provider  string
	model     string
	operation string
}

type aggregation struct {
	windows  map[string][]priceWindow
	strideMS int64
	summary  map[string]*accumulator
	series   map[string]map[int64]*accumulator
	groups   map[groupKey]*accumulator
}

type accumulator struct {
	count         int64
	succeeded     int64
	failed        int64
	canceled      int64
	unknown       int64
	durationSum   int64
	durations     []float64
	input         int64
	output        int64
	cachedInput   int64
	cacheWrite    int64
	reasoning     int64
	usageReported int64
	costHalves    *big.Int
	costScale     int
	costComplete  int64
	search        int64
	overflow      bool
}

type rowCost struct {
	halves   *big.Int
	scale    int
	complete bool
}

func newAggregation(prices []tokenPrice, bucket time.Duration) *aggregation {
	return &aggregation{
		windows:  priceWindows(prices),
		strideMS: bucket.Milliseconds(),
		summary:  map[string]*accumulator{},
		series:   map[string]map[int64]*accumulator{},
		groups:   map[groupKey]*accumulator{},
	}
}

func priceWindows(prices []tokenPrice) map[string][]priceWindow {
	sorted := slices.Clone(prices)
	slices.SortStableFunc(sorted, func(a, b tokenPrice) int {
		return cmp.Or(strings.Compare(a.Model, b.Model), a.Since.Compare(b.Since))
	})

	windows := make(map[string][]priceWindow, len(sorted))

	for i := range sorted {
		window := priceWindow{price: sorted[i], since: sorted[i].Since.UnixMilli()}
		if i+1 < len(sorted) && sorted[i+1].Model == sorted[i].Model {
			window.until, window.bounded = sorted[i+1].Since.UnixMilli(), true
		}

		windows[sorted[i].Model] = append(windows[sorted[i].Model], window)
	}

	return windows
}

func (a *aggregation) add(row *observationRow) {
	cost := a.rowCost(row)
	kind := callKind

	if row.operation == "request" {
		kind = requestKind
	}

	bucket := dateBin(row.startedAt, a.strideMS)

	byBucket := a.series[kind]
	if byBucket == nil {
		byBucket = map[int64]*accumulator{}
		a.series[kind] = byBucket
	}

	targets := []*accumulator{accumulatorFor(a.summary, kind), accumulatorFor(byBucket, bucket)}
	if kind == callKind {
		targets = append(targets, accumulatorFor(a.groups, groupKey{provider: row.provider, model: row.model, operation: row.operation}))
	}

	for _, target := range targets {
		target.add(row, cost)
	}
}

func accumulatorFor[K comparable](values map[K]*accumulator, key K) *accumulator {
	value := values[key]
	if value == nil {
		value = &accumulator{}
		values[key] = value
	}

	return value
}

func dateBin(at, strideMS int64) int64 {
	offset := at - dateBinOriginMS
	bins := offset / strideMS

	if offset%strideMS < 0 {
		bins--
	}

	return dateBinOriginMS + bins*strideMS
}

func (a *aggregation) rowCost(row *observationRow) rowCost {
	if row.cost.Valid {
		return rowCost{halves: new(big.Int).Lsh(big.NewInt(row.cost.Int64), 1), complete: row.complete}
	}

	estimate, scale, ok := a.estimate(row)
	if !ok || estimate.Cmp(maxCostHalves) > 0 {
		return rowCost{complete: row.complete}
	}

	return rowCost{halves: estimate, scale: scale, complete: row.complete || row.search == 0}
}

var maxCostHalves = new(big.Int).Lsh(big.NewInt(math.MaxInt64), 1)

func (a *aggregation) estimate(row *observationRow) (*big.Int, int, bool) {
	switch row.operation {
	case "generation", "grounding", "context_memory":
	default:
		return nil, 0, false
	}

	if row.provider != string(ProviderOpenAI) || row.priceVersion != "unpriced" || !row.reported || row.cacheWrite > row.input-row.cachedInput {
		return nil, 0, false
	}

	for _, window := range a.windows[row.model] {
		if row.startedAt < window.since || (window.bounded && row.startedAt >= window.until) {
			continue
		}

		price := window.price
		inputFactor, outputFactor, scale := int64(2), int64(2), 0

		if row.input > price.LongContextAbove {
			inputFactor, outputFactor, scale = 4, 3, 1
		}

		input := product(row.input-row.cachedInput-row.cacheWrite, price.Input)
		input.Add(input, product(row.cachedInput, price.CachedInput))
		input.Add(input, product(row.cacheWrite, price.CacheWrite))
		input.Mul(input, big.NewInt(inputFactor))

		output := product(row.output, price.Output)
		output.Mul(output, big.NewInt(outputFactor))

		return input.Add(input, output), scale, true
	}

	return nil, 0, false
}

func product(quantity, rate int64) *big.Int {
	return new(big.Int).Mul(big.NewInt(quantity), big.NewInt(rate))
}

func (acc *accumulator) add(row *observationRow, cost rowCost) {
	acc.count++

	switch row.outcome {
	case "succeeded":
		acc.succeeded++
	case "failed":
		acc.failed++
	case "canceled":
		acc.canceled++
	case "unknown":
		acc.unknown++
	}

	acc.durationSum = acc.sum(acc.durationSum, row.durationMS)
	acc.durations = append(acc.durations, float64(row.durationMS))
	acc.search = acc.sum(acc.search, row.search)

	if row.reported {
		acc.usageReported++

		acc.input = acc.sum(acc.input, row.input)
		acc.output = acc.sum(acc.output, row.output)
		acc.cachedInput = acc.sum(acc.cachedInput, row.cachedInput)
		acc.cacheWrite = acc.sum(acc.cacheWrite, row.cacheWrite)
		acc.reasoning = acc.sum(acc.reasoning, row.reasoning)
	}

	if cost.halves != nil {
		if acc.costHalves == nil {
			acc.costHalves = new(big.Int)
		}

		acc.costHalves.Add(acc.costHalves, cost.halves)

		acc.costScale = max(acc.costScale, cost.scale)
	}

	if cost.complete {
		acc.costComplete++
	}
}

func (acc *accumulator) sum(total, value int64) int64 {
	if value > math.MaxInt64-total {
		acc.overflow = true

		return total
	}

	return total + value
}

func (acc *accumulator) metrics() (Metrics, error) {
	if acc == nil {
		return Metrics{}, nil
	}

	if acc.overflow {
		return Metrics{}, errAnalyticsRange
	}

	average, err := strconv.ParseFloat(roundScaled(pgDivide(big.NewInt(acc.durationSum), 0, 0, big.NewInt(acc.count)), 2), 64)
	if err != nil {
		return Metrics{}, errors.New("format analytics average")
	}

	slices.Sort(acc.durations)

	p95 := percentileCont(acc.durations, 0.95)

	metrics := Metrics{
		Count: acc.count, Succeeded: acc.succeeded, Failed: acc.failed, Canceled: acc.canceled, Unknown: acc.unknown,
		AverageMS: &average, P95MS: &p95,
		InputTokens: acc.input, OutputTokens: acc.output, CachedInputTokens: acc.cachedInput,
		CacheWriteTokens: acc.cacheWrite, ReasoningOutputTokens: acc.reasoning, UsageReported: acc.usageReported,
		CostComplete: acc.costComplete, SearchRequests: acc.search,
	}

	if acc.costHalves != nil {
		usd := pgDivide(new(big.Int).Mul(acc.costHalves, big.NewInt(5)), 1, acc.costScale, big.NewInt(nanoUSDPerUSD)).String()

		metrics.EstimatedCostUSD = &usd
	}

	return metrics, nil
}

func percentileCont(sorted []float64, fraction float64) float64 {
	position := fraction * float64(len(sorted)-1)
	first, second := math.Floor(position), math.Ceil(position)
	low := sorted[int(first)]

	if first == second {
		return low
	}

	high := sorted[int(second)]

	return low + float64((position-first)*(high-low))
}

type scaledDecimal struct {
	unscaled *big.Int
	scale    int
}

func (d scaledDecimal) String() string {
	digits := d.unscaled.String()
	if d.scale == 0 {
		return digits
	}

	if len(digits) <= d.scale {
		digits = strings.Repeat("0", d.scale-len(digits)+1) + digits
	}

	return digits[:len(digits)-d.scale] + "." + digits[len(digits)-d.scale:]
}

func pgDivide(numerator *big.Int, numeratorScale, numeratorDisplayScale int, denominator *big.Int) scaledDecimal {
	numeratorWeight, numeratorFirst := numericLead(numerator, numeratorScale)
	denominatorWeight, denominatorFirst := numericLead(denominator, 0)

	quotientWeight := numeratorWeight - denominatorWeight

	if numeratorFirst.Cmp(denominatorFirst) <= 0 {
		quotientWeight--
	}

	scale := min(max(numericMinSigDigits-quotientWeight*numericBaseDigits, numeratorDisplayScale, 0), numericMaxDisplayScale)

	dividend := new(big.Int).Mul(numerator, pow10(scale))
	divisor := new(big.Int).Mul(denominator, pow10(numeratorScale))

	return scaledDecimal{unscaled: roundedQuotient(dividend, divisor), scale: scale}
}

func roundScaled(value scaledDecimal, scale int) string {
	if value.scale <= scale {
		return scaledDecimal{unscaled: new(big.Int).Mul(value.unscaled, pow10(scale-value.scale)), scale: scale}.String()
	}

	return scaledDecimal{unscaled: roundedQuotient(value.unscaled, pow10(value.scale-scale)), scale: scale}.String()
}

func roundedQuotient(dividend, divisor *big.Int) *big.Int {
	quotient, remainder := new(big.Int).QuoRem(dividend, divisor, new(big.Int))
	if remainder.Lsh(remainder, 1).Cmp(divisor) >= 0 {
		quotient.Add(quotient, big.NewInt(1))
	}

	return quotient
}

func numericLead(value *big.Int, scale int) (int, *big.Int) {
	if value.Sign() == 0 {
		return 0, new(big.Int)
	}

	fractionGroups := (scale + numericBaseDigits - 1) / numericBaseDigits
	aligned := new(big.Int).Mul(value, pow10(fractionGroups*numericBaseDigits-scale))
	groups := (len(aligned.String()) + numericBaseDigits - 1) / numericBaseDigits

	return groups - 1 - fractionGroups, new(big.Int).Quo(aligned, pow10((groups-1)*numericBaseDigits))
}

func pow10(exponent int) *big.Int {
	return new(big.Int).Exp(big.NewInt(10), big.NewInt(int64(exponent)), nil)
}

func (a *aggregation) snapshot() (Snapshot, error) {
	snapshot := Snapshot{Series: []Point{}, RequestSeries: []Point{}, Groups: []Group{}}

	var err error

	if snapshot.Calls, err = a.summary[callKind].metrics(); err != nil {
		return Snapshot{}, err
	}

	if snapshot.Requests, err = a.summary[requestKind].metrics(); err != nil {
		return Snapshot{}, err
	}

	if snapshot.Series, err = seriesPoints(a.series[callKind]); err != nil {
		return Snapshot{}, err
	}

	if snapshot.RequestSeries, err = seriesPoints(a.series[requestKind]); err != nil {
		return Snapshot{}, err
	}

	if snapshot.Groups, err = a.groupRows(); err != nil {
		return Snapshot{}, err
	}

	return snapshot, nil
}

func seriesPoints(byBucket map[int64]*accumulator) ([]Point, error) {
	buckets := slices.Sorted(maps.Keys(byBucket))
	points := make([]Point, 0, len(buckets))

	for _, bucket := range buckets {
		metrics, err := byBucket[bucket].metrics()
		if err != nil {
			return nil, err
		}

		points = append(points, Point{At: bucket, Metrics: metrics})
	}

	return points, nil
}

func (a *aggregation) groupRows() ([]Group, error) {
	keys := slices.SortedFunc(maps.Keys(a.groups), func(x, y groupKey) int {
		return cmp.Or(strings.Compare(x.provider, y.provider), strings.Compare(x.model, y.model), strings.Compare(x.operation, y.operation))
	})

	keys = keys[:min(len(keys), groupRowLimit)]

	groups := make([]Group, 0, len(keys))

	for _, key := range keys {
		metrics, err := a.groups[key].metrics()
		if err != nil {
			return nil, err
		}

		groups = append(groups, Group{Provider: key.provider, Model: key.model, Operation: key.operation, Metrics: metrics})
	}

	return groups, nil
}

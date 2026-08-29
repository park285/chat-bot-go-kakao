package stock

import (
	"math"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestMovingAverageAndBollingerBands(t *testing.T) {
	t.Parallel()

	candles := candlesFromCloses(1, 2, 3, 4)
	average := movingAverage(candles, 2)
	require.Len(t, average, 3)
	assert.InDelta(t, 1.5, average[0].Value, 1e-9)
	assert.InDelta(t, 3.5, average[2].Value, 1e-9)

	bands := bollingerBands(candles, 2, 2)
	require.Len(t, bands, 3)
	assert.InDelta(t, 1.5, bands[0].Middle, 1e-9)
	assert.InDelta(t, 2.5, bands[0].Upper, 1e-9)
	assert.InDelta(t, 0.5, bands[0].Lower, 1e-9)
}

func TestRelativeStrengthIndexEdges(t *testing.T) {
	t.Parallel()

	rising := relativeStrengthIndex(candlesFromCloses(1, 2, 3, 4, 5), 3)
	require.Len(t, rising, 2)
	assert.InDelta(t, 100, rising[0].Value, 1e-9)

	flat := relativeStrengthIndex(candlesFromCloses(5, 5, 5, 5, 5), 3)
	require.Len(t, flat, 2)
	assert.InDelta(t, 50, flat[0].Value, 1e-9)

	mixed := relativeStrengthIndex(candlesFromCloses(1, 2, 1, 3, 2), 3)
	require.Len(t, mixed, 2)
	assert.InDelta(t, 75, mixed[0].Value, 1e-9)
	assert.InDelta(t, 54.54545454545455, mixed[1].Value, 1e-9)
}

func TestMACDUsesSMASeeds(t *testing.T) {
	t.Parallel()

	constant := candlesFromCloses(10, 10, 10, 10, 10, 10, 10, 10)
	points := movingAverageConvergenceDivergence(constant, 2, 4, 3)
	require.Len(t, points, 5)

	for _, point := range points {
		assert.Zero(t, point.MACD)

		if point.HasSignal {
			assert.Zero(t, point.Signal)
			assert.Zero(t, point.Histogram)
		}
	}

	assert.False(t, points[1].HasSignal)
	assert.True(t, points[2].HasSignal)
}

func TestReturnsAndFiftyTwoWeekRange(t *testing.T) {
	t.Parallel()

	candles := make([]CandlePoint, 253)
	for index := range candles {
		value := float64(index + 1)

		candles[index] = CandlePoint{Time: time.Unix(int64(index), 0), Open: value, High: value + 2, Low: value - 1, Close: value, Volume: value}
	}

	returns := calculateReturns(506, candles)
	require.NotNil(t, returns.Year)
	assert.InDelta(t, 50500, *returns.Year, 1e-9)

	high, low, err := fiftyTwoWeekRange(candles)
	require.NoError(t, err)
	assert.InDelta(t, 255, high, 1e-9)
	assert.InDelta(t, 1, low, 1e-9)
}

func TestIndicatorsRejectNonFiniteInput(t *testing.T) {
	t.Parallel()

	candles := candlesFromCloses(1, 2, 3)

	candles[1].Close = math.NaN()

	_, err := calculateIndicators(candles)
	require.ErrorContains(t, err, "non-finite")
}

func candlesFromCloses(closes ...float64) []CandlePoint {
	candles := make([]CandlePoint, len(closes))
	for index, closeValue := range closes {
		candles[index] = CandlePoint{
			Time:   time.Unix(int64(index), 0),
			Open:   closeValue,
			High:   closeValue,
			Low:    closeValue,
			Close:  closeValue,
			Volume: 1,
		}
	}

	return candles
}

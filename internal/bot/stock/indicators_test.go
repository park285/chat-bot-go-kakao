package stock

import (
	"math"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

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

	high, low, err := availablePriceRange(candles)
	require.NoError(t, err)
	assert.InDelta(t, 255, high, 1e-9)
	assert.InDelta(t, 1, low, 1e-9)
}

func TestCandlesRejectNonFiniteInput(t *testing.T) {
	t.Parallel()

	candles := candlesFromCloses(1, 2, 3)

	candles[1].Close = math.NaN()

	err := validateFiniteCandles(candles)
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

package stock

import (
	"errors"
	"math"
)

func calculateReturns(current float64, candles []CandlePoint) PeriodReturns {
	return PeriodReturns{
		Week:    intervalReturn(current, candles, 5),
		Month:   intervalReturn(current, candles, 21),
		Quarter: intervalReturn(current, candles, 63),
		Year:    intervalReturn(current, candles, 252),
	}
}

func intervalReturn(current float64, candles []CandlePoint, intervals int) *float64 {
	if current <= 0 || intervals <= 0 || len(candles) <= intervals {
		return nil
	}

	reference := candles[len(candles)-1-intervals].Close
	if reference <= 0 {
		return nil
	}

	return new((current/reference - 1) * 100)
}

func fiftyTwoWeekRange(candles []CandlePoint) (float64, float64, error) {
	if len(candles) < 252 {
		return 0, 0, errors.New("fewer than 252 candles")
	}

	window := candles[len(candles)-252:]
	high := window[0].High
	low := window[0].Low

	for _, candle := range window[1:] {
		high = max(high, candle.High)
		low = min(low, candle.Low)
	}

	return high, low, nil
}

func validateFiniteCandles(candles []CandlePoint) error {
	for _, candle := range candles {
		values := []float64{candle.Open, candle.High, candle.Low, candle.Close, candle.Volume}
		for _, value := range values {
			if math.IsNaN(value) || math.IsInf(value, 0) {
				return errors.New("candle contains non-finite value")
			}
		}
	}

	return nil
}

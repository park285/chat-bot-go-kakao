package stock

import (
	"errors"
	"fmt"
	"math"
)

func calculateIndicators(candles []CandlePoint) (Indicators, error) {
	if err := validateFiniteCandles(candles); err != nil {
		return Indicators{}, fmt.Errorf("validate indicator candles: %w", err)
	}

	return Indicators{
		MA20:      movingAverage(candles, 20),
		MA60:      movingAverage(candles, 60),
		Bollinger: bollingerBands(candles, 20, 2),
		RSI:       relativeStrengthIndex(candles, 14),
		MACD:      movingAverageConvergenceDivergence(candles, 12, 26, 9),
	}, nil
}

func movingAverage(candles []CandlePoint, period int) []ValuePoint {
	if period <= 0 || len(candles) < period {
		return nil
	}

	result := make([]ValuePoint, 0, len(candles)-period+1)
	sum := 0.0

	for index, candle := range candles {
		sum += candle.Close

		if index >= period {
			sum -= candles[index-period].Close
		}

		if index >= period-1 {
			result = append(result, ValuePoint{Time: candle.Time, Value: sum / float64(period)})
		}
	}

	return result
}

func bollingerBands(candles []CandlePoint, period int, deviations float64) []BandPoint {
	if period <= 0 || deviations < 0 || len(candles) < period {
		return nil
	}

	result := make([]BandPoint, 0, len(candles)-period+1)
	for index := period - 1; index < len(candles); index++ {
		start := index - period + 1
		mean := 0.0

		for _, candle := range candles[start : index+1] {
			mean += candle.Close
		}

		mean /= float64(period)

		variance := 0.0

		for _, candle := range candles[start : index+1] {
			delta := candle.Close - mean

			variance += delta * delta
		}

		standardDeviation := math.Sqrt(variance / float64(period))

		result = append(result, BandPoint{
			Time:   candles[index].Time,
			Middle: mean,
			Upper:  mean + deviations*standardDeviation,
			Lower:  mean - deviations*standardDeviation,
		})
	}

	return result
}

func relativeStrengthIndex(candles []CandlePoint, period int) []ValuePoint {
	if period <= 0 || len(candles) <= period {
		return nil
	}

	gains := 0.0
	losses := 0.0

	for index := 1; index <= period; index++ {
		delta := candles[index].Close - candles[index-1].Close
		if delta > 0 {
			gains += delta
		} else {
			losses -= delta
		}
	}

	averageGain := gains / float64(period)
	averageLoss := losses / float64(period)
	result := make([]ValuePoint, 0, len(candles)-period)

	result = append(result, ValuePoint{Time: candles[period].Time, Value: rsiValue(averageGain, averageLoss)})

	for index := period + 1; index < len(candles); index++ {
		delta := candles[index].Close - candles[index-1].Close
		gain := 0.0
		loss := 0.0

		if delta > 0 {
			gain = delta
		} else {
			loss = -delta
		}

		averageGain = (averageGain*float64(period-1) + gain) / float64(period)
		averageLoss = (averageLoss*float64(period-1) + loss) / float64(period)
		result = append(result, ValuePoint{Time: candles[index].Time, Value: rsiValue(averageGain, averageLoss)})
	}

	return result
}

func rsiValue(averageGain, averageLoss float64) float64 {
	if averageGain == 0 && averageLoss == 0 {
		return 50
	}

	if averageLoss == 0 {
		return 100
	}

	ratio := averageGain / averageLoss

	return 100 - 100/(1+ratio)
}

func movingAverageConvergenceDivergence(candles []CandlePoint, fastPeriod, slowPeriod, signalPeriod int) []MACDPoint {
	if fastPeriod <= 0 || slowPeriod <= fastPeriod || signalPeriod <= 0 || len(candles) < slowPeriod {
		return nil
	}

	closes := make([]float64, len(candles))
	for index, candle := range candles {
		closes[index] = candle.Close
	}

	fast, fastValid := exponentialMovingAverage(closes, fastPeriod)
	slow, slowValid := exponentialMovingAverage(closes, slowPeriod)
	macdValues := make([]float64, 0, len(candles)-slowPeriod+1)
	macdTimes := make([]int, 0, len(macdValues))

	for index := range closes {
		if !fastValid[index] || !slowValid[index] {
			continue
		}

		macdValues = append(macdValues, fast[index]-slow[index])
		macdTimes = append(macdTimes, index)
	}

	signal, signalValid := exponentialMovingAverage(macdValues, signalPeriod)
	result := make([]MACDPoint, len(macdValues))

	for index, macd := range macdValues {
		result[index] = MACDPoint{Time: candles[macdTimes[index]].Time, MACD: macd}
		if signalValid[index] {
			result[index].Signal = signal[index]
			result[index].Histogram = macd - signal[index]
			result[index].HasSignal = true
		}
	}

	return result
}

func exponentialMovingAverage(values []float64, period int) ([]float64, []bool) {
	result := make([]float64, len(values))
	valid := make([]bool, len(values))

	if period <= 0 || len(values) < period {
		return result, valid
	}

	seed := 0.0

	for _, value := range values[:period] {
		seed += value
	}

	seed /= float64(period)

	result[period-1] = seed
	valid[period-1] = true

	multiplier := 2 / float64(period+1)

	for index := period; index < len(values); index++ {
		result[index] = (values[index]-result[index-1])*multiplier + result[index-1]
		valid[index] = true
	}

	return result, valid
}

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

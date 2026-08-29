package stock

import (
	"errors"
	"fmt"
	"math"
	"strings"
	"time"

	"github.com/golang/freetype/truetype"
)

const displaySessionCount = 252

type Renderer struct {
	regular  *truetype.Font
	semibold *truetype.Font
}

func NewRenderer() (*Renderer, error) {
	fonts, err := loadFonts()
	if err != nil {
		return nil, fmt.Errorf("load stock card fonts: %w", err)
	}

	return &Renderer{regular: fonts.regular, semibold: fonts.semibold}, nil
}

func (r *Renderer) Render(snapshot Snapshot) ([][]byte, error) {
	if err := validateRenderableSnapshot(snapshot); err != nil {
		return nil, fmt.Errorf("validate stock card snapshot: %w", err)
	}

	renders := []struct {
		name string
		run  func(Snapshot) ([]byte, error)
	}{
		{name: "summary", run: r.renderSummary},
		{name: "price", run: r.renderPrice},
		{name: "indicators", run: r.renderIndicators},
	}
	images := make([][]byte, len(renders))

	for index, render := range renders {
		image, err := render.run(snapshot)
		if err != nil {
			return nil, fmt.Errorf("render %s stock card: %w", render.name, err)
		}

		images[index] = image
	}

	return images, nil
}

func validateRenderableSnapshot(snapshot Snapshot) error {
	if err := validateRenderIdentityAndPrice(snapshot); err != nil {
		return fmt.Errorf("validate stock identity and price: %w", err)
	}

	if err := validateRenderMetadata(snapshot); err != nil {
		return fmt.Errorf("validate stock metadata: %w", err)
	}

	if err := validateRenderSummary(snapshot); err != nil {
		return fmt.Errorf("validate stock summary: %w", err)
	}

	if err := validateRenderChartHistory(snapshot); err != nil {
		return fmt.Errorf("validate stock chart history: %w", err)
	}

	return nil
}

func validateRenderIdentityAndPrice(snapshot Snapshot) error {
	if strings.TrimSpace(snapshot.Name) == "" || strings.TrimSpace(snapshot.Symbol) == "" {
		return errors.New("stock identity is missing")
	}

	if !supportedCurrency(snapshot.Currency) || strings.TrimSpace(snapshot.PriceText) == "" ||
		!finitePositive(snapshot.Price) || !finitePositive(snapshot.PreviousClose) {
		return errors.New("stock price or currency is invalid")
	}

	if snapshot.PriceTimestamp == nil || snapshot.PriceTimestamp.IsZero() {
		return errors.New("stock price timestamp is missing")
	}

	return nil
}

func validateRenderMetadata(snapshot Snapshot) error {
	if !supportedMarketState(snapshot.MarketState) || snapshot.MarketCapitalization == nil || snapshot.MarketCapitalization.Sign() < 0 {
		return errors.New("stock market metadata is invalid")
	}

	return nil
}

func validateRenderSummary(snapshot Snapshot) error {
	if !finite(snapshot.Change) || !finite(snapshot.ChangePercent) ||
		!finitePositive(snapshot.FiftyTwoWeekHigh) || !finitePositive(snapshot.FiftyTwoWeekLow) ||
		snapshot.FiftyTwoWeekHigh < snapshot.FiftyTwoWeekLow {
		return errors.New("stock summary values are invalid")
	}

	if err := validatePeriodReturns(snapshot.Returns); err != nil {
		return fmt.Errorf("validate period returns: %w", err)
	}

	return nil
}

func validateRenderChartHistory(snapshot Snapshot) error {
	if len(snapshot.Candles) < displaySessionCount || len(snapshot.Indicators.MA20) == 0 ||
		len(snapshot.Indicators.MA60) == 0 || len(snapshot.Indicators.Bollinger) == 0 ||
		len(snapshot.Indicators.RSI) == 0 || len(snapshot.Indicators.MACD) == 0 {
		return errors.New("stock chart history is insufficient")
	}

	if err := validateRenderCandles(snapshot.Candles); err != nil {
		return fmt.Errorf("validate candles: %w", err)
	}

	if err := validateRenderIndicators(snapshot); err != nil {
		return fmt.Errorf("validate indicators: %w", err)
	}

	return nil
}

func validateRenderIndicators(snapshot Snapshot) error {
	latest := snapshot.Candles[len(snapshot.Candles)-1].Time
	for _, series := range []struct {
		name   string
		values []ValuePoint
	}{
		{name: "MA20", values: snapshot.Indicators.MA20},
		{name: "MA60", values: snapshot.Indicators.MA60},
		{name: "RSI", values: snapshot.Indicators.RSI},
	} {
		if err := validateRenderValues(series.name, series.values, latest); err != nil {
			return fmt.Errorf("validate %s values: %w", series.name, err)
		}
	}

	for _, point := range snapshot.Indicators.RSI {
		if point.Value < 0 || point.Value > 100 {
			return errors.New("stock RSI values are outside 0..100")
		}
	}

	if err := validateRenderBands(snapshot.Indicators.Bollinger, latest); err != nil {
		return fmt.Errorf("validate Bollinger values: %w", err)
	}

	if err := validateRenderMACD(snapshot.Indicators.MACD, latest); err != nil {
		return fmt.Errorf("validate MACD values: %w", err)
	}

	return nil
}

func validateRenderCandles(candles []CandlePoint) error {
	if err := validateFiniteCandles(candles); err != nil {
		return fmt.Errorf("stock candles are invalid: %w", err)
	}

	for index, candle := range candles {
		if candle.Time.IsZero() || candle.Open <= 0 || candle.High <= 0 || candle.Low <= 0 || candle.Close <= 0 || candle.Volume < 0 ||
			candle.Low > min(candle.Open, candle.Close) || candle.High < max(candle.Open, candle.Close) || candle.Low > candle.High {
			return errors.New("stock candle values are invalid")
		}

		if index > 0 && !candles[index-1].Time.Before(candle.Time) {
			return errors.New("stock candles are not strictly ordered")
		}
	}

	return nil
}

func validateRenderValues(name string, values []ValuePoint, latest time.Time) error {
	for index, point := range values {
		if point.Time.IsZero() || !finite(point.Value) {
			return fmt.Errorf("stock %s values are invalid", name)
		}

		if index > 0 && !values[index-1].Time.Before(point.Time) {
			return fmt.Errorf("stock %s values are not strictly ordered", name)
		}
	}

	if !values[len(values)-1].Time.Equal(latest) {
		return fmt.Errorf("stock %s values do not reach the latest candle", name)
	}

	return nil
}

func validateRenderBands(values []BandPoint, latest time.Time) error {
	for index, point := range values {
		if point.Time.IsZero() || !finitePositive(point.Lower) || !finitePositive(point.Middle) || !finitePositive(point.Upper) ||
			point.Lower > point.Middle || point.Middle > point.Upper {
			return errors.New("stock Bollinger values are invalid")
		}

		if index > 0 && !values[index-1].Time.Before(point.Time) {
			return errors.New("stock Bollinger values are not strictly ordered")
		}
	}

	if !values[len(values)-1].Time.Equal(latest) {
		return errors.New("stock Bollinger values do not reach the latest candle")
	}

	return nil
}

func validateRenderMACD(values []MACDPoint, latest time.Time) error {
	for index, point := range values {
		if point.Time.IsZero() || !finite(point.MACD) || !finite(point.Signal) || !finite(point.Histogram) {
			return errors.New("stock MACD values are invalid")
		}

		if index > 0 && !values[index-1].Time.Before(point.Time) {
			return errors.New("stock MACD values are not strictly ordered")
		}
	}

	if !values[len(values)-1].Time.Equal(latest) {
		return errors.New("stock MACD values do not reach the latest candle")
	}

	return nil
}

func validatePeriodReturns(returns PeriodReturns) error {
	for _, value := range []*float64{returns.Week, returns.Month, returns.Quarter, returns.Year} {
		if value != nil && !finite(*value) {
			return errors.New("stock period return is invalid")
		}
	}

	return nil
}

func supportedMarketState(state MarketState) bool {
	switch state {
	case MarketStateBeforeOpen, MarketStateDay, MarketStatePre, MarketStateRegular, MarketStateAfter, MarketStateClosed:
		return true
	default:
		return false
	}
}

func finite(value float64) bool {
	return !math.IsNaN(value) && !math.IsInf(value, 0)
}

func finitePositive(value float64) bool {
	return finite(value) && value > 0
}

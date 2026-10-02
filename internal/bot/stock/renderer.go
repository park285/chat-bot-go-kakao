package stock

import (
	"errors"
	"fmt"
	"math"
	"strings"

	"github.com/golang/freetype/truetype"
)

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

// Render는 검증된 주식 요약을 PNG 이미지 한 장으로 반환합니다.
func (r *Renderer) Render(snapshot Snapshot) ([][]byte, error) {
	if err := validateRenderableSnapshot(snapshot); err != nil {
		return nil, fmt.Errorf("validate stock card snapshot: %w", err)
	}

	image, err := r.renderSummary(snapshot)
	if err != nil {
		return nil, fmt.Errorf("render summary stock card: %w", err)
	}

	return [][]byte{image}, nil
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
		!finitePositive(snapshot.Price) {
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
	if err := validatePriceChange(snapshot); err != nil {
		return err
	}

	if !finitePositive(snapshot.PeriodHigh) || !finitePositive(snapshot.PeriodLow) ||
		snapshot.PeriodHigh < snapshot.PeriodLow {
		return errors.New("stock summary values are invalid")
	}

	if err := validatePeriodReturns(snapshot.Returns); err != nil {
		return fmt.Errorf("validate period returns: %w", err)
	}

	return nil
}

func validatePriceChange(snapshot Snapshot) error {
	if len(snapshot.Candles) == 1 && snapshot.PreviousClose == nil && snapshot.Change == nil && snapshot.ChangePercent == nil {
		return nil
	}

	if snapshot.PreviousClose == nil || !finitePositive(*snapshot.PreviousClose) ||
		snapshot.Change == nil || !finite(*snapshot.Change) ||
		snapshot.ChangePercent == nil || !finite(*snapshot.ChangePercent) {
		return errors.New("stock price change is invalid")
	}

	return nil
}

func validateRenderChartHistory(snapshot Snapshot) error {
	if len(snapshot.Candles) == 0 {
		return errors.New("stock chart history is insufficient")
	}

	if err := validateRenderCandles(snapshot.Candles); err != nil {
		return fmt.Errorf("validate candles: %w", err)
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

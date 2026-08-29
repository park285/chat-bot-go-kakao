package stock

import (
	"context"
	"errors"
	"fmt"
	"maps"
	"math"
	"math/big"
	"regexp"
	"slices"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

const (
	minimumCandleCount = 312
	maximumCandlePages = 4
	candlePageSize     = 200
	koreaUTCOffset     = 9 * 60 * 60
)

var decimalPattern = regexp.MustCompile(`^[+-]?(?:\d+(?:\.\d*)?|\.\d+)$`)

var ErrInsufficientData = errors.New("stock data is insufficient")

type SnapshotResolver interface {
	Resolve(context.Context, string) (Resolution, error)
}

type SnapshotClient interface {
	GetStocks(context.Context, []string) ([]tossinvest.StockInfo, error)
	GetPrices(context.Context, []string) ([]tossinvest.Price, error)
	GetCandles(context.Context, tossinvest.CandleRequest) (tossinvest.CandlePage, error)
	GetKRMarketCalendar(context.Context, string) (tossinvest.KRMarketCalendar, error)
	GetUSMarketCalendar(context.Context, string) (tossinvest.USMarketCalendar, error)
}

type SnapshotBuilder struct {
	resolver SnapshotResolver
	client   SnapshotClient
	now      func() time.Time
}

func NewSnapshotBuilder(resolver SnapshotResolver, client SnapshotClient) (*SnapshotBuilder, error) {
	if resolver == nil {
		return nil, errors.New("stock resolver is required")
	}

	if client == nil {
		return nil, errors.New("stock snapshot client is required")
	}

	return &SnapshotBuilder{resolver: resolver, client: client, now: time.Now}, nil
}

//nolint:maintidx // snapshot 구성 단계의 fail-closed 검증을 한 경로에서 순서대로 유지합니다.
func (b *SnapshotBuilder) Build(ctx context.Context, query string) (Snapshot, error) {
	resolution, err := b.resolver.Resolve(ctx, query)
	if err != nil {
		return Snapshot{}, fmt.Errorf("resolve stock query: %w", err)
	}

	stock, err := b.fetchStock(ctx, resolution.Symbol)
	if err != nil {
		return Snapshot{}, fmt.Errorf("load stock details: %w", err)
	}

	price, err := b.fetchPrice(ctx, resolution.Symbol)
	if err != nil {
		return Snapshot{}, fmt.Errorf("load current stock price: %w", err)
	}

	if stock.Currency != price.Currency {
		return Snapshot{}, errors.New("stock and price currencies differ")
	}

	if !supportedCurrency(stock.Currency) {
		return Snapshot{}, fmt.Errorf("unsupported stock currency %q", stock.Currency)
	}

	if price.Timestamp == nil || price.Timestamp.IsZero() {
		return Snapshot{}, errors.New("price timestamp is missing")
	}

	priceValue, priceRat, err := parseDecimal(price.LastPrice, true)
	if err != nil {
		return Snapshot{}, fmt.Errorf("parse current price: %w", err)
	}

	sharesValue, sharesRat, err := parseDecimal(stock.SharesOutstanding, false)
	if err != nil {
		return Snapshot{}, fmt.Errorf("parse shares outstanding: %w", err)
	}

	if sharesValue < 0 {
		return Snapshot{}, errors.New("shares outstanding is negative")
	}

	candles, err := b.fetchCandles(ctx, resolution.Symbol, stock.Currency)
	if err != nil {
		return Snapshot{}, fmt.Errorf("load stock candle history: %w", err)
	}

	state, err := b.fetchMarketState(ctx, stock.Market, b.now())
	if err != nil {
		return Snapshot{}, fmt.Errorf("load stock market state: %w", err)
	}

	indicators, err := calculateIndicators(candles)
	if err != nil {
		return Snapshot{}, fmt.Errorf("calculate stock indicators: %w", err)
	}

	high, low, err := fiftyTwoWeekRange(candles)
	if err != nil {
		return Snapshot{}, fmt.Errorf("calculate 52-week range: %w", err)
	}

	// 현재가가 속한 거래일의 일봉은 장중에도 최신 항목으로 포함될 수 있으므로,
	// 등락 기준은 그 직전 거래일 종가로 고정합니다.
	previousClose := candles[len(candles)-2].Close
	if previousClose <= 0 {
		return Snapshot{}, errors.New("previous close is not positive")
	}

	change := priceValue - previousClose
	marketCapitalization := new(big.Rat).Mul(sharesRat, priceRat)

	return Snapshot{
		Symbol:               stock.Symbol,
		Name:                 stock.Name,
		EnglishName:          stock.EnglishName,
		Market:               stock.Market,
		Currency:             stock.Currency,
		PriceText:            strings.TrimSpace(price.LastPrice),
		Price:                priceValue,
		PriceTimestamp:       new(*price.Timestamp),
		PreviousClose:        previousClose,
		Change:               change,
		ChangePercent:        change / previousClose * 100,
		FiftyTwoWeekHigh:     high,
		FiftyTwoWeekLow:      low,
		Returns:              calculateReturns(priceValue, candles),
		MarketCapitalization: marketCapitalization,
		MarketState:          state,
		Candles:              slices.Clone(candles),
		Indicators:           indicators,
	}, nil
}

func (b *SnapshotBuilder) fetchStock(ctx context.Context, symbol string) (tossinvest.StockInfo, error) {
	stocks, err := b.client.GetStocks(ctx, []string{symbol})
	if err != nil {
		return tossinvest.StockInfo{}, fmt.Errorf("fetch stock details: %w", err)
	}

	index := slices.IndexFunc(stocks, func(stock tossinvest.StockInfo) bool {
		return strings.EqualFold(stock.Symbol, symbol)
	})
	if index >= 0 {
		return stocks[index], nil
	}

	return tossinvest.StockInfo{}, ErrStockNotFound
}

func (b *SnapshotBuilder) fetchPrice(ctx context.Context, symbol string) (tossinvest.Price, error) {
	prices, err := b.client.GetPrices(ctx, []string{symbol})
	if err != nil {
		return tossinvest.Price{}, fmt.Errorf("fetch current price: %w", err)
	}

	index := slices.IndexFunc(prices, func(price tossinvest.Price) bool {
		return strings.EqualFold(price.Symbol, symbol)
	})
	if index >= 0 {
		return prices[index], nil
	}

	return tossinvest.Price{}, errors.New("current price is missing")
}

func (b *SnapshotBuilder) fetchCandles(
	ctx context.Context,
	symbol string,
	currency tossinvest.Currency,
) ([]CandlePoint, error) {
	byTimestamp := make(map[int64]CandlePoint, minimumCandleCount)

	var (
		before         *time.Time
		previousBefore *time.Time
	)

	for range maximumCandlePages {
		page, err := b.client.GetCandles(ctx, tossinvest.CandleRequest{
			Symbol: symbol, Interval: "1d", Count: candlePageSize, Before: before, Adjusted: true,
		})
		if err != nil {
			return nil, fmt.Errorf("fetch daily candles: %w", err)
		}

		for _, raw := range page.Candles {
			point, err := candlePoint(raw, currency)
			if err != nil {
				return nil, fmt.Errorf("validate daily candle: %w", err)
			}

			key := point.Time.UnixNano()
			if existing, ok := byTimestamp[key]; ok && existing != point {
				return nil, fmt.Errorf("conflicting candle at %s", point.Time.Format(time.RFC3339Nano))
			}

			byTimestamp[key] = point
		}

		if len(byTimestamp) >= minimumCandleCount {
			break
		}

		if page.NextBefore == nil {
			break
		}

		if previousBefore != nil && page.NextBefore.Equal(*previousBefore) {
			return nil, errors.New("candle pagination did not advance")
		}

		next := new(*page.NextBefore)

		previousBefore = next
		before = next
	}

	if len(byTimestamp) < minimumCandleCount {
		return nil, fmt.Errorf("%w: daily candles got %d, need %d", ErrInsufficientData, len(byTimestamp), minimumCandleCount)
	}

	candles := slices.SortedFunc(maps.Values(byTimestamp), func(left, right CandlePoint) int {
		return left.Time.Compare(right.Time)
	})

	return candles, nil
}

func candlePoint(raw tossinvest.Candle, expectedCurrency tossinvest.Currency) (CandlePoint, error) {
	if raw.Currency != expectedCurrency {
		return CandlePoint{}, errors.New("candle currency differs from stock currency")
	}

	if raw.Timestamp.IsZero() {
		return CandlePoint{}, errors.New("candle timestamp is missing")
	}

	values := make([]float64, 5)

	for index, field := range []struct {
		name     string
		value    string
		positive bool
	}{
		{name: "open", value: raw.OpenPrice, positive: true},
		{name: "high", value: raw.HighPrice, positive: true},
		{name: "low", value: raw.LowPrice, positive: true},
		{name: "close", value: raw.ClosePrice, positive: true},
		{name: "volume", value: raw.Volume},
	} {
		parsed, _, err := parseDecimal(field.value, field.positive)
		if err != nil {
			return CandlePoint{}, fmt.Errorf("parse candle %s: %w", field.name, err)
		}

		if field.name == "volume" && parsed < 0 {
			return CandlePoint{}, errors.New("candle volume is negative")
		}

		values[index] = parsed
	}

	point := CandlePoint{
		Time: raw.Timestamp, Open: values[0], High: values[1], Low: values[2], Close: values[3], Volume: values[4],
	}
	if point.Low > point.Open || point.Low > point.Close || point.High < point.Open || point.High < point.Close || point.Low > point.High {
		return CandlePoint{}, errors.New("candle OHLC relation is invalid")
	}

	return point, nil
}

func parseDecimal(value string, positive bool) (float64, *big.Rat, error) {
	value = strings.TrimSpace(value)
	if !decimalPattern.MatchString(value) {
		return 0, nil, errors.New("value is not a decimal")
	}

	rat, ok := new(big.Rat).SetString(value)
	if !ok {
		return 0, nil, errors.New("value is not an exact decimal")
	}

	floatValue, _ := rat.Float64()
	if math.IsNaN(floatValue) || math.IsInf(floatValue, 0) {
		return 0, nil, errors.New("decimal is outside float64 range")
	}

	if positive && floatValue <= 0 {
		return 0, nil, errors.New("decimal is not positive")
	}

	return floatValue, rat, nil
}

func supportedCurrency(currency tossinvest.Currency) bool {
	return currency == tossinvest.CurrencyKRW || currency == tossinvest.CurrencyUSD
}

type labeledSession struct {
	state   MarketState
	session *tossinvest.Session
}

func (b *SnapshotBuilder) fetchMarketState(
	ctx context.Context,
	market tossinvest.Market,
	at time.Time,
) (MarketState, error) {
	switch market {
	case tossinvest.MarketKOSPI, tossinvest.MarketKOSDAQ, tossinvest.MarketKRETC:
		calendar, err := b.client.GetKRMarketCalendar(ctx, "")
		if err != nil {
			return "", fmt.Errorf("fetch Korean market calendar: %w", err)
		}

		if calendar.Today.Integrated == nil {
			return MarketStateClosed, nil
		}

		state, err := stateAt(at, []labeledSession{
			{state: MarketStatePre, session: calendar.Today.Integrated.PreMarket},
			{state: MarketStateRegular, session: calendar.Today.Integrated.RegularMarket},
			{state: MarketStateAfter, session: calendar.Today.Integrated.AfterMarket},
		})
		if err != nil {
			return "", fmt.Errorf("interpret Korean market sessions: %w", err)
		}

		return state, nil
	case tossinvest.MarketNYSE, tossinvest.MarketNASDAQ, tossinvest.MarketAMEX, tossinvest.MarketUSETC:
		calendar, err := b.client.GetUSMarketCalendar(ctx, "")
		if err != nil {
			return "", fmt.Errorf("fetch US market calendar: %w", err)
		}

		state, err := stateAt(at, []labeledSession{
			{state: MarketStateDay, session: calendar.Today.DayMarket},
			{state: MarketStatePre, session: calendar.Today.PreMarket},
			{state: MarketStateRegular, session: calendar.Today.RegularMarket},
			{state: MarketStateAfter, session: calendar.Today.AfterMarket},
		})
		if err != nil {
			return "", fmt.Errorf("interpret US market sessions: %w", err)
		}

		return state, nil
	default:
		return "", fmt.Errorf("unsupported stock market %q", market)
	}
}

func stateAt(at time.Time, sessions []labeledSession) (MarketState, error) {
	if at.IsZero() {
		return "", errors.New("market state time is missing")
	}

	available := make([]labeledSession, 0, len(sessions))
	for _, labeled := range sessions {
		if labeled.session == nil {
			continue
		}

		if labeled.session.StartTime.IsZero() || labeled.session.EndTime.IsZero() ||
			!labeled.session.StartTime.Before(labeled.session.EndTime) {
			return "", fmt.Errorf("%s session range is invalid", labeled.state)
		}

		_, startOffset := labeled.session.StartTime.Zone()
		_, endOffset := labeled.session.EndTime.Zone()

		if startOffset != koreaUTCOffset || endOffset != koreaUTCOffset {
			return "", fmt.Errorf("%s session timezone is not KST", labeled.state)
		}

		available = append(available, labeled)
	}

	if len(available) == 0 {
		return MarketStateClosed, nil
	}

	slices.SortFunc(available, func(left, right labeledSession) int {
		return left.session.StartTime.Compare(right.session.StartTime)
	})

	for index := 1; index < len(available); index++ {
		if available[index].session.StartTime.Before(available[index-1].session.EndTime) {
			return "", errors.New("market session ranges overlap")
		}
	}

	index := slices.IndexFunc(available, func(labeled labeledSession) bool {
		return !at.Before(labeled.session.StartTime) && at.Before(labeled.session.EndTime)
	})
	if index >= 0 {
		return available[index].state, nil
	}

	if at.Before(available[0].session.StartTime) {
		return MarketStateBeforeOpen, nil
	}

	if !at.Before(available[len(available)-1].session.EndTime) {
		return MarketStateClosed, nil
	}

	return "", errors.New("market state falls between documented sessions")
}

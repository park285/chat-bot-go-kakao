package stock

import (
	"context"
	"errors"
	"fmt"
	"math/big"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestSnapshotBuilderBuildsValidatedSnapshotAcrossInclusivePages(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 28, 20, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	client := validSnapshotClient(now)
	pageOne := candleFixtures(113, 200)
	pageTwo := candleFixtures(0, 114)

	pageTwo = append(pageTwo, pageOne[0])

	next := pageOne[0].Timestamp

	client.pages = []tossinvest.CandlePage{{Candles: pageOne, NextBefore: &next}, {Candles: pageTwo}}

	builder := newSnapshotBuilderForTest(t, client, now)

	snapshot, err := builder.Build(t.Context(), testSamsungName)
	require.NoError(t, err)
	assert.Equal(t, testSamsungSymbol, snapshot.Symbol)
	assert.Equal(t, tossinvest.CurrencyKRW, snapshot.Currency)
	assert.InDelta(t, 256500, snapshot.Price, 1e-9)
	assert.Len(t, snapshot.Candles, 313)
	assert.InDelta(t, snapshot.Candles[len(snapshot.Candles)-2].Close, *snapshot.PreviousClose, 1e-9)
	assert.InDelta(t, snapshot.Price-*snapshot.PreviousClose, *snapshot.Change, 1e-9)
	assert.True(t, snapshot.Candles[0].Time.Before(snapshot.Candles[len(snapshot.Candles)-1].Time))
	assert.Equal(t, MarketStateRegular, snapshot.MarketState)
	assert.Equal(t, new(big.Rat).Mul(big.NewRat(5_000_000, 1), big.NewRat(256_500, 1)), snapshot.MarketCapitalization)
	assert.Len(t, client.candleRequests, 2)
	assert.Nil(t, client.candleRequests[0].Before)
	require.NotNil(t, client.candleRequests[1].Before)
	assert.True(t, client.candleRequests[1].Before.Equal(next))
}

func TestSnapshotBuilderComputesAnnualReturnWith253Candles(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 28, 20, 0, 0, 0, time.FixedZone("KST", koreaUTCOffset))
	client := validSnapshotClient(now)
	first := candleFixtures(53, 200)
	next := first[0].Timestamp

	client.pages = []tossinvest.CandlePage{
		{Candles: first, NextBefore: &next},
		{Candles: candleFixtures(0, 53)},
	}

	builder := newSnapshotBuilderForTest(t, client, now)
	snapshot, err := builder.Build(t.Context(), testSamsungName)
	require.NoError(t, err)
	require.Len(t, snapshot.Candles, 253)
	require.NotNil(t, snapshot.Returns.Year)

	renderer, err := NewRenderer()
	require.NoError(t, err)

	images, err := renderer.Render(snapshot)
	require.NoError(t, err)
	require.Len(t, images, 1)
}

func TestSnapshotBuilderRejectsConflictingDuplicateCandle(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 28, 20, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	client := validSnapshotClient(now)
	first := candleFixtures(112, 200)
	second := candleFixtures(0, 113)
	conflict := first[0]

	conflict.Volume = "1"
	second = append(second, conflict)

	next := first[0].Timestamp

	client.pages = []tossinvest.CandlePage{{Candles: first, NextBefore: &next}, {Candles: second}}

	builder := newSnapshotBuilderForTest(t, client, now)

	_, err := builder.Build(t.Context(), testSamsungName)
	require.ErrorContains(t, err, "conflicting candle")
}

func TestSnapshotBuilderRejectsInvalidCandleValues(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 28, 20, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	tests := []struct {
		name    string
		mutate  func(*tossinvest.Candle)
		message string
	}{
		{name: "not decimal", mutate: func(c *tossinvest.Candle) { c.OpenPrice = "NaN" }, message: "not a decimal"},
		{name: "bad OHLC", mutate: func(c *tossinvest.Candle) { c.LowPrice = "999999" }, message: "OHLC relation"},
		{name: "negative volume", mutate: func(c *tossinvest.Candle) { c.Volume = "-1" }, message: "volume is negative"},
		{name: "currency mismatch", mutate: func(c *tossinvest.Candle) { c.Currency = tossinvest.CurrencyUSD }, message: "currency differs"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			client := validSnapshotClient(now)
			candles := candleFixtures(0, targetCandleCount)
			test.mutate(&candles[10])

			client.pages = []tossinvest.CandlePage{{Candles: candles}}

			builder := newSnapshotBuilderForTest(t, client, now)
			_, err := builder.Build(t.Context(), testSamsungName)
			require.ErrorContains(t, err, test.message)
		})
	}
}

func TestSnapshotBuilderRejectsInsufficientOrStalledPagination(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 28, 20, 0, 0, 0, time.FixedZone("KST", 9*60*60))

	t.Run("insufficient", func(t *testing.T) {
		t.Parallel()

		client := validSnapshotClient(now)

		client.pages = []tossinvest.CandlePage{{}}

		builder := newSnapshotBuilderForTest(t, client, now)
		_, err := builder.Build(t.Context(), testSamsungName)
		require.ErrorIs(t, err, ErrInsufficientData)
	})
	t.Run("stalled", func(t *testing.T) {
		t.Parallel()

		client := validSnapshotClient(now)
		candles := candleFixtures(0, 100)
		next := candles[0].Timestamp

		client.pages = []tossinvest.CandlePage{
			{Candles: candles, NextBefore: &next},
			{Candles: candles, NextBefore: &next},
		}

		builder := newSnapshotBuilderForTest(t, client, now)
		_, err := builder.Build(t.Context(), testSamsungName)
		require.ErrorContains(t, err, "pagination did not advance")
	})
}

func TestStateAtCoversEverySessionAndHoliday(t *testing.T) {
	t.Parallel()

	base := time.Date(2026, time.August, 28, 8, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	sessions := []labeledSession{
		{state: MarketStateDay, session: session(base.Add(time.Hour), base.Add(2*time.Hour))},
		{state: MarketStatePre, session: session(base.Add(2*time.Hour), base.Add(3*time.Hour))},
		{state: MarketStateRegular, session: session(base.Add(3*time.Hour), base.Add(4*time.Hour))},
		{state: MarketStateAfter, session: session(base.Add(4*time.Hour), base.Add(5*time.Hour))},
	}
	tests := []struct {
		name string
		at   time.Time
		want MarketState
	}{
		{name: "before", at: base, want: MarketStateBeforeOpen},
		{name: "day", at: base.Add(90 * time.Minute), want: MarketStateDay},
		{name: "pre", at: base.Add(150 * time.Minute), want: MarketStatePre},
		{name: "regular", at: base.Add(210 * time.Minute), want: MarketStateRegular},
		{name: "after", at: base.Add(270 * time.Minute), want: MarketStateAfter},
		{name: "closed", at: base.Add(6 * time.Hour), want: MarketStateClosed},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			got, err := stateAt(test.at, sessions)
			require.NoError(t, err)
			assert.Equal(t, test.want, got)
		})
	}

	holiday, err := stateAt(base, nil)
	require.NoError(t, err)
	assert.Equal(t, MarketStateClosed, holiday)
}

func TestStateAtRejectsInvalidOverlapAndUndocumentedGap(t *testing.T) {
	t.Parallel()

	base := time.Date(2026, time.August, 28, 8, 0, 0, 0, time.FixedZone("KST", koreaUTCOffset))
	_, err := stateAt(base, []labeledSession{{state: MarketStateRegular, session: session(base, base)}})
	require.ErrorContains(t, err, "range is invalid")

	_, err = stateAt(base.Add(90*time.Minute), []labeledSession{
		{state: MarketStatePre, session: session(base, base.Add(2*time.Hour))},
		{state: MarketStateRegular, session: session(base.Add(time.Hour), base.Add(3*time.Hour))},
	})
	require.ErrorContains(t, err, "overlap")

	_, err = stateAt(base.Add(90*time.Minute), []labeledSession{
		{state: MarketStatePre, session: session(base, base.Add(time.Hour))},
		{state: MarketStateRegular, session: session(base.Add(2*time.Hour), base.Add(3*time.Hour))},
	})
	require.ErrorContains(t, err, "between documented sessions")

	_, err = stateAt(base, []labeledSession{
		{state: MarketStateRegular, session: session(base.UTC(), base.Add(time.Hour).UTC())},
	})
	require.ErrorContains(t, err, "timezone is not KST")
}

func TestParseDecimalPreservesExactValueAndRejectsInvalidForms(t *testing.T) {
	t.Parallel()

	value, exact, err := parseDecimal("0.1", true)
	require.NoError(t, err)
	assert.InDelta(t, 0.1, value, 1e-9)
	assert.Equal(t, big.NewRat(1, 10), exact)

	for _, invalid := range []string{"", "NaN", "Inf", "1e3", "1/2", "0"} {
		_, _, err := parseDecimal(invalid, true)
		require.Error(t, err, invalid)
	}
}

type fixedResolver struct {
	resolution Resolution
	err        error
}

func (r fixedResolver) Resolve(context.Context, string) (Resolution, error) {
	return r.resolution, r.err
}

type snapshotClientStub struct {
	stock          tossinvest.StockInfo
	price          tossinvest.Price
	pages          []tossinvest.CandlePage
	krCalendar     tossinvest.KRMarketCalendar
	usCalendar     tossinvest.USMarketCalendar
	candleRequests []tossinvest.CandleRequest
}

func (s *snapshotClientStub) GetStocks(context.Context, []string) ([]tossinvest.StockInfo, error) {
	return []tossinvest.StockInfo{s.stock}, nil
}

func (s *snapshotClientStub) GetPrices(context.Context, []string) ([]tossinvest.Price, error) {
	return []tossinvest.Price{s.price}, nil
}

func (s *snapshotClientStub) GetCandles(_ context.Context, request tossinvest.CandleRequest) (tossinvest.CandlePage, error) {
	s.candleRequests = append(s.candleRequests, request)

	index := len(s.candleRequests) - 1

	if index >= len(s.pages) {
		return tossinvest.CandlePage{}, errors.New("unexpected candle request")
	}

	return s.pages[index], nil
}

func (s *snapshotClientStub) GetKRMarketCalendar(context.Context, string) (tossinvest.KRMarketCalendar, error) {
	return s.krCalendar, nil
}

func (s *snapshotClientStub) GetUSMarketCalendar(context.Context, string) (tossinvest.USMarketCalendar, error) {
	return s.usCalendar, nil
}

func validSnapshotClient(now time.Time) *snapshotClientStub {
	isCommon := true
	priceTime := now

	return &snapshotClientStub{
		stock: tossinvest.StockInfo{
			Symbol: testSamsungSymbol, Name: testSamsungName, EnglishName: "Samsung Electronics", Market: tossinvest.MarketKOSPI,
			Currency: tossinvest.CurrencyKRW, SharesOutstanding: "5000000", IsCommonShare: &isCommon,
		},
		price: tossinvest.Price{Symbol: testSamsungSymbol, Timestamp: &priceTime, LastPrice: "256500", Currency: tossinvest.CurrencyKRW},
		krCalendar: tossinvest.KRMarketCalendar{Today: tossinvest.KRMarketDay{
			Date: "2026-08-28",
			Integrated: &tossinvest.IntegratedHours{
				PreMarket:     session(now.Add(-4*time.Hour), now.Add(-3*time.Hour)),
				RegularMarket: session(now.Add(-time.Hour), now.Add(time.Hour)),
				AfterMarket:   session(now.Add(2*time.Hour), now.Add(3*time.Hour)),
			},
		}},
	}
}

func newSnapshotBuilderForTest(t *testing.T, client *snapshotClientStub, now time.Time) *SnapshotBuilder {
	t.Helper()

	builder, err := NewSnapshotBuilder(fixedResolver{resolution: Resolution{Symbol: testSamsungSymbol}}, client)
	require.NoError(t, err)

	builder.now = func() time.Time { return now }

	return builder
}

func candleFixtures(start, count int) []tossinvest.Candle {
	base := time.Date(2025, time.January, 1, 0, 0, 0, 0, time.UTC)
	result := make([]tossinvest.Candle, count)

	for index := range count {
		value := 100000 + start + index

		result[index] = tossinvest.Candle{
			Timestamp: base.AddDate(0, 0, start+index),
			OpenPrice: fmt.Sprintf("%d", value), HighPrice: fmt.Sprintf("%d", value+10),
			LowPrice: fmt.Sprintf("%d", value-10), ClosePrice: fmt.Sprintf("%d", value+5),
			Volume: fmt.Sprintf("%d", value*10), Currency: tossinvest.CurrencyKRW,
		}
	}

	return result
}

func session(start, end time.Time) *tossinvest.Session {
	return &tossinvest.Session{StartTime: start, EndTime: end}
}

func TestCardGeneratorClassifiesProviderErrors(t *testing.T) {
	t.Parallel()

	tests := []struct {
		kind     tossinvest.ErrorKind
		category error
		class    string
	}{
		{kind: tossinvest.ErrorForbidden, category: ErrProviderAccessBlocked, class: "ip_forbidden"},
		{kind: tossinvest.ErrorRateLimited, category: ErrProviderRateLimited, class: "rate_limited"},
		{kind: tossinvest.ErrorBadRequest, category: ErrProviderFailure, class: "provider_bad_request"},
		{kind: tossinvest.ErrorUnauthorized, category: ErrProviderFailure, class: "provider_unauthorized"},
		{kind: tossinvest.ErrorNotFound, category: ErrProviderFailure, class: "provider_not_found"},
		{kind: tossinvest.ErrorProvider, category: ErrProviderFailure, class: "provider_provider_error"},
		{kind: "teapot", category: ErrProviderFailure, class: "provider_unknown"},
	}

	for _, test := range tests {
		apiError := &tossinvest.APIError{Operation: "list stocks", Kind: test.kind}
		generator := cardGeneratorFailingWith(t, fmt.Errorf("load catalog: %w", apiError))

		_, err := generator.Generate(t.Context(), testSamsungName)

		providerError, ok := errors.AsType[*ProviderError](err)
		require.True(t, ok, "kind %s: error = %v, want ProviderError", test.kind, err)
		require.Equal(t, test.class, providerError.Class)
		require.ErrorIs(t, err, test.category)
		require.ErrorIs(t, err, apiError)
		require.Equal(t, "build stock snapshot: resolve stock query: load catalog: "+apiError.Error(), err.Error())
	}

	for _, domainErr := range []error{ErrStockNotFound, errors.New("render failed")} {
		_, err := cardGeneratorFailingWith(t, domainErr).Generate(t.Context(), testSamsungName)

		_, ok := errors.AsType[*ProviderError](err)
		require.False(t, ok, "error = %v, want no provider classification", err)
		require.ErrorIs(t, err, domainErr)
	}
}

func cardGeneratorFailingWith(t *testing.T, err error) *CardGenerator {
	t.Helper()

	builder, buildErr := NewSnapshotBuilder(fixedResolver{err: err}, validSnapshotClient(time.Now()))
	require.NoError(t, buildErr)

	generator, buildErr := NewCardGenerator(builder, &Renderer{})
	require.NoError(t, buildErr)

	return generator
}

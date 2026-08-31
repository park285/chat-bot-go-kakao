package stock

import (
	"cmp"
	"context"
	"errors"
	"fmt"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestResolverSymbolBypassesCatalog(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)
	resolution, err := resolver.Resolve(t.Context(), " i r e n ")
	require.NoError(t, err)
	assert.Equal(t, Resolution{Symbol: "IREN"}, resolution)
	assert.Zero(t, client.calls.Load())
}

func TestResolverKnownSymbolTakesPrecedenceOverAliasName(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)

	direct, err := resolver.Resolve(t.Context(), "GS")
	require.NoError(t, err)
	assert.Equal(t, Resolution{Symbol: "GS"}, direct)

	byAlias, err := resolver.Resolve(t.Context(), "지 에 스")
	require.NoError(t, err)
	assert.Equal(
		t,
		Resolution{Symbol: "078930", Name: "GS", Market: tossinvest.MarketKOSPI},
		byAlias,
	)
	assert.Zero(t, client.calls.Load())
}

func TestResolverSearchesKoreanAndUSNamesAndCaches(t *testing.T) {
	t.Parallel()

	korean := Resolution{Symbol: "123456", Name: "카탈로그 국내 종목", Market: tossinvest.MarketKOSPI}
	us := Resolution{Symbol: "ZZZX", Name: "카탈로그 미국 종목", Market: tossinvest.MarketNASDAQ}
	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI:  {{Symbol: korean.Symbol, Name: korean.Name}},
		tossinvest.MarketNASDAQ: {{Symbol: us.Symbol, Name: us.Name}},
	}}
	resolver := newTestResolver(t, client)

	resolvedKorean, err := resolver.Resolve(t.Context(), korean.Name)
	require.NoError(t, err)
	assert.Equal(t, korean, resolvedKorean)

	resolvedUS, err := resolver.Resolve(t.Context(), us.Name)
	require.NoError(t, err)
	assert.Equal(t, us, resolvedUS)
	assert.EqualValues(t, len(catalogMarkets), client.calls.Load())
}

func TestResolverUsesAliasRulepackBeforeCatalog(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)

	tests := []struct {
		query string
		want  Resolution
	}{
		{query: "하이닉스", want: Resolution{Symbol: "000660", Name: "SK하이닉스", Market: tossinvest.MarketKOSPI}},
		{query: "s K 하 닉", want: Resolution{Symbol: "000660", Name: "SK하이닉스", Market: tossinvest.MarketKOSPI}},
		{query: "삼전", want: Resolution{Symbol: "005930", Name: "삼성전자", Market: tossinvest.MarketKOSPI}},
		{query: "대한통운", want: Resolution{Symbol: "000120", Name: "CJ대한통운", Market: tossinvest.MarketKOSPI}},
		{query: "펄업", want: Resolution{Symbol: "263750", Name: "펄어비스", Market: tossinvest.MarketKOSDAQ}},
		{query: "이라", want: Resolution{Symbol: "293490", Name: "카카오게임즈", Market: tossinvest.MarketKOSDAQ}},
		{query: "tiger 미국s&p500", want: Resolution{Symbol: "360750", Name: "TIGER 미국S&P500", Market: tossinvest.MarketKOSPI}},
		{query: "곱 버스", want: Resolution{Symbol: "252670", Name: "KODEX 200선물인버스2X", Market: tossinvest.MarketKOSPI}},
		{query: "에코프로 b m", want: Resolution{Symbol: "247540", Name: "에코프로비엠", Market: tossinvest.MarketKOSDAQ}},
		{query: "a P p L e", want: Resolution{Symbol: "AAPL", Name: "Apple", Market: tossinvest.MarketNASDAQ}},
		{query: "마소", want: Resolution{Symbol: "MSFT", Name: "Microsoft", Market: tossinvest.MarketNASDAQ}},
		{query: "아이온 큐", want: Resolution{Symbol: "IONQ", Name: "IonQ", Market: tossinvest.MarketNYSE}},
		{query: "속 슬", want: Resolution{Symbol: "SOXL", Name: "Direxion Daily Semiconductor Bull 3X Shares", Market: tossinvest.MarketAMEX}},
		{query: "코루", want: Resolution{Symbol: "KORU", Name: "Direxion Daily MSCI South Korea Bull 3X Shares", Market: tossinvest.MarketAMEX}},
		{query: "다이아", want: Resolution{Symbol: "DIA", Name: "SPDR Dow Jones Industrial Average ETF Trust", Market: tossinvest.MarketAMEX}},
		{query: "티슬라", want: Resolution{Symbol: "TSLL", Name: "Direxion Daily TSLA Bull 2X Shares", Market: tossinvest.MarketNASDAQ}},
	}
	for _, test := range tests {
		resolved, err := resolver.Resolve(t.Context(), test.query)
		require.NoError(t, err, test.query)
		assert.Equal(t, test.want, resolved, test.query)
	}

	assert.Zero(t, client.calls.Load())
}

func TestResolverReturnsAmbiguousPopularETFThemeCandidates(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)

	_, err := resolver.Resolve(t.Context(), "미국 s&p 500")
	require.ErrorIs(t, err, ErrAmbiguousStock)

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	require.True(t, ok)
	assert.Equal(t, []Resolution{
		{Symbol: "360200", Name: "ACE 미국S&P500", Market: tossinvest.MarketKOSPI},
		{Symbol: "360750", Name: "TIGER 미국S&P500", Market: tossinvest.MarketKOSPI},
		{Symbol: "379780", Name: "RISE 미국S&P500", Market: tossinvest.MarketKOSPI},
		{Symbol: "379800", Name: "KODEX 미국S&P500", Market: tossinvest.MarketKOSPI},
	}, ambiguous.Candidates)
	assert.Zero(t, client.calls.Load())
}

func TestResolverIgnoresCaseAndWhitespaceInCatalogNames(t *testing.T) {
	t.Parallel()

	want := Resolution{Symbol: "402340", Name: "SK스퀘어", Market: tossinvest.MarketKOSPI}
	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {{Symbol: want.Symbol, Name: want.Name}},
	}}
	resolver := newTestResolver(t, client)

	resolved, err := resolver.Resolve(t.Context(), "s K 스 퀘 어")
	require.NoError(t, err)
	assert.Equal(t, want, resolved)
}

func TestResolverReturnsAmbiguousAliasCandidates(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)

	_, err := resolver.Resolve(t.Context(), "구글")
	require.ErrorIs(t, err, ErrAmbiguousStock)

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	require.True(t, ok)
	assert.Equal(t, []Resolution{
		{Symbol: "GOOG", Name: "Alphabet Class C", Market: tossinvest.MarketNASDAQ},
		{Symbol: "GOOGL", Name: "Alphabet Class A", Market: tossinvest.MarketNASDAQ},
	}, ambiguous.Candidates)
	assert.Zero(t, client.calls.Load())
}

func TestResolverReturnsSortedAmbiguousCandidates(t *testing.T) {
	t.Parallel()

	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketNASDAQ: {{Symbol: "ZZZ", Name: "중복"}},
		tossinvest.MarketKOSPI:  {{Symbol: "000001", Name: "중복"}},
	}}
	resolver := newTestResolver(t, client)

	_, err := resolver.Resolve(t.Context(), "중복")
	require.ErrorIs(t, err, ErrAmbiguousStock)

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	require.True(t, ok)
	assert.Equal(t, []Resolution{
		{Symbol: "000001", Name: "중복", Market: tossinvest.MarketKOSPI},
		{Symbol: "ZZZ", Name: "중복", Market: tossinvest.MarketNASDAQ},
	}, ambiguous.Candidates)
}

func TestResolverDoesNotPublishPartialCatalog(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 30, 0, 0, 0, 0, time.UTC)
	client := &catalogStub{failMarket: tossinvest.MarketKRETC}
	resolver := newTestResolver(t, client)

	resolver.now = func() time.Time { return now }

	_, err := resolver.Resolve(t.Context(), "없는종목")
	require.ErrorContains(t, err, "load KR_ETC stock catalog")
	assert.Nil(t, resolver.snapshot)

	client.mu.Lock()

	client.failMarket = ""
	client.mu.Unlock()

	now = now.Add(minimumCatalogFailureCooldown)

	_, err = resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, ErrStockNotFound)
	assert.EqualValues(t, 3+len(catalogMarkets), client.calls.Load())
}

func TestResolverCoalescesConcurrentFirstLoad(t *testing.T) {
	t.Parallel()

	want := Resolution{Symbol: "123456", Name: "동시 카탈로그 종목", Market: tossinvest.MarketKOSPI}
	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {{Symbol: want.Symbol, Name: want.Name}},
	}}
	resolver := newTestResolver(t, client)

	var (
		failures atomic.Int32
		wg       sync.WaitGroup
	)

	for range 20 {
		wg.Go(func() {
			resolution, err := resolver.Resolve(t.Context(), want.Name)
			if err != nil || resolution.Symbol != want.Symbol {
				failures.Add(1)
			}
		})
	}

	wg.Wait()

	assert.Zero(t, failures.Load())
	assert.EqualValues(t, len(catalogMarkets), client.calls.Load())
}

func TestResolverPublishesOneFailedGenerationAndGatesRetry(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 30, 0, 0, 0, 0, time.UTC)
	failure := errors.New("catalog unavailable")
	client := &catalogStub{failMarket: tossinvest.MarketKOSPI, failure: failure}
	resolver := newTestResolver(t, client)

	resolver.catalogRequestInterval = 250 * time.Millisecond
	resolver.now = func() time.Time { return now }

	start := make(chan struct{})
	errorsSeen := make(chan error, 20)

	var workers sync.WaitGroup

	for range 20 {
		workers.Go(func() {
			<-start

			_, err := resolver.Resolve(t.Context(), "없는종목")
			errorsSeen <- err
		})
	}

	close(start)
	workers.Wait()
	close(errorsSeen)

	var sharedError error

	for err := range errorsSeen {
		require.ErrorIs(t, err, failure)

		if sharedError == nil {
			sharedError = err

			continue
		}

		require.Same(t, sharedError, err)
	}

	assert.EqualValues(t, 1, client.calls.Load())

	_, err := resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, failure)
	assert.EqualValues(t, 1, client.calls.Load())

	now = now.Add(minimumCatalogFailureCooldown)
	_, err = resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, failure)
	assert.EqualValues(t, 2, client.calls.Load())
}

func TestResolverPublishesCanceledGenerationWithoutCooldown(t *testing.T) {
	t.Parallel()

	client := &cancelThenSuccessCatalogStub{started: make(chan struct{})}
	resolver := newTestResolver(t, client)
	leaderCtx, cancelLeader := context.WithCancel(t.Context())

	errorsSeen := make(chan error, 21)

	go func() {
		_, err := resolver.Resolve(leaderCtx, "없는종목")
		errorsSeen <- err
	}()

	<-client.started

	var (
		waiters      sync.WaitGroup
		waiterStarts sync.WaitGroup
		waiterStart  = make(chan struct{})
	)

	waiterStarts.Add(20)

	for range 20 {
		waiters.Go(func() {
			waiterStarts.Done()
			<-waiterStart

			_, err := resolver.Resolve(t.Context(), "없는종목")
			errorsSeen <- err
		})
	}

	waiterStarts.Wait()
	close(waiterStart)
	time.Sleep(200 * time.Millisecond)
	cancelLeader()
	waiters.Wait()

	var sharedError error

	for range 21 {
		err := <-errorsSeen
		require.ErrorIs(t, err, context.Canceled)

		if sharedError == nil {
			sharedError = err

			continue
		}

		require.Same(t, sharedError, err)
	}

	_, err := resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, ErrStockNotFound)
	assert.EqualValues(t, 1+len(catalogMarkets), client.calls.Load())
}

func TestResolverPublishesCustomTimeoutCauseWithoutCooldown(t *testing.T) {
	t.Parallel()

	workerTimeout := errors.New("workerpool stock catalog attempt timed out")
	client := &cancelThenSuccessCatalogStub{started: make(chan struct{})}
	resolver := newTestResolver(t, client)
	leaderCtx, cancelLeader := context.WithTimeoutCause(t.Context(), time.Second, workerTimeout)

	defer cancelLeader()

	errorsSeen := make(chan error, 21)

	go func() {
		_, err := resolver.Resolve(leaderCtx, "없는종목")
		errorsSeen <- err
	}()

	<-client.started

	var (
		waiters      sync.WaitGroup
		waiterStarts sync.WaitGroup
		waiterStart  = make(chan struct{})
	)

	waiterStarts.Add(20)

	for range 20 {
		waiters.Go(func() {
			waiterStarts.Done()
			<-waiterStart

			_, err := resolver.Resolve(t.Context(), "없는종목")
			errorsSeen <- err
		})
	}

	waiterStarts.Wait()
	close(waiterStart)
	waiters.Wait()

	var sharedError error

	for range 21 {
		err := <-errorsSeen
		require.ErrorIs(t, err, workerTimeout)

		if sharedError == nil {
			sharedError = err

			continue
		}

		require.Same(t, sharedError, err)
	}

	_, err := resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, ErrStockNotFound)
	assert.EqualValues(t, 1+len(catalogMarkets), client.calls.Load())
}

func TestValidateQueryRejectsOversizedNamesAndSymbols(t *testing.T) {
	t.Parallel()

	require.NoError(t, ValidateQuery(strings.Repeat("가", maximumStockNameRunes)))
	require.ErrorIs(t, ValidateQuery(strings.Repeat("가", maximumStockNameRunes+1)), ErrQueryTooLong)
	require.NoError(t, ValidateQuery(strings.Repeat("A", maximumStockSymbolBytes)))
	require.ErrorIs(t, ValidateQuery(strings.Repeat("A", maximumStockSymbolBytes+1)), ErrQueryTooLong)
	require.ErrorIs(t, ValidateQuery(strings.Repeat("A ", maximumStockSymbolBytes+1)), ErrQueryTooLong)
}

func TestResolverExpiredCatalogDoesNotFallBackToStaleData(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 29, 0, 0, 0, 0, time.UTC)
	want := Resolution{Symbol: "123456", Name: "만료 카탈로그 종목", Market: tossinvest.MarketKOSPI}
	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {{Symbol: want.Symbol, Name: want.Name}},
	}}
	resolver := newTestResolver(t, client)

	resolver.catalogTTL = time.Hour
	resolver.now = func() time.Time { return now }

	_, err := resolver.Resolve(t.Context(), want.Name)
	require.NoError(t, err)

	now = now.Add(2 * time.Hour)

	client.mu.Lock()

	client.failMarket = tossinvest.MarketKOSPI
	client.mu.Unlock()

	_, err = resolver.Resolve(t.Context(), want.Name)
	require.Error(t, err)
	assert.NotErrorIs(t, err, ErrStockNotFound)
}

func TestResolverHonorsCancellationBetweenCatalogMarkets(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)

	resolver.catalogRequestInterval = time.Hour

	ctx, cancel := context.WithCancel(t.Context())

	resolver.wait = func(context.Context, time.Duration) error {
		cancel()

		return context.Canceled
	}

	_, err := resolver.Resolve(ctx, "없는종목")
	require.ErrorIs(t, err, context.Canceled)
	assert.EqualValues(t, 1, client.calls.Load())
}

type catalogStub struct {
	mu         sync.Mutex
	stocks     map[tossinvest.Market][]tossinvest.ListedStock
	failMarket tossinvest.Market
	failure    error
	calls      atomic.Int32
}

type cancelThenSuccessCatalogStub struct {
	started chan struct{}
	once    sync.Once
	calls   atomic.Int32
}

func (s *cancelThenSuccessCatalogStub) ListStocks(
	ctx context.Context,
	_ tossinvest.Market,
	_ tossinvest.ListStocksOptions,
) ([]tossinvest.ListedStock, error) {
	call := s.calls.Add(1)
	if call == 1 {
		s.once.Do(func() { close(s.started) })
		<-ctx.Done()

		return nil, fmt.Errorf("cancel test stock catalog: %w", context.Cause(ctx))
	}

	return nil, nil
}

func (s *catalogStub) ListStocks(
	_ context.Context,
	market tossinvest.Market,
	_ tossinvest.ListStocksOptions,
) ([]tossinvest.ListedStock, error) {
	s.calls.Add(1)
	s.mu.Lock()
	defer s.mu.Unlock()

	if market == s.failMarket {
		return nil, fmt.Errorf("catalog stub failure: %w", cmp.Or(s.failure, errors.New("catalog failure")))
	}

	return s.stocks[market], nil
}

func newTestResolver(t *testing.T, client CatalogClient) *Resolver {
	t.Helper()

	resolver, err := NewResolver(client, nil)
	require.NoError(t, err)

	resolver.catalogRequestInterval = 0

	return resolver
}

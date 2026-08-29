package stock

import (
	"context"
	"errors"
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

func TestResolverSearchesKoreanAndUSNamesAndCaches(t *testing.T) {
	t.Parallel()

	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI:  {{Symbol: testSamsungSymbol, Name: testSamsungName}},
		tossinvest.MarketNASDAQ: {{Symbol: "IREN", Name: "아이렌"}},
	}}
	resolver := newTestResolver(t, client)

	samsung, err := resolver.Resolve(t.Context(), testSamsungName)
	require.NoError(t, err)
	assert.Equal(t, Resolution{Symbol: testSamsungSymbol, Name: testSamsungName, Market: tossinvest.MarketKOSPI}, samsung)

	iren, err := resolver.Resolve(t.Context(), "아이렌")
	require.NoError(t, err)
	assert.Equal(t, Resolution{Symbol: "IREN", Name: "아이렌", Market: tossinvest.MarketNASDAQ}, iren)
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
		{query: "a P p L e", want: Resolution{Symbol: "AAPL", Name: "Apple", Market: tossinvest.MarketNASDAQ}},
		{query: "마소", want: Resolution{Symbol: "MSFT", Name: "Microsoft", Market: tossinvest.MarketNASDAQ}},
	}
	for _, test := range tests {
		resolved, err := resolver.Resolve(t.Context(), test.query)
		require.NoError(t, err, test.query)
		assert.Equal(t, test.want, resolved, test.query)
	}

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

	client := &catalogStub{failMarket: tossinvest.MarketKRETC}
	resolver := newTestResolver(t, client)
	_, err := resolver.Resolve(t.Context(), "없는종목")
	require.ErrorContains(t, err, "load KR_ETC stock catalog")
	assert.Nil(t, resolver.snapshot)

	client.mu.Lock()

	client.failMarket = ""
	client.mu.Unlock()

	_, err = resolver.Resolve(t.Context(), "없는종목")
	require.ErrorIs(t, err, ErrStockNotFound)
	assert.EqualValues(t, 3+len(catalogMarkets), client.calls.Load())
}

func TestResolverCoalescesConcurrentFirstLoad(t *testing.T) {
	t.Parallel()

	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {{Symbol: testSamsungSymbol, Name: testSamsungName}},
	}}
	resolver := newTestResolver(t, client)

	var (
		failures atomic.Int32
		wg       sync.WaitGroup
	)

	for range 20 {
		wg.Go(func() {
			resolution, err := resolver.Resolve(t.Context(), testSamsungName)
			if err != nil || resolution.Symbol != testSamsungSymbol {
				failures.Add(1)
			}
		})
	}

	wg.Wait()

	assert.Zero(t, failures.Load())
	assert.EqualValues(t, len(catalogMarkets), client.calls.Load())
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
	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {{Symbol: testSamsungSymbol, Name: testSamsungName}},
	}}
	resolver := newTestResolver(t, client)

	resolver.catalogTTL = time.Hour
	resolver.now = func() time.Time { return now }

	_, err := resolver.Resolve(t.Context(), testSamsungName)
	require.NoError(t, err)

	now = now.Add(2 * time.Hour)

	client.mu.Lock()

	client.failMarket = tossinvest.MarketKOSPI
	client.mu.Unlock()

	_, err = resolver.Resolve(t.Context(), testSamsungName)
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
	calls      atomic.Int32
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
		return nil, errors.New("catalog failure")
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

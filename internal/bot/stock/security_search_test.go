package stock

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"os"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestResolverSearchesSymbolsNamesAndSecurityClasses(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: securitySearchCatalog(t)})

	for _, test := range []struct{ query, symbol string }{
		{"삼성전자 주식", testSamsungSymbol},
		{"엘브이엠씨홀딩스 (외국주식)", "900140"},
		{"PKC", "001340"},
		{"ＢＹＣ", "001460"},
		{"KT", "KT"},
		{"KT (KOSPI)", "030200"},
		{"KT (NYSE)", "KT"},
		{"HP", "HP"},
		{"CGV", "CGV"},
		{"KAI", "KAI"},
		{"NC", "NC"},
		{"STX (KOSPI)", "011810"},
		{"STX (NASDAQ)", "STX"},
		{"ETN (NYSE)", "ETN"},
		{"BRK/B", testBerkshireBSymbol},
		{"BRK-B", testBerkshireBSymbol},
		{"BRK B", testBerkshireBSymbol},
		{"BRKB", testBerkshireBSymbol},
		{"ＢＲＫ．Ｂ", testBerkshireBSymbol},
		{"삼성전자 (보통주)", testSamsungSymbol},
		{"유한양행 (우선주)", "000105"},
		{"삼전(우선주)", "005935"},
		{"ADR 하닉", testHynixADRSymbol},
		{"SKHY (ADR)", testHynixADRSymbol},
		{"프레스티지바이오파마 (DR)", "950210"},
		{"캐논 ADR US_ETC", "CAJPY"},
		{"코루ETF", "KORU"},
		{"2배 테슬라 ETF", "TSLL"},
		{"테슬라 2X ETF", "TSLL"},
		{"신한 콩 선물 (ETN)", "500023"},
		{"TIGER 우선주 (KOSPI)", "261140"},
		{"TIGER 우선주 (ETF)", "261140"},
		{"삼성 나스닥 100 TR ETN (KOSPI)", "530120"},
		{"이리츠코크렙 (리츠)", "088260"},
		{"맥쿼리 (인프라펀드)", "088980"},
		{"에코프로비엠 (신주인수권)", "2475401G"},
		{"게임스탑 (워런트)", "GME.WS"},
		{"팻 브랜즈 (우선주)", "FATPQ"},
	} {
		t.Run(test.query, func(t *testing.T) {
			t.Parallel()

			result, err := resolver.Resolve(t.Context(), test.query)
			require.NoError(t, err)
			assert.Equal(t, test.symbol, result.Symbol)
		})
	}
}

func TestResolverRejectsIncompatibleSecurityFilters(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: securitySearchCatalog(t)})

	for _, query := range []string{"이튼 (ETN)", "삼성전자ADR", "프레스티지바이오파마(ADR)", "코루(보통주)", "코루(우선주)", "FATPQ(보통주)", "TIGER 우선주(우선주)", "SKHY(ADR)(ETF)"} {
		t.Run(query, func(t *testing.T) {
			t.Parallel()

			_, err := resolver.Resolve(t.Context(), query)
			require.ErrorIs(t, err, ErrStockNotFound)
		})
	}
}

func TestResolverKeepsQualifiedNameAndSymbolCollisionsAmbiguous(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: securitySearchCatalog(t)})
	_, err := resolver.Resolve(t.Context(), "HP (NYSE)")

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	if !ok || ambiguous == nil {
		t.Fatalf("Resolve() error = %v, want non-nil AmbiguousError", err)
	}

	require.Len(t, ambiguous.Candidates, 2)
	assert.Equal(t, "HP", ambiguous.Candidates[0].Symbol)
	assert.Equal(t, "HPQ", ambiguous.Candidates[1].Symbol)
}

func TestResolverKeepsLeverageSignsAndSymbolSeparatorsDistinct(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketAMEX: {
			{Symbol: "UP2", Name: "샘플 2X", SecurityType: tossinvest.SecurityTypeETF},
			{Symbol: "DOWN2", Name: "샘플 -2X", SecurityType: tossinvest.SecurityTypeETF},
			{Symbol: "UP12", Name: "샘플 12X", SecurityType: tossinvest.SecurityTypeForeignETF},
			{Symbol: "AA.B", Name: "첫째 주식", SecurityType: tossinvest.SecurityTypeStock},
			{Symbol: "AA-B", Name: "둘째 주식", SecurityType: tossinvest.SecurityTypeStock},
		},
	}})

	for _, test := range []struct{ query, symbol string }{
		{"2배 샘플 ETF", "UP2"}, {"샘플 −2배 ETF", "DOWN2"}, {"12X 샘플 ETF", "UP12"}, {"AA.B", "AA.B"}, {"AA-B", "AA-B"},
	} {
		result, err := resolver.Resolve(t.Context(), test.query)
		require.NoError(t, err, test.query)
		assert.Equal(t, test.symbol, result.Symbol)
	}

	_, err := resolver.Resolve(t.Context(), "AA B")
	require.ErrorIs(t, err, ErrAmbiguousStock)
}

func securitySearchCatalog(t *testing.T) map[tossinvest.Market][]tossinvest.ListedStock {
	t.Helper()

	raw, err := os.ReadFile("testdata/search_catalog.json")
	require.NoError(t, err)

	var fixture struct {
		Catalog map[tossinvest.Market][]tossinvest.ListedStock `json:"catalog"`
	}

	require.NoError(t, jsonv2.Unmarshal(raw, &fixture))

	return fixture.Catalog
}

func TestResolverChecksCatalogBeforeTreatingSymbolLikeInputAsAlias(t *testing.T) {
	t.Parallel()

	client := &catalogStub{}
	resolver := newTestResolver(t, client)
	resolution, err := resolver.Resolve(t.Context(), "a P p L e")
	require.NoError(t, err)
	assert.Equal(t, "AAPL", resolution.Symbol)
	assert.EqualValues(t, len(catalogMarkets), client.calls.Load())
}

func TestResolverRejectsEmbeddedLeverageSignAndDigitMismatches(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketAMEX: {
			{Symbol: "NEGATIVE", Name: "-2X 신제품", SecurityType: tossinvest.SecurityTypeETF},
			{Symbol: "TWELVE", Name: "12X 신제품", SecurityType: tossinvest.SecurityTypeETF},
			{Symbol: "MIXED", Name: "-2X 신제품 2X 채권", SecurityType: tossinvest.SecurityTypeETF},
		},
	}})

	for _, query := range []string{"2배신제품 ETF", "2X신제품 ETF"} {
		_, err := resolver.Resolve(t.Context(), query)
		require.ErrorIs(t, err, ErrStockNotFound, query)
	}
}

func TestResolverDoesNotInferProductTypeFromCompanyNameSuffix(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketNASDAQ: {
			{Symbol: "QTEST", Name: "QUADR", SecurityType: tossinvest.SecurityTypeStock, IsCommonShare: new(true)},
			{Symbol: "FTEST", Name: "FOOETF", SecurityType: tossinvest.SecurityTypeStock, IsCommonShare: new(true)},
			{Symbol: "EXPLICIT", Name: "Example (ADR)", SecurityType: tossinvest.SecurityTypeStock, IsCommonShare: new(true)},
		},
	}})

	for _, query := range []string{"QUADR (ADR)", "FOOETF (ETF)"} {
		_, err := resolver.Resolve(t.Context(), query)
		require.ErrorIs(t, err, ErrStockNotFound, query)
	}

	result, err := resolver.Resolve(t.Context(), "Example (ADR) (NASDAQ)")
	require.NoError(t, err)
	assert.Equal(t, "EXPLICIT", result.Symbol)
}

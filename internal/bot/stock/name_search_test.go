package stock

import (
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestResolverSearchesQualifiedAndPartialNames(t *testing.T) {
	t.Parallel()

	client := &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketKOSPI: {
			{Symbol: "000660", Name: "SK하이닉스"},
			{Symbol: "123450", Name: "가상반도체"},
			{Symbol: "123451", Name: "가상반도체우"},
			{Symbol: "123452", Name: "가상반도체 2X"},
			{Symbol: "123453", Name: "가상반도체 -2X"},
		},
		tossinvest.MarketNASDAQ: {
			{Symbol: testHynixADRSymbol, Name: "SK하이닉스 (ADR)", SecurityType: tossinvest.SecurityTypeDepositaryReceipt},
			{Symbol: "NEWADR", Name: "신규반도체", SecurityType: tossinvest.SecurityTypeDepositaryReceipt},
			{Symbol: "ACME", Name: "Acme Corporation"},
		},
	}}
	resolver := newTestResolver(t, client)

	for _, test := range []struct{ query, symbol string }{
		{query: "하이닉스(ADR)", symbol: testHynixADRSymbol},
		{query: "Acme Corp", symbol: "ACME"},
		{query: "하이닉스 [adr]", symbol: testHynixADRSymbol},
		{query: "SK 하이닉스（AdR）", symbol: testHynixADRSymbol},
		{query: "신규반도체(ADR)", symbol: "NEWADR"},
		{query: "하이닉스", symbol: "000660"},
		{query: "가상반도체", symbol: "123450"},
		{query: "상반도체우", symbol: "123451"},
		{query: "가상반도체 (2X)", symbol: "123452"},
		{query: "가상반도체 [-2X]", symbol: "123453"},
	} {
		resolved, err := resolver.Resolve(t.Context(), test.query)
		require.NoError(t, err, test.query)
		assert.Equal(t, test.symbol, resolved.Symbol, test.query)
	}

	for _, query := range []string{"가상반도체ADR", "하이닉스(GDR)", "반", "（）", "존재하지않음"} {
		_, err := resolver.Resolve(t.Context(), query)
		require.ErrorIs(t, err, ErrStockNotFound, query)
	}

	_, err := resolver.Resolve(t.Context(), "반도체")

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	if !ok || ambiguous == nil {
		t.Fatalf("Resolve() error = %v, want non-nil AmbiguousError", err)
	}

	require.Len(t, ambiguous.Candidates, 5)
	assert.Equal(t, "123450", ambiguous.Candidates[0].Symbol)
	assert.Equal(t, "NEWADR", ambiguous.Candidates[4].Symbol)
	assert.EqualValues(t, len(catalogMarkets), client.calls.Load())
}

func TestResolverPreservesAmbiguityAfterBracketNormalization(t *testing.T) {
	t.Parallel()

	resolver := newTestResolver(t, &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
		tossinvest.MarketNASDAQ: {{Symbol: "FIRST", Name: "동일종목 (ADR)"}},
		tossinvest.MarketNYSE:   {{Symbol: "SECOND", Name: "동일종목 ADR"}},
	}})

	_, err := resolver.Resolve(t.Context(), "동일종목[ADR]")

	ambiguous, ok := errors.AsType[*AmbiguousError](err)
	if !ok || ambiguous == nil {
		t.Fatalf("Resolve() error = %v, want non-nil AmbiguousError", err)
	}

	require.Len(t, ambiguous.Candidates, 2)
}

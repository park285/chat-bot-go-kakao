package stock

import (
	"fmt"
	"os"
	"path/filepath"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestSnapshotRendersAvailableHistoryAtIndicatorBoundaries(t *testing.T) {
	t.Parallel()

	for _, count := range []int{1, 2, 5, 6, 21, 22, 62, 63, 64, 100, 251, 252, 253} {
		t.Run(fmt.Sprint(count), func(t *testing.T) {
			t.Parallel()

			now := time.Date(2026, time.October, 2, 0, 0, 0, 0, time.FixedZone("KST", koreaUTCOffset))
			client := validSnapshotClient(now)

			client.pages = []tossinvest.CandlePage{{Candles: candleFixtures(0, count)}}

			builder := newSnapshotBuilderForTest(t, client, now)

			snapshot, err := builder.Build(t.Context(), testSamsungSymbol)
			require.NoError(t, err)
			assert.Equal(t, count > 1, snapshot.PreviousClose != nil)
			assert.Equal(t, count > 5, snapshot.Returns.Week != nil)
			assert.Equal(t, count > 21, snapshot.Returns.Month != nil)
			assert.Equal(t, count > 63, snapshot.Returns.Quarter != nil)
			assert.Equal(t, count > 252, snapshot.Returns.Year != nil)
			assert.InDelta(t, 100000+count-1+10, snapshot.PeriodHigh, 1e-9)
			assert.InDelta(t, 100000+max(0, count-252)-10, snapshot.PeriodLow, 1e-9)

			if count == 1 {
				assert.Nil(t, snapshot.Change)
				assert.Nil(t, snapshot.ChangePercent)
				assert.Equal(t, "전일 대비 데이터 부족", formatChange(snapshot))
			}

			if count < 252 {
				assert.Equal(t, "조회기간", priceRangeLabel(snapshot.Candles))
			} else {
				assert.Equal(t, "52주", priceRangeLabel(snapshot.Candles))
			}

			if count < 63 {
				assert.Contains(t, miniChartLabel(snapshot.Candles), fmt.Sprintf("%d거래일", count))
			} else {
				assert.Contains(t, miniChartLabel(snapshot.Candles), "최근 3개월")
			}

			renderer, err := NewRenderer()
			require.NoError(t, err)

			images, err := renderer.Render(snapshot)
			require.NoError(t, err)
			require.Len(t, images, 1)
			assert.Equal(t, summaryWidth, decodeImage(t, images[0]).Bounds().Dx())

			if outputDirectory := os.Getenv("STOCK_RENDER_OUTPUT_DIR"); outputDirectory != "" {
				require.NoError(t, os.MkdirAll(outputDirectory, 0o750))                                                                  //nolint:gosec // 명시적인 테스트 artifact 경로입니다.
				require.NoError(t, os.WriteFile(filepath.Join(outputDirectory, fmt.Sprintf("history-%d.png", count)), images[0], 0o600)) //nolint:gosec // 명시적인 테스트 artifact 경로입니다.
			}
		})
	}
}

func TestSnapshotDoesNotTreatIncompletePaginationAsShortHistory(t *testing.T) {
	t.Parallel()

	for _, scenario := range []string{"provider failure", "page limit", "cursor moves forward"} {
		t.Run(scenario, func(t *testing.T) {
			t.Parallel()

			now := time.Date(2026, time.October, 2, 0, 0, 0, 0, time.FixedZone("KST", koreaUTCOffset))
			client := validSnapshotClient(now)
			candles := candleFixtures(0, 10)

			client.pages = []tossinvest.CandlePage{{Candles: candles, NextBefore: new(candles[0].Timestamp)}}

			want := "unexpected candle request"

			switch scenario {
			case "page limit":
				for index := 1; index < maximumCandlePages; index++ {
					client.pages = append(client.pages, tossinvest.CandlePage{NextBefore: new(candles[0].Timestamp.AddDate(0, 0, -index))})
				}

				want = "pagination limit reached"
			case "cursor moves forward":
				client.pages = append(client.pages, tossinvest.CandlePage{NextBefore: new(candles[1].Timestamp)})
				want = "pagination did not advance"
			}

			builder := newSnapshotBuilderForTest(t, client, now)
			_, err := builder.Build(t.Context(), testSamsungSymbol)
			require.ErrorContains(t, err, want)
			assert.NotErrorIs(t, err, ErrInsufficientData)
		})
	}
}

func TestADRNameAndSymbolGenerateShortHistoryCard(t *testing.T) {
	t.Parallel()

	for _, query := range []string{"하이닉스(ADR)", testHynixADRSymbol} {
		t.Run(query, func(t *testing.T) {
			t.Parallel()

			resolver := newTestResolver(t, &catalogStub{stocks: map[tossinvest.Market][]tossinvest.ListedStock{
				tossinvest.MarketNASDAQ: {{Symbol: testHynixADRSymbol, Name: "SK하이닉스 ADR", SecurityType: tossinvest.SecurityTypeDepositaryReceipt}},
			}})
			client := validSnapshotClient(time.Date(2026, time.October, 2, 0, 0, 0, 0, time.FixedZone("KST", koreaUTCOffset)))

			client.stock.Symbol, client.stock.Name, client.stock.Market = testHynixADRSymbol, "SK하이닉스 ADR", tossinvest.MarketNASDAQ
			client.stock.Currency = tossinvest.CurrencyUSD
			client.price.Symbol, client.price.Currency = testHynixADRSymbol, tossinvest.CurrencyUSD

			candles := candleFixtures(0, 50)

			for index := range candles {
				candles[index].Currency = tossinvest.CurrencyUSD
			}

			client.pages = []tossinvest.CandlePage{{Candles: candles}}

			builder, err := NewSnapshotBuilder(resolver, client)
			require.NoError(t, err)

			renderer, err := NewRenderer()
			require.NoError(t, err)

			generator, err := NewCardGenerator(builder, renderer)
			require.NoError(t, err)

			images, err := generator.Generate(t.Context(), query)
			require.NoError(t, err)
			require.Len(t, images, 1)
			assert.Equal(t, summaryWidth, decodeImage(t, images[0]).Bounds().Dx())
		})
	}
}

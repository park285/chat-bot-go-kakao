package stock

import (
	"math/big"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

type CandlePoint struct {
	Time   time.Time
	Open   float64
	High   float64
	Low    float64
	Close  float64
	Volume float64
}

type ValuePoint struct {
	Time  time.Time
	Value float64
}

type BandPoint struct {
	Time   time.Time
	Middle float64
	Upper  float64
	Lower  float64
}

type MACDPoint struct {
	Time      time.Time
	MACD      float64
	Signal    float64
	Histogram float64
	HasSignal bool
}

type PeriodReturns struct {
	Week    *float64
	Month   *float64
	Quarter *float64
	Year    *float64
}

type Indicators struct {
	MA20      []ValuePoint
	MA60      []ValuePoint
	Bollinger []BandPoint
	RSI       []ValuePoint
	MACD      []MACDPoint
}

type MarketState string

const (
	MarketStateBeforeOpen MarketState = "장 시작 전"
	MarketStateDay        MarketState = "데이마켓"
	MarketStatePre        MarketState = "프리마켓"
	MarketStateRegular    MarketState = "정규장"
	MarketStateAfter      MarketState = "애프터마켓"
	MarketStateClosed     MarketState = "장 종료"
)

type Snapshot struct {
	Symbol               string
	Name                 string
	EnglishName          string
	Market               tossinvest.Market
	Currency             tossinvest.Currency
	PriceText            string
	Price                float64
	PriceTimestamp       *time.Time
	PreviousClose        float64
	Change               float64
	ChangePercent        float64
	FiftyTwoWeekHigh     float64
	FiftyTwoWeekLow      float64
	Returns              PeriodReturns
	MarketCapitalization *big.Rat
	MarketState          MarketState
	Candles              []CandlePoint
	Indicators           Indicators
}

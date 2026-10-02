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

type PeriodReturns struct {
	Week    *float64
	Month   *float64
	Quarter *float64
	Year    *float64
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
	PreviousClose        *float64
	Change               *float64
	ChangePercent        *float64
	PeriodHigh           float64
	PeriodLow            float64
	Returns              PeriodReturns
	MarketCapitalization *big.Rat
	MarketState          MarketState
	Candles              []CandlePoint
}

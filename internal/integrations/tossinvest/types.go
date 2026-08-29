package tossinvest

import "time"

type Market string

const (
	MarketKOSPI  Market = "KOSPI"
	MarketKOSDAQ Market = "KOSDAQ"
	MarketNYSE   Market = "NYSE"
	MarketNASDAQ Market = "NASDAQ"
	MarketAMEX   Market = "AMEX"
	MarketKRETC  Market = "KR_ETC"
	MarketUSETC  Market = "US_ETC"
)

type StockStatus string

const (
	StockStatusScheduled StockStatus = "SCHEDULED"
	StockStatusActive    StockStatus = "ACTIVE"
	StockStatusDelisted  StockStatus = "DELISTED"
)

type SecurityType string

const (
	SecurityTypeStock              SecurityType = "STOCK"
	SecurityTypeForeignStock       SecurityType = "FOREIGN_STOCK"
	SecurityTypeDepositaryReceipt  SecurityType = "DEPOSITARY_RECEIPT"
	SecurityTypeInfrastructureFund SecurityType = "INFRASTRUCTURE_FUND"
	SecurityTypeREIT               SecurityType = "REIT"
	SecurityTypeETF                SecurityType = "ETF"
	SecurityTypeForeignETF         SecurityType = "FOREIGN_ETF"
	SecurityTypeETN                SecurityType = "ETN"
	SecurityTypeStockWarrants      SecurityType = "STOCK_WARRANTS"
)

type Currency string

const (
	CurrencyKRW Currency = "KRW"
	CurrencyUSD Currency = "USD"
)

type KoreanMarketDetail struct {
	LiquidationTrading  *bool `json:"liquidationTrading"`
	NXTSupported        *bool `json:"nxtSupported"`
	KRXTradingSuspended *bool `json:"krxTradingSuspended"`
	NXTTradingSuspended *bool `json:"nxtTradingSuspended"`
}

type StockInfo struct {
	Symbol             string              `json:"symbol"`
	Name               string              `json:"name"`
	EnglishName        string              `json:"englishName"`
	ISINCode           string              `json:"isinCode"`
	Market             Market              `json:"market"`
	SecurityType       SecurityType        `json:"securityType"`
	IsCommonShare      *bool               `json:"isCommonShare"`
	Status             StockStatus         `json:"status"`
	Currency           Currency            `json:"currency"`
	ListDate           *string             `json:"listDate"`
	DelistDate         *string             `json:"delistDate"`
	SharesOutstanding  string              `json:"sharesOutstanding"`
	LeverageFactor     *string             `json:"leverageFactor"`
	KoreanMarketDetail *KoreanMarketDetail `json:"koreanMarketDetail"`
}

type ListedStock struct {
	Symbol        string       `json:"symbol"`
	Name          string       `json:"name"`
	SecurityType  SecurityType `json:"securityType"`
	IsCommonShare *bool        `json:"isCommonShare"`
	ISINCode      string       `json:"isinCode"`
}

type Price struct {
	Symbol    string     `json:"symbol"`
	Timestamp *time.Time `json:"timestamp"`
	LastPrice string     `json:"lastPrice"`
	Currency  Currency   `json:"currency"`
}

type Candle struct {
	Timestamp  time.Time `json:"timestamp"`
	OpenPrice  string    `json:"openPrice"`
	HighPrice  string    `json:"highPrice"`
	LowPrice   string    `json:"lowPrice"`
	ClosePrice string    `json:"closePrice"`
	Volume     string    `json:"volume"`
	Currency   Currency  `json:"currency"`
}

type CandlePage struct {
	Candles    []Candle   `json:"candles"`
	NextBefore *time.Time `json:"nextBefore"`
}

type Session struct {
	StartTime                   time.Time  `json:"startTime"`
	SinglePriceAuctionStartTime *time.Time `json:"singlePriceAuctionStartTime"`
	SinglePriceAuctionEndTime   *time.Time `json:"singlePriceAuctionEndTime"`
	EndTime                     time.Time  `json:"endTime"`
}

type IntegratedHours struct {
	PreMarket     *Session `json:"preMarket"`
	RegularMarket *Session `json:"regularMarket"`
	AfterMarket   *Session `json:"afterMarket"`
}

type KRMarketDay struct {
	Date       string           `json:"date"`
	Integrated *IntegratedHours `json:"integrated"`
}

type KRMarketCalendar struct {
	Today               KRMarketDay `json:"today"`
	PreviousBusinessDay KRMarketDay `json:"previousBusinessDay"`
	NextBusinessDay     KRMarketDay `json:"nextBusinessDay"`
}

type USMarketDay struct {
	Date          string   `json:"date"`
	DayMarket     *Session `json:"dayMarket"`
	PreMarket     *Session `json:"preMarket"`
	RegularMarket *Session `json:"regularMarket"`
	AfterMarket   *Session `json:"afterMarket"`
}

type USMarketCalendar struct {
	Today               USMarketDay `json:"today"`
	PreviousBusinessDay USMarketDay `json:"previousBusinessDay"`
	NextBusinessDay     USMarketDay `json:"nextBusinessDay"`
}

type ListStocksOptions struct {
	Status       StockStatus
	SecurityType SecurityType
	CommonShare  *bool
}

type CandleRequest struct {
	Symbol   string
	Interval string
	Count    int
	Before   *time.Time
	Adjusted bool
}

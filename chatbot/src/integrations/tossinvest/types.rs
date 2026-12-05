use std::cmp::Ordering;
use std::fmt;

use time::OffsetDateTime;

pub(super) trait ProviderCode: Sized {
    fn from_code(code: &str) -> Option<Self>;
}

macro_rules! provider_code {
    ($name:ident { $($variant:ident => $text:literal),+ $(,)? }) => {
        #[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
        pub enum $name {
            $($variant),+
        }

        impl $name {
            pub const ALL: &'static [Self] = &[$(Self::$variant),+];

            pub const fn as_str(self) -> &'static str {
                match self {
                    $(Self::$variant => $text),+
                }
            }

            pub fn parse(code: &str) -> Option<Self> {
                Self::ALL.iter().copied().find(|known| known.as_str() == code)
            }
        }

        impl ProviderCode for $name {
            fn from_code(code: &str) -> Option<Self> {
                Self::parse(code)
            }
        }

        impl fmt::Display for $name {
            fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
                formatter.write_str(self.as_str())
            }
        }
    };
}

provider_code!(Market {
    Kospi => "KOSPI",
    Kosdaq => "KOSDAQ",
    Nyse => "NYSE",
    Nasdaq => "NASDAQ",
    Amex => "AMEX",
    KrEtc => "KR_ETC",
    UsEtc => "US_ETC",
});

provider_code!(StockStatus {
    Scheduled => "SCHEDULED",
    Active => "ACTIVE",
    Delisted => "DELISTED",
});

provider_code!(SecurityType {
    Stock => "STOCK",
    ForeignStock => "FOREIGN_STOCK",
    DepositaryReceipt => "DEPOSITARY_RECEIPT",
    InfrastructureFund => "INFRASTRUCTURE_FUND",
    Reit => "REIT",
    Etf => "ETF",
    ForeignEtf => "FOREIGN_ETF",
    Etn => "ETN",
    StockWarrants => "STOCK_WARRANTS",
});

provider_code!(Currency {
    Krw => "KRW",
    Usd => "USD",
});

impl Market {
    pub const fn is_us(self) -> bool {
        matches!(self, Self::Nyse | Self::Nasdaq | Self::Amex | Self::UsEtc)
    }
}

impl PartialOrd for Market {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        Some(self.cmp(other))
    }
}

impl Ord for Market {
    fn cmp(&self, other: &Self) -> Ordering {
        self.as_str().cmp(other.as_str())
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum Code<T> {
    Known(T),
    Unrecognized(String),
}

impl<T: Copy> Code<T> {
    pub const fn known(&self) -> Option<T> {
        match self {
            Self::Known(value) => Some(*value),
            Self::Unrecognized(_) => None,
        }
    }
}

impl<T: Copy + fmt::Display> fmt::Display for Code<T> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Known(value) => value.fmt(formatter),
            Self::Unrecognized(raw) => formatter.write_str(raw),
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct KoreanMarketDetail {
    pub liquidation_trading: bool,
    pub nxt_supported: bool,
    pub krx_trading_suspended: bool,
    pub nxt_trading_suspended: Option<bool>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct StockInfo {
    pub symbol: String,
    pub name: String,
    pub english_name: String,
    pub isin_code: String,
    pub market: Code<Market>,
    pub security_type: Code<SecurityType>,
    pub is_common_share: bool,
    pub status: Code<StockStatus>,
    pub currency: Code<Currency>,
    pub list_date: Option<String>,
    pub delist_date: Option<String>,
    pub shares_outstanding: String,
    pub leverage_factor: Option<String>,
    pub korean_market_detail: Option<KoreanMarketDetail>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct ListedStock {
    pub symbol: String,
    pub name: String,
    pub security_type: Code<SecurityType>,
    pub is_common_share: bool,
    pub isin_code: String,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Price {
    pub symbol: String,
    pub timestamp: Option<OffsetDateTime>,
    pub last_price: String,
    pub currency: Code<Currency>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Candle {
    pub timestamp: OffsetDateTime,
    pub open_price: String,
    pub high_price: String,
    pub low_price: String,
    pub close_price: String,
    pub volume: String,
    pub currency: Code<Currency>,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct CandlePage {
    pub candles: Vec<Candle>,
    pub next_before: Option<OffsetDateTime>,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct Session {
    pub start: Option<OffsetDateTime>,
    pub auction_start: Option<OffsetDateTime>,
    pub auction_end: Option<OffsetDateTime>,
    pub end: Option<OffsetDateTime>,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct IntegratedHours {
    pub pre: Option<Session>,
    pub regular: Option<Session>,
    pub after: Option<Session>,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct KrMarketDay {
    pub date: String,
    pub integrated: Option<IntegratedHours>,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct KrMarketCalendar {
    pub today: KrMarketDay,
    pub previous_business_day: KrMarketDay,
    pub next_business_day: KrMarketDay,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct UsMarketDay {
    pub date: String,
    pub day_market: Option<Session>,
    pub pre_market: Option<Session>,
    pub regular_market: Option<Session>,
    pub after_market: Option<Session>,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct UsMarketCalendar {
    pub today: UsMarketDay,
    pub previous_business_day: UsMarketDay,
    pub next_business_day: UsMarketDay,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct ListFilter {
    pub status: Option<StockStatus>,
    pub security_type: Option<SecurityType>,
    pub common_share: Option<bool>,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum CandleInterval {
    Minute,
    Day,
}

impl CandleInterval {
    pub const fn as_str(self) -> &'static str {
        match self {
            Self::Minute => "1m",
            Self::Day => "1d",
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct CandleRequest {
    pub symbol: String,
    pub interval: CandleInterval,
    pub count: u16,
    pub before: Option<OffsetDateTime>,
    pub adjusted: bool,
}

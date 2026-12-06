use std::fmt;

use time::OffsetDateTime;

use super::decimal::DecimalError;
use super::market_state::SessionError;
use super::render::RenderError;
use super::resolver::{AmbiguousError, CatalogFailure, ResolveError};
use super::snapshot_model::InvalidSnapshot;
use crate::integrations::tossinvest::{self, ErrorKind};

#[derive(Debug)]
pub enum CandleError {
    Provider(tossinvest::Error),
    CurrencyMismatch,
    Decimal(&'static str, DecimalError),
    NegativeVolume,
    InvalidRange,
    Conflict(OffsetDateTime),
    NotAdvancing,
    PageLimit,
    Insufficient,
}

impl fmt::Display for CandleError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Provider(_) => formatter.write_str("fetch daily candles"),
            Self::CurrencyMismatch => formatter
                .write_str("validate daily candle: candle currency differs from stock currency"),
            Self::Decimal(field, _) => {
                write!(formatter, "validate daily candle: parse candle {field}")
            }
            Self::NegativeVolume => {
                formatter.write_str("validate daily candle: candle volume is negative")
            }
            Self::InvalidRange => {
                formatter.write_str("validate daily candle: candle OHLC relation is invalid")
            }
            Self::Conflict(at) => write!(formatter, "conflicting candle at {at}"),
            Self::NotAdvancing => formatter.write_str("candle pagination did not advance"),
            Self::PageLimit => {
                formatter.write_str("candle pagination limit reached before history completed")
            }
            Self::Insufficient => {
                formatter.write_str("stock data is insufficient: no daily candles")
            }
        }
    }
}

impl std::error::Error for CandleError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Provider(error) => Some(error),
            Self::Decimal(_, error) => Some(error),
            _ => None,
        }
    }
}

#[derive(Debug)]
pub enum SnapshotError {
    Resolve(ResolveError),
    Stock(tossinvest::Error),
    StockMissing,
    Price(tossinvest::Error),
    PriceMissing,
    CurrencyMismatch,
    UnsupportedCurrency(String),
    PriceTimestampMissing,
    Decimal(&'static str, DecimalError),
    NegativeShares,
    Candles(CandleError),
    UnsupportedMarket(String),
    Calendar(tossinvest::Error),
    Session(SessionError),
    Invalid(InvalidSnapshot),
}

impl fmt::Display for SnapshotError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Resolve(_) => formatter.write_str("resolve stock query"),
            Self::Stock(_) => formatter.write_str("load stock details"),
            Self::StockMissing => formatter.write_str("load stock details: stock is not found"),
            Self::Price(_) => formatter.write_str("load current stock price"),
            Self::PriceMissing => {
                formatter.write_str("load current stock price: current price is missing")
            }
            Self::CurrencyMismatch => formatter.write_str("stock and price currencies differ"),
            Self::UnsupportedCurrency(currency) => {
                write!(formatter, "unsupported stock currency {currency:?}")
            }
            Self::PriceTimestampMissing => formatter.write_str("price timestamp is missing"),
            Self::Decimal(field, _) => write!(formatter, "parse {field}"),
            Self::NegativeShares => formatter.write_str("shares outstanding is negative"),
            Self::Candles(_) => formatter.write_str("load stock candle history"),
            Self::UnsupportedMarket(market) => {
                write!(
                    formatter,
                    "load stock market state: unsupported stock market {market:?}"
                )
            }
            Self::Calendar(_) | Self::Session(_) => formatter.write_str("load stock market state"),
            Self::Invalid(_) => formatter.write_str("validate stock snapshot"),
        }
    }
}

impl std::error::Error for SnapshotError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Resolve(error) => Some(error),
            Self::Stock(error) | Self::Price(error) | Self::Calendar(error) => Some(error),
            Self::Decimal(_, error) => Some(error),
            Self::Candles(error) => Some(error),
            Self::Session(error) => Some(error),
            Self::Invalid(error) => Some(error),
            _ => None,
        }
    }
}

impl SnapshotError {
    pub const fn provider_error(&self) -> Option<&tossinvest::Error> {
        match self {
            Self::Stock(error)
            | Self::Price(error)
            | Self::Calendar(error)
            | Self::Candles(CandleError::Provider(error)) => Some(error),
            _ => None,
        }
    }
}

#[derive(Debug)]
pub enum GenerateError {
    Snapshot(SnapshotError),
    Render(RenderError),
    RenderTask(tokio::task::JoinError),
}

impl fmt::Display for GenerateError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Snapshot(_) => formatter.write_str("build stock snapshot"),
            Self::Render(_) | Self::RenderTask(_) => formatter.write_str("render stock cards"),
        }
    }
}

impl std::error::Error for GenerateError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Snapshot(error) => Some(error),
            Self::Render(error) => Some(error),
            Self::RenderTask(error) => Some(error),
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Failure<'a> {
    NotFound,
    InsufficientData,
    Ambiguous(&'a AmbiguousError),
    AccessBlocked,
    RateLimited,
    Provider(ErrorKind),
    Unavailable,
}

impl Failure<'_> {
    pub const fn class(self) -> &'static str {
        match self {
            Self::NotFound => "not_found",
            Self::InsufficientData => "insufficient_data",
            Self::Ambiguous(_) => "ambiguous",
            Self::AccessBlocked => "ip_forbidden",
            Self::RateLimited => "rate_limited",
            Self::Provider(ErrorKind::BadRequest) => "provider_bad_request",
            Self::Provider(ErrorKind::Unauthorized) => "provider_unauthorized",
            Self::Provider(ErrorKind::NotFound) => "provider_not_found",
            Self::Provider(_) => "provider_provider_error",
            Self::Unavailable => "provider_unavailable",
        }
    }

    pub const fn message_key(self) -> &'static str {
        match self {
            Self::NotFound => "bot.stock.not_found",
            Self::InsufficientData => "bot.stock.insufficient_data",
            Self::Ambiguous(_) => "bot.stock.ambiguous",
            Self::AccessBlocked => "bot.stock.ip_forbidden",
            Self::RateLimited => "bot.stock.rate_limited",
            Self::Provider(_) | Self::Unavailable => "bot.stock.unavailable",
        }
    }
}

impl GenerateError {
    pub fn failure(&self) -> Failure<'_> {
        let Self::Snapshot(snapshot) = self else {
            return Failure::Unavailable;
        };
        match snapshot {
            SnapshotError::Resolve(ResolveError::NotFound) | SnapshotError::StockMissing => {
                Failure::NotFound
            }
            SnapshotError::Candles(CandleError::Insufficient) => Failure::InsufficientData,
            SnapshotError::Resolve(ResolveError::Ambiguous(ambiguous)) => {
                Failure::Ambiguous(ambiguous)
            }
            SnapshotError::Resolve(ResolveError::Catalog(catalog)) => match &catalog.failure {
                CatalogFailure::Provider(error) => provider_failure(error),
                CatalogFailure::TooLarge | CatalogFailure::Build(_) => Failure::Unavailable,
            },
            other => other
                .provider_error()
                .map_or(Failure::Unavailable, provider_failure),
        }
    }
}

fn provider_failure(error: &tossinvest::Error) -> Failure<'static> {
    if error.throttled().is_some() {
        return Failure::RateLimited;
    }
    match error.api_error().map(|api| api.kind) {
        Some(ErrorKind::Forbidden) => Failure::AccessBlocked,
        Some(ErrorKind::RateLimited) => Failure::RateLimited,
        Some(kind) => Failure::Provider(kind),
        None => Failure::Unavailable,
    }
}

use std::fmt;
use std::time::{Duration, SystemTime, UNIX_EPOCH};

use crate::session::memoryv2::memtypes::Timestamp;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Since {
    instant: Timestamp,
    system: SystemTime,
}

impl Since {
    pub fn parse(text: &str) -> Option<Self> {
        let instant = Timestamp::parse(text).ok()?;
        let system = unix_seconds(instant.unix_seconds())?
            .checked_add(Duration::from_nanos(fraction_nanos(text)))?;
        Some(Self { instant, system })
    }

    pub const fn timestamp(self) -> Timestamp {
        self.instant
    }

    pub const fn system_time(self) -> SystemTime {
        self.system
    }

    pub fn includes(self, created_at: Timestamp) -> bool {
        created_at >= self.instant
    }

    pub fn utc_text(self) -> String {
        utc_seconds(self.instant.unix_seconds())
    }
}

pub(super) fn unix_seconds(seconds: i64) -> Option<SystemTime> {
    let whole = Duration::from_secs(seconds.unsigned_abs());
    if seconds < 0 {
        UNIX_EPOCH.checked_sub(whole)
    } else {
        UNIX_EPOCH.checked_add(whole)
    }
}

pub(super) fn system_seconds(time: SystemTime) -> i64 {
    match time.duration_since(UNIX_EPOCH) {
        Ok(after) => i64::try_from(after.as_secs()).unwrap_or(i64::MAX),
        Err(before) => {
            let before = before.duration();
            let whole = i64::try_from(before.as_secs()).unwrap_or(i64::MAX);
            if before.subsec_nanos() == 0 {
                -whole
            } else {
                -whole - 1
            }
        }
    }
}

pub(super) fn utc_seconds(seconds: i64) -> String {
    let (days, clock) = (seconds.div_euclid(86_400), seconds.rem_euclid(86_400));
    let shifted = days + 719_468;
    let era = shifted.div_euclid(146_097);
    let day_of_era = shifted.rem_euclid(146_097);
    let year_of_era =
        (day_of_era - day_of_era / 1460 + day_of_era / 36_524 - day_of_era / 146_096) / 365;
    let day_of_year = day_of_era - (365 * year_of_era + year_of_era / 4 - year_of_era / 100);
    let month_index = (5 * day_of_year + 2) / 153;
    let day = day_of_year - (153 * month_index + 2) / 5 + 1;
    let month = if month_index < 10 {
        month_index + 3
    } else {
        month_index - 9
    };
    let year = year_of_era + era * 400 + i64::from(month <= 2);
    let sign = if year < 0 { "-" } else { "" };
    format!(
        "{sign}{:04}-{month:02}-{day:02}T{:02}:{:02}:{:02}Z",
        year.unsigned_abs(),
        clock / 3600,
        clock / 60 % 60,
        clock % 60
    )
}

fn fraction_nanos(text: &str) -> u64 {
    let Some(fraction) = text.get(19..).and_then(|rest| rest.strip_prefix('.')) else {
        return 0;
    };
    fraction
        .bytes()
        .take_while(u8::is_ascii_digit)
        .chain(std::iter::repeat(b'0'))
        .take(9)
        .fold(0, |nanos, digit| nanos * 10 + u64::from(digit - b'0'))
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum PagingError {
    Limit,
    Offset,
    Since,
}

impl PagingError {
    pub const fn reason(self) -> &'static str {
        match self {
            Self::Limit => "limit must be a positive integer",
            Self::Offset => "offset must be a non-negative integer",
            Self::Since => "since must be RFC3339",
        }
    }

    pub const fn query_context(self) -> &'static str {
        match self {
            Self::Limit => "parse limit query",
            Self::Offset => "parse offset query",
            Self::Since => "parse since query",
        }
    }
}

impl fmt::Display for PagingError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(self.reason())
    }
}

impl std::error::Error for PagingError {}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Paging {
    pub limit: usize,
    pub offset: usize,
    pub since: Option<Since>,
}

impl Paging {
    pub fn parse<'a>(
        lookup: impl Fn(&str) -> Option<&'a str>,
        default_limit: usize,
        max_limit: usize,
    ) -> Result<Self, PagingError> {
        let field = |key: &str| lookup(key).map(str::trim).filter(|raw| !raw.is_empty());
        let limit = match field("limit") {
            None => default_limit,
            Some(raw) => integer(raw)
                .filter(|value| *value > 0)
                .map(|value| usize::try_from(value).map_or(max_limit, |value| value.min(max_limit)))
                .ok_or(PagingError::Limit)?,
        };
        let offset = match field("offset") {
            None => 0,
            Some(raw) => integer(raw)
                .and_then(|value| usize::try_from(value).ok())
                .ok_or(PagingError::Offset)?,
        };
        let since = match field("since") {
            None => None,
            Some(raw) => Some(Since::parse(raw).ok_or(PagingError::Since)?),
        };
        Ok(Self {
            limit,
            offset,
            since: since.filter(|since| !since.instant.is_zero()),
        })
    }

    pub fn window<T>(&self, items: &[T]) -> std::ops::Range<usize> {
        let start = self.offset.min(items.len());
        start..items.len().min(start.saturating_add(self.limit))
    }
}

fn integer(raw: &str) -> Option<i64> {
    raw.parse::<i64>().ok()
}

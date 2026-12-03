use std::fmt::{self, Write as _};
use std::time::SystemTime;

use serde::de::{self, Visitor};
use serde::{Deserialize, Deserializer, Serialize, Serializer};
use time::{Date, Month, OffsetDateTime, PrimitiveDateTime, Time, UtcOffset};

const NANOS_PER_MILLI: u32 = 1_000_000;
const ZERO_DATE: Date = match Date::from_calendar_date(1, Month::January, 1) {
    Ok(date) => date,
    Err(_) => panic!("zero date is valid"),
};
const ZERO: OffsetDateTime = PrimitiveDateTime::new(ZERO_DATE, Time::MIDNIGHT).assume_utc();

#[derive(Clone, Copy, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
pub struct Timestamp(OffsetDateTime);

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum TimestampError {
    YearOutOfRange,
    OffsetOutOfRange,
    Syntax,
}

impl fmt::Display for TimestampError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::YearOutOfRange => "year outside of range [0,9999]",
            Self::OffsetOutOfRange => "timezone hour outside of range [0,23]",
            Self::Syntax => "timestamp is not RFC 3339",
        })
    }
}

impl std::error::Error for TimestampError {}

impl Default for Timestamp {
    fn default() -> Self {
        Self(ZERO)
    }
}

impl From<SystemTime> for Timestamp {
    fn from(time: SystemTime) -> Self {
        Self(OffsetDateTime::from(time))
    }
}

impl Timestamp {
    pub fn is_zero(self) -> bool {
        self.0 == ZERO
    }

    #[must_use]
    pub fn truncate_millis(self) -> Self {
        let nanos = self.0.nanosecond();
        self.0
            .replace_nanosecond(nanos - nanos % NANOS_PER_MILLI)
            .map_or(self, Self)
    }

    #[must_use]
    pub fn truncate_seconds(self) -> Self {
        self.0.replace_nanosecond(0).map_or(self, Self)
    }

    pub const fn unix_seconds(self) -> i64 {
        self.0.unix_timestamp()
    }

    pub const fn unix_millis(self) -> i64 {
        self.0.unix_timestamp() * 1000 + (self.0.nanosecond() / NANOS_PER_MILLI) as i64
    }

    pub fn from_unix_millis(millis: i64) -> Option<Self> {
        OffsetDateTime::from_unix_timestamp_nanos(i128::from(millis) * i128::from(NANOS_PER_MILLI))
            .ok()
            .map(Self)
    }

    pub fn from_unix_seconds(seconds: i64) -> Option<Self> {
        OffsetDateTime::from_unix_timestamp(seconds).ok().map(Self)
    }

    pub fn format(self) -> Result<String, TimestampError> {
        let value = self.0;
        if !(0..=9999).contains(&value.year()) {
            return Err(TimestampError::YearOutOfRange);
        }
        let mut text = String::with_capacity(35);
        let _ = write!(
            text,
            "{:04}-{:02}-{:02}T{:02}:{:02}:{:02}",
            value.year(),
            u8::from(value.month()),
            value.day(),
            value.hour(),
            value.minute(),
            value.second()
        );
        push_fraction(&mut text, value.nanosecond());
        push_offset(&mut text, value.offset())?;
        Ok(text)
    }

    pub fn parse(text: &str) -> Result<Self, TimestampError> {
        let bytes = text.as_bytes();
        if bytes.len() < 19 || !layout_matches(bytes) {
            return Err(TimestampError::Syntax);
        }
        let date = Date::from_calendar_date(
            i32::from(number(&bytes[0..4])?),
            Month::try_from(
                u8::try_from(number(&bytes[5..7])?).map_err(|_| TimestampError::Syntax)?,
            )
            .map_err(|_| TimestampError::Syntax)?,
            two_digits(&bytes[8..10])?,
        )
        .map_err(|_| TimestampError::Syntax)?;
        let (nanos, rest) = fraction(&bytes[19..]);
        let time = Time::from_hms_nano(
            two_digits(&bytes[11..13])?,
            two_digits(&bytes[14..16])?,
            two_digits(&bytes[17..19])?,
            nanos,
        )
        .map_err(|_| TimestampError::Syntax)?;
        Ok(Self(
            PrimitiveDateTime::new(date, time).assume_offset(offset(rest)?),
        ))
    }
}

const fn layout_matches(bytes: &[u8]) -> bool {
    bytes[4] == b'-'
        && bytes[7] == b'-'
        && bytes[10] == b'T'
        && bytes[13] == b':'
        && bytes[16] == b':'
}

fn number(digits: &[u8]) -> Result<u16, TimestampError> {
    digits.iter().try_fold(0_u16, |total, &byte| {
        if byte.is_ascii_digit() {
            Ok(total * 10 + u16::from(byte - b'0'))
        } else {
            Err(TimestampError::Syntax)
        }
    })
}

fn two_digits(digits: &[u8]) -> Result<u8, TimestampError> {
    u8::try_from(number(digits)?).map_err(|_| TimestampError::Syntax)
}

fn fraction(bytes: &[u8]) -> (u32, &[u8]) {
    if bytes.len() < 2 || bytes[0] != b'.' || !bytes[1].is_ascii_digit() {
        return (0, bytes);
    }
    let digits = bytes[1..]
        .iter()
        .take_while(|byte| byte.is_ascii_digit())
        .count();
    let mut nanos = 0_u32;
    for position in 0..9 {
        let digit = bytes
            .get(1 + position)
            .filter(|_| position < digits)
            .map_or(0, |byte| byte - b'0');
        nanos = nanos * 10 + u32::from(digit);
    }
    (nanos, &bytes[1 + digits..])
}

fn offset(rest: &[u8]) -> Result<UtcOffset, TimestampError> {
    if rest == b"Z" {
        return Ok(UtcOffset::UTC);
    }
    if rest.len() != 6 || !matches!(rest[0], b'+' | b'-') || rest[3] != b':' {
        return Err(TimestampError::Syntax);
    }
    let hours = two_digits(&rest[1..3])?;
    let minutes = two_digits(&rest[4..6])?;
    if hours > 23 || minutes > 59 {
        return Err(TimestampError::Syntax);
    }
    let seconds = (i32::from(hours) * 60 + i32::from(minutes)) * 60;
    let signed = if rest[0] == b'-' { -seconds } else { seconds };
    UtcOffset::from_whole_seconds(signed).map_err(|_| TimestampError::Syntax)
}

fn push_fraction(text: &mut String, nanos: u32) {
    if nanos == 0 {
        return;
    }
    let digits = format!("{nanos:09}");
    text.push('.');
    text.push_str(digits.trim_end_matches('0'));
}

fn push_offset(text: &mut String, offset: UtcOffset) -> Result<(), TimestampError> {
    let seconds = offset.whole_seconds();
    if seconds == 0 {
        text.push('Z');
        return Ok(());
    }
    let minutes = seconds.unsigned_abs() / 60;
    if minutes / 60 >= 24 {
        return Err(TimestampError::OffsetOutOfRange);
    }
    let sign = if seconds < 0 { '-' } else { '+' };
    let _ = write!(text, "{sign}{:02}:{:02}", minutes / 60, minutes % 60);
    Ok(())
}

impl Serialize for Timestamp {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        let text = self.format().map_err(serde::ser::Error::custom)?;
        serializer.serialize_str(&text)
    }
}

impl<'de> Deserialize<'de> for Timestamp {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        deserializer.deserialize_str(TimestampVisitor)
    }
}

struct TimestampVisitor;

impl Visitor<'_> for TimestampVisitor {
    type Value = Timestamp;

    fn expecting(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("an RFC 3339 timestamp")
    }

    fn visit_str<E: de::Error>(self, text: &str) -> Result<Self::Value, E> {
        Timestamp::parse(text).map_err(E::custom)
    }
}

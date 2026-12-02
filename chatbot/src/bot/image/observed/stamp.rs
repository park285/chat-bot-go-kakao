use time::{Date, Month, OffsetDateTime, PrimitiveDateTime, Time};

const DATE_TIME_LEN: usize = 19;
const NANOS_DIGITS: usize = 9;
const NANOS_PER_SECOND: i128 = 1_000_000_000;

fn digits(bytes: &[u8]) -> Option<u32> {
    bytes.iter().try_fold(0_u32, |value, byte| {
        byte.is_ascii_digit()
            .then(|| value * 10 + u32::from(byte - b'0'))
    })
}

fn small(bytes: &[u8]) -> Option<u8> {
    digits(bytes).and_then(|value| u8::try_from(value).ok())
}

type Fraction<'a> = (u32, &'a [u8]);

fn fraction(rest: &[u8]) -> Option<Fraction<'_>> {
    let Some(after) = rest.strip_prefix(b".") else {
        return Some((0, rest));
    };
    let count = after
        .iter()
        .take_while(|byte| byte.is_ascii_digit())
        .count();
    let kept = after
        .get(..count.min(NANOS_DIGITS))
        .filter(|kept| !kept.is_empty())?;
    let scale = 10_u32.pow(u32::try_from(NANOS_DIGITS - kept.len()).ok()?);
    Some((digits(kept)? * scale, &after[count..]))
}

fn zone_seconds(zone: &[u8]) -> Option<i128> {
    let [sign @ (b'+' | b'-'), hour @ .., b':', m1, m2] = zone else {
        return (zone == b"Z").then_some(0);
    };
    let hours = digits(hour).filter(|hours| hour.len() == 2 && *hours < 24)?;
    let minutes = digits(&[*m1, *m2]).filter(|minutes| *minutes < 60)?;
    let seconds = i128::from(hours * 3600 + minutes * 60);
    Some(if *sign == b'-' { -seconds } else { seconds })
}

fn local(head: &[u8]) -> Option<PrimitiveDateTime> {
    let separated = head[4] == b'-'
        && head[7] == b'-'
        && head[10] == b'T'
        && head[13] == b':'
        && head[16] == b':';
    let year = i32::try_from(digits(&head[..4]).filter(|_| separated)?).ok()?;
    let month = Month::try_from(small(&head[5..7])?).ok()?;
    let date = Date::from_calendar_date(year, month, small(&head[8..10])?).ok()?;
    let clock = Time::from_hms(
        small(&head[11..13])?,
        small(&head[14..16])?,
        small(&head[17..19])?,
    )
    .ok()?;
    Some(PrimitiveDateTime::new(date, clock))
}

pub fn parse(text: &str) -> Option<OffsetDateTime> {
    let (head, rest) = text.as_bytes().split_at_checked(DATE_TIME_LEN)?;
    let local = local(head)?;
    let (nanos, zone) = fraction(rest)?;
    let offset = zone_seconds(zone)?;
    let instant =
        local.assume_utc().unix_timestamp_nanos() + i128::from(nanos) - offset * NANOS_PER_SECOND;
    OffsetDateTime::from_unix_timestamp_nanos(instant).ok()
}

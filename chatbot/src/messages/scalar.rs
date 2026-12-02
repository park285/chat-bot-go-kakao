#[derive(Clone, Copy, Debug, PartialEq)]
pub(super) enum Scalar {
    Null,
    Bool(bool),
    Int(i64),
    Uint(u64),
    Float(f64),
    Timestamp(Timestamp),
    Merge,
    Str,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub(super) struct Timestamp {
    date: [u32; 3],
    clock: [u32; 3],
    nanos: u32,
    offset: Option<i32>,
}

impl Scalar {
    pub(super) const fn go_type(self) -> &'static str {
        match self {
            Self::Null => "<nil>",
            Self::Bool(_) => "bool",
            Self::Int(_) => "int",
            Self::Uint(_) => "uint64",
            Self::Float(_) => "float64",
            Self::Timestamp(_) => "time.Time",
            Self::Merge | Self::Str => "string",
        }
    }
}

pub(super) fn resolve_plain(text: &str) -> Scalar {
    if let Some(known) = known_scalar(text) {
        return known;
    }
    match text.as_bytes().first() {
        Some(b'.') => go_float(text).map_or(Scalar::Str, Scalar::Float),
        Some(b'0'..=b'9' | b'+' | b'-') => numeric(text),
        _ => Scalar::Str,
    }
}

fn known_scalar(text: &str) -> Option<Scalar> {
    Some(match text {
        "true" | "True" | "TRUE" => Scalar::Bool(true),
        "false" | "False" | "FALSE" => Scalar::Bool(false),
        "" | "~" | "null" | "Null" | "NULL" => Scalar::Null,
        ".nan" | ".NaN" | ".NAN" => Scalar::Float(f64::NAN),
        ".inf" | ".Inf" | ".INF" | "+.inf" | "+.Inf" | "+.INF" => Scalar::Float(f64::INFINITY),
        "-.inf" | "-.Inf" | "-.INF" => Scalar::Float(f64::NEG_INFINITY),
        "-0" | "-0.0" => Scalar::Float(-0.0),
        "<<" => Scalar::Merge,
        _ => return None,
    })
}

fn numeric(text: &str) -> Scalar {
    if let Some(timestamp) = parse_timestamp(text) {
        return Scalar::Timestamp(timestamp);
    }
    let plain = text.replace('_', "");
    if let Some(int) = parse_int(&plain) {
        return Scalar::Int(int);
    }
    if let Some(uint) = parse_uint(plain.strip_prefix('+').unwrap_or(&plain)) {
        return Scalar::Uint(uint);
    }
    if yaml_style_float(&plain)
        && let Some(float) = finite(&plain)
    {
        return Scalar::Float(float);
    }
    Scalar::Str
}

fn parse_int(text: &str) -> Option<i64> {
    match text.as_bytes().first()? {
        b'-' => {
            let magnitude = parse_uint(&text[1..])?;
            0_i64.checked_sub_unsigned(magnitude)
        }
        b'+' => i64::try_from(parse_uint(&text[1..])?).ok(),
        _ => i64::try_from(parse_uint(text)?).ok(),
    }
}

fn parse_uint(text: &str) -> Option<u64> {
    let bytes = text.as_bytes();
    let (radix, digits) = match bytes {
        [] => return None,
        [b'0', prefix, _, ..] if prefix.eq_ignore_ascii_case(&b'b') => (2, &bytes[2..]),
        [b'0', prefix, _, ..] if prefix.eq_ignore_ascii_case(&b'o') => (8, &bytes[2..]),
        [b'0', prefix, _, ..] if prefix.eq_ignore_ascii_case(&b'x') => (16, &bytes[2..]),
        [b'0', rest @ ..] => (8, rest),
        _ => (10, bytes),
    };
    digits.iter().try_fold(0_u64, |value, byte| {
        let digit = char::from(*byte)
            .to_digit(36)
            .filter(|digit| *digit < radix)?;
        value
            .checked_mul(u64::from(radix))?
            .checked_add(u64::from(digit))
    })
}

fn yaml_style_float(text: &str) -> bool {
    let unsigned = text.strip_prefix(['+', '-']).unwrap_or(text);
    let (mantissa, exponent) = match unsigned.find(['e', 'E']) {
        Some(index) => (&unsigned[..index], Some(&unsigned[index + 1..])),
        None => (unsigned, None),
    };
    let mantissa_ok = match mantissa.split_once('.') {
        Some(("", fraction)) => all_digits(fraction) && !fraction.is_empty(),
        Some((whole, fraction)) => all_digits(whole) && !whole.is_empty() && all_digits(fraction),
        None => all_digits(mantissa) && !mantissa.is_empty(),
    };
    mantissa_ok
        && exponent.is_none_or(|exponent| {
            let digits = exponent.strip_prefix(['+', '-']).unwrap_or(exponent);
            !digits.is_empty() && all_digits(digits)
        })
}

fn go_float(text: &str) -> Option<f64> {
    if !text.contains('_') {
        return finite(text);
    }
    underscores_ok(text)
        .then(|| finite(&text.replace('_', "")))
        .flatten()
}

fn underscores_ok(text: &str) -> bool {
    let mut previous = b'^';
    for byte in text.bytes() {
        previous = match byte {
            b'0'..=b'9' => b'0',
            b'_' if previous == b'0' => b'_',
            b'_' => return false,
            _ if previous == b'_' => return false,
            _ => b'!',
        };
    }
    previous != b'_'
}

fn finite(text: &str) -> Option<f64> {
    text.parse::<f64>().ok().filter(|float| float.is_finite())
}

fn all_digits(text: &str) -> bool {
    text.bytes().all(|byte| byte.is_ascii_digit())
}

fn parse_timestamp(text: &str) -> Option<Timestamp> {
    let bytes = text.as_bytes();
    if bytes.len() < 5 || !bytes[..4].iter().all(u8::is_ascii_digit) || bytes[4] != b'-' {
        return None;
    }
    let mut cursor = Cursor { rest: &bytes[5..] };
    let year = digits_value(&bytes[..4]);
    let month = cursor.number()?;
    cursor.literal(b'-')?;
    let day = cursor.number()?;
    let mut timestamp = Timestamp {
        date: [year, month, day],
        clock: [0; 3],
        nanos: 0,
        offset: None,
    };
    if let Some((&separator, rest)) = cursor.rest.split_first() {
        let spaces = if separator == b' ' {
            rest.iter().take_while(|byte| **byte == b' ').count()
        } else {
            0
        };
        cursor.rest = &rest[spaces..];
        cursor.clock(&mut timestamp)?;
        match separator {
            b'T' | b't' => cursor.zone(&mut timestamp)?,
            b' ' => {}
            _ => return None,
        }
    }
    let valid = cursor.rest.is_empty()
        && (1..=12).contains(&month)
        && (1..=days_in(year, month)).contains(&day)
        && timestamp.clock[0] < 24
        && timestamp.clock[1] < 60
        && timestamp.clock[2] < 60;
    valid.then_some(timestamp)
}

struct Cursor<'a> {
    rest: &'a [u8],
}

impl Cursor<'_> {
    fn number(&mut self) -> Option<u32> {
        let width = match self.rest {
            [first, second, ..] if first.is_ascii_digit() && second.is_ascii_digit() => 2,
            [first, ..] if first.is_ascii_digit() => 1,
            _ => return None,
        };
        let value = digits_value(&self.rest[..width]);
        self.rest = &self.rest[width..];
        Some(value)
    }

    fn literal(&mut self, expected: u8) -> Option<()> {
        let (first, rest) = self.rest.split_first()?;
        (*first == expected).then(|| self.rest = rest)
    }

    fn clock(&mut self, timestamp: &mut Timestamp) -> Option<()> {
        timestamp.clock[0] = self.number()?;
        self.literal(b':')?;
        timestamp.clock[1] = self.number()?;
        self.literal(b':')?;
        timestamp.clock[2] = self.number()?;
        if let [b'.' | b',', digit, ..] = self.rest
            && digit.is_ascii_digit()
        {
            let count = self.rest[1..]
                .iter()
                .take_while(|byte| byte.is_ascii_digit())
                .count();
            let kept = &self.rest[1..=count.min(9)];
            let scale = 10_u32.pow(9 - u32::try_from(kept.len()).ok()?);
            timestamp.nanos = digits_value(kept) * scale;
            self.rest = &self.rest[1 + count..];
        }
        Some(())
    }

    fn zone(&mut self, timestamp: &mut Timestamp) -> Option<()> {
        if let Some(rest) = self.rest.strip_prefix(b"Z") {
            self.rest = rest;
            return Some(());
        }
        let [sign, h1, h2, b':', m1, m2, rest @ ..] = self.rest else {
            return None;
        };
        if ![h1, h2, m1, m2].iter().all(|byte| byte.is_ascii_digit()) {
            return None;
        }
        let hours = i32::try_from(digits_value(&[*h1, *h2])).ok()?;
        let minutes = i32::try_from(digits_value(&[*m1, *m2])).ok()?;
        if hours > 24 || minutes > 60 {
            return None;
        }
        let offset = (hours * 60 + minutes) * 60;
        let offset = match sign {
            b'+' => offset,
            b'-' => -offset,
            _ => return None,
        };
        self.rest = rest;
        timestamp.offset = Some(offset);
        Some(())
    }
}

fn digits_value(digits: &[u8]) -> u32 {
    digits
        .iter()
        .fold(0, |value, digit| value * 10 + u32::from(digit - b'0'))
}

const fn days_in(year: u32, month: u32) -> u32 {
    match month {
        2 if year.is_multiple_of(4) && (!year.is_multiple_of(100) || year.is_multiple_of(400)) => {
            29
        }
        2 => 28,
        4 | 6 | 9 | 11 => 30,
        _ => 31,
    }
}

pub(super) fn render_key(scalar: Scalar, raw: &str) -> String {
    match scalar {
        Scalar::Null => "<nil>".to_owned(),
        Scalar::Bool(value) => value.to_string(),
        Scalar::Int(value) => value.to_string(),
        Scalar::Uint(value) => value.to_string(),
        Scalar::Float(value) => go_float_text(value),
        Scalar::Timestamp(value) => timestamp_text(value),
        Scalar::Merge | Scalar::Str => raw.to_owned(),
    }
}

fn go_float_text(value: f64) -> String {
    if value.is_nan() {
        return "NaN".to_owned();
    }
    if value.is_infinite() {
        return if value > 0.0 { "+Inf" } else { "-Inf" }.to_owned();
    }
    if value == 0.0 {
        return if value.is_sign_negative() { "-0" } else { "0" }.to_owned();
    }
    let scientific = format!("{:e}", value.abs());
    let (mantissa, exponent) = scientific.split_once('e').unwrap_or((&scientific, "0"));
    let exponent: i32 = exponent.parse().unwrap_or(0);
    let digits: String = mantissa.chars().filter(char::is_ascii_digit).collect();
    let sign = if value < 0.0 { "-" } else { "" };
    if !(-4..6).contains(&exponent) {
        let (lead, tail) = digits.split_at(1);
        let point = if tail.is_empty() { "" } else { "." };
        let exponent_sign = if exponent < 0 { '-' } else { '+' };
        return format!(
            "{sign}{lead}{point}{tail}e{exponent_sign}{:02}",
            exponent.abs()
        );
    }
    format!("{sign}{}", fixed_digits(&digits, exponent))
}

fn fixed_digits(digits: &str, exponent: i32) -> String {
    let point = exponent + 1;
    if point <= 0 {
        let zeros = "0".repeat(usize::try_from(-point).unwrap_or(0));
        return format!("0.{zeros}{digits}");
    }
    let point = usize::try_from(point).unwrap_or(0);
    if point >= digits.len() {
        return format!("{digits}{}", "0".repeat(point - digits.len()));
    }
    format!("{}.{}", &digits[..point], &digits[point..])
}

fn timestamp_text(value: Timestamp) -> String {
    let [year, month, day] = value.date;
    let [hour, minute, second] = value.clock;
    let fraction = if value.nanos == 0 {
        String::new()
    } else {
        let digits = format!("{:09}", value.nanos);
        format!(".{}", digits.trim_end_matches('0'))
    };
    let zone = match value.offset {
        None => "+0000 UTC".to_owned(),
        Some(offset) => {
            let sign = if offset < 0 { '-' } else { '+' };
            let minutes = offset.abs() / 60;
            let numeric = format!("{sign}{:02}{:02}", minutes / 60, minutes % 60);
            format!("{numeric} {numeric}")
        }
    };
    format!("{year:04}-{month:02}-{day:02} {hour:02}:{minute:02}:{second:02}{fraction} {zone}")
}

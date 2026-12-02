pub(super) fn header(out: &mut String, name: &str, help: &str, kind: &str) {
    for part in [
        "# HELP ",
        name,
        " ",
        &escape(help, false),
        "\n# TYPE ",
        name,
        " ",
        kind,
        "\n",
    ] {
        out.push_str(part);
    }
}

pub(super) fn sample(out: &mut String, name: &str, label: Option<(&str, &str)>, value: &str) {
    out.push_str(name);
    if let Some((label, label_value)) = label {
        for part in ["{", label, "=\"", &escape(label_value, true), "\"}"] {
            out.push_str(part);
        }
    }
    for part in [" ", value, "\n"] {
        out.push_str(part);
    }
}

pub(super) fn counter(out: &mut String, name: &str, help: &str, value: u64) {
    header(out, name, help, "counter");
    sample(out, name, None, &value.to_string());
}

pub(super) fn gauge(out: &mut String, name: &str, help: &str, value: &str) {
    header(out, name, help, "gauge");
    sample(out, name, None, value);
}

fn escape(text: &str, quotes: bool) -> String {
    let mut escaped = String::with_capacity(text.len());
    for character in text.chars() {
        match character {
            '\\' => escaped.push_str("\\\\"),
            '\n' => escaped.push_str("\\n"),
            '"' if quotes => escaped.push_str("\\\""),
            other => escaped.push(other),
        }
    }
    escaped
}

pub fn format_float(value: f64) -> String {
    if value.is_nan() {
        return "NaN".to_owned();
    }
    if value.is_infinite() {
        return if value > 0.0 { "+Inf" } else { "-Inf" }.to_owned();
    }
    let scientific = nearest_shortest(value);
    let (sign, unsigned) = scientific
        .strip_prefix('-')
        .map_or(("", scientific.as_str()), |rest| ("-", rest));
    let (mantissa, exponent) = unsigned.split_once('e').unwrap_or((unsigned, "0"));
    let exponent = exponent.parse::<i32>().unwrap_or_default();
    let digits: String = mantissa.chars().filter(char::is_ascii_digit).collect();
    if !(-4..6).contains(&exponent) {
        return exponential(sign, &digits, exponent);
    }
    let point = exponent + 1;
    let width = usize::try_from(point.unsigned_abs()).unwrap_or_default();
    if point <= 0 {
        format!("{sign}0.{}{digits}", "0".repeat(width))
    } else if width >= digits.len() {
        format!("{sign}{digits}{}", "0".repeat(width - digits.len()))
    } else {
        format!("{sign}{}.{}", &digits[..width], &digits[width..])
    }
}

fn nearest_shortest(value: f64) -> String {
    let shortest = format!("{value:e}");
    let width = shortest.split('e').next().map_or(0, |mantissa| {
        mantissa.chars().filter(char::is_ascii_digit).count()
    });
    let nearest = format!("{value:.*e}", width.saturating_sub(1));
    if nearest
        .parse::<f64>()
        .is_ok_and(|parsed| parsed.to_bits() == value.to_bits())
    {
        nearest
    } else {
        shortest
    }
}

fn exponential(sign: &str, digits: &str, exponent: i32) -> String {
    let (head, tail) = digits.split_at(1);
    let fraction = if tail.is_empty() {
        String::new()
    } else {
        format!(".{tail}")
    };
    let exponent_sign = if exponent < 0 { '-' } else { '+' };
    format!(
        "{sign}{head}{fraction}e{exponent_sign}{:02}",
        exponent.unsigned_abs()
    )
}

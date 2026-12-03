use std::fmt::Write as _;

use serde_json::{Map, Value};

#[cfg(test)]
mod tests;

pub fn float_json(value: f64) -> String {
    let Some(decimal) = Decimal::shortest(value) else {
        return format!("{value}");
    };
    if (1e-6..1e21).contains(&value.abs()) {
        decimal.fixed()
    } else {
        decimal.exponent(false)
    }
}

pub fn float_verb(value: f64) -> String {
    let Some(decimal) = Decimal::shortest(value) else {
        return format!("{value}");
    };
    if (-4..6).contains(&(decimal.point - 1)) {
        decimal.fixed()
    } else {
        decimal.exponent(true)
    }
}

struct Decimal {
    negative: bool,
    digits: String,
    point: i32,
}

impl Decimal {
    fn shortest(value: f64) -> Option<Self> {
        if value == 0.0 || !value.is_finite() {
            return None;
        }
        let text = serde_json::to_string(&value).ok()?;
        let (negative, unsigned) = text
            .strip_prefix('-')
            .map_or((false, text.as_str()), |rest| (true, rest));
        let (mantissa, power) = match unsigned.split_once(['e', 'E']) {
            Some((mantissa, power)) => (mantissa, power.parse::<i32>().ok()?),
            None => (unsigned, 0),
        };
        let (whole, fraction) = mantissa.split_once('.').unwrap_or((mantissa, ""));
        let joined = format!("{whole}{fraction}");
        let significant = joined.trim_start_matches('0');
        let skipped = i32::try_from(joined.len() - significant.len()).ok()?;
        let point = i32::try_from(whole.len()).ok()? - skipped + power;
        let digits = significant.trim_end_matches('0').to_owned();
        (!digits.is_empty()).then_some(Self {
            negative,
            digits,
            point,
        })
    }

    const fn sign(&self) -> &'static str {
        if self.negative { "-" } else { "" }
    }

    fn fixed(&self) -> String {
        let count = i32::try_from(self.digits.len()).unwrap_or(i32::MAX);
        let zeros = |count: i32| "0".repeat(usize::try_from(count).unwrap_or_default());
        let sign = self.sign();
        let digits = &self.digits;
        if self.point <= 0 {
            format!("{sign}0.{}{digits}", zeros(-self.point))
        } else if self.point >= count {
            format!("{sign}{digits}{}", zeros(self.point - count))
        } else {
            let (whole, fraction) =
                digits.split_at(usize::try_from(self.point).unwrap_or_default());
            format!("{sign}{whole}.{fraction}")
        }
    }

    fn exponent(&self, pad: bool) -> String {
        let (first, rest) = self.digits.split_at(1);
        let dot = if rest.is_empty() { "" } else { "." };
        let power = self.point - 1;
        let sign = if power < 0 { '-' } else { '+' };
        let magnitude = power.unsigned_abs();
        if pad || sign == '+' {
            format!("{}{first}{dot}{rest}e{sign}{magnitude:02}", self.sign())
        } else {
            format!("{}{first}{dot}{rest}e{sign}{magnitude}", self.sign())
        }
    }
}

pub fn number_text(value: &serde_json::Number) -> String {
    float_json(value.as_f64().unwrap_or_default())
}

pub fn marshal(value: &Value) -> String {
    let mut out = String::new();
    write_value(&mut out, value);
    out
}

pub fn write_value(out: &mut String, value: &Value) {
    match value {
        Value::Null => out.push_str("null"),
        Value::Bool(flag) => out.push_str(if *flag { "true" } else { "false" }),
        Value::Number(number) => out.push_str(&number_text(number)),
        Value::String(text) => write_string(out, text),
        Value::Array(items) => write_array(out, items),
        Value::Object(members) => write_object(out, members),
    }
}

fn write_array(out: &mut String, items: &[Value]) {
    out.push('[');
    for (index, item) in items.iter().enumerate() {
        if index > 0 {
            out.push(',');
        }
        write_value(out, item);
    }
    out.push(']');
}

pub fn write_object(out: &mut String, members: &Map<String, Value>) {
    out.push('{');
    for (index, (key, item)) in members.iter().enumerate() {
        if index > 0 {
            out.push(',');
        }
        write_string(out, key);
        out.push(':');
        write_value(out, item);
    }
    out.push('}');
}

pub fn write_string(out: &mut String, text: &str) {
    out.push('"');
    for letter in text.chars() {
        match letter {
            '"' => out.push_str("\\\""),
            '\\' => out.push_str("\\\\"),
            '\n' => out.push_str("\\n"),
            '\r' => out.push_str("\\r"),
            '\t' => out.push_str("\\t"),
            '\u{8}' => out.push_str("\\b"),
            '\u{c}' => out.push_str("\\f"),
            '<' | '>' | '&' | '\u{2028}' | '\u{2029}' | '\0'..='\u{1f}' => {
                write!(out, "\\u{:04x}", u32::from(letter)).expect("write to string");
            }
            letter => out.push(letter),
        }
    }
    out.push('"');
}

pub struct Object<'a> {
    out: &'a mut String,
    empty: bool,
}

impl<'a> Object<'a> {
    pub fn open(out: &'a mut String) -> Self {
        out.push('{');
        Self { out, empty: true }
    }

    pub fn key(&mut self, name: &str) -> &mut String {
        if !self.empty {
            self.out.push(',');
        }
        self.empty = false;
        write_string(self.out, name);
        self.out.push(':');
        self.out
    }

    pub fn string(&mut self, name: &str, text: &str) {
        write_string(self.key(name), text);
    }

    pub fn value(&mut self, name: &str, value: &Value) {
        write_value(self.key(name), value);
    }

    pub fn raw(&mut self, name: &str, json: &str) {
        self.key(name).push_str(json);
    }

    pub fn close(self) {
        self.out.push('}');
    }
}

pub fn list<T>(
    out: &mut String,
    items: impl IntoIterator<Item = T>,
    mut each: impl FnMut(&mut String, T),
) {
    out.push('[');
    for (index, item) in items.into_iter().enumerate() {
        if index > 0 {
            out.push(',');
        }
        each(out, item);
    }
    out.push(']');
}

pub fn go_quote(text: &str) -> String {
    let mut quoted = String::with_capacity(text.len() + 2);
    quoted.push('"');
    for letter in text.chars() {
        match letter {
            '"' => quoted.push_str("\\\""),
            '\\' => quoted.push_str("\\\\"),
            '\u{7}' => quoted.push_str("\\a"),
            '\u{8}' => quoted.push_str("\\b"),
            '\u{c}' => quoted.push_str("\\f"),
            '\n' => quoted.push_str("\\n"),
            '\r' => quoted.push_str("\\r"),
            '\t' => quoted.push_str("\\t"),
            '\u{b}' => quoted.push_str("\\v"),
            '\0'..='\u{1f}' | '\u{7f}' => {
                write!(quoted, "\\x{:02x}", u32::from(letter)).expect("write to string");
            }
            letter => quoted.push(letter),
        }
    }
    quoted.push('"');
    quoted
}

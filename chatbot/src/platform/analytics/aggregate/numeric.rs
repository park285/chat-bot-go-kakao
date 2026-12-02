use std::fmt;

use super::AggregateError;

const MIN_SIG_DIGITS: i64 = 16;
const MAX_DISPLAY_SCALE: i64 = 1000;
const BASE_DIGITS: u32 = 4;
const NANO_USD_PER_USD: u128 = 1_000_000_000;
const AVERAGE_SCALE: u32 = 2;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Scaled {
    unscaled: u128,
    scale: u32,
}

impl fmt::Display for Scaled {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        let digits = self.unscaled.to_string();
        let Ok(scale) = usize::try_from(self.scale) else {
            return Err(fmt::Error);
        };
        if scale == 0 {
            return formatter.write_str(&digits);
        }
        let padded = format!("{digits:0>width$}", width = scale + 1);
        let (whole, fraction) = padded.split_at(padded.len() - scale);
        write!(formatter, "{whole}.{fraction}")
    }
}

pub fn average(duration_sum: i64, count: i64) -> Result<f64, AggregateError> {
    let numerator = u128::try_from(duration_sum).map_err(|_| AggregateError::Range)?;
    let denominator = u128::try_from(count).map_err(|_| AggregateError::Range)?;
    let rounded = divide(numerator, 0, 0, denominator)
        .and_then(|quotient| round(quotient, AVERAGE_SCALE))
        .ok_or(AggregateError::Range)?;
    rounded
        .to_string()
        .parse()
        .map_err(|_| AggregateError::Average)
}

pub fn usd(cost_halves: u128, display_scale: u32) -> Option<String> {
    let numerator = cost_halves.checked_mul(5)?;
    divide(numerator, 1, display_scale, NANO_USD_PER_USD).map(|usd| usd.to_string())
}

pub fn divide(
    numerator: u128,
    numerator_scale: u32,
    display_scale: u32,
    denominator: u128,
) -> Option<Scaled> {
    let (numerator_weight, numerator_first) = lead(numerator, numerator_scale)?;
    let (denominator_weight, denominator_first) = lead(denominator, 0)?;
    let mut weight = numerator_weight - denominator_weight;
    if numerator_first <= denominator_first {
        weight -= 1;
    }
    let scale = (MIN_SIG_DIGITS - weight * i64::from(BASE_DIGITS))
        .max(i64::from(display_scale))
        .clamp(0, MAX_DISPLAY_SCALE);
    let scale = u32::try_from(scale).ok()?;
    let divisor = denominator.checked_mul(pow10(numerator_scale)?)?;
    Some(Scaled {
        unscaled: rounded_quotient(numerator, divisor, scale)?,
        scale,
    })
}

pub fn round(value: Scaled, scale: u32) -> Option<Scaled> {
    let unscaled = match value.scale.checked_sub(scale) {
        Some(excess) => rounded_quotient(value.unscaled, pow10(excess)?, 0)?,
        None => value.unscaled.checked_mul(pow10(scale - value.scale)?)?,
    };
    Some(Scaled { unscaled, scale })
}

fn rounded_quotient(dividend: u128, divisor: u128, extra_digits: u32) -> Option<u128> {
    let mut quotient = dividend.checked_div(divisor)?;
    let mut remainder = dividend % divisor;
    for _ in 0..extra_digits {
        remainder = remainder.checked_mul(10)?;
        quotient = quotient.checked_mul(10)?.checked_add(remainder / divisor)?;
        remainder %= divisor;
    }
    if remainder.checked_mul(2)? >= divisor {
        quotient = quotient.checked_add(1)?;
    }
    Some(quotient)
}

fn lead(value: u128, scale: u32) -> Option<(i64, u128)> {
    let Some(magnitude) = value.checked_ilog10() else {
        return Some((0, 0));
    };
    let fraction_groups = scale.div_ceil(BASE_DIGITS);
    let shift = fraction_groups * BASE_DIGITS - scale;
    let groups = (magnitude + 1 + shift).div_ceil(BASE_DIGITS);
    let dropped = (groups - 1) * BASE_DIGITS;
    let first = match dropped.checked_sub(shift) {
        Some(excess) => value / pow10(excess)?,
        None => value.checked_mul(pow10(shift - dropped)?)?,
    };
    Some((i64::from(groups) - 1 - i64::from(fraction_groups), first))
}

const fn pow10(exponent: u32) -> Option<u128> {
    10_u128.checked_pow(exponent)
}

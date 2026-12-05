#[cfg(test)]
mod tests;

const MANTISSA_BITS: u64 = 52;
const EXPONENT_MASK: u64 = 0x7ff;
const EXPONENT_BIAS: u64 = 1023;
const INTEGER_BITS: u64 = 64;

pub fn truncate_i64(value: f64) -> Option<i64> {
    let bits = value.to_bits();
    let exponent = (bits >> MANTISSA_BITS) & EXPONENT_MASK;
    let Some(power) = exponent.checked_sub(EXPONENT_BIAS) else {
        return Some(0);
    };
    if power >= INTEGER_BITS {
        return None;
    }
    let significand = (bits & ((1 << MANTISSA_BITS) - 1)) | (1 << MANTISSA_BITS);
    let magnitude = if power >= MANTISSA_BITS {
        significand << (power - MANTISSA_BITS)
    } else {
        significand >> (MANTISSA_BITS - power)
    };
    if value.is_sign_negative() {
        0_i64.checked_sub_unsigned(magnitude)
    } else {
        i64::try_from(magnitude).ok()
    }
}

pub fn saturating_i64(value: f64) -> i64 {
    if value.is_nan() {
        return 0;
    }
    truncate_i64(value).unwrap_or_else(|| {
        if value.is_sign_negative() {
            i64::MIN
        } else {
            i64::MAX
        }
    })
}

pub fn saturating_i32(value: f64) -> i32 {
    let wide = saturating_i64(value);
    i32::try_from(wide).unwrap_or(if wide < 0 { i32::MIN } else { i32::MAX })
}

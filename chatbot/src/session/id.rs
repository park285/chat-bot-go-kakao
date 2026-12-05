use std::time::{SystemTime, UNIX_EPOCH};

use aws_lc_rs::rand::{SecureRandom, SystemRandom};

const ENCODING: &[u8; 32] = b"0123456789ABCDEFGHJKMNPQRSTVWXYZ";
const ENCODED_LEN: usize = 26;
const MAX_TIME_MILLIS: u64 = (1 << 48) - 1;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum SessionIdError {
    Clock,
    Entropy,
}

impl std::fmt::Display for SessionIdError {
    fn fmt(&self, formatter: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        formatter.write_str(match self {
            Self::Clock => "generate session ULID: clock outside ULID range",
            Self::Entropy => "generate session ULID: entropy unavailable",
        })
    }
}

impl std::error::Error for SessionIdError {}

pub fn new_session_id() -> Result<String, SessionIdError> {
    let mut entropy = [0_u8; 10];
    SystemRandom::new()
        .fill(&mut entropy)
        .map_err(|_| SessionIdError::Entropy)?;
    session_id_at(SystemTime::now(), entropy)
}

pub(super) fn session_id_at(now: SystemTime, entropy: [u8; 10]) -> Result<String, SessionIdError> {
    let millis = now
        .duration_since(UNIX_EPOCH)
        .ok()
        .and_then(|elapsed| u64::try_from(elapsed.as_millis()).ok())
        .filter(|millis| *millis <= MAX_TIME_MILLIS)
        .ok_or(SessionIdError::Clock)?;
    let mut bytes = [0_u8; 16];
    bytes[..6].copy_from_slice(&millis.to_be_bytes()[2..]);
    bytes[6..].copy_from_slice(&entropy);
    let value = u128::from_be_bytes(bytes);
    Ok((0..ENCODED_LEN)
        .map(|index| {
            let digit = (value >> (5 * (ENCODED_LEN - 1 - index))) & 0x1f;
            char::from(ENCODING[digit as usize])
        })
        .collect())
}

pub fn validate_session_id(id: &str) -> bool {
    let bytes = id.as_bytes();
    bytes.len() == ENCODED_LEN
        && bytes.first().is_some_and(|first| *first <= b'7')
        && bytes.iter().copied().all(is_crockford)
}

const fn is_crockford(byte: u8) -> bool {
    matches!(
        byte.to_ascii_uppercase(),
        b'0'..=b'9' | b'A'..=b'H' | b'J' | b'K' | b'M' | b'N' | b'P'..=b'T' | b'V'..=b'Z'
    )
}

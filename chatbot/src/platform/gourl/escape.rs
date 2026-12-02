use std::borrow::Cow;

use super::ParseError;

const UPPER_HEX: &[u8; 16] = b"0123456789ABCDEF";
const ENCODED_PCHARS: &[u8] = b"!$&'()*+,;=:@[]%";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Encoding {
    Path,
    Host,
    Zone,
    UserPassword,
    QueryComponent,
    Fragment,
}

pub fn unescape(text: &str, encoding: Encoding) -> Result<Cow<'_, [u8]>, ParseError> {
    let bytes = text.as_bytes();
    let mut decodes = false;
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        match byte {
            b'%' => {
                check_escape(bytes, index, encoding)?;
                decodes = true;
                index += 3;
            }
            b'+' => {
                decodes |= encoding == Encoding::QueryComponent;
                index += 1;
            }
            _ => {
                check_literal(byte, encoding)?;
                index += 1;
            }
        }
    }
    if decodes {
        Ok(Cow::Owned(decode(bytes, encoding)))
    } else {
        Ok(Cow::Borrowed(bytes))
    }
}

fn check_escape(bytes: &[u8], index: usize, encoding: Encoding) -> Result<(), ParseError> {
    let value = percent_value(bytes, index).ok_or(ParseError::InvalidEscape)?;
    let allowed = match encoding {
        Encoding::Host => value >= 0x80 || value == b'%',
        Encoding::Zone => value == b'%' || value == b' ' || !should_escape(value, Encoding::Host),
        Encoding::Path | Encoding::UserPassword | Encoding::QueryComponent | Encoding::Fragment => {
            true
        }
    };
    if allowed {
        Ok(())
    } else {
        Err(ParseError::InvalidEscape)
    }
}

const fn check_literal(byte: u8, encoding: Encoding) -> Result<(), ParseError> {
    let host = matches!(encoding, Encoding::Host | Encoding::Zone);
    if host && byte.is_ascii() && should_escape(byte, encoding) {
        Err(ParseError::InvalidHostCharacter)
    } else {
        Ok(())
    }
}

fn decode(bytes: &[u8], encoding: Encoding) -> Vec<u8> {
    let mut decoded = Vec::with_capacity(bytes.len());
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        match (byte, percent_value(bytes, index)) {
            (b'%', Some(value)) => {
                decoded.push(value);
                index += 3;
                continue;
            }
            (b'+', _) if encoding == Encoding::QueryComponent => decoded.push(b' '),
            _ => decoded.push(byte),
        }
        index += 1;
    }
    decoded
}

fn percent_value(bytes: &[u8], index: usize) -> Option<u8> {
    let high = hex_value(*bytes.get(index + 1)?)?;
    let low = hex_value(*bytes.get(index + 2)?)?;
    Some(high << 4 | low)
}

const fn hex_value(digit: u8) -> Option<u8> {
    match digit {
        b'0'..=b'9' => Some(digit - b'0'),
        b'a'..=b'f' => Some(digit - b'a' + 10),
        b'A'..=b'F' => Some(digit - b'A' + 10),
        _ => None,
    }
}

pub(super) fn escaped(bytes: &[u8], encoding: Encoding) -> impl Iterator<Item = char> + '_ {
    bytes
        .iter()
        .flat_map(move |&byte| escaped_byte(byte, encoding))
}

fn escaped_byte(byte: u8, encoding: Encoding) -> impl Iterator<Item = char> {
    let (characters, len) = if byte == b' ' && encoding == Encoding::QueryComponent {
        (['+', '+', '+'], 1)
    } else if should_escape(byte, encoding) {
        let high = char::from(UPPER_HEX[usize::from(byte >> 4)]);
        let low = char::from(UPPER_HEX[usize::from(byte & 15)]);
        (['%', high, low], 3)
    } else {
        let literal = char::from(byte);
        ([literal, literal, literal], 1)
    };
    characters.into_iter().take(len)
}

pub(super) fn valid_encoded(text: &str, encoding: Encoding) -> bool {
    text.bytes()
        .all(|byte| ENCODED_PCHARS.contains(&byte) || !should_escape(byte, encoding))
}

const fn should_escape(byte: u8, encoding: Encoding) -> bool {
    if byte.is_ascii_alphanumeric() {
        return false;
    }
    if matches!(encoding, Encoding::Host | Encoding::Zone) && host_sub_delimiter(byte) {
        return false;
    }
    match byte {
        b'-' | b'_' | b'.' | b'~' => false,
        b'$' | b'&' | b'+' | b',' | b'/' | b':' | b';' | b'=' | b'?' | b'@' => {
            reserved_needs_escape(byte, encoding)
        }
        b'!' | b'(' | b')' | b'*' => !matches!(encoding, Encoding::Fragment),
        _ => true,
    }
}

const fn host_sub_delimiter(byte: u8) -> bool {
    matches!(
        byte,
        b'!' | b'$'
            | b'&'
            | b'\''
            | b'('
            | b')'
            | b'*'
            | b'+'
            | b','
            | b';'
            | b'='
            | b':'
            | b'['
            | b']'
            | b'<'
            | b'>'
            | b'"'
    )
}

const fn reserved_needs_escape(byte: u8, encoding: Encoding) -> bool {
    match encoding {
        Encoding::Path => byte == b'?',
        Encoding::UserPassword => matches!(byte, b'@' | b'/' | b'?' | b':'),
        Encoding::Fragment => false,
        Encoding::Host | Encoding::Zone | Encoding::QueryComponent => true,
    }
}

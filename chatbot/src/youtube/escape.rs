#[derive(Clone, Copy, PartialEq, Eq)]
pub(super) enum Mode {
    Plain,
    Query,
    Host,
    Zone,
}

const HOST_PUNCTUATION: &[u8] = b"-_.~!$&'()*+,;=:[]<>\"";

pub(super) fn unescape(raw: &str, mode: Mode) -> Option<Vec<u8>> {
    let bytes = raw.as_bytes();
    let mut decoded = Vec::with_capacity(bytes.len());
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        match byte {
            b'%' => {
                decoded.push(escaped(bytes.get(index + 1..index + 3)?, mode)?);
                index += 3;
                continue;
            }
            b'+' if mode == Mode::Query => decoded.push(b' '),
            _ if matches!(mode, Mode::Host | Mode::Zone)
                && byte.is_ascii()
                && host_escapes(byte) =>
            {
                return None;
            }
            _ => decoded.push(byte),
        }
        index += 1;
    }
    Some(decoded)
}

fn escaped(digits: &[u8], mode: Mode) -> Option<u8> {
    let [high, low] = digits else {
        return None;
    };
    let (high, low) = (hex_value(*high)?, hex_value(*low)?);
    let value = (high << 4) | low;
    let percent = value == b'%';
    let allowed = match mode {
        Mode::Plain | Mode::Query => true,
        Mode::Host => high >= 8 || percent,
        Mode::Zone => percent || value == b' ' || !host_escapes(value),
    };
    allowed.then_some(value)
}

const fn hex_value(digit: u8) -> Option<u8> {
    match digit {
        b'0'..=b'9' => Some(digit - b'0'),
        b'a'..=b'f' => Some(digit - b'a' + 10),
        b'A'..=b'F' => Some(digit - b'A' + 10),
        _ => None,
    }
}

fn host_escapes(byte: u8) -> bool {
    !(byte.is_ascii_alphanumeric() || HOST_PUNCTUATION.contains(&byte))
}

use super::unicode17;

#[derive(Clone, Copy)]
enum Alphabet {
    Standard,
    Url,
}

#[derive(Clone, Copy)]
struct Encoding {
    alphabet: Alphabet,
    padded: bool,
}

const STANDARD_PADDED: Encoding = Encoding {
    alphabet: Alphabet::Standard,
    padded: true,
};
const URL_PADDED: Encoding = Encoding {
    alphabet: Alphabet::Url,
    padded: true,
};
const STANDARD_RAW: Encoding = Encoding {
    alphabet: Alphabet::Standard,
    padded: false,
};
const URL_RAW: Encoding = Encoding {
    alphabet: Alphabet::Url,
    padded: false,
};
const PADDED_URL_ORDER: [Encoding; 2] = [URL_PADDED, STANDARD_PADDED];
const PADDED_STANDARD_ORDER: [Encoding; 2] = [STANDARD_PADDED, URL_PADDED];
const RAW_URL_ORDER: [Encoding; 4] = [URL_RAW, STANDARD_RAW, URL_PADDED, STANDARD_PADDED];
const RAW_STANDARD_ORDER: [Encoding; 4] = [STANDARD_RAW, STANDARD_PADDED, URL_RAW, URL_PADDED];
const PADDING: u8 = b'=';

struct Quantum {
    values: [u8; 4],
    len: usize,
}

impl Encoding {
    const fn value(self, byte: u8) -> Option<u8> {
        match (byte, self.alphabet) {
            (b'A'..=b'Z', _) => Some(byte - b'A'),
            (b'a'..=b'z', _) => Some(byte - b'a' + 26),
            (b'0'..=b'9', _) => Some(byte - b'0' + 52),
            (b'+', Alphabet::Standard) | (b'-', Alphabet::Url) => Some(62),
            (b'/', Alphabet::Standard) | (b'_', Alphabet::Url) => Some(63),
            _ => None,
        }
    }

    fn decode(self, source: &[u8]) -> Option<Vec<u8>> {
        let mut output = Vec::with_capacity(source.len() / 4 * 3 + 3);
        let mut position = 0;
        while position < source.len() {
            position = self.decode_quantum(source, position, &mut output)?;
        }
        Some(output)
    }

    fn decode_quantum(self, source: &[u8], start: usize, output: &mut Vec<u8>) -> Option<usize> {
        let mut quantum = Quantum {
            values: [0; 4],
            len: 0,
        };
        let mut position = start;
        while quantum.len < 4 {
            let Some(&byte) = source.get(position) else {
                return self.finish_unpadded(&quantum, position, output);
            };
            position += 1;
            if let Some(value) = self.value(byte) {
                quantum.values[quantum.len] = value;
                quantum.len += 1;
                continue;
            }
            if is_line_break(byte) {
                continue;
            }
            if byte != PADDING {
                return None;
            }
            position = self.finish_padding(source, position, quantum.len)?;
            break;
        }
        write_quantum(&quantum, output)?;
        Some(position)
    }

    fn finish_unpadded(
        self,
        quantum: &Quantum,
        position: usize,
        output: &mut Vec<u8>,
    ) -> Option<usize> {
        if quantum.len == 0 {
            return Some(position);
        }
        if quantum.len == 1 || self.padded {
            return None;
        }
        write_quantum(quantum, output)?;
        Some(position)
    }

    fn finish_padding(self, source: &[u8], position: usize, filled: usize) -> Option<usize> {
        if !self.padded || filled < 2 {
            return None;
        }
        let mut position = position;
        if filled == 2 {
            position = skip_line_breaks(source, position);
            if source.get(position) != Some(&PADDING) {
                return None;
            }
            position += 1;
        }
        position = skip_line_breaks(source, position);
        (position == source.len()).then_some(position)
    }
}

const fn is_line_break(byte: u8) -> bool {
    matches!(byte, b'\n' | b'\r')
}

fn skip_line_breaks(source: &[u8], start: usize) -> usize {
    start
        + source[start..]
            .iter()
            .take_while(|&&byte| is_line_break(byte))
            .count()
}

fn write_quantum(quantum: &Quantum, output: &mut Vec<u8>) -> Option<()> {
    let [first, second, third, fourth] = quantum.values.map(u32::from);
    let value = first << 18 | second << 12 | third << 6 | fourth;
    let bytes = [(value >> 16) as u8, (value >> 8) as u8, value as u8];
    let kept = quantum.len - 1;
    if bytes[kept..].iter().any(|&byte| byte != 0) {
        return None;
    }
    output.extend_from_slice(&bytes[..kept]);
    Some(())
}

fn candidate_encodings(input: &str) -> &'static [Encoding] {
    let bytes = input.as_bytes();
    let has_padding = bytes.contains(&PADDING);
    let url_only = bytes.iter().any(|&byte| matches!(byte, b'-' | b'_'))
        && !bytes.iter().any(|&byte| matches!(byte, b'+' | b'/'));
    match (has_padding, url_only) {
        (true, true) => &PADDED_URL_ORDER,
        (true, false) => &PADDED_STANDARD_ORDER,
        (false, true) => &RAW_URL_ORDER,
        (false, false) => &RAW_STANDARD_ORDER,
    }
}

fn base64_reading(input: &str, decoded: Vec<u8>) -> Option<Vec<u8>> {
    if input.bytes().all(|byte| byte.is_ascii_digit()) {
        return None;
    }
    if !input.bytes().all(|byte| byte.is_ascii_lowercase()) {
        return Some(decoded);
    }
    String::from_utf8_lossy(&decoded)
        .chars()
        .any(|value| unicode17::is_letter(value) || unicode17::is_number(value))
        .then_some(decoded)
}

pub fn decode_base64_candidate(input: &str) -> Option<Vec<u8>> {
    if input.is_empty() {
        return None;
    }
    candidate_encodings(input)
        .iter()
        .find_map(|encoding| encoding.decode(input.as_bytes()))
        .and_then(|decoded| base64_reading(input, decoded))
}

pub(super) fn decode_readable(input: &str) -> Option<String> {
    decode_base64_candidate(input).and_then(readable_text)
}

pub(super) fn readable_text(bytes: Vec<u8>) -> Option<String> {
    String::from_utf8(bytes)
        .ok()
        .filter(|text| is_readable_str(text))
}

pub(super) fn is_readable_bytes(bytes: &[u8]) -> bool {
    std::str::from_utf8(bytes).is_ok_and(is_readable_str)
}

pub(super) fn is_readable_str(text: &str) -> bool {
    let mut total = 0usize;
    let mut printable = 0usize;
    for value in text.chars() {
        total += 1;
        if unicode17::is_print(value) || unicode17::is_space(value) {
            printable += 1;
        }
    }
    total > 0 && printable * 100 > total * 90
}

pub(super) const fn is_base64_char(byte: u8) -> bool {
    byte.is_ascii_alphanumeric() || matches!(byte, b'+' | b'/' | b'-' | b'_')
}

pub(super) const fn is_encoded_value_byte(byte: u8) -> bool {
    is_base64_char(byte) || byte == PADDING
}

#[derive(Clone, Copy, Debug)]
pub(super) struct Candidate {
    pub start: usize,
    pub end: usize,
}

impl Candidate {
    pub const fn len(self) -> usize {
        self.end - self.start
    }

    pub fn value(self, input: &str) -> &str {
        if self.start == self.end {
            return "";
        }
        &input[self.start..self.end]
    }
}

pub(super) const fn next_candidate(input: &str, start: usize) -> (Candidate, usize) {
    let bytes = input.as_bytes();
    if !is_base64_char(bytes[start]) {
        return (Candidate { start, end: start }, start + 1);
    }
    let end = token_end(bytes, start);
    (Candidate { start, end }, end)
}

pub(super) const fn token_end(bytes: &[u8], start: usize) -> usize {
    let mut end = start;
    while end < bytes.len() && is_base64_char(bytes[end]) {
        end += 1;
    }
    let mut padding = 0;
    while end < bytes.len() && bytes[end] == PADDING && padding < 2 {
        end += 1;
        padding += 1;
    }
    end
}

pub(super) fn candidates(input: &str) -> impl Iterator<Item = Candidate> + '_ {
    let mut position = 0;
    std::iter::from_fn(move || {
        if position >= input.len() {
            return None;
        }
        let (candidate, next) = next_candidate(input, position);
        position = next;
        Some(candidate)
    })
}

fn digit(byte: u8) -> Option<u32> {
    match byte {
        b'A'..=b'Z' => Some(u32::from(byte - b'A')),
        b'a'..=b'z' => Some(u32::from(byte - b'a') + 26),
        b'0'..=b'9' => Some(u32::from(byte - b'0') + 52),
        b'+' | b'-' => Some(62),
        b'/' | b'_' => Some(63),
        _ => None,
    }
}

pub(super) fn group(bytes: &[u8]) -> Option<[u8; 3]> {
    let mut value = 0u32;
    for &byte in bytes {
        value = value << 6 | digit(byte)?;
    }
    Some([(value >> 16) as u8, (value >> 8) as u8, value as u8])
}

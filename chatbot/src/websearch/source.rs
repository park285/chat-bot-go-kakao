use super::MAX_SOURCE_URL_BYTES;
use super::address::{Address, parse_address};
use crate::platform::gotext;

const MAX_HOSTNAME_BYTES: usize = 253;
const MAX_LABEL_BYTES: usize = 63;
const HOST_PUNCTUATION: &[u8] = b"-_.~!$&'()*+,;=:[]<>\"";
const ESCAPED_PERCENT: &str = "%25";

#[derive(Clone, Copy, PartialEq, Eq)]
enum Escape {
    Path,
    Host,
    Zone,
}

pub fn valid_source_url(url: &str) -> bool {
    public_hostname(url).is_some()
}

pub(super) fn public_hostname(url: &str) -> Option<String> {
    if url.is_empty() || url.len() > MAX_SOURCE_URL_BYTES || url.contains(['\r', '\n', '\t']) {
        return None;
    }
    let hostname = request_hostname(url)?;
    let lowered = gotext::lower(&hostname);
    let lowered = lowered.strip_suffix('.').unwrap_or(&lowered);
    if local_name(lowered) {
        return None;
    }
    let public = match parse_address(lowered) {
        Some(address) => !address.is_unsafe_source(),
        None => valid_hostname(lowered),
    };
    public.then_some(hostname)
}

pub(super) fn fragment_unescapes(url: &str) -> bool {
    let fragment = url.split_once('#').map_or("", |(_, fragment)| fragment);
    unescape(fragment, Escape::Path).is_some()
}

fn local_name(hostname: &str) -> bool {
    match hostname.rsplit_once('.') {
        Some((_, last)) => matches!(last, "localhost" | "local"),
        None => hostname == "localhost",
    }
}

fn request_hostname(raw: &str) -> Option<String> {
    if raw.bytes().any(|byte| byte < b' ' || byte == 0x7f) {
        return None;
    }
    let rest = https_remainder(raw)?;
    let rest = rest.split('?').next().unwrap_or(rest);
    let after = rest.strip_prefix("//")?;
    let (authority, path) = after.split_at(after.find('/').unwrap_or(after.len()));
    if authority.contains('@') {
        return None;
    }
    let host = parse_host(authority)?;
    unescape(path, Escape::Path)?;
    let hostname = split_port(&host);
    let hostname = hostname
        .strip_prefix(b"[")
        .and_then(|inner| inner.strip_suffix(b"]"))
        .unwrap_or(hostname);
    String::from_utf8(hostname.to_vec())
        .ok()
        .filter(|hostname| !hostname.is_empty())
}

fn https_remainder(raw: &str) -> Option<&str> {
    for (index, byte) in raw.bytes().enumerate() {
        match byte {
            b'a'..=b'z' | b'A'..=b'Z' => {}
            b'0'..=b'9' | b'+' | b'-' | b'.' if index > 0 => {}
            b':' if index > 0 => {
                return raw[..index]
                    .eq_ignore_ascii_case("https")
                    .then(|| &raw[index + 1..]);
            }
            _ => return None,
        }
    }
    None
}

fn parse_host(host: &str) -> Option<Vec<u8>> {
    match host.rfind('[') {
        Some(0) => parse_ip_literal(host),
        Some(_) => None,
        None => {
            if let Some(colon) = host.find(':')
                && !valid_optional_port(&host.as_bytes()[colon..])
            {
                return None;
            }
            unescape(host, Escape::Host)
        }
    }
}

fn parse_ip_literal(host: &str) -> Option<Vec<u8>> {
    let close = host.rfind(']')?;
    let port = &host[close + 1..];
    if !valid_optional_port(port.as_bytes()) {
        return None;
    }
    let literal = &host[1..close];
    let address = match literal.find(ESCAPED_PERCENT) {
        Some(zone) => {
            let mut address = unescape(&literal[..zone], Escape::Host)?;
            address.extend(unescape(&literal[zone..], Escape::Zone)?);
            address
        }
        None => unescape(literal, Escape::Host)?,
    };
    let text = std::str::from_utf8(&address).ok()?;
    if matches!(parse_address(text)?, Address::V4(_)) {
        return None;
    }
    Some([b"[", address.as_slice(), b"]", port.as_bytes()].concat())
}

fn split_port(host: &[u8]) -> &[u8] {
    match host.iter().rposition(|byte| *byte == b':') {
        Some(colon) if valid_optional_port(&host[colon..]) => &host[..colon],
        _ => host,
    }
}

fn valid_optional_port(port: &[u8]) -> bool {
    match port.split_first() {
        None => true,
        Some((colon, digits)) => *colon == b':' && digits.iter().all(u8::is_ascii_digit),
    }
}

fn valid_hostname(hostname: &str) -> bool {
    hostname.len() <= MAX_HOSTNAME_BYTES
        && hostname.split('.').all(|label| {
            let bytes = label.as_bytes();
            !bytes.is_empty()
                && bytes.len() <= MAX_LABEL_BYTES
                && bytes.first() != Some(&b'-')
                && bytes.last() != Some(&b'-')
                && bytes
                    .iter()
                    .all(|byte| byte.is_ascii_lowercase() || byte.is_ascii_digit() || *byte == b'-')
        })
}

fn unescape(raw: &str, mode: Escape) -> Option<Vec<u8>> {
    let bytes = raw.as_bytes();
    let mut decoded = Vec::with_capacity(bytes.len());
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        if byte == b'%' {
            decoded.push(escaped(bytes.get(index + 1..index + 3)?, mode)?);
            index += 3;
            continue;
        }
        if mode != Escape::Path && byte.is_ascii() && host_escapes(byte) {
            return None;
        }
        decoded.push(byte);
        index += 1;
    }
    Some(decoded)
}

fn escaped(digits: &[u8], mode: Escape) -> Option<u8> {
    let [high, low] = digits else {
        return None;
    };
    let (high, low) = (hex_value(*high)?, hex_value(*low)?);
    let value = (high << 4) | low;
    let percent = value == b'%';
    let allowed = match mode {
        Escape::Path => true,
        Escape::Host => high >= 8 || percent,
        Escape::Zone => percent || value == b' ' || !host_escapes(value),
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

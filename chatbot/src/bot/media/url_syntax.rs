use std::net::{Ipv4Addr, Ipv6Addr};

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Malformed;

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Authority {
    pub scheme: String,
    pub hostname: Vec<u8>,
}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Mode {
    Host,
    Zone,
    Other,
}

pub fn parse(raw: &str) -> Result<Authority, Malformed> {
    let (reference, fragment) = raw.split_once('#').unwrap_or((raw, ""));
    let authority = parse_reference(reference)?;
    unescape(fragment, Mode::Other)?;
    Ok(authority)
}

fn parse_reference(raw: &str) -> Result<Authority, Malformed> {
    if raw.bytes().any(|byte| byte < b' ' || byte == 0x7f) {
        return Err(Malformed);
    }
    let (scheme, rest) = split_scheme(raw)?;
    let scheme = scheme.to_ascii_lowercase();
    let rest = rest.split_once('?').map_or(rest, |(before, _)| before);
    if !rest.starts_with('/') {
        if !scheme.is_empty() {
            return Ok(Authority {
                scheme,
                hostname: Vec::new(),
            });
        }
        let segment = rest.split_once('/').map_or(rest, |(first, _)| first);
        if segment.contains(':') {
            return Err(Malformed);
        }
    }
    let has_authority = (!scheme.is_empty() || !rest.starts_with("///")) && rest.starts_with("//");
    let (host, path) = if has_authority {
        let remainder = &rest[2..];
        let (authority, path) = remainder
            .find('/')
            .map_or((remainder, ""), |slash| remainder.split_at(slash));
        (parse_authority(&scheme, authority)?, path)
    } else {
        (Vec::new(), rest)
    };
    unescape(path, Mode::Other)?;
    Ok(Authority {
        scheme,
        hostname: hostname(&host),
    })
}

fn split_scheme(raw: &str) -> Result<(&str, &str), Malformed> {
    for (index, byte) in raw.bytes().enumerate() {
        match byte {
            b'a'..=b'z' | b'A'..=b'Z' => {}
            b'0'..=b'9' | b'+' | b'-' | b'.' if index > 0 => {}
            b':' if index == 0 => return Err(Malformed),
            b':' => return Ok((&raw[..index], &raw[index + 1..])),
            _ => return Ok(("", raw)),
        }
    }
    Ok(("", raw))
}

fn parse_authority(scheme: &str, authority: &str) -> Result<Vec<u8>, Malformed> {
    let (userinfo, host) = authority.rfind('@').map_or((None, authority), |at| {
        (Some(&authority[..at]), &authority[at + 1..])
    });
    let host = parse_host(scheme, host)?;
    if let Some(userinfo) = userinfo {
        if !userinfo.chars().all(userinfo_char) {
            return Err(Malformed);
        }
        unescape(userinfo, Mode::Other)?;
    }
    Ok(host)
}

const fn userinfo_char(ch: char) -> bool {
    ch.is_ascii_alphanumeric()
        || matches!(
            ch,
            '-' | '.'
                | '_'
                | ':'
                | '~'
                | '!'
                | '$'
                | '&'
                | '\''
                | '('
                | ')'
                | '*'
                | '+'
                | ','
                | ';'
                | '='
                | '%'
                | '@'
        )
}

fn parse_host(scheme: &str, host: &str) -> Result<Vec<u8>, Malformed> {
    match host.rfind('[') {
        Some(0) => return parse_bracketed(host),
        Some(_) => return Err(Malformed),
        None => {}
    }
    if let Some(first) = host.find(':') {
        let strict = matches!(scheme, "http" | "https");
        let colon = if strict {
            first
        } else {
            host.rfind(':').unwrap_or(first)
        };
        if !valid_optional_port(&host[colon..]) {
            return Err(Malformed);
        }
    }
    unescape(host, Mode::Host)
}

fn parse_bracketed(host: &str) -> Result<Vec<u8>, Malformed> {
    let close = host.rfind(']').ok_or(Malformed)?;
    let colon_port = &host[close + 1..];
    if !valid_optional_port(colon_port) {
        return Err(Malformed);
    }
    let port = unescape(colon_port, Mode::Host)?;
    let literal = host.get(1..close).ok_or(Malformed)?;
    let mut unescaped = match literal.find("%25") {
        Some(zone) => {
            let mut address = unescape(&literal[..zone], Mode::Host)?;
            address.extend(unescape(&literal[zone..], Mode::Zone)?);
            address
        }
        None => unescape(literal, Mode::Host)?,
    };
    if !ipv6_literal(&unescaped) {
        return Err(Malformed);
    }
    unescaped.insert(0, b'[');
    unescaped.push(b']');
    unescaped.extend(port);
    Ok(unescaped)
}

fn ipv6_literal(literal: &[u8]) -> bool {
    let Ok(text) = std::str::from_utf8(literal) else {
        return false;
    };
    let (address, zone) = text
        .split_once('%')
        .map_or((text, None), |(address, zone)| (address, Some(zone)));
    if zone.is_some_and(str::is_empty) || address.parse::<Ipv4Addr>().is_ok() {
        return false;
    }
    address.parse::<Ipv6Addr>().is_ok()
}

fn valid_optional_port(port: &str) -> bool {
    port.is_empty()
        || port
            .strip_prefix(':')
            .is_some_and(|digits| digits.bytes().all(|byte| byte.is_ascii_digit()))
}

fn hostname(host: &[u8]) -> Vec<u8> {
    let mut end = host.len();
    if let Some(colon) = host.iter().rposition(|byte| *byte == b':') {
        let port = std::str::from_utf8(&host[colon..]).unwrap_or("x");
        if valid_optional_port(port) {
            end = colon;
        }
    }
    let host = &host[..end];
    match host {
        [b'[', inner @ .., b']'] => inner.to_vec(),
        _ => host.to_vec(),
    }
}

const fn host_char(byte: u8) -> bool {
    byte.is_ascii_alphanumeric()
        || matches!(
            byte,
            b'-' | b'_'
                | b'.'
                | b'~'
                | b'!'
                | b'$'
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

const fn hex_value(byte: u8) -> Option<u8> {
    match byte {
        b'0'..=b'9' => Some(byte - b'0'),
        b'a'..=b'f' => Some(byte - b'a' + 10),
        b'A'..=b'F' => Some(byte - b'A' + 10),
        _ => None,
    }
}

fn escaped_byte(bytes: &[u8], index: usize, mode: Mode) -> Result<u8, Malformed> {
    let high = bytes.get(index + 1).copied().and_then(hex_value);
    let low = bytes.get(index + 2).copied().and_then(hex_value);
    let (Some(high), Some(low)) = (high, low) else {
        return Err(Malformed);
    };
    let value = (high << 4) | low;
    let percent = value == b'%';
    let rejected = match mode {
        Mode::Host => high < 8 && !percent,
        Mode::Zone => !percent && value != b' ' && !(value < 0x80 && host_char(value)),
        Mode::Other => false,
    };
    if rejected { Err(Malformed) } else { Ok(value) }
}

fn unescape(text: &str, mode: Mode) -> Result<Vec<u8>, Malformed> {
    let bytes = text.as_bytes();
    let mut output = Vec::with_capacity(bytes.len());
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        if byte == b'%' {
            output.push(escaped_byte(bytes, index, mode)?);
            index += 3;
            continue;
        }
        if mode != Mode::Other && byte < 0x80 && !host_char(byte) {
            return Err(Malformed);
        }
        output.push(byte);
        index += 1;
    }
    Ok(output)
}

use std::net::Ipv6Addr;

use super::escape::{Mode, unescape};

const MAX_QUERY_PARAMS: usize = 10_000;

pub(super) struct Reference<'a> {
    scheme: String,
    has_user: bool,
    host: Vec<u8>,
    path: Vec<u8>,
    query: &'a str,
}

struct Authority {
    has_user: bool,
    host: Vec<u8>,
}

impl<'a> Reference<'a> {
    pub(super) fn parse(raw: &'a str) -> Option<Self> {
        let (head, fragment) = raw.split_once('#').unwrap_or((raw, ""));
        let reference = Self::parse_head(head)?;
        if !fragment.is_empty() {
            unescape(fragment, Mode::Plain)?;
        }
        Some(reference)
    }

    fn parse_head(raw: &'a str) -> Option<Self> {
        if raw.bytes().any(|byte| byte < b' ' || byte == 0x7f) {
            return None;
        }
        if raw == "*" {
            return Some(Self::without_host(String::new()));
        }
        let (scheme, rest) = split_scheme(raw)?;
        let (rest, query) = split_query(rest);
        if !rest.starts_with('/') {
            if !scheme.is_empty() {
                return Some(Self::without_host(scheme));
            }
            if rest
                .split('/')
                .next()
                .is_some_and(|segment| segment.contains(':'))
            {
                return None;
            }
        }
        let has_authority =
            rest.starts_with("//") && (!scheme.is_empty() || !rest.starts_with("///"));
        let (authority, path) = if has_authority {
            let after = &rest[2..];
            let (authority, path) = after.split_at(after.find('/').unwrap_or(after.len()));
            (parse_authority(&scheme, authority)?, path)
        } else {
            (
                Authority {
                    has_user: false,
                    host: Vec::new(),
                },
                rest,
            )
        };
        Some(Self {
            scheme,
            has_user: authority.has_user,
            host: authority.host,
            path: unescape(path, Mode::Plain)?,
            query,
        })
    }

    const fn without_host(scheme: String) -> Self {
        Self {
            scheme,
            has_user: false,
            host: Vec::new(),
            path: Vec::new(),
            query: "",
        }
    }

    pub(super) fn scheme(&self) -> &str {
        &self.scheme
    }

    pub(super) const fn has_user(&self) -> bool {
        self.has_user
    }

    pub(super) fn path(&self) -> &[u8] {
        &self.path
    }

    pub(super) fn host_and_port(&self) -> (&[u8], &[u8]) {
        let host = self.host.as_slice();
        let (host, port) = match host.iter().rposition(|byte| *byte == b':') {
            Some(colon) if valid_optional_port(&host[colon..]) => {
                (&host[..colon], &host[colon + 1..])
            }
            _ => (host, &[][..]),
        };
        let host = host
            .strip_prefix(b"[")
            .and_then(|inner| inner.strip_suffix(b"]"))
            .unwrap_or(host);
        (host, port)
    }

    pub(super) fn query_values(&self, key: &str) -> Vec<Vec<u8>> {
        if self.query.matches('&').count() >= MAX_QUERY_PARAMS {
            return Vec::new();
        }
        self.query
            .split('&')
            .filter(|pair| !pair.is_empty() && !pair.contains(';'))
            .filter_map(|pair| {
                let (name, value) = pair.split_once('=').unwrap_or((pair, ""));
                let name = unescape(name, Mode::Query)?;
                let value = unescape(value, Mode::Query)?;
                (name == key.as_bytes()).then_some(value)
            })
            .collect()
    }
}

fn split_scheme(raw: &str) -> Option<(String, &str)> {
    for (index, byte) in raw.bytes().enumerate() {
        match byte {
            b'a'..=b'z' | b'A'..=b'Z' => {}
            b'0'..=b'9' | b'+' | b'-' | b'.' if index > 0 => {}
            b':' if index > 0 => {
                return Some((raw[..index].to_ascii_lowercase(), &raw[index + 1..]));
            }
            b':' => return None,
            _ => break,
        }
    }
    Some((String::new(), raw))
}

fn split_query(rest: &str) -> (&str, &str) {
    if let Some(forced) = rest.strip_suffix('?')
        && !forced.contains('?')
    {
        return (forced, "");
    }
    rest.split_once('?').unwrap_or((rest, ""))
}

fn parse_authority(scheme: &str, authority: &str) -> Option<Authority> {
    let (userinfo, host) = match authority.rsplit_once('@') {
        Some((userinfo, host)) => (Some(userinfo), host),
        None => (None, authority),
    };
    let host = parse_host(scheme, host)?;
    if let Some(userinfo) = userinfo
        && !(valid_userinfo(userinfo) && unescape(userinfo, Mode::Plain).is_some())
    {
        return None;
    }
    Some(Authority {
        has_user: userinfo.is_some(),
        host,
    })
}

fn valid_userinfo(userinfo: &str) -> bool {
    userinfo
        .bytes()
        .all(|byte| byte.is_ascii_alphanumeric() || b"-._:~!$&'()*+,;=%@".contains(&byte))
}

fn parse_host(scheme: &str, host: &str) -> Option<Vec<u8>> {
    match host.rfind('[') {
        Some(0) => parse_ip_literal(host),
        Some(_) => None,
        None => parse_registered_name(scheme, host),
    }
}

fn parse_registered_name(scheme: &str, host: &str) -> Option<Vec<u8>> {
    if let Some(first) = host.find(':') {
        let colon = if matches!(scheme, "http" | "https") {
            first
        } else {
            host.rfind(':').unwrap_or(first)
        };
        if !valid_optional_port(&host.as_bytes()[colon..]) {
            return None;
        }
    }
    unescape(host, Mode::Host)
}

fn parse_ip_literal(host: &str) -> Option<Vec<u8>> {
    let close = host.rfind(']')?;
    let port = &host[close + 1..];
    if !valid_optional_port(port.as_bytes()) {
        return None;
    }
    let literal = &host[1..close];
    let address = match literal.find("%25") {
        Some(zone) => {
            let mut address = unescape(&literal[..zone], Mode::Host)?;
            address.extend(unescape(&literal[zone..], Mode::Zone)?);
            address
        }
        None => unescape(literal, Mode::Host)?,
    };
    ipv6_literal(&address).then(|| [b"[", address.as_slice(), b"]", port.as_bytes()].concat())
}

fn ipv6_literal(address: &[u8]) -> bool {
    if address
        .iter()
        .find(|byte| matches!(byte, b'.' | b':' | b'%'))
        != Some(&b':')
    {
        return false;
    }
    let ip = match address.iter().position(|byte| *byte == b'%') {
        Some(percent) if percent + 1 == address.len() => return false,
        Some(percent) => &address[..percent],
        None => address,
    };
    std::str::from_utf8(ip)
        .ok()
        .and_then(|ip| ip.parse::<Ipv6Addr>().ok())
        .is_some()
}

fn valid_optional_port(port: &[u8]) -> bool {
    match port.split_first() {
        None => true,
        Some((colon, digits)) => *colon == b':' && digits.iter().all(u8::is_ascii_digit),
    }
}

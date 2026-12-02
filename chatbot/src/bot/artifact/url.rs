use std::net::Ipv6Addr;

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum Mode {
    Path,
    Host,
    Zone,
    UserPassword,
    Fragment,
}

struct UserInfo {
    username: Vec<u8>,
    password: Option<Vec<u8>>,
}

#[derive(Default)]
struct Authority {
    user: Option<UserInfo>,
    host: Vec<u8>,
}

pub struct Url<'a> {
    scheme: String,
    opaque: &'a str,
    authority: Authority,
    omit_host: bool,
    path: Vec<u8>,
    raw_path: &'a str,
    force_query: bool,
    raw_query: &'a str,
    fragment: Vec<u8>,
    raw_fragment: &'a str,
}

impl<'a> Url<'a> {
    pub fn parse(raw: &'a str) -> Option<Self> {
        let (head, fragment) = raw.split_once('#').unwrap_or((raw, ""));
        let mut url = Self::parse_head(head)?;
        if !fragment.is_empty() {
            url.fragment = unescape(fragment, Mode::Fragment)?;
            url.raw_fragment = raw_hint(fragment, &url.fragment, Mode::Fragment);
        }
        Some(url)
    }

    fn empty(scheme: String) -> Self {
        Self {
            scheme,
            opaque: "",
            authority: Authority::default(),
            omit_host: false,
            path: Vec::new(),
            raw_path: "",
            force_query: false,
            raw_query: "",
            fragment: Vec::new(),
            raw_fragment: "",
        }
    }

    fn parse_head(raw: &'a str) -> Option<Self> {
        if raw.bytes().any(|byte| byte < b' ' || byte == 0x7f) {
            return None;
        }
        if raw == "*" {
            let mut url = Self::empty(String::new());
            url.path = b"*".to_vec();
            return Some(url);
        }
        let (scheme, rest) = split_scheme(raw)?;
        let mut url = Self::empty(scheme.to_ascii_lowercase());
        let rest = url.split_query(rest);
        if !rest.starts_with('/') {
            if !url.scheme.is_empty() {
                url.opaque = rest;
                return Some(url);
            }
            if rest
                .split('/')
                .next()
                .is_some_and(|segment| segment.contains(':'))
            {
                return None;
            }
        }
        let path = url.split_authority(rest)?;
        url.path = unescape(path, Mode::Path)?;
        url.raw_path = raw_hint(path, &url.path, Mode::Path);
        Some(url)
    }

    fn split_query(&mut self, rest: &'a str) -> &'a str {
        if let Some(forced) = rest.strip_suffix('?')
            && !forced.contains('?')
        {
            self.force_query = true;
            return forced;
        }
        let (rest, query) = rest.split_once('?').unwrap_or((rest, ""));
        self.raw_query = query;
        rest
    }

    fn split_authority(&mut self, rest: &'a str) -> Option<&'a str> {
        let Some(after) = rest.strip_prefix("//") else {
            self.omit_host = !self.scheme.is_empty() && rest.starts_with('/');
            return Some(rest);
        };
        if self.scheme.is_empty() && after.starts_with('/') {
            return Some(rest);
        }
        let (authority, path) = after.split_at(after.find('/').unwrap_or(after.len()));
        self.authority = parse_authority(&self.scheme, authority)?;
        Some(path)
    }

    pub(super) fn scheme(&self) -> &str {
        &self.scheme
    }

    pub(super) const fn has_host(&self) -> bool {
        !self.authority.host.is_empty()
    }

    pub fn hostname(&self) -> &[u8] {
        let host = self.authority.host.as_slice();
        let host = match host.iter().rposition(|byte| *byte == b':') {
            Some(colon) if valid_optional_port(&host[colon..]) => &host[..colon],
            _ => host,
        };
        host.strip_prefix(b"[")
            .and_then(|inner| inner.strip_suffix(b"]"))
            .unwrap_or(host)
    }

    fn escaped_path(&self) -> String {
        if !self.raw_path.is_empty() && valid_encoded(self.raw_path, Mode::Path) {
            return self.raw_path.to_owned();
        }
        if self.path == b"*" {
            return "*".to_owned();
        }
        escape(&self.path, Mode::Path)
    }

    fn escaped_fragment(&self) -> String {
        if !self.raw_fragment.is_empty() && valid_encoded(self.raw_fragment, Mode::Fragment) {
            return self.raw_fragment.to_owned();
        }
        escape(&self.fragment, Mode::Fragment)
    }

    fn write_authority(&self, output: &mut String) {
        let Authority { user, host } = &self.authority;
        let has_authority = !self.scheme.is_empty() || !host.is_empty() || user.is_some();
        if !has_authority || (self.omit_host && host.is_empty() && user.is_none()) {
            return;
        }
        if !host.is_empty() || !self.path.is_empty() || user.is_some() {
            output.push_str("//");
        }
        if let Some(user) = user {
            output.push_str(&escape(&user.username, Mode::UserPassword));
            if let Some(password) = &user.password {
                output.push(':');
                output.push_str(&escape(password, Mode::UserPassword));
            }
            output.push('@');
        }
        output.push_str(&escape(host, Mode::Host));
    }

    fn write_path(&self, output: &mut String) {
        let escaped = self.escaped_path();
        let mut path = escaped.as_str();
        let no_authority = self.authority.host.is_empty() && self.authority.user.is_none();
        if self.omit_host && no_authority && path.starts_with("//") {
            output.push_str("%2F");
            path = &path[1..];
        }
        if !path.is_empty() && !path.starts_with('/') && self.has_host() {
            output.push('/');
        }
        if output.is_empty()
            && path
                .split('/')
                .next()
                .is_some_and(|segment| segment.contains(':'))
        {
            output.push_str("./");
        }
        output.push_str(path);
    }

    pub(super) fn to_go_string(&self) -> String {
        let mut output = String::new();
        if !self.scheme.is_empty() {
            output.push_str(&self.scheme);
            output.push(':');
        }
        if self.opaque.is_empty() {
            self.write_authority(&mut output);
            self.write_path(&mut output);
        } else {
            output.push_str(self.opaque);
        }
        if self.force_query || !self.raw_query.is_empty() {
            output.push('?');
            output.push_str(self.raw_query);
        }
        if !self.fragment.is_empty() {
            output.push('#');
            output.push_str(&self.escaped_fragment());
        }
        output
    }
}

fn raw_hint<'a>(raw: &'a str, decoded: &[u8], mode: Mode) -> &'a str {
    if escape(decoded, mode) == raw {
        ""
    } else {
        raw
    }
}

fn split_scheme(raw: &str) -> Option<(&str, &str)> {
    for (index, byte) in raw.bytes().enumerate() {
        match byte {
            b'a'..=b'z' | b'A'..=b'Z' => {}
            b'0'..=b'9' | b'+' | b'-' | b'.' if index > 0 => {}
            b':' if index > 0 => return Some((&raw[..index], &raw[index + 1..])),
            b':' => return None,
            _ => break,
        }
    }
    Some(("", raw))
}

fn parse_authority(scheme: &str, authority: &str) -> Option<Authority> {
    let (userinfo, host) = match authority.rsplit_once('@') {
        Some((userinfo, host)) => (Some(userinfo), host),
        None => (None, authority),
    };
    let host = parse_host(scheme, host)?;
    let user = match userinfo {
        Some(userinfo) => Some(parse_userinfo(userinfo)?),
        None => None,
    };
    Some(Authority { user, host })
}

fn parse_userinfo(userinfo: &str) -> Option<UserInfo> {
    let valid = userinfo.chars().all(|character| {
        character.is_ascii_alphanumeric() || "-._:~!$&'()*+,;=%@".contains(character)
    });
    if !valid {
        return None;
    }
    let (username, password) = match userinfo.split_once(':') {
        Some((username, password)) => (username, Some(password)),
        None => (userinfo, None),
    };
    Some(UserInfo {
        username: unescape(username, Mode::UserPassword)?,
        password: match password {
            Some(password) => Some(unescape(password, Mode::UserPassword)?),
            None => None,
        },
    })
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
    is_ipv6(&address).then(|| [b"[", address.as_slice(), b"]", port.as_bytes()].concat())
}

fn is_ipv6(address: &[u8]) -> bool {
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
    std::str::from_utf8(ip).is_ok_and(|ip| ip.parse::<Ipv6Addr>().is_ok())
}

fn valid_optional_port(port: &[u8]) -> bool {
    port.split_first()
        .is_none_or(|(colon, digits)| *colon == b':' && digits.iter().all(u8::is_ascii_digit))
}

const fn unhex(byte: u8) -> u8 {
    match byte {
        b'0'..=b'9' => byte - b'0',
        b'a'..=b'f' => byte - b'a' + 10,
        _ => byte - b'A' + 10,
    }
}

const fn percent_byte(sequence: &[u8]) -> Option<u8> {
    match sequence {
        [high, low, ..] if high.is_ascii_hexdigit() && low.is_ascii_hexdigit() => {
            Some(unhex(*high) << 4 | unhex(*low))
        }
        _ => None,
    }
}

fn valid_escape(value: u8, sequence: &[u8], mode: Mode) -> bool {
    let is_percent = sequence.starts_with(b"25");
    match mode {
        Mode::Host => value >= 0x80 || is_percent,
        Mode::Zone => is_percent || value == b' ' || !should_escape(value, Mode::Host),
        _ => true,
    }
}

fn unescape(text: &str, mode: Mode) -> Option<Vec<u8>> {
    let bytes = text.as_bytes();
    let mut output = Vec::with_capacity(bytes.len());
    let mut index = 0;
    while let Some(&byte) = bytes.get(index) {
        if byte == b'%' {
            let sequence = &bytes[index + 1..];
            let value = percent_byte(sequence)?;
            if !valid_escape(value, sequence, mode) {
                return None;
            }
            output.push(value);
            index += 3;
            continue;
        }
        if matches!(mode, Mode::Host | Mode::Zone) && byte < 0x80 && should_escape(byte, mode) {
            return None;
        }
        output.push(byte);
        index += 1;
    }
    Some(output)
}

fn escape(bytes: &[u8], mode: Mode) -> String {
    let mut output = String::with_capacity(bytes.len());
    for &byte in bytes {
        if should_escape(byte, mode) {
            output.push('%');
            output.push(char::from(b"0123456789ABCDEF"[usize::from(byte >> 4)]));
            output.push(char::from(b"0123456789ABCDEF"[usize::from(byte & 15)]));
        } else {
            output.push(char::from(byte));
        }
    }
    output
}

fn valid_encoded(text: &str, mode: Mode) -> bool {
    text.bytes()
        .all(|byte| b"!$&'()*+,;=:@[]%".contains(&byte) || !should_escape(byte, mode))
}

fn should_escape(byte: u8, mode: Mode) -> bool {
    if byte.is_ascii_alphanumeric() {
        return false;
    }
    if matches!(mode, Mode::Host | Mode::Zone) && b"!$&'()*+,;=:[]<>\"".contains(&byte) {
        return false;
    }
    match byte {
        b'-' | b'_' | b'.' | b'~' => false,
        b'$' | b'&' | b'+' | b',' | b'/' | b':' | b';' | b'=' | b'?' | b'@' => {
            reserved_needs_escape(byte, mode)
        }
        b'!' | b'(' | b')' | b'*' => mode != Mode::Fragment,
        _ => true,
    }
}

const fn reserved_needs_escape(byte: u8, mode: Mode) -> bool {
    match mode {
        Mode::Path => byte == b'?',
        Mode::UserPassword => matches!(byte, b'@' | b'/' | b'?' | b':'),
        Mode::Fragment => false,
        Mode::Host | Mode::Zone => true,
    }
}

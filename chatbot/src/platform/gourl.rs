mod authority;
mod display;
mod escape;
mod ip;
mod query;
#[cfg(test)]
mod tests;

use std::borrow::Cow;
use std::fmt;

pub use authority::Userinfo;
pub use escape::{Encoding, unescape};
pub use ip::IpAddress;
pub use query::QueryPair;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum ParseError {
    ControlCharacter,
    EmptyRequestUri,
    MissingScheme,
    RelativeRequestUri,
    ColonInFirstSegment,
    InvalidUserinfo,
    InvalidIpLiteral,
    MissingClosingBracket,
    InvalidPort,
    InvalidIpAddress,
    InvalidEscape,
    InvalidHostCharacter,
}

impl fmt::Display for ParseError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::ControlCharacter => "net/url: invalid control character in URL",
            Self::EmptyRequestUri => "empty url",
            Self::MissingScheme => "missing protocol scheme",
            Self::RelativeRequestUri => "invalid URI for request",
            Self::ColonInFirstSegment => "first path segment in URL cannot contain colon",
            Self::InvalidUserinfo => "net/url: invalid userinfo",
            Self::InvalidIpLiteral => "invalid IP-literal",
            Self::MissingClosingBracket => "missing ']' in host",
            Self::InvalidPort => "invalid port after host",
            Self::InvalidIpAddress => "invalid host",
            Self::InvalidEscape => "invalid URL escape",
            Self::InvalidHostCharacter => "invalid character in host name",
        })
    }
}

impl std::error::Error for ParseError {}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Origin {
    Reference,
    Request,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct Url<'a> {
    scheme: String,
    opaque: &'a str,
    user: Option<Userinfo<'a>>,
    host: Cow<'a, [u8]>,
    omit_host: bool,
    path: Cow<'a, [u8]>,
    raw_path: &'a str,
    force_query: bool,
    raw_query: &'a str,
    fragment: Cow<'a, [u8]>,
    raw_fragment: &'a str,
}

impl<'a> Url<'a> {
    pub fn parse(raw: &'a str) -> Result<Self, ParseError> {
        let (reference, fragment) = raw.split_once('#').unwrap_or((raw, ""));
        let mut url = Self::parse_reference(reference, Origin::Reference)?;
        if !fragment.is_empty() {
            url.fragment = unescape(fragment, Encoding::Fragment)?;
            url.raw_fragment = raw_hint(fragment, &url.fragment, Encoding::Fragment);
        }
        Ok(url)
    }

    pub fn parse_request_uri(raw: &'a str) -> Result<Self, ParseError> {
        Self::parse_reference(raw, Origin::Request)
    }

    fn parse_reference(raw: &'a str, origin: Origin) -> Result<Self, ParseError> {
        check_reference(raw, origin)?;
        if raw == "*" {
            return Ok(Self {
                path: Cow::Borrowed(b"*"),
                ..Self::default()
            });
        }
        let (scheme, rest) = split_scheme(raw)?;
        let mut url = Self {
            scheme: scheme.to_ascii_lowercase(),
            ..Self::default()
        };
        let rest = url.split_query(rest);
        if !rest.starts_with('/') {
            if !url.scheme.is_empty() {
                url.opaque = rest;
                return Ok(url);
            }
            check_relative_path(rest, origin)?;
        }
        let path = url.split_authority(rest, origin)?;
        url.path = unescape(path, Encoding::Path)?;
        url.raw_path = raw_hint(path, &url.path, Encoding::Path);
        Ok(url)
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

    fn split_authority(&mut self, rest: &'a str, origin: Origin) -> Result<&'a str, ParseError> {
        let has_scheme = !self.scheme.is_empty();
        let allowed = has_scheme || (origin == Origin::Reference && !rest.starts_with("///"));
        let Some(after) = rest.strip_prefix("//").filter(|_| allowed) else {
            self.omit_host = has_scheme && rest.starts_with('/');
            return Ok(rest);
        };
        let (authority, path) = after.split_at(after.find('/').unwrap_or(after.len()));
        let (user, host) = authority::parse(&self.scheme, authority)?;
        self.user = user;
        self.host = host;
        Ok(path)
    }

    pub fn scheme(&self) -> &str {
        &self.scheme
    }

    pub const fn user(&self) -> Option<&Userinfo<'a>> {
        self.user.as_ref()
    }

    pub fn host(&self) -> &[u8] {
        &self.host
    }

    pub fn hostname(&self) -> &[u8] {
        authority::split_host_port(&self.host).0
    }

    pub fn port(&self) -> &[u8] {
        authority::split_host_port(&self.host).1
    }

    pub fn path(&self) -> &[u8] {
        &self.path
    }

    pub fn query_pairs(&self) -> impl Iterator<Item = QueryPair<'a>> + use<'a> {
        query::pairs(self.raw_query)
    }
}

fn check_reference(raw: &str, origin: Origin) -> Result<(), ParseError> {
    if raw.bytes().any(|byte| byte < b' ' || byte == 0x7f) {
        Err(ParseError::ControlCharacter)
    } else if raw.is_empty() && origin == Origin::Request {
        Err(ParseError::EmptyRequestUri)
    } else {
        Ok(())
    }
}

fn check_relative_path(rest: &str, origin: Origin) -> Result<(), ParseError> {
    let first_segment = rest.split_once('/').map_or(rest, |(segment, _)| segment);
    if origin == Origin::Request {
        Err(ParseError::RelativeRequestUri)
    } else if first_segment.contains(':') {
        Err(ParseError::ColonInFirstSegment)
    } else {
        Ok(())
    }
}

fn split_scheme(raw: &str) -> Result<(&str, &str), ParseError> {
    for (index, byte) in raw.bytes().enumerate() {
        match byte {
            b'a'..=b'z' | b'A'..=b'Z' => {}
            b'0'..=b'9' | b'+' | b'-' | b'.' if index > 0 => {}
            b':' if index == 0 => return Err(ParseError::MissingScheme),
            b':' => return Ok((&raw[..index], &raw[index + 1..])),
            _ => break,
        }
    }
    Ok(("", raw))
}

fn raw_hint<'a>(raw: &'a str, decoded: &[u8], encoding: Encoding) -> &'a str {
    if escape::escaped(decoded, encoding).eq(raw.chars()) {
        ""
    } else {
        raw
    }
}

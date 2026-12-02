use std::borrow::Cow;
use std::fmt::{self, Write as _};
use std::net::{Ipv4Addr, Ipv6Addr};

use super::ParseError;
use super::escape::{Encoding, escaped, unescape};

const ESCAPED_ZONE_SEPARATOR: &str = "%25";

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Userinfo<'a> {
    username: Cow<'a, [u8]>,
    password: Option<Cow<'a, [u8]>>,
}

impl fmt::Display for Userinfo<'_> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        escaped(&self.username, Encoding::UserPassword)
            .try_for_each(|c| formatter.write_char(c))?;
        if let Some(password) = &self.password {
            formatter.write_char(':')?;
            escaped(password, Encoding::UserPassword).try_for_each(|c| formatter.write_char(c))?;
        }
        Ok(())
    }
}

pub(super) type Authority<'a> = (Option<Userinfo<'a>>, Cow<'a, [u8]>);

pub(super) fn parse<'a>(scheme: &str, authority: &'a str) -> Result<Authority<'a>, ParseError> {
    let (userinfo, host) = match authority.rsplit_once('@') {
        Some((userinfo, host)) => (Some(userinfo), host),
        None => (None, authority),
    };
    let host = parse_host(scheme, host)?;
    let user = userinfo.map(parse_userinfo).transpose()?;
    Ok((user, host))
}

fn parse_userinfo(userinfo: &str) -> Result<Userinfo<'_>, ParseError> {
    if !userinfo.bytes().all(userinfo_byte) {
        return Err(ParseError::InvalidUserinfo);
    }
    let (username, password) = match userinfo.split_once(':') {
        Some((username, password)) => (username, Some(password)),
        None => (userinfo, None),
    };
    Ok(Userinfo {
        username: unescape(username, Encoding::UserPassword)?,
        password: password
            .map(|password| unescape(password, Encoding::UserPassword))
            .transpose()?,
    })
}

const fn userinfo_byte(byte: u8) -> bool {
    byte.is_ascii_alphanumeric()
        || matches!(
            byte,
            b'-' | b'.'
                | b'_'
                | b':'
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
                | b'%'
                | b'@'
        )
}

fn parse_host<'a>(scheme: &str, host: &'a str) -> Result<Cow<'a, [u8]>, ParseError> {
    match host.rfind('[') {
        Some(0) => parse_ip_literal(host).map(Cow::Owned),
        Some(_) => Err(ParseError::InvalidIpLiteral),
        None => {
            check_registered_port(scheme, host)?;
            unescape(host, Encoding::Host)
        }
    }
}

fn check_registered_port(scheme: &str, host: &str) -> Result<(), ParseError> {
    let Some(first) = host.find(':') else {
        return Ok(());
    };
    let colon = if matches!(scheme, "http" | "https") {
        first
    } else {
        host.rfind(':').unwrap_or(first)
    };
    if valid_optional_port(&host.as_bytes()[colon..]) {
        Ok(())
    } else {
        Err(ParseError::InvalidPort)
    }
}

fn parse_ip_literal(host: &str) -> Result<Vec<u8>, ParseError> {
    let close = host.rfind(']').ok_or(ParseError::MissingClosingBracket)?;
    let port = &host[close + 1..];
    if !valid_optional_port(port.as_bytes()) {
        return Err(ParseError::InvalidPort);
    }
    let literal = &host[1..close];
    let address = match literal.find(ESCAPED_ZONE_SEPARATOR) {
        Some(zone) => [
            unescape(&literal[..zone], Encoding::Host)?,
            unescape(&literal[zone..], Encoding::Zone)?,
        ]
        .concat(),
        None => unescape(literal, Encoding::Host)?.into_owned(),
    };
    check_ipv6_literal(&address)?;
    Ok([b"[", address.as_slice(), b"]", port.as_bytes()].concat())
}

fn check_ipv6_literal(address: &[u8]) -> Result<(), ParseError> {
    let text = std::str::from_utf8(address).map_err(|_| ParseError::InvalidIpAddress)?;
    match text.bytes().find(|byte| matches!(byte, b'.' | b':' | b'%')) {
        Some(b'.') if text.parse::<Ipv4Addr>().is_ok() => Err(ParseError::InvalidIpLiteral),
        Some(b':') if ipv6_with_zone(text) => Ok(()),
        _ => Err(ParseError::InvalidIpAddress),
    }
}

fn ipv6_with_zone(text: &str) -> bool {
    let address = match text.split_once('%') {
        Some((_, "")) => return false,
        Some((address, _)) => address,
        None => text,
    };
    address.parse::<Ipv6Addr>().is_ok()
}

pub(super) fn split_host_port(host: &[u8]) -> (&[u8], &[u8]) {
    let (host, port) = match host.iter().rposition(|byte| *byte == b':') {
        Some(colon) if valid_optional_port(&host[colon..]) => (&host[..colon], &host[colon + 1..]),
        _ => (host, &[][..]),
    };
    let host = host
        .strip_prefix(b"[")
        .and_then(|inner| inner.strip_suffix(b"]"))
        .unwrap_or(host);
    (host, port)
}

fn valid_optional_port(port: &[u8]) -> bool {
    port.split_first()
        .is_none_or(|(colon, digits)| *colon == b':' && digits.iter().all(u8::is_ascii_digit))
}

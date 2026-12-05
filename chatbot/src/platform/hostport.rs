use std::fmt;

#[cfg(test)]
mod tests;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct InvalidHostPort;

impl fmt::Display for InvalidHostPort {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("invalid host:port address")
    }
}

impl std::error::Error for InvalidHostPort {}

pub fn split(hostport: &str) -> Result<(&str, &str), InvalidHostPort> {
    let colon = hostport.rfind(':').ok_or(InvalidHostPort)?;
    let (host, open, close) = if hostport.starts_with('[') {
        let end = hostport.find(']').ok_or(InvalidHostPort)?;
        if end + 1 != colon {
            return Err(InvalidHostPort);
        }
        (&hostport[1..end], 1, end + 1)
    } else {
        let host = &hostport[..colon];
        if host.contains(':') {
            return Err(InvalidHostPort);
        }
        (host, 0, 0)
    };
    if hostport[open..].contains('[') || hostport[close..].contains(']') {
        return Err(InvalidHostPort);
    }
    Ok((host, &hostport[colon + 1..]))
}

pub fn join(host: &str, port: u16) -> String {
    if host.contains(':') {
        format!("[{host}]:{port}")
    } else {
        format!("{host}:{port}")
    }
}

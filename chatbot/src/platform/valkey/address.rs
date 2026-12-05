#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum SplitError {
    MissingPort,
    MissingBracket,
    TooManyColons,
    UnexpectedBracket,
}

pub fn split_host_port(hostport: &str) -> Result<(&str, &str), SplitError> {
    let colon = hostport.rfind(':').ok_or(SplitError::MissingPort)?;
    let (host, open, close) = if hostport.starts_with('[') {
        let end = hostport.find(']').ok_or(SplitError::MissingBracket)?;
        if end + 1 == hostport.len() {
            return Err(SplitError::MissingPort);
        }
        if end + 1 != colon {
            return Err(if hostport.as_bytes()[end + 1] == b':' {
                SplitError::TooManyColons
            } else {
                SplitError::MissingPort
            });
        }
        (&hostport[1..end], 1, end + 1)
    } else {
        let host = &hostport[..colon];
        if host.contains(':') {
            return Err(SplitError::TooManyColons);
        }
        (host, 0, 0)
    };
    if hostport[open..].contains('[') || hostport[close..].contains(']') {
        return Err(SplitError::UnexpectedBracket);
    }
    Ok((host, &hostport[colon + 1..]))
}

pub fn join_host_port(host: &str, port: u16) -> String {
    if host.contains(':') {
        format!("[{host}]:{port}")
    } else {
        format!("{host}:{port}")
    }
}

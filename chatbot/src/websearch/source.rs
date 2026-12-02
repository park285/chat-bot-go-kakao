use super::MAX_SOURCE_URL_BYTES;
use super::address::is_unsafe_source;
use crate::platform::gotext;
use crate::platform::gourl::{Encoding, IpAddress, Url, unescape};

const MAX_HOSTNAME_BYTES: usize = 253;
const MAX_LABEL_BYTES: usize = 63;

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
    let public = match IpAddress::parse(lowered) {
        Some(address) => !is_unsafe_source(address),
        None => valid_hostname(lowered),
    };
    public.then_some(hostname)
}

pub(super) fn fragment_unescapes(url: &str) -> bool {
    let fragment = url.split_once('#').map_or("", |(_, fragment)| fragment);
    unescape(fragment, Encoding::Fragment).is_ok()
}

fn local_name(hostname: &str) -> bool {
    match hostname.rsplit_once('.') {
        Some((_, last)) => matches!(last, "localhost" | "local"),
        None => hostname == "localhost",
    }
}

fn request_hostname(raw: &str) -> Option<String> {
    let url = Url::parse_request_uri(raw).ok()?;
    if url.scheme() != "https" || url.user().is_some() {
        return None;
    }
    String::from_utf8(url.hostname().to_vec())
        .ok()
        .filter(|hostname| !hostname.is_empty())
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

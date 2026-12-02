use std::borrow::Cow;
use std::fmt::Write as _;

use http::{Method, Uri};
use iris_client::webhook::PATH_WEBHOOK;

use super::settings::Settings;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub(super) enum Route {
    Webhook,
    Health,
    Ready,
    ReadyRuntime,
    Metrics,
    Workers,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub(super) enum Target {
    Route(Route),
    Redirect(String),
    Missing,
}

pub(super) struct Table {
    entries: Vec<(&'static str, Route)>,
}

impl Table {
    pub(super) fn ingress(settings: &Settings) -> Self {
        let mut entries = vec![(PATH_WEBHOOK, Route::Webhook)];
        if settings.metrics.enabled && settings.metrics.public {
            entries.push(("/metrics", Route::Metrics));
        }
        if settings.ready.runtime_public && !settings.ready_runtime_withheld {
            entries.push(("/ready/runtime", Route::ReadyRuntime));
        }
        entries.extend([("/health", Route::Health), ("/ready", Route::Ready)]);
        Self { entries }
    }

    pub(super) fn listener() -> Self {
        Self {
            entries: vec![
                ("/metrics", Route::Metrics),
                ("/diagnostics/workers", Route::Workers),
            ],
        }
    }

    pub(super) fn resolve(&self, method: &Method, uri: &Uri) -> Target {
        let escaped = escaped_path(uri.path());
        if *method != Method::CONNECT {
            let clean = clean_path(&escaped);
            if clean != escaped {
                return Target::Redirect(location(clean, uri.query()));
            }
        }
        self.entries
            .iter()
            .find(|(pattern, _)| matches(pattern, &escaped))
            .map_or(Target::Missing, |(_, route)| Target::Route(*route))
    }
}

fn matches(pattern: &str, path: &str) -> bool {
    let (Some(pattern), Some(path)) = (pattern.strip_prefix('/'), path.strip_prefix('/')) else {
        return false;
    };
    path.split('/')
        .map(unescape)
        .eq(pattern.split('/').map(str::as_bytes))
}

fn location(mut clean: String, query: Option<&str>) -> String {
    if let Some(query) = query.filter(|query| !query.is_empty()) {
        clean.push('?');
        clean.push_str(query);
    }
    clean
}

fn clean_path(path: &str) -> String {
    let mut segments = Vec::new();
    for segment in path.split('/') {
        match segment {
            "" | "." => {}
            ".." => {
                segments.pop();
            }
            _ => segments.push(segment),
        }
    }
    let mut clean = format!("/{}", segments.join("/"));
    if path.ends_with('/') && clean != "/" {
        clean.push('/');
    }
    clean
}

fn escaped_path(raw: &str) -> Cow<'_, str> {
    if raw.bytes().all(valid_encoded) {
        return Cow::Borrowed(raw);
    }
    let mut escaped = String::with_capacity(raw.len());
    for byte in unescape(raw).iter().copied() {
        if should_escape(byte) {
            let _ = write!(escaped, "%{byte:02X}");
        } else {
            escaped.push(char::from(byte));
        }
    }
    Cow::Owned(escaped)
}

const fn should_escape(byte: u8) -> bool {
    !(byte.is_ascii_alphanumeric()
        || matches!(
            byte,
            b'-' | b'_'
                | b'.'
                | b'~'
                | b'$'
                | b'&'
                | b'+'
                | b','
                | b'/'
                | b':'
                | b';'
                | b'='
                | b'@'
        ))
}

const fn valid_encoded(byte: u8) -> bool {
    matches!(byte, b'!' | b'\'' | b'(' | b')' | b'*' | b'[' | b']' | b'%') || !should_escape(byte)
}

fn unescape(segment: &str) -> Cow<'_, [u8]> {
    let bytes = segment.as_bytes();
    if !bytes.contains(&b'%') {
        return Cow::Borrowed(bytes);
    }
    let mut decoded = Vec::with_capacity(bytes.len());
    let mut rest = bytes;
    while let Some((&byte, tail)) = rest.split_first() {
        rest = if byte == b'%' {
            let [high, low, after @ ..] = tail else {
                return Cow::Borrowed(bytes);
            };
            let Some(value) = hex(*high).zip(hex(*low)).map(|(high, low)| high << 4 | low) else {
                return Cow::Borrowed(bytes);
            };
            decoded.push(value);
            after
        } else {
            decoded.push(byte);
            tail
        };
    }
    Cow::Owned(decoded)
}

fn hex(digit: u8) -> Option<u8> {
    char::from(digit)
        .to_digit(16)
        .and_then(|value| u8::try_from(value).ok())
}

use std::borrow::Cow;
use std::fmt::Write as _;

use http::{Method, Uri};
use iris_client::webhook::PATH_WEBHOOK;

use super::settings::Settings;

const ADMIN_TREE: &str = "/admin/";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub(super) enum Route {
    Webhook,
    Health,
    Ready,
    ReadyRuntime,
    ReadyRuntimeAdmin,
    Metrics,
    AdminMetrics,
    Admin,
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
    pub(super) fn ingress(settings: &Settings, admin: bool) -> Self {
        let mut entries = vec![(PATH_WEBHOOK, Route::Webhook)];
        if settings.metrics.enabled && settings.metrics.public {
            entries.push(("/metrics", Route::Metrics));
        }
        if !settings.ready_runtime_withheld && settings.ready.runtime_public {
            entries.push(("/ready/runtime", Route::ReadyRuntime));
        }
        if admin {
            if settings.ready_runtime_withheld {
                entries.push(("/ready/runtime", Route::ReadyRuntimeAdmin));
            }
            if settings.metrics.enabled {
                entries.push(("/admin/metrics", Route::AdminMetrics));
            }
            entries.push((ADMIN_TREE, Route::Admin));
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
        if let Some((_, route)) = self
            .entries
            .iter()
            .find(|(pattern, _)| matches(pattern, &escaped))
        {
            return Target::Route(*route);
        }
        if let Some((_, route)) = self
            .entries
            .iter()
            .find(|(pattern, _)| within(pattern, &escaped))
        {
            return Target::Route(*route);
        }
        let slashed = format!("{escaped}/");
        if self
            .entries
            .iter()
            .any(|(pattern, _)| is_tree(pattern) && matches(pattern, &slashed))
        {
            return Target::Redirect(location(slashed, uri.query()));
        }
        Target::Missing
    }
}

pub(super) fn decoded_path(path: &str) -> Option<String> {
    let decoded = String::from_utf8(unescape(path).into_owned()).ok()?;
    let representable = !decoded.contains(['?', '#']) && decoded.parse::<Uri>().is_ok();
    (decoded != path && representable).then_some(decoded)
}

fn is_tree(pattern: &str) -> bool {
    pattern.len() > 1 && pattern.ends_with('/')
}

fn within(pattern: &str, path: &str) -> bool {
    let Some(parent) = pattern.strip_suffix('/').filter(|_| is_tree(pattern)) else {
        return false;
    };
    let (Some(parent), Some(path)) = (parent.strip_prefix('/'), path.strip_prefix('/')) else {
        return false;
    };
    let wanted = parent.split('/').count();
    let mut segments = path.split('/');
    let prefix_matches = segments
        .by_ref()
        .take(wanted)
        .map(unescape)
        .eq(parent.split('/').map(str::as_bytes));
    prefix_matches && segments.next().is_some()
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

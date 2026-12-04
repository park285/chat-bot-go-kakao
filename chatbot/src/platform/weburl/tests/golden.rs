use std::collections::BTreeMap;

use serde::Deserialize;

use crate::ai::Citation;
use crate::bot::media::validate_image_download_url;
use crate::platform::analytics::Provider;
use crate::platform::valkey::{Settings, Target};
use crate::platform::weburl::http_endpoint;
use crate::websearch::anthropicmessages::{EndpointError, resolve_endpoint};
use crate::websearch::{normalize_sources, valid_source_url};
use crate::youtube::{Error, canonical_url};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const SURFACES: [&str; 6] = [
    "anthropic",
    "config",
    "media",
    "source",
    "valkey",
    "youtube",
];
const VALKEY_TAGS: [(&str, &str); 6] = [
    ("VALKEY_URL is required", "required"),
    ("invalid valkey endpoint URL", "url"),
    ("redis or rediss", "unsupported"),
    ("database", "database"),
    ("credentials", "credentials"),
    ("address", "address"),
];

#[derive(Deserialize)]
struct Row {
    s: String,
    i: String,
    o: String,
    previous: Option<String>,
    reason: Option<String>,
}

#[test]
fn golden_rows_hold_and_every_recorded_difference_has_a_reason() {
    let mut counts = BTreeMap::new();
    for line in GOLDEN.lines() {
        let row: Row = serde_json::from_str(line).unwrap_or_else(|error| panic!("{line}: {error}"));
        assert_eq!(outcome(&row.s, &row.i), row.o, "{}: {:?}", row.s, row.i);
        if row
            .previous
            .as_ref()
            .is_some_and(|previous| *previous != row.o)
        {
            assert!(
                row.reason
                    .as_deref()
                    .is_some_and(|reason| !reason.is_empty()),
                "{}: {:?}",
                row.s,
                row.i
            );
        }
        *counts.entry(row.s).or_insert(0_usize) += 1;
    }
    assert_eq!(
        counts.keys().map(String::as_str).collect::<Vec<_>>(),
        SURFACES
    );
}

fn outcome(surface: &str, raw: &str) -> String {
    match surface {
        "youtube" => youtube(raw),
        "source" => source(raw),
        "media" => validate_image_download_url(raw)
            .map_or_else(|error| media_class(&error.to_string()), |_| "ok".to_owned()),
        "valkey" => valkey(raw),
        "anthropic" => anthropic(raw),
        "config" => if http_endpoint(raw.trim()).is_ok() {
            "valid"
        } else {
            "invalid"
        }
        .to_owned(),
        other => panic!("unknown surface {other}"),
    }
}

fn youtube(raw: &str) -> String {
    match canonical_url(raw) {
        Ok(url) => url,
        Err(Error::NotVideo) => "err:not_video".to_owned(),
        Err(Error::InvalidVideoUrl) => "err:invalid".to_owned(),
        Err(error) => format!("err:{error}"),
    }
}

fn source(raw: &str) -> String {
    if !valid_source_url(raw) {
        return "rejected".to_owned();
    }
    let sources = normalize_sources(&[Citation {
        title: String::new(),
        url: raw.to_owned(),
    }]);
    format!(
        "public:{}",
        sources.first().map_or("", |source| source.title.as_str())
    )
}

fn media_class(message: &str) -> String {
    if let Some(host) = message.strip_prefix("image download host not allowed: ") {
        return format!("host_denied:{host}");
    }
    match message {
        "image download requires https" => "not_https",
        "image download url must not carry credentials" => "credentials",
        _ => "invalid",
    }
    .to_owned()
}

fn valkey(raw: &str) -> String {
    match Target::parse(&Settings {
        url: raw,
        ..Settings::default()
    }) {
        Ok(target) => format!(
            "ok:{}|db={}|tls={}|sni={}",
            target.endpoint(),
            target.database(),
            target.uses_tls(),
            target.server_name().unwrap_or("")
        ),
        Err(error) => {
            let message = error.to_string();
            VALKEY_TAGS
                .iter()
                .find(|(needle, _)| message.contains(needle))
                .map_or_else(|| format!("err:{message}"), |(_, tag)| format!("err:{tag}"))
        }
    }
}

fn anthropic(raw: &str) -> String {
    match resolve_endpoint(raw) {
        Ok((endpoint, provider)) => {
            let provider = match provider {
                Provider::Anthropic => "anthropic",
                Provider::DeepSeek => "deepseek",
                _ => "compatible",
            };
            format!("ok:{endpoint}|{provider}")
        }
        Err(EndpointError::Parse(_)) => "err:parse".to_owned(),
        Err(EndpointError::NotAbsoluteHttp) => "err:not_http".to_owned(),
        Err(EndpointError::QueryOrFragment) => "err:query_or_fragment".to_owned(),
        Err(EndpointError::Credentials) => "err:credentials".to_owned(),
    }
}

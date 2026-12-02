#[cfg(test)]
mod tests;

use std::sync::LazyLock;

use regex::Regex;

use super::preset::selected_message;
use super::wire::OutputItem;
use crate::ai::Citation;
use crate::platform::gotext::fold_eq_ascii;
use crate::platform::gourl::{Encoding, Url, unescape};
use crate::websearch::normalize_sources;

const URL_CITATION: &str = "url_citation";
const OUTPUT_TEXT: &str = "output_text";
const TRACKING_KEY: &[u8] = b"utm_source";
const TRACKING_VALUE: &str = "openai";

static HTTPS_URL: LazyLock<Regex> =
    LazyLock::new(|| Regex::new(r#"https://[^\t\n\f\r <>"\])]+"#).expect("https url pattern"));

pub fn extract(output: &[&OutputItem], selected_text: &str) -> Vec<Citation> {
    let Some(item) = selected_message(output, selected_text) else {
        return Vec::new();
    };
    let sources: Vec<Citation> = item
        .parts()
        .filter(|part| part.kind.as_str() == OUTPUT_TEXT)
        .flat_map(|part| part.annotations.objects())
        .filter(|annotation| annotation.kind.as_str() == URL_CITATION)
        .map(|annotation| Citation {
            title: annotation.title.as_str().to_owned(),
            url: strip_tracking_param(annotation.url.as_str()),
        })
        .collect();
    normalize_sources(&sources)
}

pub fn strip_tracking_params(text: &str) -> String {
    HTTPS_URL
        .replace_all(text, |captures: &regex::Captures<'_>| {
            strip_tracking_param(&captures[0])
        })
        .into_owned()
}

pub fn strip_tracking_param(raw: &str) -> String {
    let Some((query_start, query_end)) = tracked_query(raw) else {
        return raw.to_owned();
    };
    let query = &raw[query_start + 1..query_end];
    let kept: Vec<&str> = query
        .split('&')
        .filter(|pair| !is_tracking_pair(pair))
        .collect();
    if kept.len() == query.split('&').count() {
        return raw.to_owned();
    }
    if kept.is_empty() {
        return format!("{}{}", &raw[..query_start], &raw[query_end..]);
    }
    format!(
        "{}{}{}",
        &raw[..=query_start],
        kept.join("&"),
        &raw[query_end..]
    )
}

fn tracked_query(raw: &str) -> Option<(usize, usize)> {
    let parsed = Url::parse(raw).ok()?;
    if parsed.scheme() != "https" || parsed.host().is_empty() {
        return None;
    }
    let reference = raw.split_once('#').map_or(raw, |(reference, _)| reference);
    let (_, raw_query) = reference.split_once('?')?;
    if raw_query.is_empty() {
        return None;
    }
    let query_start = raw.find('?')?;
    let query_end = raw[query_start + 1..]
        .find('#')
        .map_or(raw.len(), |offset| query_start + 1 + offset);
    Some((query_start, query_end))
}

fn is_tracking_pair(pair: &str) -> bool {
    let Some((raw_key, raw_value)) = pair.split_once('=') else {
        return false;
    };
    let (Ok(key), Ok(value)) = (
        unescape(raw_key, Encoding::QueryComponent),
        unescape(raw_value, Encoding::QueryComponent),
    ) else {
        return false;
    };
    *key == *TRACKING_KEY && fold_eq_ascii(String::from_utf8_lossy(&value).trim(), TRACKING_VALUE)
}

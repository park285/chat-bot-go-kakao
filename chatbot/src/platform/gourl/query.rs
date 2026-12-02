use std::borrow::Cow;

use super::escape::{Encoding, unescape};

const MAX_QUERY_PARAMS: usize = 10_000;

pub type QueryPair<'a> = (Cow<'a, [u8]>, Cow<'a, [u8]>);

pub(super) fn pairs(query: &str) -> impl Iterator<Item = QueryPair<'_>> {
    let within_limit = query.matches('&').count() < MAX_QUERY_PARAMS;
    let query = if within_limit { query } else { "" };
    query
        .split('&')
        .filter(|pair| !pair.is_empty() && !pair.contains(';'))
        .filter_map(|pair| {
            let (name, value) = pair.split_once('=').unwrap_or((pair, ""));
            let name = unescape(name, Encoding::QueryComponent).ok()?;
            let value = unescape(value, Encoding::QueryComponent).ok()?;
            Some((name, value))
        })
}

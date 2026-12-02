use std::borrow::Cow;
use std::collections::HashSet;

use crate::platform::guardtext::{self, Views};

const VIEWS_PER_TEXT: usize = 4;

pub(super) fn of(text: &str, protected_projection: bool) -> Vec<String> {
    of_all(std::iter::once(text), 1, protected_projection)
}

pub(super) fn with_candidates(
    text: &str,
    protected_projection: bool,
    candidates: &[String],
) -> Vec<String> {
    let values = std::iter::once(text).chain(candidates.iter().map(String::as_str));
    of_all(values, 1 + candidates.len(), protected_projection)
}

pub(super) fn of_each(values: &[String], protected_projection: bool) -> Vec<String> {
    of_all(
        values.iter().map(String::as_str),
        values.len(),
        protected_projection,
    )
}

fn of_all<'a>(
    values: impl Iterator<Item = &'a str>,
    count: usize,
    protected_projection: bool,
) -> Vec<String> {
    let per_text = VIEWS_PER_TEXT + usize::from(protected_projection);
    let mut surfaces = Vec::with_capacity(per_text * count);
    for value in values {
        push_views(&mut surfaces, value, protected_projection);
    }
    compact(surfaces)
}

fn push_views(surfaces: &mut Vec<String>, text: &str, protected_projection: bool) {
    let views = guardtext::normalize_views(text);
    let stripped = guardtext::strip_format_and_combining(text);
    let stripped_norm = guardtext::normalize(&stripped);
    let projection = protected_projection.then(|| output_projection(text, &stripped, &views));
    let Views { raw, norm, joined } = views;
    surfaces.extend([raw, norm, joined, stripped_norm]);
    surfaces.extend(projection);
}

pub(super) fn exact_projection(text: &str) -> String {
    let stripped = guardtext::strip_format_and_combining(text);
    projection_from_views(&guardtext::normalize_views(&stripped))
}

fn output_projection(text: &str, stripped: &str, views: &Views) -> String {
    if stripped == text {
        projection_from_views(views)
    } else {
        projection_from_views(&guardtext::normalize_views(stripped))
    }
}

fn projection_from_views(views: &Views) -> String {
    let joined = guardtext::join_short_separators(&views.raw, views.raw.len());
    let normalized = if joined == views.raw {
        Cow::Borrowed(views.norm.as_str())
    } else {
        Cow::Owned(guardtext::normalize(&joined))
    };
    guardtext::join_short_separators(&normalized, normalized.len())
}

fn compact(values: Vec<String>) -> Vec<String> {
    let mut seen = HashSet::with_capacity(values.len());
    values
        .into_iter()
        .filter(|value| !value.trim().is_empty() && seen.insert(value.clone()))
        .collect()
}

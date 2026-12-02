use std::ops::Range;
use std::sync::LazyLock;

use regex::{Captures, Regex};

use crate::platform::gotext;

pub(super) const MAX_QUERY_CHARS: usize = 80;
pub(super) const MAX_SYMBOL_BYTES: usize = 32;

static LEVERAGE: LazyLock<Regex> = LazyLock::new(|| {
    Regex::new(r"[+-]?[0-9]+(?:\.[0-9]+)?[x배]").expect("leverage factor pattern compiles")
});

const fn fold_width(character: char) -> char {
    match character {
        '\u{FF01}'..='\u{FF5E}' => match char::from_u32(character as u32 - 0xFEE0) {
            Some(folded) => folded,
            None => character,
        },
        '\u{2212}' => '-',
        other => other,
    }
}

pub(super) fn normalize_text(text: &str) -> String {
    gotext::lower(&text.chars().map(fold_width).collect::<String>())
}

pub(super) const fn is_separator(character: char) -> bool {
    character.is_whitespace() || matches!(character, '(' | ')' | '[' | ']')
}

pub(super) fn normalize_name(name: &str) -> String {
    normalize_text(name)
        .chars()
        .filter(|character| !character.is_whitespace())
        .collect()
}

pub(super) fn search_key(name: &str) -> String {
    let key: String = normalize_text(name)
        .chars()
        .filter(|character| !is_separator(*character))
        .collect();
    LEVERAGE
        .replace_all(&key, |factor: &Captures<'_>| {
            let factor = &factor[0];
            let factor = factor.strip_suffix('배').unwrap_or(factor);
            let factor = factor.strip_suffix('x').unwrap_or(factor);
            let factor = factor.strip_prefix('+').unwrap_or(factor);
            format!("{factor}x")
        })
        .into_owned()
}

pub(super) fn symbol_variant_key(symbol: &str) -> String {
    normalize_text(symbol)
        .chars()
        .filter(|character| !character.is_whitespace() && !matches!(character, '.' | '-' | '/'))
        .collect()
}

pub(super) fn is_symbol(text: &str) -> bool {
    !text.is_empty()
        && text
            .bytes()
            .all(|byte| byte.is_ascii_alphanumeric() || matches!(byte, b'.' | b'-'))
}

pub(super) fn is_direct_symbol_query(query: &str) -> bool {
    if !is_symbol(&normalize_name(query)) {
        return false;
    }
    let mut words = query.split_whitespace();
    let first = words.next();
    let second = words.next();
    second.is_none()
        || [first, second]
            .into_iter()
            .flatten()
            .chain(words)
            .all(is_single_char)
}

fn is_single_char(word: &str) -> bool {
    let mut characters = word.chars();
    characters.next().is_some() && characters.next().is_none()
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub(super) struct Key {
    text: String,
    factors: Vec<Range<usize>>,
}

impl Key {
    pub(super) fn new(text: String) -> Self {
        let factors = LEVERAGE
            .find_iter(&text)
            .map(|found| found.range())
            .collect();
        Self { text, factors }
    }

    pub(super) fn contains_term(&self, term: &Self) -> bool {
        if term.factors.is_empty() {
            return self.text.contains(&term.text);
        }
        let mut offset = 0;
        while let Some(found) = self
            .text
            .get(offset..)
            .and_then(|rest| rest.find(&term.text))
        {
            let start = offset + found;
            if term.factors.iter().all(|factor| {
                self.factors
                    .contains(&(start + factor.start..start + factor.end))
            }) {
                return true;
            }
            offset = start + self.text[start..].chars().next().map_or(1, char::len_utf8);
        }
        false
    }
}

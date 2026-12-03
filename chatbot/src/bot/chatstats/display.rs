use crate::platform::plaintext::strip_bidi_controls;

const MAX_NAME_CHARS: usize = 80;
const MAX_NAME_SCAN_BYTES: usize = 1024;
const ELLIPSIS: char = '\u{2026}';

const fn breaks_line(letter: char) -> bool {
    letter.is_control() || matches!(letter, '\u{2028}' | '\u{2029}')
}

pub fn display_name(value: &str) -> String {
    let scanned = &value[..value.floor_char_boundary(MAX_NAME_SCAN_BYTES)];
    let visible: String = strip_bidi_controls(scanned)
        .chars()
        .map(|letter| if breaks_line(letter) { ' ' } else { letter })
        .collect();
    let trimmed = visible.trim();
    match trimmed.char_indices().nth(MAX_NAME_CHARS) {
        None if scanned.len() == value.len() => trimmed.to_owned(),
        _ => {
            let keep = trimmed
                .char_indices()
                .nth(MAX_NAME_CHARS - 1)
                .map_or(trimmed.len(), |(index, _)| index);
            let mut shortened = trimmed[..keep].trim_end().to_owned();
            shortened.push(ELLIPSIS);
            shortened
        }
    }
}

pub fn display_or(value: &str, placeholder: &str) -> String {
    match display_name(value) {
        visible if visible.is_empty() => placeholder.to_owned(),
        visible => visible,
    }
}

pub fn summary_text(value: &str) -> String {
    let stripped = strip_bidi_controls(value);
    let mut text = String::with_capacity(stripped.len());
    let mut letters = stripped.chars().peekable();
    while let Some(letter) = letters.next() {
        match letter {
            '\r' => {
                letters.next_if_eq(&'\n');
                text.push('\n');
            }
            '\n' | '\t' => text.push(letter),
            '\u{2028}' | '\u{2029}' => text.push('\n'),
            letter if letter.is_control() => {}
            letter => text.push(letter),
        }
    }
    text.trim().to_owned()
}

pub fn without_queries(text: &str) -> String {
    let mut redacted = String::with_capacity(text.len());
    for piece in text.split_inclusive(char::is_whitespace) {
        let token = piece.trim_end_matches(char::is_whitespace);
        let gap = &piece[token.len()..];
        match token.find('?') {
            Some(query) if token[..query].contains('/') => redacted.push_str(&token[..query]),
            _ => redacted.push_str(token),
        }
        redacted.push_str(gap);
    }
    redacted
}

pub fn go_lower(text: &str) -> String {
    let mut lowered = String::with_capacity(text.len());
    for character in text.chars() {
        if character == '\u{130}' {
            lowered.push('i');
        } else {
            lowered.extend(character.to_lowercase());
        }
    }
    lowered
}

pub fn fold_eq_ascii(text: &str, ascii: &str) -> bool {
    let mut characters = text.chars();
    ascii.bytes().all(|byte| {
        characters
            .next()
            .is_some_and(|character| folds_to(character, byte))
    }) && characters.next().is_none()
}

fn folds_to(character: char, byte: u8) -> bool {
    character.eq_ignore_ascii_case(&char::from(byte))
        || matches!(
            (character, byte.to_ascii_lowercase()),
            ('\u{212a}', b'k') | ('\u{17f}', b's')
        )
}

pub fn go_string(bytes: &[u8]) -> String {
    let mut text = String::with_capacity(bytes.len());
    for chunk in bytes.utf8_chunks() {
        text.push_str(chunk.valid());
        text.extend(chunk.invalid().iter().map(|_| '\u{fffd}'));
    }
    text
}

pub(super) fn escape_html(output: &mut String, text: &str) {
    for character in text.chars() {
        match character {
            '&' => output.push_str("&amp;"),
            '\'' => output.push_str("&#39;"),
            '<' => output.push_str("&lt;"),
            '>' => output.push_str("&gt;"),
            '"' => output.push_str("&#34;"),
            _ => output.push(character),
        }
    }
}

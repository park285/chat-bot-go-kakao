use std::collections::HashMap;
use std::fmt::{self, Write as _};
use std::hash::BuildHasher;
use std::time::{Duration, SystemTime};

use super::link::{LinkError, SourceLink};
use super::{Claim, Item, MAX_CLAIM_ITEMS, MAX_MARKDOWN_CHARS};
use crate::platform::plaintext::strip_bidi_controls;

pub(super) const MAX_DISPLAY_NAME_CHARS: usize = 80;
pub(super) const MAX_DISPLAY_NAME_SCAN_BYTES: usize = 4096;
const UNKNOWN_SENDER: &str = "알 수 없는 사용자";
const MARKDOWN_SPECIAL: &[char] = &[
    '\\', '`', '*', '_', '{', '}', '[', ']', '(', ')', '#', '+', '-', '.', '!', '|', '>', '~', '=',
];

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum RenderError {
    NoItems,
    TooManyItems(usize),
    Link(LinkError),
    TooLong,
}

impl fmt::Display for RenderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::NoItems => formatter.write_str("mention digest requires at least one item"),
            Self::TooManyItems(count) => write!(
                formatter,
                "mention digest item count {count} exceeds limit {MAX_CLAIM_ITEMS}"
            ),
            Self::Link(source) => write!(formatter, "build mention source link: {source}"),
            Self::TooLong => write!(
                formatter,
                "mention digest body exceeds {MAX_MARKDOWN_CHARS} Unicode code points"
            ),
        }
    }
}

impl std::error::Error for RenderError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Link(source) => Some(source),
            _ => None,
        }
    }
}

pub fn render_digest<S: BuildHasher>(
    claim: &Claim,
    items: &[Item],
    canonical_names: &HashMap<String, String, S>,
) -> Result<String, RenderError> {
    match items.len() {
        0 => return Err(RenderError::NoItems),
        count if count > MAX_CLAIM_ITEMS => return Err(RenderError::TooManyItems(count)),
        _ => {}
    }
    let mut body = String::new();
    let _ = write!(body, "**놓친 멘션 {}건**\n\n", items.len());
    for item in items {
        let link = SourceLink::resolve(
            &item.room_id,
            &item.source_message_id,
            &item.source_thread_id,
            item.source_thread_scope,
        )
        .map_err(RenderError::Link)?;
        let name = escape_display_name(&sender_name(item, canonical_names));
        let age = relative_time(claim.returned_at, item.mentioned_at);
        let _ = match link.url() {
            Some(url) => writeln!(body, "- {name} · {age} · [{}]({url})", link.label()),
            None => writeln!(body, "- {name} · {age} · {}", link.label()),
        };
    }
    if claim.remaining_count > 0 {
        let _ = writeln!(
            body,
            "\n아직 {}건이 남아 있습니다. 다음 활동 때 이어서 알려드립니다.",
            claim.remaining_count
        );
    }
    let body = body.trim();
    if body.chars().count() > MAX_MARKDOWN_CHARS {
        return Err(RenderError::TooLong);
    }
    Ok(body.to_owned())
}

fn sender_name<S: BuildHasher>(
    item: &Item,
    canonical_names: &HashMap<String, String, S>,
) -> String {
    let canonical = canonical_names
        .get(&item.sender_user_id)
        .map_or("", |name| scanned_prefix(name).trim());
    let chosen = if canonical.is_empty() {
        item.sender_name_snapshot.as_str()
    } else {
        canonical
    };
    let sanitized = sanitize_display_name(chosen);
    if sanitized.is_empty() {
        UNKNOWN_SENDER.to_owned()
    } else {
        sanitized
    }
}

fn scanned_prefix(name: &str) -> &str {
    &name[..name.floor_char_boundary(MAX_DISPLAY_NAME_SCAN_BYTES)]
}

pub(super) fn sanitize_display_name(name: &str) -> String {
    let stripped = strip_bidi_controls(scanned_prefix(name));
    let mut cleaned = String::new();
    let mut last_space = false;
    for character in stripped.trim().chars() {
        if character.is_control() || character.is_whitespace() {
            if !cleaned.is_empty() && !last_space {
                cleaned.push(' ');
                last_space = true;
            }
            continue;
        }
        cleaned.push(character);
        last_space = false;
    }
    let cleaned = cleaned.trim();
    let end = cleaned
        .char_indices()
        .nth(MAX_DISPLAY_NAME_CHARS)
        .map_or(cleaned.len(), |(index, _)| index);
    cleaned[..end].trim().to_owned()
}

pub(super) fn escape_display_name(value: &str) -> String {
    let mut escaped = String::new();
    let mut rendered = 0;
    for character in value.chars() {
        let special = MARKDOWN_SPECIAL.contains(&character);
        let width = if special { 2 } else { 1 };
        if rendered + width > MAX_DISPLAY_NAME_CHARS {
            break;
        }
        if special {
            escaped.push('\\');
        }
        escaped.push(character);
        rendered += width;
    }
    escaped.trim().to_owned()
}

pub(super) fn relative_time(returned_at: SystemTime, mentioned_at: SystemTime) -> String {
    const MINUTE: u64 = 60;
    const HOUR: u64 = 60 * MINUTE;
    const DAY: u64 = 24 * HOUR;
    let seconds = returned_at
        .duration_since(mentioned_at)
        .unwrap_or(Duration::ZERO)
        .as_secs();
    match seconds {
        0..HOUR => format!("{}분 전", (seconds / MINUTE).max(1)),
        HOUR..DAY => format!("{}시간 전", seconds / HOUR),
        _ => format!("{}일 전", seconds / DAY),
    }
}

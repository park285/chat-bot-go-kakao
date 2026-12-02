use std::collections::HashSet;
use std::fmt;
use std::iter;

use serde::de::{self, DeserializeSeed, EnumAccess, MapAccess, SeqAccess, VariantAccess, Visitor};

use super::scalar::{Scalar, render_key, resolve_plain};

#[derive(Debug)]
pub(super) enum Raw {
    Text(String),
    Null,
    Skip,
    Other(&'static str),
    List(Vec<Self>),
    Map(Mapping),
}

#[derive(Debug, Default)]
pub(super) struct Mapping {
    pub(super) entries: Vec<(Key, Raw)>,
    pub(super) merge: Option<Box<Raw>>,
}

#[derive(Debug)]
pub(super) struct Key {
    raw: String,
    kind: KeyKind,
}

#[derive(Debug)]
enum KeyKind {
    Merge,
    Text,
    Null,
    Typed(String),
}

impl Key {
    pub(super) const fn is_text(&self) -> bool {
        matches!(self.kind, KeyKind::Text)
    }

    pub(super) fn name(&self, string_keys: bool) -> Option<String> {
        match (&self.kind, string_keys) {
            (KeyKind::Null, true) => None,
            (KeyKind::Null, false) => Some(render_key(Scalar::Null, &self.raw)),
            (KeyKind::Typed(rendered), false) => Some(rendered.clone()),
            _ => Some(self.raw.clone()),
        }
    }
}

#[derive(Clone, Copy)]
pub(super) struct RawSeed<'de> {
    pub(super) input: &'de str,
}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Style {
    Quoted,
    Plain,
    StrTag,
    ForeignTag,
    ConvertingTag,
}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Scope {
    OwnLine,
    PrecedingLines,
}

impl<'de> DeserializeSeed<'de> for RawSeed<'de> {
    type Value = Raw;

    fn deserialize<D: de::Deserializer<'de>>(self, deserializer: D) -> Result<Raw, D::Error> {
        deserializer.deserialize_any(self)
    }
}

impl<'de> Visitor<'de> for RawSeed<'de> {
    type Value = Raw;

    fn expecting(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("a YAML node")
    }

    fn visit_bool<E: de::Error>(self, _: bool) -> Result<Raw, E> {
        Ok(Raw::Other("bool"))
    }

    fn visit_i64<E: de::Error>(self, _: i64) -> Result<Raw, E> {
        Ok(Raw::Other("int"))
    }

    fn visit_u64<E: de::Error>(self, value: u64) -> Result<Raw, E> {
        Ok(Raw::Other(if i64::try_from(value).is_ok() {
            "int"
        } else {
            "uint64"
        }))
    }

    fn visit_i128<E: de::Error>(self, _: i128) -> Result<Raw, E> {
        Ok(Raw::Other("string"))
    }

    fn visit_u128<E: de::Error>(self, _: u128) -> Result<Raw, E> {
        Ok(Raw::Other("string"))
    }

    fn visit_f64<E: de::Error>(self, _: f64) -> Result<Raw, E> {
        Ok(Raw::Other("float64"))
    }

    fn visit_unit<E: de::Error>(self) -> Result<Raw, E> {
        Ok(Raw::Null)
    }

    fn visit_none<E: de::Error>(self) -> Result<Raw, E> {
        Ok(Raw::Null)
    }

    fn visit_str<E: de::Error>(self, text: &str) -> Result<Raw, E> {
        Ok(Raw::Text(text.to_owned()))
    }

    fn visit_borrowed_str<E: de::Error>(self, text: &'de str) -> Result<Raw, E> {
        Ok(match style(self.input, text, Scope::PrecedingLines) {
            Style::Quoted | Style::StrTag | Style::ForeignTag => Raw::Text(text.to_owned()),
            Style::ConvertingTag => Raw::Other("tagged scalar"),
            Style::Plain => match resolve_plain(text) {
                Scalar::Str => Raw::Text(text.to_owned()),
                Scalar::Merge => Raw::Skip,
                Scalar::Null => Raw::Null,
                scalar => Raw::Other(scalar.go_type()),
            },
        })
    }

    fn visit_seq<A: SeqAccess<'de>>(self, mut seq: A) -> Result<Raw, A::Error> {
        let mut items = Vec::new();
        while let Some(item) = seq.next_element_seed(self)? {
            items.push(item);
        }
        Ok(Raw::List(items))
    }

    fn visit_map<A: MapAccess<'de>>(self, mut map: A) -> Result<Raw, A::Error> {
        let mut mapping = Mapping::default();
        let mut seen = HashSet::new();
        while let Some(key) = map.next_key_seed(KeySeed { input: self.input })? {
            if !seen.insert(key.raw.clone()) {
                return Err(de::Error::custom(format_args!(
                    "mapping key {:?} already defined",
                    key.raw
                )));
            }
            let value = map.next_value_seed(self)?;
            if matches!(key.kind, KeyKind::Merge) {
                mapping.merge = Some(Box::new(value));
            } else {
                mapping.entries.push((key, value));
            }
        }
        Ok(Raw::Map(mapping))
    }

    fn visit_enum<A: EnumAccess<'de>>(self, data: A) -> Result<Raw, A::Error> {
        let (_, variant) = data.variant::<de::IgnoredAny>()?;
        variant.newtype_variant_seed(self)
    }
}

#[derive(Clone, Copy)]
struct KeySeed<'de> {
    input: &'de str,
}

impl<'de> DeserializeSeed<'de> for KeySeed<'de> {
    type Value = Key;

    fn deserialize<D: de::Deserializer<'de>>(self, deserializer: D) -> Result<Key, D::Error> {
        deserializer.deserialize_str(self)
    }
}

impl<'de> Visitor<'de> for KeySeed<'de> {
    type Value = Key;

    fn expecting(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("a hashable YAML mapping key")
    }

    fn visit_str<E: de::Error>(self, text: &str) -> Result<Key, E> {
        let kind = if text.is_empty() {
            KeyKind::Null
        } else {
            KeyKind::Text
        };
        Ok(Key {
            raw: text.to_owned(),
            kind,
        })
    }

    fn visit_borrowed_str<E: de::Error>(self, text: &'de str) -> Result<Key, E> {
        let kind = match style(self.input, text, Scope::OwnLine) {
            Style::Quoted | Style::StrTag => KeyKind::Text,
            Style::ForeignTag | Style::ConvertingTag => KeyKind::Typed(text.to_owned()),
            Style::Plain => match resolve_plain(text) {
                Scalar::Str => KeyKind::Text,
                Scalar::Merge => KeyKind::Merge,
                Scalar::Null => KeyKind::Null,
                scalar => KeyKind::Typed(render_key(scalar, text)),
            },
        };
        Ok(Key {
            raw: text.to_owned(),
            kind,
        })
    }
}

fn style(input: &str, text: &str, scope: Scope) -> Style {
    let start = text.as_ptr().addr().wrapping_sub(input.as_ptr().addr());
    let Some(before) = input.as_bytes().get(..start) else {
        return Style::Plain;
    };
    let (quoted, before) = match before.split_last() {
        Some((b'"' | b'\'', rest)) => (true, rest),
        _ => (false, before),
    };
    match (preceding_tag(before, scope), quoted) {
        (Some(tag), _) => tag_style(tag),
        (None, true) => Style::Quoted,
        (None, false) => Style::Plain,
    }
}

fn preceding_tag(before: &[u8], scope: Scope) -> Option<&[u8]> {
    let (earlier, own) = match before.iter().rposition(|byte| *byte == b'\n') {
        Some(newline) if scope == Scope::PrecedingLines => {
            (&before[..newline], &before[newline + 1..])
        }
        Some(newline) => (&[][..], &before[newline + 1..]),
        None => (&[][..], before),
    };
    let tokens = iter::once(own)
        .chain(earlier.rsplit(|byte| *byte == b'\n').map(strip_comment))
        .map(node_tokens)
        .find(|tokens| !tokens.is_empty())?;
    let (candidate, preceding) = tokens.split_last()?;
    let at_node_start = preceding.last().is_none_or(|token| opens_node(token));
    (at_node_start && is_tag(candidate)).then_some(*candidate)
}

fn node_tokens(line: &[u8]) -> Vec<&[u8]> {
    line.split(u8::is_ascii_whitespace)
        .filter(|token| !token.is_empty() && token.first() != Some(&b'&'))
        .collect()
}

const fn opens_node(token: &[u8]) -> bool {
    matches!(token, b"-" | b"?" | b"---") || matches!(token.last(), Some(b':' | b',' | b'[' | b'{'))
}

fn is_tag(token: &[u8]) -> bool {
    match token {
        [b'!', b'<', .., b'>'] => true,
        [b'!', b'!', suffix @ ..] => {
            !suffix.is_empty() && !suffix.iter().any(|byte| b"\"',[]{}".contains(byte))
        }
        _ => false,
    }
}

fn tag_style(tag: &[u8]) -> Style {
    let name = tag.strip_prefix(b"!!").or_else(|| {
        tag.strip_prefix(b"!<tag:yaml.org,2002:")
            .and_then(|rest| rest.strip_suffix(b">"))
    });
    match name {
        Some(b"str") => Style::StrTag,
        Some(b"timestamp" | b"binary" | b"merge") => Style::ConvertingTag,
        _ => Style::ForeignTag,
    }
}

fn strip_comment(line: &[u8]) -> &[u8] {
    let comment = line.iter().enumerate().position(|(index, byte)| {
        *byte == b'#'
            && index
                .checked_sub(1)
                .is_none_or(|previous| line[previous].is_ascii_whitespace())
    });
    comment.map_or(line, |start| &line[..start])
}

use std::collections::HashSet;
use std::fmt;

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
    StrTagged,
    OtherTagged,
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
        Ok(match style(self.input, text) {
            Style::Quoted | Style::StrTagged => Raw::Text(text.to_owned()),
            Style::OtherTagged => Raw::Other("tagged scalar"),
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
        let kind = match style(self.input, text) {
            Style::Quoted | Style::StrTagged => KeyKind::Text,
            Style::OtherTagged => KeyKind::Typed(text.to_owned()),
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

fn style(input: &str, text: &str) -> Style {
    let start = text.as_ptr().addr().wrapping_sub(input.as_ptr().addr());
    let Some(before) = input.as_bytes().get(..start) else {
        return Style::Plain;
    };
    if matches!(before.last(), Some(b'"' | b'\'')) {
        return Style::Quoted;
    }
    match preceding_tag(before) {
        Some(b"!!str" | b"!<tag:yaml.org,2002:str>") => Style::StrTagged,
        Some(_) => Style::OtherTagged,
        None => Style::Plain,
    }
}

fn preceding_tag(before: &[u8]) -> Option<&[u8]> {
    before
        .rsplit(|byte| *byte == b'\n')
        .flat_map(|line| strip_comment(line).split(u8::is_ascii_whitespace).rev())
        .filter(|token| !token.is_empty())
        .find(|token| token.first() != Some(&b'&'))
        .filter(|token| token.len() > 1 && token[0] == b'!' && matches!(token[1], b'!' | b'<'))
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

use std::collections::HashSet;
use std::fmt;

use serde::Deserialize;
use serde::de::{Deserializer, Error as _, MapAccess, SeqAccess, Visitor};

use super::yaml::text;
use super::{Artifact, AssistantResponse, Error, Invalid, Mode, Source};

#[derive(Default, Deserialize)]
struct RawResponse {
    #[serde(default)]
    response_mode: Option<String>,
    #[serde(default)]
    answer_body: Option<String>,
    #[serde(default)]
    artifact: Option<RawArtifact>,
    #[serde(default)]
    sources: Option<Vec<Option<RawSource>>>,
}

#[derive(Deserialize)]
struct RawArtifact {
    #[serde(default)]
    format: Option<String>,
    #[serde(default)]
    file_name: Option<String>,
    #[serde(default)]
    language: Option<String>,
    #[serde(default)]
    content: Option<String>,
}

#[derive(Deserialize)]
struct RawSource {
    #[serde(default)]
    title: Option<String>,
    #[serde(default)]
    url: Option<String>,
}

pub fn parse(raw: &str) -> Result<AssistantResponse, Error> {
    let trimmed = raw.trim();
    if trimmed.is_empty() {
        return Err(Error::EmptyPayload);
    }
    reject_duplicate_names(trimmed.as_bytes()).map_err(Error::Json)?;
    let raw = serde_json::from_str::<Option<RawResponse>>(trimmed)
        .map_err(Error::Json)?
        .unwrap_or_default();
    let mode = text(raw.response_mode);
    let mode = mode.trim();
    let mut response = AssistantResponse {
        response_mode: Mode::parse(mode)
            .ok_or_else(|| Error::ParseValidation(Invalid::Mode(mode.to_owned())))?,
        answer_body: text(raw.answer_body),
        artifact: raw.artifact.map(|artifact| Artifact {
            format: text(artifact.format),
            file_name: text(artifact.file_name),
            language: text(artifact.language),
            content: text(artifact.content),
        }),
        search_status: None,
        sources: raw
            .sources
            .unwrap_or_default()
            .into_iter()
            .map(|source| {
                let source = source.unwrap_or(RawSource {
                    title: None,
                    url: None,
                });
                Source {
                    title: text(source.title),
                    url: text(source.url),
                }
            })
            .collect(),
        input_video_urls: Vec::new(),
    };
    response.normalize();
    response.validate().map_err(Error::ParseValidation)?;
    Ok(response)
}

pub fn reject_duplicate_names(json: &[u8]) -> Result<(), serde_json::Error> {
    serde_json::from_slice::<UniqueNames>(json).map(|UniqueNames| ())
}

struct UniqueNames;

impl<'de> Deserialize<'de> for UniqueNames {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        deserializer.deserialize_any(UniqueNamesVisitor)
    }
}

struct UniqueNamesVisitor;

impl<'de> Visitor<'de> for UniqueNamesVisitor {
    type Value = UniqueNames;

    fn expecting(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("a JSON value without duplicate object names")
    }

    fn visit_bool<E: serde::de::Error>(self, _: bool) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_i64<E: serde::de::Error>(self, _: i64) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_u64<E: serde::de::Error>(self, _: u64) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_f64<E: serde::de::Error>(self, _: f64) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_str<E: serde::de::Error>(self, _: &str) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_unit<E: serde::de::Error>(self) -> Result<Self::Value, E> {
        Ok(UniqueNames)
    }

    fn visit_seq<A: SeqAccess<'de>>(self, mut sequence: A) -> Result<Self::Value, A::Error> {
        while sequence.next_element::<UniqueNames>()?.is_some() {}
        Ok(UniqueNames)
    }

    fn visit_map<A: MapAccess<'de>>(self, mut map: A) -> Result<Self::Value, A::Error> {
        let mut names = HashSet::new();
        while let Some(name) = map.next_key::<String>()? {
            if !names.insert(name.clone()) {
                return Err(A::Error::custom(format!(
                    "duplicate object member name {name:?}"
                )));
            }
            map.next_value::<UniqueNames>()?;
        }
        Ok(UniqueNames)
    }
}

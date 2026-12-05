use serde::Deserialize;

use super::text;
use super::{Artifact, AssistantResponse, Error, Invalid, Mode, Source};
use crate::platform::jsonstrict::{JsonObject, reject_duplicate_names};

#[derive(Default, Deserialize)]
struct RawResponse {
    #[serde(default)]
    response_mode: Option<String>,
    #[serde(default)]
    answer_body: Option<String>,
    #[serde(default)]
    artifact: Option<JsonObject<RawArtifact>>,
    #[serde(default)]
    sources: Option<RawSources>,
}

type RawSources = Vec<Option<JsonObject<RawSource>>>;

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
    let raw = serde_json::from_str::<Option<JsonObject<RawResponse>>>(trimmed)
        .map_err(Error::Json)?
        .map_or_default(|JsonObject(raw)| raw);
    let mode = text(raw.response_mode);
    let mode = mode.trim();
    let mut response = AssistantResponse {
        response_mode: Mode::parse(mode)
            .ok_or_else(|| Error::ParseValidation(Invalid::Mode(mode.to_owned())))?,
        answer_body: text(raw.answer_body),
        artifact: raw.artifact.map(|JsonObject(artifact)| Artifact {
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
                let source = source.map_or(
                    RawSource {
                        title: None,
                        url: None,
                    },
                    |JsonObject(source)| source,
                );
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

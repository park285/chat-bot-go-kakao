use std::fmt;

use serde::de::Error as _;
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::MAX_MEDIA_COUNT;
use super::media_ref::MediaRef;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct InvalidImageSource;

impl fmt::Display for InvalidImageSource {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("invalid image source")
    }
}

impl std::error::Error for InvalidImageSource {}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum ImageSource {
    Url(String),
    Capability(MediaRef),
}

impl ImageSource {
    pub fn url(raw: &str) -> Result<Self, InvalidImageSource> {
        let url = raw.trim();
        if url.is_empty() {
            return Err(InvalidImageSource);
        }
        Ok(Self::Url(url.to_owned()))
    }

    pub const fn capability(media_ref: MediaRef) -> Self {
        Self::Capability(media_ref)
    }

    pub fn as_url(&self) -> Option<&str> {
        match self {
            Self::Url(url) => Some(url),
            Self::Capability(_) => None,
        }
    }

    pub const fn media_ref(&self) -> Option<&MediaRef> {
        match self {
            Self::Url(_) => None,
            Self::Capability(media_ref) => Some(media_ref),
        }
    }
}

pub fn validate_image_source_set(sources: &[ImageSource]) -> Result<(), InvalidImageSource> {
    let first = match sources {
        [first, ..] if sources.len() <= MAX_MEDIA_COUNT => first,
        _ => return Err(InvalidImageSource),
    };
    let Some(first) = first.media_ref() else {
        return sources
            .iter()
            .all(|source| source.media_ref().is_none())
            .then_some(())
            .ok_or(InvalidImageSource);
    };
    let batch_complete = sources.len() == first.media_count()
        && sources.iter().enumerate().all(|(index, source)| {
            source.media_ref().is_some_and(|media_ref| {
                media_ref.media_index() == index && first.same_batch(media_ref)
            })
        });
    batch_complete.then_some(()).ok_or(InvalidImageSource)
}

#[derive(Serialize)]
struct SourceOut<'a> {
    #[serde(skip_serializing_if = "Option::is_none")]
    url: Option<&'a str>,
    #[serde(rename = "mediaRef", skip_serializing_if = "Option::is_none")]
    media_ref: Option<&'a MediaRef>,
}

impl Serialize for ImageSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        SourceOut {
            url: self.as_url(),
            media_ref: self.media_ref(),
        }
        .serialize(serializer)
    }
}

#[derive(Deserialize)]
#[serde(deny_unknown_fields)]
struct SourceIn {
    #[serde(default, deserialize_with = "nullable_string")]
    url: String,
    #[serde(default, rename = "mediaRef", deserialize_with = "present")]
    media_ref: Option<MediaRef>,
}

fn nullable_string<'de, D: Deserializer<'de>>(deserializer: D) -> Result<String, D::Error> {
    Ok(Option::<String>::deserialize(deserializer)?.unwrap_or_default())
}

fn present<'de, D: Deserializer<'de>>(deserializer: D) -> Result<Option<MediaRef>, D::Error> {
    MediaRef::deserialize(deserializer).map(Some)
}

impl<'de> Deserialize<'de> for ImageSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let wire = SourceIn::deserialize(deserializer)?;
        let url = wire.url.trim();
        match (url.is_empty(), wire.media_ref) {
            (false, None) => Ok(Self::Url(url.to_owned())),
            (true, Some(media_ref)) => Ok(Self::Capability(media_ref)),
            _ => Err(D::Error::custom(InvalidImageSource)),
        }
    }
}

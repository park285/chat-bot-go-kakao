use serde::Serialize;
use time::OffsetDateTime;
use time::format_description::well_known::Rfc3339;

use super::stamp;

use super::snapshot::{MessageSnapshot, store_key};
use super::{MAX_IMAGE_CLOCK_SKEW, ObservedError};
use crate::bot::media::json::{array_elements, decode_string, field, member, struct_members};
use crate::bot::media::{ImageSource, InvalidImageSource, validate_image_source_set};
use crate::bot::types::{KST, MessageContext};

const GO_ZERO_TIME_UNIX: i64 = -62_135_596_800;

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct Record {
    pub sources: Vec<ImageSource>,
    pub meta: MessageSnapshot,
    pub stored_at: Option<OffsetDateTime>,
}

#[derive(Serialize)]
#[serde(rename_all = "camelCase")]
struct RecordOut<'a> {
    #[serde(skip_serializing_if = "<[ImageSource]>::is_empty")]
    sources: &'a [ImageSource],
    meta: &'a MessageSnapshot,
    stored_at: String,
}

fn decode_sources(raw: &str) -> Option<Vec<ImageSource>> {
    if raw == "null" {
        return Some(Vec::new());
    }
    array_elements(raw)
        .ok()?
        .into_iter()
        .map(|element| serde_json::from_str(element).ok())
        .collect()
}

fn decode_time(raw: &str) -> Option<OffsetDateTime> {
    stamp::parse(&decode_string(raw)?)
}

const fn is_go_zero(time: OffsetDateTime) -> bool {
    time.unix_timestamp() == GO_ZERO_TIME_UNIX && time.nanosecond() == 0
}

impl Record {
    pub fn new(
        sources: &[ImageSource],
        meta: &MessageContext,
        now: OffsetDateTime,
    ) -> Result<Self, InvalidImageSource> {
        validate_image_source_set(sources)?;
        Ok(Self {
            sources: sources.to_vec(),
            meta: MessageSnapshot::from_context(meta),
            stored_at: Some(now),
        })
    }

    pub fn encode(&self) -> Result<String, ObservedError> {
        let stored_at = match self.stored_at {
            Some(stored_at) => stored_at
                .to_offset(KST)
                .format(&Rfc3339)
                .map_err(|_| ObservedError::Encode)?,
            None => return Err(ObservedError::Encode),
        };
        serde_json::to_string(&RecordOut {
            sources: &self.sources,
            meta: &self.meta,
            stored_at,
        })
        .map_err(|_| ObservedError::Encode)
    }

    pub fn decode(raw: &str) -> Option<Self> {
        let Some(members) = struct_members(raw).ok()? else {
            return Some(Self::default());
        };
        let stored_at = match member(&members, "storedAt") {
            None | Some("null") => None,
            Some(raw) => Some(decode_time(raw)?),
        };
        Some(Self {
            sources: field(&members, "sources", decode_sources)?,
            meta: field(&members, "meta", MessageSnapshot::decode)?,
            stored_at,
        })
    }

    pub fn validate_scope(
        &self,
        key: &str,
        now: OffsetDateTime,
    ) -> Result<OffsetDateTime, InvalidImageSource> {
        let canonical = store_key(&self.meta.to_context()).ok();
        let stored_at = self
            .stored_at
            .filter(|stored_at| !is_go_zero(*stored_at) && *stored_at <= now + MAX_IMAGE_CLOCK_SKEW)
            .filter(|_| canonical.as_deref() == Some(key))
            .ok_or(InvalidImageSource)?;
        validate_image_source_set(&self.sources)?;
        Ok(stored_at)
    }
}

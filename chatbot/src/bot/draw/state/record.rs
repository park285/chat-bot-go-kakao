use std::time::{Duration, SystemTime, UNIX_EPOCH};

use base64ct::{Base64, Encoding};
use serde::{Deserialize, Deserializer, Serialize, Serializer};
use time::OffsetDateTime;
use time::format_description::well_known::Rfc3339;

use super::keys::check_coordinates;
use super::{
    ImageState, MAX_ENCODED_RECORD_BYTES, MAX_FUTURE_SKEW, StateError, check_image, truncate_prompt,
};
use crate::bot::types::{ImageDownloadResult, MessageContext};

#[derive(Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase", default)]
struct Record {
    prompt: String,
    image: RecordImage,
    edit_count: u32,
    meta: RecordMeta,
    stored_at: String,
}

#[derive(Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase", default)]
struct RecordImage {
    #[serde(serialize_with = "encode_data", deserialize_with = "decode_data")]
    data: Vec<u8>,
    mime_type: String,
}

#[derive(Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase", default)]
struct RecordMeta {
    room_id: String,
    thread_id: String,
    thread_scope: i64,
    observed_thread_id: String,
    chat_log_id: String,
    room_type: String,
    room_link_id: String,
    user_id: String,
}

pub(super) struct Decoded {
    pub(super) state: ImageState,
    pub(super) meta: MessageContext,
}

fn encode_data<S: Serializer>(data: &[u8], serializer: S) -> Result<S::Ok, S::Error> {
    serializer.serialize_str(&Base64::encode_string(data))
}

fn decode_data<'de, D: Deserializer<'de>>(deserializer: D) -> Result<Vec<u8>, D::Error> {
    let text = String::deserialize(deserializer)?;
    Base64::decode_vec(&text).map_err(serde::de::Error::custom)
}

fn rfc3339(at: SystemTime) -> Option<String> {
    let nanos = i128::try_from(at.duration_since(UNIX_EPOCH).ok()?.as_nanos()).ok()?;
    OffsetDateTime::from_unix_timestamp_nanos(nanos)
        .ok()?
        .format(&Rfc3339)
        .ok()
}

fn parse_time(text: &str) -> Option<SystemTime> {
    let at = OffsetDateTime::parse(text, &Rfc3339).ok()?;
    let nanos = u64::try_from(at.unix_timestamp_nanos()).ok()?;
    Some(UNIX_EPOCH + Duration::from_nanos(nanos))
}

pub(super) fn encode(
    state: ImageState,
    meta: &MessageContext,
    now: SystemTime,
) -> Result<Vec<u8>, StateError> {
    let record = Record {
        prompt: truncate_prompt(&state.prompt),
        image: RecordImage {
            mime_type: state.image.mime_type.trim().to_owned(),
            data: state.image.data.into(),
        },
        edit_count: state.edit_count,
        meta: RecordMeta::from(meta),
        stored_at: rfc3339(now).ok_or(StateError::Encoding)?,
    };
    let raw = serde_json::to_vec(&record).map_err(|_| StateError::Encoding)?;
    super::limit("encoded record bytes", raw.len(), MAX_ENCODED_RECORD_BYTES)?;
    Ok(raw)
}

pub(super) fn decode(raw: &[u8], now: SystemTime) -> Result<Decoded, StateError> {
    super::limit("encoded record bytes", raw.len(), MAX_ENCODED_RECORD_BYTES)?;
    let record: Record =
        serde_json::from_slice(raw).map_err(|_| StateError::Invalid("malformed record"))?;
    let stored_at = parse_time(&record.stored_at)
        .filter(|at| *at > UNIX_EPOCH && *at <= now + MAX_FUTURE_SKEW)
        .ok_or(StateError::Invalid(
            "stored time is missing or in the future",
        ))?;
    let image = ImageDownloadResult {
        data: record.image.data.into(),
        mime_type: record.image.mime_type,
    };
    check_image(&image)?;
    let meta = record.meta.context();
    check_coordinates(&meta)?;
    Ok(Decoded {
        state: ImageState {
            prompt: record.prompt,
            image,
            edit_count: record.edit_count,
            stored_at,
        },
        meta,
    })
}

impl From<&MessageContext> for RecordMeta {
    fn from(meta: &MessageContext) -> Self {
        Self {
            room_id: meta.room_id.clone(),
            thread_id: meta.thread_id.clone(),
            thread_scope: meta.thread_scope,
            observed_thread_id: meta.observed_thread_id.clone(),
            chat_log_id: meta.chat_log_id.clone(),
            room_type: meta.room_type.clone(),
            room_link_id: meta.room_link_id.clone(),
            user_id: meta.user_id.clone(),
        }
    }
}

impl RecordMeta {
    fn context(self) -> MessageContext {
        MessageContext {
            room_id: self.room_id,
            thread_id: self.thread_id,
            thread_scope: self.thread_scope,
            observed_thread_id: self.observed_thread_id,
            chat_log_id: self.chat_log_id,
            room_type: self.room_type,
            room_link_id: self.room_link_id,
            user_id: self.user_id,
            ..MessageContext::default()
        }
    }
}

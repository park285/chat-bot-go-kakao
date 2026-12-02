use std::fmt::Write as _;

use iris_client::validate_client_request_id;
use ring::digest::{Context, Digest, SHA256};

use crate::bot::artifact::Prepared;
use crate::bot::types::{ImageReplyCommand, MessageContext};

const TRUNCATED_HASH_LEN: usize = 32;
const ARTIFACT_DIGEST_BYTES: usize = 8;

fn hex(bytes: &[u8]) -> String {
    bytes.iter().fold(
        String::with_capacity(bytes.len() * 2),
        |mut encoded, byte| {
            let _ = write!(encoded, "{byte:02x}");
            encoded
        },
    )
}

fn digest_of(parts: &[&[u8]]) -> Digest {
    let mut context = Context::new(&SHA256);
    for part in parts {
        context.update(part);
    }
    context.finish()
}

pub fn sha256_hex(data: &[u8]) -> String {
    hex(digest_of(&[data]).as_ref())
}

pub fn truncated_hash(value: &str) -> String {
    let mut digest = sha256_hex(value.as_bytes());
    digest.truncate(TRUNCATED_HASH_LEN);
    digest
}

pub fn truncated_log_hash(value: &str) -> String {
    let normalized = value.split_whitespace().collect::<Vec<_>>().join(" ");
    if normalized.is_empty() {
        String::new()
    } else {
        truncated_hash(&normalized)
    }
}

fn canonical_message_id(meta: &MessageContext) -> Option<&str> {
    Some(meta.canonical_message_id.trim()).filter(|id| !id.is_empty())
}

pub fn content_reply_identity(meta: &MessageContext) -> Option<String> {
    canonical_message_id(meta).map(|id| format!("canonical\x1f{id}"))
}

pub fn client_request_id(meta: &MessageContext, phase: &str, ordinal: usize) -> String {
    let Some(message_id) = canonical_message_id(meta) else {
        return String::new();
    };
    let candidate = format!("chatbotgo:v1:{message_id}:{phase}:{ordinal}");
    if validate_client_request_id(&candidate).is_ok() {
        candidate
    } else {
        sha256_hex(candidate.as_bytes())
    }
}

pub fn answer_client_request_id(meta: &MessageContext) -> String {
    client_request_id(meta, "answer", 0)
}

pub fn artifact_client_request_id(meta: &MessageContext, prepared: &Prepared) -> String {
    let Some(seed) = content_reply_identity(meta) else {
        return String::new();
    };
    let digest = digest_of(&[
        prepared.format().as_str().as_bytes(),
        &[0],
        prepared.file_name().as_bytes(),
        &[0],
        prepared.content(),
    ]);
    format!(
        "chatbotgo:{}:artifact:{}",
        truncated_log_hash(&seed),
        hex(&digest.as_ref()[..ARTIFACT_DIGEST_BYTES])
    )
}

pub fn draw_image_client_request_id(meta: &MessageContext, payload: &str) -> String {
    canonical_message_id(meta).map_or_else(String::new, |seed| {
        format!(
            "chatbotgo:{}:image:{}",
            truncated_hash(seed),
            truncated_hash(payload)
        )
    })
}

pub fn image_client_request_id(meta: &MessageContext, image_data: &[u8]) -> String {
    content_reply_identity(meta).map_or_else(String::new, |seed| {
        format!(
            "chatbotgo:{}:image:{}",
            truncated_log_hash(&seed),
            truncated_log_hash(&sha256_hex(image_data))
        )
    })
}

pub fn image_reply_command(
    meta: &MessageContext,
    image_data: Vec<u8>,
    mime_type: String,
) -> ImageReplyCommand {
    ImageReplyCommand {
        room_id: meta.room_id.clone(),
        client_request_id: image_client_request_id(meta, &image_data),
        thread_id: meta.outbound_thread().0.to_owned(),
        image_data,
        mime_type,
    }
}

pub fn batch_client_request_id(commands: &[ImageReplyCommand]) -> String {
    let ids: Option<Vec<&str>> = commands
        .iter()
        .map(|command| Some(command.client_request_id.trim()).filter(|id| !id.is_empty()))
        .collect();
    match ids {
        Some(ids) if !ids.is_empty() => format!("batch-{}", sha256_hex(ids.join("\n").as_bytes())),
        _ => String::new(),
    }
}

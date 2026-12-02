use std::collections::HashSet;
use std::fmt;

use iris_client::EVENT_TYPE_MEMBER_NICKNAME_UPDATED;

use super::retry::is_unset;
use crate::bot::mentioninbox::{
    Claim, ClaimState, Item, ItemState, MAX_CLAIM_ITEMS, MAX_MARKDOWN_CHARS, canonical_positive_id,
    claim_id, markdown_sha256,
};
use crate::bot::types::{IncomingMessage, MessageContext};

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Rejection {
    RoomMismatch,
    TargetMismatch,
    ReplyTargetInvalid,
    MetadataInvalid,
    IdentityMismatch,
    BodyNonCanonical,
    BodyTooLong,
    BodyIntegrity,
    ItemCount(usize),
    ItemIdentity,
    ItemRelation,
    ItemState,
    ItemTimeline,
    DuplicateItem,
}

impl fmt::Display for Rejection {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::RoomMismatch => formatter.write_str("mention digest claim room mismatch"),
            Self::TargetMismatch => formatter.write_str("mention digest claim target mismatch"),
            Self::ReplyTargetInvalid => {
                formatter.write_str("mention digest claim reply target is invalid")
            }
            Self::MetadataInvalid => {
                formatter.write_str("mention digest claim metadata is invalid")
            }
            Self::IdentityMismatch => formatter.write_str("mention digest claim identity mismatch"),
            Self::BodyNonCanonical => {
                formatter.write_str("mention digest body is empty or non-canonical")
            }
            Self::BodyTooLong => {
                formatter.write_str("mention digest body exceeds the internal limit")
            }
            Self::BodyIntegrity => {
                formatter.write_str("mention digest body integrity check failed")
            }
            Self::ItemCount(count) => {
                write!(formatter, "mention digest item count {count} is invalid")
            }
            Self::ItemIdentity => {
                formatter.write_str("mention digest item message identity mismatch")
            }
            Self::ItemRelation => {
                formatter.write_str("mention digest item claim relation mismatch")
            }
            Self::ItemState => formatter.write_str("mention digest item state is invalid"),
            Self::ItemTimeline => formatter.write_str("mention digest item timeline is invalid"),
            Self::DuplicateItem => formatter.write_str("mention digest contains a duplicate item"),
        }
    }
}

impl std::error::Error for Rejection {}

const REPLY_THREAD_SCOPE: i64 = 2;

fn canonical(raw: &str) -> Option<String> {
    canonical_positive_id(raw).filter(|id| id == raw)
}

pub fn validate_envelope(
    claim: &Claim,
    room_id: &str,
    target_user_id: &str,
) -> Result<(), Rejection> {
    let room = canonical_positive_id(&claim.room_id).filter(|room| room == room_id);
    let room = room.ok_or(Rejection::RoomMismatch)?;
    let target = claim.target_user_id.trim();
    if target.is_empty() || target != target_user_id.trim() {
        return Err(Rejection::TargetMismatch);
    }
    let return_id = canonical(&claim.return_message_id);
    let thread_valid = canonical(&claim.reply_thread_id).is_some();
    let Some(return_id) =
        return_id.filter(|_| thread_valid && claim.reply_thread_scope == REPLY_THREAD_SCOPE)
    else {
        return Err(Rejection::ReplyTargetInvalid);
    };
    if is_unset(claim.returned_at) || claim.remaining_count < 0 || claim.attempts < 0 {
        return Err(Rejection::MetadataInvalid);
    }
    if claim.id != claim_id(&room, target, &return_id) {
        return Err(Rejection::IdentityMismatch);
    }
    Ok(())
}

pub fn validate_ready(claim: &Claim) -> Result<(), Rejection> {
    let body = claim.markdown_body.as_str();
    if body.is_empty() || body.trim() != body {
        return Err(Rejection::BodyNonCanonical);
    }
    if body.chars().count() > MAX_MARKDOWN_CHARS {
        return Err(Rejection::BodyTooLong);
    }
    if claim.body_sha256.trim() != claim.body_sha256 || claim.body_sha256 != markdown_sha256(body) {
        return Err(Rejection::BodyIntegrity);
    }
    Ok(())
}

fn validate_item(claim: &Claim, item: &Item) -> Result<(), Rejection> {
    let room_matches =
        canonical_positive_id(&item.room_id).is_some_and(|room| room == claim.room_id);
    if !room_matches || canonical(&item.source_message_id).is_none() {
        return Err(Rejection::ItemIdentity);
    }
    if item.target_user_id.trim() != claim.target_user_id || item.claim_id.trim() != claim.id {
        return Err(Rejection::ItemRelation);
    }
    if item.sender_user_id.trim().is_empty() || item.state != ItemState::Claimed {
        return Err(Rejection::ItemState);
    }
    if item.id <= 0 || is_unset(item.mentioned_at) || item.mentioned_at > claim.returned_at {
        return Err(Rejection::ItemTimeline);
    }
    Ok(())
}

pub fn validate_items(claim: &Claim, items: &[Item]) -> Result<(), Rejection> {
    if items.is_empty() || items.len() > MAX_CLAIM_ITEMS {
        return Err(Rejection::ItemCount(items.len()));
    }
    let mut seen = HashSet::with_capacity(items.len());
    for item in items {
        validate_item(claim, item)?;
        if !seen.insert(item.id) {
            return Err(Rejection::DuplicateItem);
        }
    }
    Ok(())
}

pub(super) const fn deliverable(state: ClaimState) -> Option<bool> {
    match state {
        ClaimState::Delivered | ClaimState::Failed => Some(false),
        ClaimState::Ready => Some(true),
        ClaimState::Preparing => None,
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub(super) struct ReturnTarget {
    pub(super) room_id: String,
    pub(super) user_id: String,
    pub(super) open_chat: bool,
}

fn valid_return_message(message: &IncomingMessage) -> bool {
    let thread_id = message.thread_id.trim();
    canonical_positive_id(&message.chat_log_id).is_some()
        && (thread_id.is_empty() || canonical_positive_id(thread_id).is_some())
}

pub(super) fn return_candidate(
    message: &IncomingMessage,
    meta: Option<&MessageContext>,
) -> Option<ReturnTarget> {
    if message.is_mine
        || message.message_type.trim() == EVENT_TYPE_MEMBER_NICKNAME_UPDATED
        || !valid_return_message(message)
    {
        return None;
    }
    let fallback;
    let meta = if let Some(meta) = meta {
        meta
    } else {
        fallback = MessageContext {
            room_id: message.room_id.trim().to_owned(),
            user_id: message.user_id.trim().to_owned(),
            ..MessageContext::default()
        };
        &fallback
    };
    let room_id = canonical_positive_id(&meta.room_id)?;
    let user_id = meta.user_id.trim();
    (!user_id.is_empty()).then(|| ReturnTarget {
        room_id,
        user_id: user_id.to_owned(),
        open_chat: meta.is_open_chat(),
    })
}

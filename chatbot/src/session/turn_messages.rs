use super::memoryv2::memtypes::{Role, Timestamp};
use crate::ai::{self, Message};
use crate::prompt::{ContextTitle, untrusted_context_message};

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Turn {
    pub role: Role,
    pub content: String,
    pub created_at: Timestamp,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct Session {
    pub summary: String,
    pub turns: Vec<Turn>,
}

pub fn normalize_turn_messages(turns: &[Turn]) -> Vec<Message> {
    turns
        .iter()
        .filter(|turn| !turn.content.trim().is_empty())
        .map(|turn| {
            let role = match turn.role {
                Role::Assistant => ai::Role::Assistant,
                Role::User => ai::Role::User,
            };
            Message::new(role, turn.content.clone())
        })
        .collect()
}

pub fn context_messages(session: &Session, title: ContextTitle) -> Vec<Message> {
    let summary = session.summary.trim();
    let mut messages: Vec<Message> = if summary.is_empty() {
        Vec::new()
    } else {
        untrusted_context_message(title, summary)
            .into_iter()
            .collect()
    };
    messages.extend(normalize_turn_messages(&session.turns));
    messages
}

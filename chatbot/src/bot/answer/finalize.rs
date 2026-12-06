use std::fmt;
use std::time::Duration;

use tokio::time::Instant;

use super::memory::Memory;
use crate::ai::TokenUsage;
use crate::bot::types::MessageContext;
use crate::bot::usage::{StoredReply, Tokens};
use crate::platform::digest::log_ref;
use crate::platform::observability::{Event, Metrics};
use crate::session::{Exchange, SessionError, StoreError, TurnApplication};

#[derive(Clone, Copy, Debug)]
pub struct Turn<'a> {
    pub prompt: &'a str,
    pub answer: &'a str,
    pub usage: TokenUsage,
    pub model: &'a str,
}

#[derive(Clone, Copy, Debug)]
pub struct Target<'a> {
    pub room_id: &'a str,
    pub user_id: &'a str,
    pub session_id: &'a str,
    pub idempotency_key: &'a str,
}

impl<'a> Target<'a> {
    pub fn of_context(context: &'a MessageContext) -> Self {
        Self {
            room_id: &context.room_id,
            user_id: &context.user_id,
            session_id: &context.active_session_id,
            idempotency_key: context.canonical_message_id.trim(),
        }
    }

    pub fn of_reply(stored: &'a StoredReply) -> Self {
        let reply = &stored.reply;
        Self {
            room_id: &reply.room_id,
            user_id: &reply.user_id,
            session_id: stored
                .reply
                .content
                .answer()
                .map_or("", |answer| answer.active_session_id.as_str()),
            idempotency_key: reply.canonical_message_id.trim(),
        }
    }
}

#[derive(Debug)]
pub enum CleanupError {
    KeyRequired,
    Remove(StoreError),
    Deadline,
}

impl fmt::Display for CleanupError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::KeyRequired => formatter.write_str("session idempotency cleanup key is required"),
            Self::Remove(_) => {
                formatter.write_str("remove managed answer session idempotency marker")
            }
            Self::Deadline => formatter
                .write_str("remove managed answer session idempotency marker: deadline exceeded"),
        }
    }
}

impl std::error::Error for CleanupError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Remove(source) => Some(source),
            Self::KeyRequired | Self::Deadline => None,
        }
    }
}

#[derive(Debug)]
enum AppendError {
    Store(StoreError),
    Deadline,
}

impl fmt::Display for AppendError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("append managed answer session idempotently")?;
        match self {
            Self::Store(_) => Ok(()),
            Self::Deadline => formatter.write_str(": deadline exceeded"),
        }
    }
}

impl std::error::Error for AppendError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Store(source) => Some(source),
            Self::Deadline => None,
        }
    }
}

#[derive(Debug)]
enum TurnCountError {
    Apply(SessionError),
    Deadline,
    SessionMissing,
}

impl fmt::Display for TurnCountError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("increment answer session turn count idempotently")?;
        match self {
            Self::Apply(_) => Ok(()),
            Self::Deadline => formatter.write_str(": deadline exceeded"),
            Self::SessionMissing => formatter.write_str(": session is missing"),
        }
    }
}

impl std::error::Error for TurnCountError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Apply(source) => Some(source),
            Self::Deadline | Self::SessionMissing => None,
        }
    }
}

pub fn stored_usage(tokens: Tokens) -> TokenUsage {
    let column = |value: u64| i64::try_from(value).unwrap_or(i64::MAX);
    TokenUsage {
        input: column(tokens.input),
        output: column(tokens.output),
        total: column(tokens.total),
        cached_input: column(tokens.cached_input),
        reasoning_output: column(tokens.reasoning_output),
        ..TokenUsage::default()
    }
}

pub struct Finalizer<'a, M> {
    pub memory: &'a M,
    pub metrics: &'a Metrics,
    pub append_timeout: Duration,
}

impl<M: Memory> Finalizer<'_, M> {
    pub async fn finalize(&self, target: Target<'_>, turn: Turn<'_>) -> bool {
        if target.idempotency_key.is_empty() {
            self.metrics.count(Event::BotSessionAppendFailure);
            tracing::warn!(reason = "missing idempotency key", "session_append_failed");
            return false;
        }
        let deadline = Instant::now() + self.append_timeout;
        if let Err(error) = self.append(target, turn, deadline).await {
            self.metrics.count(Event::BotSessionAppendFailure);
            tracing::warn!(
                error = &error as &(dyn std::error::Error + 'static),
                "session_append_failed"
            );
            return false;
        }
        if let Err(error) = self.count_turn(target, turn.prompt, deadline).await {
            tracing::warn!(
                error = &error as &(dyn std::error::Error + 'static),
                session_ref = %log_ref(target.session_id),
                "session_metadata_incr_failed"
            );
            return false;
        }
        true
    }

    async fn append(
        &self,
        target: Target<'_>,
        turn: Turn<'_>,
        deadline: Instant,
    ) -> Result<(), AppendError> {
        let exchange = Exchange {
            session_id: target.session_id,
            room_id: target.room_id,
            user_id: target.user_id,
            prompt: turn.prompt,
            answer: turn.answer,
            usage: turn.usage,
            model: turn.model,
            idempotency_key: target.idempotency_key,
        };
        tokio::time::timeout_at(deadline, self.memory.append(&exchange, deadline))
            .await
            .map_err(|_| AppendError::Deadline)?
            .map_err(AppendError::Store)
    }

    async fn count_turn(
        &self,
        target: Target<'_>,
        prompt: &str,
        deadline: Instant,
    ) -> Result<(), TurnCountError> {
        let application = TurnApplication {
            session_id: target.session_id,
            canonical_message_id: target.idempotency_key,
            preview: prompt,
        };
        let applied =
            tokio::time::timeout_at(deadline, self.memory.count_turn(application, deadline))
                .await
                .map_err(|_| TurnCountError::Deadline)?
                .map_err(TurnCountError::Apply)?;
        if applied.session_found {
            Ok(())
        } else {
            Err(TurnCountError::SessionMissing)
        }
    }

    pub async fn cleanup(&self, stored: &StoredReply) -> Result<(), CleanupError> {
        let target = Target::of_reply(stored);
        if target.idempotency_key.is_empty() {
            return Err(CleanupError::KeyRequired);
        }
        let deadline = Instant::now() + self.append_timeout;
        tokio::time::timeout_at(
            deadline,
            self.memory
                .remove_applied(target.session_id, target.idempotency_key, deadline),
        )
        .await
        .map_err(|_| CleanupError::Deadline)?
        .map_err(CleanupError::Remove)
    }
}

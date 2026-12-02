mod draws;
mod error;
mod ledger;
mod queries;
mod reconciler;
mod retention;
#[cfg(test)]
mod tests;

use std::sync::Arc;
use std::time::{Duration, SystemTime};

use sqlitedb::rusqlite::OptionalExtension;
use sqlitedb::rusqlite::types::{FromSql, FromSqlError, FromSqlResult, ValueRef};
use time::{Date, OffsetDateTime};

use crate::bot::types::MessageContext;
use crate::storage::statedb::StateDb;

pub use error::Error;
pub use reconciler::InboxDrawReconciler;
pub use retention::{expire_due_draw_claims, prune_terminal_draw_operations, prune_usage_before};

const KST_OFFSET: Duration = Duration::from_hours(9);

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum DrawState {
    Reserved,
    ProviderStarted,
    HandoffCompleted,
    Failed,
    Unknown,
    Released,
}

impl DrawState {
    pub const fn as_str(self) -> &'static str {
        match self {
            Self::Reserved => "reserved",
            Self::ProviderStarted => "provider_started",
            Self::HandoffCompleted => "handoff_completed",
            Self::Failed => "failed",
            Self::Unknown => "outcome_unknown",
            Self::Released => "released",
        }
    }

    fn parse(value: &str) -> Option<Self> {
        [
            Self::Reserved,
            Self::ProviderStarted,
            Self::HandoffCompleted,
            Self::Failed,
            Self::Unknown,
            Self::Released,
        ]
        .into_iter()
        .find(|state| state.as_str() == value)
    }
}

impl FromSql for DrawState {
    fn column_result(value: ValueRef<'_>) -> FromSqlResult<Self> {
        let text = value.as_str()?;
        Self::parse(text)
            .ok_or_else(|| FromSqlError::Other(format!("unknown draw state {text:?}").into()))
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum DrawOutcome {
    Released,
    HandoffCompleted,
    Failed,
    Unknown,
}

impl DrawOutcome {
    pub const fn state(self) -> DrawState {
        match self {
            Self::Released => DrawState::Released,
            Self::HandoffCompleted => DrawState::HandoffCompleted,
            Self::Failed => DrawState::Failed,
            Self::Unknown => DrawState::Unknown,
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct DrawRequest {
    message_id: String,
    room_id: String,
    user_id: String,
    session_id: String,
    thread_id: String,
    thread_scope: i64,
    exempt: bool,
    lease: Duration,
}

impl DrawRequest {
    pub fn new(context: &MessageContext, exempt: bool, lease: Duration) -> Self {
        let (thread_id, thread_scope) = context.outbound_thread();
        Self {
            message_id: context.canonical_message_id.clone(),
            room_id: context.room_id.clone(),
            user_id: context.user_id.clone(),
            session_id: context.active_session_id.clone(),
            thread_id: thread_id.to_owned(),
            thread_scope,
            exempt,
            lease,
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct DrawOperation {
    pub message_id: String,
    pub claim_token: String,
    pub state: DrawState,
    pub remaining: Option<i64>,
    pub new: bool,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Snapshot {
    pub used: i64,
    pub limit: i64,
    pub used_date: Date,
}

pub struct Enforcer {
    db: Arc<StateDb>,
    limit: i64,
    clock: fn() -> SystemTime,
}

impl Enforcer {
    pub fn new(db: Arc<StateDb>, limit: i64) -> Self {
        Self {
            db,
            limit,
            clock: SystemTime::now,
        }
    }

    pub const fn limit(&self) -> i64 {
        self.limit
    }

    pub async fn snapshot(&self, user_id: &str) -> Result<Snapshot, Error> {
        let today = kst_date((self.clock)());
        let used = self.usage(user_id, today).await?;
        Ok(Snapshot {
            used,
            limit: self.limit,
            used_date: today,
        })
    }

    pub async fn usage(&self, user_id: &str, date: Date) -> Result<i64, Error> {
        let (user_id, date) = (user_id.to_owned(), quota_date(date));
        self.db
            .read(move |connection| {
                connection
                    .query_row(queries::GET_USAGE, (user_id, date), |row| row.get(0))
                    .optional()
                    .map(Option::unwrap_or_default)
                    .map_err(Error::sql("select image_quota_usage"))
            })
            .await
    }
}

pub fn kst_date(now: SystemTime) -> Date {
    OffsetDateTime::from(now + KST_OFFSET).date()
}

fn quota_date(date: Date) -> String {
    format!(
        "{:04}-{:02}-{:02}",
        date.year(),
        u8::from(date.month()),
        date.day()
    )
}

use std::fmt;
use std::sync::Arc;

use sqlitedb::rusqlite::{self, OptionalExtension, params};
use sqlitedb::{WriteError, WriteOptions};
use tokio::time::Instant;

use super::Scope;
use crate::storage::statedb::StateDb;

const LOAD_SQL: &str = include_str!("../../../../internal/bot/chatstats/queries/load_cursor.sql");
const STORE_SQL: &str = include_str!("../../../../internal/bot/chatstats/queries/store_cursor.sql");
const REBASE_SQL: &str =
    include_str!("../../../../internal/bot/chatstats/queries/rebase_cursor.sql");

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum CursorWrite {
    Advance,
    Rebase,
}

impl CursorWrite {
    pub const fn as_str(self) -> &'static str {
        match self {
            Self::Advance => "advance",
            Self::Rebase => "rebase",
        }
    }

    const fn sql(self) -> &'static str {
        match self {
            Self::Advance => STORE_SQL,
            Self::Rebase => REBASE_SQL,
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct CursorUpdate {
    pub scope: Scope,
    pub cursor: i64,
    pub kind: CursorWrite,
}

#[derive(Debug)]
pub enum CursorError {
    Read(sqlitedb::Error),
    Select(rusqlite::Error),
    Write(CursorWrite, WriteError<rusqlite::Error>),
}

impl From<sqlitedb::Error> for CursorError {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Read(source)
    }
}

impl fmt::Display for CursorError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Read(source) => write!(formatter, "select chat_summary_cursors: {source}"),
            Self::Select(source) => write!(formatter, "select chat_summary_cursors: {source}"),
            Self::Write(CursorWrite::Advance, source) => {
                write!(
                    formatter,
                    "store cursor: upsert chat_summary_cursors: {source}"
                )
            }
            Self::Write(CursorWrite::Rebase, source) => {
                write!(
                    formatter,
                    "rebase cursor: rebase chat_summary_cursors: {source}"
                )
            }
        }
    }
}

impl std::error::Error for CursorError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Read(source) => Some(source),
            Self::Select(source) => Some(source),
            Self::Write(_, source) => Some(source),
        }
    }
}

#[derive(Clone)]
pub struct SummaryCursors {
    db: Arc<StateDb>,
}

impl SummaryCursors {
    pub const fn new(db: Arc<StateDb>) -> Self {
        Self { db }
    }

    pub async fn load(&self, scope: &Scope) -> Result<Option<i64>, CursorError> {
        if !scope.is_addressable() {
            return Ok(None);
        }
        let key = owned_key(scope);
        self.db
            .read(move |connection| {
                connection
                    .query_row(LOAD_SQL, params![key.0, key.1, key.2], |row| row.get(0))
                    .optional()
                    .map_err(CursorError::Select)
            })
            .await
    }

    pub async fn write(&self, update: &CursorUpdate, deadline: Instant) -> Result<(), CursorError> {
        let (kind, cursor) = (update.kind, update.cursor);
        if !update.scope.is_addressable() || cursor <= 0 {
            return Ok(());
        }
        let key = owned_key(&update.scope);
        let options = WriteOptions {
            deadline: Some(deadline),
            ..WriteOptions::default()
        };
        self.db
            .write(options, move |tx| {
                tx.execute(
                    kind.sql(),
                    params![key.0, key.1, key.2, cursor, tx.now_ms()],
                )
                .map(drop)
            })
            .await
            .map_err(|source| CursorError::Write(kind, source))
    }
}

fn owned_key(scope: &Scope) -> (String, String, String) {
    (
        scope.room_id().to_owned(),
        scope.user_id().to_owned(),
        scope.thread_id().to_owned(),
    )
}

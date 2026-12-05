use std::fmt;

use sqlitedb::{WriteError, rusqlite};

use crate::bot::types::LockScope;
use crate::bot::usage;
use crate::session::{SessionError, SessionIdError};

#[derive(Debug)]
pub enum Error {
    Session(SessionError),
    Replies(usage::Error),
    SessionId(SessionIdError),
    ScopeMismatch,
    ExactThreadMismatch,
    MaxCount(usize),
    MissingThreadIdentity,
    TargetRoomRequired,
    TargetUserRequired,
    TargetBusy(LockScope),
    Database(sqlitedb::Error),
    Expired,
    CommitUnknown(rusqlite::Error),
}

impl Error {
    pub(super) fn from_write(error: WriteError<Self>) -> Self {
        match error {
            WriteError::NotStarted(sqlitedb::Error::Deadline) | WriteError::Expired => {
                Self::Expired
            }
            WriteError::NotStarted(source) | WriteError::RolledBack(source) => {
                Self::Database(source)
            }
            WriteError::Aborted(source) => source,
            WriteError::CommitUnknown(source) => Self::CommitUnknown(source),
        }
    }
}

impl From<SessionError> for Error {
    fn from(source: SessionError) -> Self {
        Self::Session(source)
    }
}

impl From<usage::Error> for Error {
    fn from(source: usage::Error) -> Self {
        Self::Replies(source)
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Session(source) => write!(formatter, "managed session: {source}"),
            Self::Replies(source) => write!(formatter, "session reply guard: {source}"),
            Self::SessionId(source) => write!(formatter, "create session id: {source}"),
            Self::ScopeMismatch => {
                formatter.write_str("resolve active session: metadata scope mismatch")
            }
            Self::ExactThreadMismatch => {
                formatter.write_str("resolve active session: exact metadata thread mismatch")
            }
            Self::MaxCount(max) => write!(formatter, "session max count reached: max={max}"),
            Self::MissingThreadIdentity => formatter.write_str(
                "resolve question session: inbound thread and root identity are unavailable",
            ),
            Self::TargetRoomRequired => formatter.write_str("session target room is required"),
            Self::TargetUserRequired => formatter.write_str("session target user is required"),
            Self::TargetBusy(scope) => write!(formatter, "session target busy: {scope} lock"),
            Self::Database(source) => write!(formatter, "session write: {source}"),
            Self::Expired => formatter.write_str("session write deadline expired"),
            Self::CommitUnknown(source) => {
                write!(formatter, "session commit outcome unknown: {source}")
            }
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Session(source) => Some(source),
            Self::Replies(source) => Some(source),
            Self::SessionId(source) => Some(source),
            Self::Database(source) => Some(source),
            Self::CommitUnknown(source) => Some(source),
            _ => None,
        }
    }
}

use std::fmt;

use sqlitedb::{WriteError, rusqlite};

use super::reply::ReplyState;
use crate::bot::artifact;
use crate::session::SessionError;

#[derive(Debug)]
pub enum Error {
    Invalid(&'static str),
    SessionDeletionInProgress,
    SessionDeleted,
    Transition {
        action: &'static str,
        state: Option<ReplyState>,
    },
    ReservationMissing,
    TombstoneMissing,
    Corrupt(&'static str),
    Artifact(artifact::Error),
    Binding(SessionError),
    Sql(&'static str, rusqlite::Error),
    Store(sqlitedb::Error),
    Expired,
    CommitUnknown(rusqlite::Error),
}

impl Error {
    pub(super) fn sql(context: &'static str) -> impl FnOnce(rusqlite::Error) -> Self {
        move |source| Self::Sql(context, source)
    }

    pub(super) fn from_write(error: WriteError<Self>) -> Self {
        match error {
            WriteError::NotStarted(sqlitedb::Error::Deadline) | WriteError::Expired => {
                Self::Expired
            }
            WriteError::NotStarted(source) | WriteError::RolledBack(source) => Self::Store(source),
            WriteError::Aborted(source) => source,
            WriteError::CommitUnknown(source) => Self::CommitUnknown(source),
        }
    }
}

impl From<sqlitedb::Error> for Error {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Store(source)
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Invalid(reason) => write!(formatter, "invalid question reply: {reason}"),
            Self::SessionDeletionInProgress => {
                formatter.write_str("managed session deletion is in progress")
            }
            Self::SessionDeleted => formatter.write_str("managed session has been deleted"),
            Self::Transition {
                action,
                state: None,
            } => {
                write!(
                    formatter,
                    "{action} question reply: staged reply is missing"
                )
            }
            Self::Transition {
                action,
                state: Some(state),
            } => write!(
                formatter,
                "{action} question reply: reply is {}",
                state.as_str()
            ),
            Self::ReservationMissing => {
                formatter.write_str("finalize staged AI usage: reservation is missing")
            }
            Self::TombstoneMissing => formatter.write_str("session deletion tombstone is missing"),
            Self::Corrupt(reason) => {
                write!(formatter, "stored question reply is corrupt: {reason}")
            }
            Self::Artifact(source) => {
                write!(formatter, "restore staged question artifact: {source}")
            }
            Self::Binding(source) => {
                write!(formatter, "bind staged question reply thread: {source}")
            }
            Self::Sql(context, source) => write!(formatter, "{context}: {source}"),
            Self::Store(source) => write!(formatter, "usage store: {source}"),
            Self::Expired => formatter.write_str("usage write deadline expired"),
            Self::CommitUnknown(source) => {
                write!(formatter, "usage commit outcome unknown: {source}")
            }
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Artifact(source) => Some(source),
            Self::Binding(source) => Some(source),
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::Store(source) => Some(source),
            _ => None,
        }
    }
}

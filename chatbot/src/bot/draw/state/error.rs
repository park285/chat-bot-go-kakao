use std::fmt;

use sqlitedb::{WriteError, rusqlite};

#[derive(Debug)]
pub enum StateError {
    CoordinationKey,
    Limit {
        kind: &'static str,
        actual: usize,
        limit: usize,
    },
    Invalid(&'static str),
    NoValidCandidate(usize),
    Sql(&'static str, rusqlite::Error),
    Store(sqlitedb::Error),
    Expired,
    CommitUnknown(rusqlite::Error),
    Encoding,
}

impl StateError {
    pub(in crate::bot::draw) fn sql(action: &'static str) -> impl FnOnce(rusqlite::Error) -> Self {
        move |source| Self::Sql(action, source)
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

impl From<sqlitedb::Error> for StateError {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Store(source)
    }
}

impl fmt::Display for StateError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::CoordinationKey => formatter.write_str("draw state coordination key unavailable"),
            Self::Limit {
                kind,
                actual,
                limit,
            } => write!(
                formatter,
                "draw state limit exceeded: {kind} {actual} exceeds {limit}"
            ),
            Self::Invalid(reason) => write!(formatter, "invalid draw state: {reason}"),
            Self::NoValidCandidate(count) => write!(
                formatter,
                "no valid draw state candidate among {count} stored records"
            ),
            Self::Sql(action, source) => write!(formatter, "{action}: {source}"),
            Self::Store(source) => write!(formatter, "draw state database unavailable: {source}"),
            Self::Expired => formatter.write_str("draw state write deadline expired"),
            Self::CommitUnknown(source) => {
                write!(formatter, "draw state commit outcome unknown: {source}")
            }
            Self::Encoding => formatter.write_str("encode draw state record"),
        }
    }
}

impl std::error::Error for StateError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::Store(source) => Some(source),
            _ => None,
        }
    }
}

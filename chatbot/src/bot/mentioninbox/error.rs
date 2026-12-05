use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;

use super::MAX_MARKDOWN_CHARS;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Invalid {
    ZeroRetention,
    ZeroInterval,
    ZeroBatchSize,
    EmptyBody,
    BodyTooLong,
    BodyHashMismatch,
}

impl fmt::Display for Invalid {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::ZeroRetention => formatter.write_str("mention inbox retention must be > 0"),
            Self::ZeroInterval => formatter.write_str("mention inbox prune interval must be > 0"),
            Self::ZeroBatchSize => {
                formatter.write_str("mention inbox prune batch size must be > 0")
            }
            Self::EmptyBody => formatter.write_str("mention digest markdown body is empty"),
            Self::BodyTooLong => write!(
                formatter,
                "mention digest markdown body exceeds {MAX_MARKDOWN_CHARS} Unicode code points"
            ),
            Self::BodyHashMismatch => {
                formatter.write_str("mention digest markdown body hash mismatch")
            }
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Permanent {
    StoredBodyIntegrity,
    NoClaimedItems,
    ClaimedItemChanged,
    CompletionCount { updated: usize, expected: usize },
    ClaimStateChanged,
}

impl fmt::Display for Permanent {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::StoredBodyIntegrity => {
                formatter.write_str("stored mention digest body integrity check failed")
            }
            Self::NoClaimedItems => {
                formatter.write_str("mention digest claim has no claimed items")
            }
            Self::ClaimedItemChanged => {
                formatter.write_str("mention digest claim item state changed during transition")
            }
            Self::CompletionCount { updated, expected } => write!(
                formatter,
                "complete mention digest claim items: updated {updated} of {expected} rows"
            ),
            Self::ClaimStateChanged => {
                formatter.write_str("mention digest claim state changed during completion")
            }
        }
    }
}

#[derive(Debug)]
pub enum Error {
    Invalid(Invalid),
    ClaimNotFound,
    ClaimNotReady,
    Permanent(Permanent),
    RowCount {
        action: &'static str,
        updated: usize,
        expected: usize,
    },
    Unavailable(sqlitedb::Error),
    Sql(&'static str, rusqlite::Error),
    CommitUnknown(rusqlite::Error),
}

impl Error {
    pub(super) fn sql(action: &'static str) -> impl FnOnce(rusqlite::Error) -> Self {
        move |source| Self::Sql(action, source)
    }

    pub(super) fn from_write(error: WriteError<Self>) -> Self {
        match error {
            WriteError::NotStarted(source) | WriteError::RolledBack(source) => {
                Self::Unavailable(source)
            }
            WriteError::Aborted(source) => source,
            WriteError::Expired => Self::Unavailable(sqlitedb::Error::Deadline),
            WriteError::CommitUnknown(source) => Self::CommitUnknown(source),
        }
    }

    pub const fn is_permanent(&self) -> bool {
        matches!(self, Self::Permanent(_))
    }
}

impl From<sqlitedb::Error> for Error {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Unavailable(source)
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Invalid(reason) => reason.fmt(formatter),
            Self::ClaimNotFound => formatter.write_str("mention digest claim not found"),
            Self::ClaimNotReady => formatter.write_str("mention digest claim is not ready"),
            Self::Permanent(reason) => write!(
                formatter,
                "mention digest permanent validation failure: {reason}"
            ),
            Self::RowCount {
                action,
                updated,
                expected,
            } => write!(formatter, "{action}: updated {updated} of {expected} rows"),
            Self::Unavailable(source) => {
                write!(formatter, "mention inbox state unavailable: {source}")
            }
            Self::Sql(action, source) => write!(formatter, "{action}: {source}"),
            Self::CommitUnknown(source) => {
                write!(formatter, "mention inbox commit outcome unknown: {source}")
            }
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Unavailable(source) => Some(source),
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::Invalid(_)
            | Self::ClaimNotFound
            | Self::ClaimNotReady
            | Self::Permanent(_)
            | Self::RowCount { .. } => None,
        }
    }
}

use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;

#[derive(Debug)]
pub enum Error {
    Unavailable,
    Exceeded { used: i64, limit: i64 },
    ClaimLost,
    MissingIdentity,
    OwnerMismatch,
    TargetChanged,
    Token,
    Sql(&'static str, rusqlite::Error),
    Store(sqlitedb::Error),
    Expired,
    CommitUnknown(rusqlite::Error),
}

impl Error {
    pub const fn is_exceeded(&self) -> bool {
        matches!(self, Self::Exceeded { .. })
    }

    pub(super) fn sql(action: &'static str) -> impl FnOnce(rusqlite::Error) -> Self {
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

impl From<sqlitedb::Error> for Error {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Store(source)
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Unavailable => formatter.write_str("image quota unavailable"),
            Self::Exceeded { used, limit } => {
                write!(formatter, "image quota exceeded: used {used} of {limit}")
            }
            Self::ClaimLost => formatter.write_str("draw operation claim lost"),
            Self::MissingIdentity => {
                formatter.write_str("draw operation identity and lease are required")
            }
            Self::OwnerMismatch => formatter.write_str("draw operation owner mismatch"),
            Self::TargetChanged => formatter.write_str("draw operation target changed"),
            Self::Token => formatter.write_str("generate draw claim token"),
            Self::Sql(action, source) => write!(formatter, "{action}: {source}"),
            Self::Store(source) => write!(formatter, "image quota state database: {source}"),
            Self::Expired => formatter.write_str("image quota write deadline exceeded"),
            Self::CommitUnknown(source) => {
                write!(formatter, "image quota commit outcome unknown: {source}")
            }
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::Store(source) => Some(source),
            Self::Unavailable
            | Self::Exceeded { .. }
            | Self::ClaimLost
            | Self::MissingIdentity
            | Self::OwnerMismatch
            | Self::TargetChanged
            | Self::Token
            | Self::Expired => None,
        }
    }
}

use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;

use super::InvalidCursor;

#[derive(Debug)]
pub enum Error {
    InvalidCursor(InvalidCursor),
    Unavailable(sqlitedb::Error),
    Sql(&'static str, rusqlite::Error),
    CommitUnknown(rusqlite::Error),
    InvalidStoredEntry(serde_json::Error),
    Encode(serde_json::Error),
    ClockOutOfRange,
}

impl Error {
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

    pub(super) fn sql(action: &'static str) -> impl FnOnce(rusqlite::Error) -> Self {
        move |source| Self::Sql(action, source)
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
            Self::InvalidCursor(source) => {
                write!(
                    formatter,
                    "normalize audit list: decode audit cursor: {source}"
                )
            }
            Self::Unavailable(_) | Self::Sql(..) => {
                formatter.write_str("admin audit log unavailable")
            }
            Self::CommitUnknown(_) => formatter.write_str("state commit outcome unknown"),
            Self::InvalidStoredEntry(_) => formatter.write_str("invalid stored admin audit entry"),
            Self::Encode(_) => formatter.write_str("encode admin audit entry"),
            Self::ClockOutOfRange => formatter.write_str("invalid admin audit creation time"),
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::InvalidCursor(source) => Some(source),
            Self::Unavailable(source) => Some(source),
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::InvalidStoredEntry(source) | Self::Encode(source) => Some(source),
            Self::ClockOutOfRange => None,
        }
    }
}

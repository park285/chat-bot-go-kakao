use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;

#[derive(Debug)]
pub enum Error {
    MissingUserId,
    Unavailable(sqlitedb::Error),
    Sql(&'static str, rusqlite::Error),
    CommitUnknown(rusqlite::Error),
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
            Self::MissingUserId => formatter.write_str("user id is required"),
            Self::Unavailable(source) => {
                write!(formatter, "user preference store unavailable: {source}")
            }
            Self::Sql(action, source) => write!(formatter, "{action}: {source}"),
            Self::CommitUnknown(source) => {
                write!(
                    formatter,
                    "user preference commit outcome unknown: {source}"
                )
            }
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::MissingUserId => None,
            Self::Unavailable(source) => Some(source),
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
        }
    }
}

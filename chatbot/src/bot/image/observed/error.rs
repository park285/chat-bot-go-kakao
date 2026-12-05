use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;

use super::AnchorKeyUnavailable;
use crate::bot::media::InvalidImageSource;

#[derive(Debug)]
pub enum ObservedError {
    AnchorKey,
    InvalidSource,
    Encode,
    ClockOutOfRange,
    Unavailable(sqlitedb::Error),
    Sql(&'static str, rusqlite::Error),
    CommitUnknown(rusqlite::Error),
}

impl ObservedError {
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

impl From<sqlitedb::Error> for ObservedError {
    fn from(source: sqlitedb::Error) -> Self {
        Self::Unavailable(source)
    }
}

impl From<AnchorKeyUnavailable> for ObservedError {
    fn from(_: AnchorKeyUnavailable) -> Self {
        Self::AnchorKey
    }
}

impl From<InvalidImageSource> for ObservedError {
    fn from(_: InvalidImageSource) -> Self {
        Self::InvalidSource
    }
}

impl fmt::Display for ObservedError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::AnchorKey => "observed image anchor key unavailable",
            Self::InvalidSource => "invalid image source",
            Self::Encode => "encode observed image record",
            Self::ClockOutOfRange => "invalid observed image clock",
            Self::Unavailable(_) | Self::Sql(..) => "observed image backend unavailable",
            Self::CommitUnknown(_) => "state commit outcome unknown",
        })
    }
}

impl StdError for ObservedError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Unavailable(source) => Some(source),
            Self::Sql(_, source) | Self::CommitUnknown(source) => Some(source),
            Self::AnchorKey | Self::InvalidSource | Self::Encode | Self::ClockOutOfRange => None,
        }
    }
}

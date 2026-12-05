use std::error::Error as StdError;
use std::fmt;

use sqlitedb::WriteError;
use sqlitedb::rusqlite;
use workercontract::AdmissionResult;

pub use iris_client::webhook::BoxError;

#[derive(Debug)]
pub enum Error {
    Unavailable(sqlitedb::Error),
    Expired,
    CommitUnknown(rusqlite::Error),
    ClaimUnknown {
        source: rusqlite::Error,
        release: Option<Box<Self>>,
    },
    Sql(&'static str, rusqlite::Error),
    ClaimLost,
    MissingIdentity,
    MissingMetadata(&'static str),
    InvalidDecision(usize, &'static str),
    Invalid(&'static str),
    Recorder(BoxError),
    Reconcile(BoxError),
}

impl Error {
    pub const fn is_claim_lost(&self) -> bool {
        matches!(self, Self::ClaimLost)
    }

    pub const fn is_interrupted(&self) -> bool {
        matches!(
            self,
            Self::Expired | Self::Unavailable(sqlitedb::Error::Deadline)
        )
    }

    pub const fn is_closed(&self) -> bool {
        matches!(self, Self::Unavailable(sqlitedb::Error::Closed))
    }

    pub(super) fn from_write(error: WriteError<Self>) -> Self {
        match error {
            WriteError::NotStarted(source) | WriteError::RolledBack(source) => {
                Self::not_started(source)
            }
            WriteError::Aborted(source) => source,
            WriteError::Expired => Self::Expired,
            WriteError::CommitUnknown(source) => Self::CommitUnknown(source),
        }
    }

    pub(super) fn not_started(source: sqlitedb::Error) -> Self {
        match source {
            sqlitedb::Error::Deadline => Self::Expired,
            other => Self::Unavailable(other),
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
            Self::Unavailable(source) => {
                write!(
                    formatter,
                    "webhook inbox state database unavailable: {source}"
                )
            }
            Self::Expired => {
                formatter.write_str("webhook inbox write deadline expired before commit")
            }
            Self::CommitUnknown(source) => {
                write!(formatter, "webhook inbox commit outcome unknown: {source}")
            }
            Self::ClaimUnknown { source, release } => {
                write!(
                    formatter,
                    "claim webhook inbox: commit outcome unknown: {source}"
                )?;
                release.as_ref().map_or(Ok(()), |release| {
                    write!(
                        formatter,
                        "; release unreturned webhook inbox claims: {release}"
                    )
                })
            }
            Self::Sql(action, source) => write!(formatter, "webhook inbox {action}: {source}"),
            Self::ClaimLost => formatter.write_str("webhook inbox claim no longer owned"),
            Self::MissingIdentity => {
                formatter.write_str("webhook inbox message has no durable producer identity")
            }
            Self::MissingMetadata(stage) => {
                write!(formatter, "webhook inbox metadata missing for {stage}")
            }
            Self::InvalidDecision(index, problem) => {
                write!(
                    formatter,
                    "webhook inbox recovery decision {index} {problem}"
                )
            }
            Self::Invalid(problem) => formatter.write_str(problem),
            Self::Recorder(source) => {
                write!(
                    formatter,
                    "record webhook inbox admission side effects: {source}"
                )
            }
            Self::Reconcile(source) => write!(formatter, "reconcile inbox draw evidence: {source}"),
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Unavailable(source) => Some(source),
            Self::CommitUnknown(source)
            | Self::ClaimUnknown { source, .. }
            | Self::Sql(_, source) => Some(source),
            Self::Recorder(source) | Self::Reconcile(source) => Some(source.as_ref()),
            Self::Expired
            | Self::ClaimLost
            | Self::MissingIdentity
            | Self::MissingMetadata(_)
            | Self::InvalidDecision(..)
            | Self::Invalid(_) => None,
        }
    }
}

#[derive(Debug)]
pub struct AdmitError {
    result: AdmissionResult,
    source: Error,
}

impl AdmitError {
    pub(super) const fn new(result: AdmissionResult, source: Error) -> Self {
        Self { result, source }
    }

    pub const fn result(&self) -> AdmissionResult {
        self.result
    }
}

impl fmt::Display for AdmitError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "admit webhook inbox message: {}", self.source)
    }
}

impl StdError for AdmitError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        Some(&self.source)
    }
}

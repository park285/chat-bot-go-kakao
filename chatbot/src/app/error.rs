use std::error::Error;
use std::{fmt, io};

use super::close::CloseError;
use super::readiness::ProbeError;
use crate::inbox;
use crate::storage::webhook_inbox;

#[derive(Debug)]
pub enum StartFailure {
    InboxRepository(webhook_inbox::Error),
    InboxRuntime(inbox::StartError),
    WebhookHandler(iris_client::Error),
    RegisterWorker(workercontract::Error),
    SealRegistry(workercontract::Error),
}

impl fmt::Display for StartFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::InboxRepository(error) => {
                write!(
                    formatter,
                    "create durable webhook inbox repository: {error}"
                )
            }
            Self::InboxRuntime(error) => {
                write!(formatter, "create durable webhook inbox runtime: {error}")
            }
            Self::WebhookHandler(error) => {
                write!(formatter, "create iris webhook handler: {error}")
            }
            Self::RegisterWorker(error) => {
                write!(formatter, "register webhook inbox worker: {error}")
            }
            Self::SealRegistry(error) => write!(formatter, "seal stack worker registry: {error}"),
        }
    }
}

impl Error for StartFailure {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::InboxRepository(error) => Some(error),
            Self::InboxRuntime(error) => Some(error),
            Self::WebhookHandler(error) => Some(error),
            Self::RegisterWorker(error) | Self::SealRegistry(error) => Some(error),
        }
    }
}

#[derive(Debug)]
pub enum CleanupFailure {
    Inbox(inbox::CloseError),
    Drain {
        name: &'static str,
        error: ProbeError,
    },
}

impl fmt::Display for CleanupFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Inbox(error) => write!(formatter, "{error}"),
            Self::Drain { name, error } => write!(formatter, "close {name}: {error}"),
        }
    }
}

#[derive(Debug)]
pub struct StartError {
    failure: Box<StartFailure>,
    cleanup: Vec<CleanupFailure>,
}

impl StartError {
    pub(super) fn new(failure: StartFailure) -> Self {
        Self {
            failure: Box::new(failure),
            cleanup: Vec::new(),
        }
    }

    pub(super) fn cleanup(&mut self, failure: CleanupFailure) {
        self.cleanup.push(failure);
    }
}

impl fmt::Display for StartError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "{}", self.failure)?;
        for failure in &self.cleanup {
            write!(formatter, "; {failure}")?;
        }
        Ok(())
    }
}

impl Error for StartError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        Some(&*self.failure)
    }
}

#[derive(Debug)]
pub enum BindError {
    H3Address(io::Error),
    H3Server(iris_h3::Error),
    H3LocalAddress(iris_h3::Error),
    Metrics { listen: String, error: io::Error },
    MetricsLocalAddress(io::Error),
}

impl fmt::Display for BindError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::H3Address(error) => write!(formatter, "create h3 server: {error}"),
            Self::H3Server(error) | Self::H3LocalAddress(error) => {
                write!(formatter, "create h3 server: {error}")
            }
            Self::Metrics { listen, error } => {
                write!(formatter, "listen metrics server {listen}: {error}")
            }
            Self::MetricsLocalAddress(error) => write!(formatter, "listen metrics server: {error}"),
        }
    }
}

impl Error for BindError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::H3Address(error)
            | Self::Metrics { error, .. }
            | Self::MetricsLocalAddress(error) => Some(error),
            Self::H3Server(error) | Self::H3LocalAddress(error) => Some(error),
        }
    }
}

#[derive(Debug)]
pub enum RunFailure {
    Bind(BindError),
    IngressStopped,
    InboxFailed(String),
}

impl fmt::Display for RunFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Bind(error) => write!(formatter, "{error}"),
            Self::IngressStopped => {
                formatter.write_str("h3 ingress server stopped accepting connections")
            }
            Self::InboxFailed(reason) => write!(formatter, "durable inbox failed: {reason}"),
        }
    }
}

#[derive(Debug)]
pub struct RunError {
    failure: Option<RunFailure>,
    close: Option<CloseError>,
}

impl RunError {
    pub(super) fn check(
        failure: Option<RunFailure>,
        close: Option<CloseError>,
    ) -> Result<(), Self> {
        if failure.is_none() && close.is_none() {
            Ok(())
        } else {
            Err(Self { failure, close })
        }
    }

    pub(super) const fn failed(failure: RunFailure, close: Option<CloseError>) -> Self {
        Self {
            failure: Some(failure),
            close,
        }
    }

    pub const fn failure(&self) -> Option<&RunFailure> {
        self.failure.as_ref()
    }

    pub const fn close(&self) -> Option<&CloseError> {
        self.close.as_ref()
    }
}

impl fmt::Display for RunError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match (&self.failure, &self.close) {
            (Some(failure), Some(close)) => {
                write!(
                    formatter,
                    "{failure}; close app after runtime failure: {close}"
                )
            }
            (Some(failure), None) => write!(formatter, "{failure}"),
            (None, Some(close)) => write!(formatter, "close app after run: {close}"),
            (None, None) => formatter.write_str("app run failed"),
        }
    }
}

impl Error for RunError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match (&self.failure, &self.close) {
            (Some(RunFailure::Bind(error)), _) => Some(error),
            (_, Some(close)) => Some(close),
            _ => None,
        }
    }
}

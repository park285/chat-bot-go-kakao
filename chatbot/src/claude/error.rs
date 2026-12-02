use std::error::Error as StdError;
use std::fmt;

use super::request::{BuildError, EffortError};
use super::response::Invalid;
use super::stream::AccumulateError;
use crate::ai::DeadlineExceeded;
use crate::ai::exchange::{BodyError, StreamError};
use crate::ai::{CompletionResult, StatusError, TransportError};

const PROVIDER_REQUEST_FAILED: &str = "claude provider request failed";

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum ClientError {
    EmptyApiKey,
    InvalidApiKey,
    InvalidWorkspaceId,
    EmptyModel,
    Effort(EffortError),
    BaseUrl(String),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::EmptyApiKey => formatter.write_str("claude api key is required"),
            Self::InvalidApiKey => {
                formatter.write_str("claude api key is not a valid header value")
            }
            Self::InvalidWorkspaceId => {
                formatter.write_str("claude workspace id is not a valid header value")
            }
            Self::EmptyModel => formatter.write_str("claude model is required"),
            Self::Effort(source) => source.fmt(formatter),
            Self::BaseUrl(raw) => {
                write!(
                    formatter,
                    "claude base url {raw:?} must be an absolute http(s) url"
                )
            }
        }
    }
}

impl StdError for ClientError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Effort(source) => Some(source),
            _ => None,
        }
    }
}

#[derive(Debug)]
pub enum RequestFailure {
    Stream(StreamError),
    Body(BodyError),
    Event(serde_json::Error),
    CountBody(serde_json::Error),
    NotJson,
}

impl fmt::Display for RequestFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Stream(source) => source.fmt(formatter),
            Self::Body(source) => source.fmt(formatter),
            Self::Event(_) => formatter.write_str("decode claude stream event"),
            Self::CountBody(_) => formatter.write_str("decode claude token count"),
            Self::NotJson => formatter.write_str("claude token count is not JSON"),
        }
    }
}

impl StdError for RequestFailure {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Stream(source) => Some(source),
            Self::Body(source) => Some(source),
            Self::Event(source) | Self::CountBody(source) => Some(source),
            Self::NotJson => None,
        }
    }
}

#[derive(Debug)]
pub enum ProviderError {
    Status(Box<StatusError>),
    Transport(TransportError),
    Deadline(DeadlineExceeded),
    Request(RequestFailure),
}

impl fmt::Display for ProviderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Status(source) => write!(formatter, "{source}: {PROVIDER_REQUEST_FAILED}"),
            Self::Transport(source) => write!(formatter, "{source}: {PROVIDER_REQUEST_FAILED}"),
            Self::Deadline(source) => source.fmt(formatter),
            Self::Request(_) => formatter.write_str(PROVIDER_REQUEST_FAILED),
        }
    }
}

impl StdError for ProviderError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Status(source) => Some(source.as_ref()),
            Self::Transport(source) => Some(source),
            Self::Deadline(source) => Some(source),
            Self::Request(source) => Some(source),
        }
    }
}

#[derive(Debug)]
pub enum CompleteFailure {
    Build(BuildError),
    Stream(ProviderError),
    Accumulate(AccumulateError),
    Validate(Invalid),
}

#[derive(Debug)]
pub struct CompleteError {
    pub result: Box<CompletionResult>,
    pub failure: CompleteFailure,
}

impl CompleteError {
    pub fn new(result: CompletionResult, failure: CompleteFailure) -> Self {
        Self {
            result: Box::new(result),
            failure,
        }
    }
}

impl fmt::Display for CompleteError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match &self.failure {
            CompleteFailure::Build(source) => write!(formatter, "build claude request: {source}"),
            CompleteFailure::Stream(source) => write!(formatter, "stream claude message: {source}"),
            CompleteFailure::Accumulate(_) => {
                formatter.write_str("accumulate claude stream: claude response is invalid")
            }
            CompleteFailure::Validate(source) => {
                write!(formatter, "validate claude response: {source}")
            }
        }
    }
}

impl StdError for CompleteError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match &self.failure {
            CompleteFailure::Build(source) => Some(source),
            CompleteFailure::Stream(source) => Some(source),
            CompleteFailure::Accumulate(source) => Some(source),
            CompleteFailure::Validate(source) => Some(source),
        }
    }
}

#[derive(Debug)]
pub enum CountError {
    Build(BuildError),
    Provider(ProviderError),
    InvalidCount,
}

impl fmt::Display for CountError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Build(source) => write!(formatter, "build claude token count request: {source}"),
            Self::Provider(source) => write!(formatter, "count claude input tokens: {source}"),
            Self::InvalidCount => formatter.write_str("count tokens: claude response is invalid"),
        }
    }
}

impl StdError for CountError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Build(source) => Some(source),
            Self::Provider(source) => Some(source),
            Self::InvalidCount => None,
        }
    }
}

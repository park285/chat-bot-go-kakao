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
    BaseUrl,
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
            Self::Effort(_) => formatter.write_str("configure claude effort"),
            Self::BaseUrl => formatter.write_str(
                "claude base url must be an absolute http(s) url without credentials, query or fragment",
            ),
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
    Event,
    CountBody,
    NotJson,
}

impl fmt::Display for RequestFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Stream(_) => formatter.write_str("read claude stream"),
            Self::Body(_) => formatter.write_str("read claude response body"),
            Self::Event => formatter.write_str("decode claude stream event"),
            Self::CountBody => formatter.write_str("decode claude token count"),
            Self::NotJson => formatter.write_str("claude token count is not JSON"),
        }
    }
}

impl StdError for RequestFailure {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Stream(source) => Some(source),
            Self::Body(source) => Some(source),
            Self::Event | Self::CountBody | Self::NotJson => None,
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
            Self::Status(_) | Self::Transport(_) | Self::Deadline(_) | Self::Request(_) => {
                formatter.write_str(PROVIDER_REQUEST_FAILED)
            }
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
            CompleteFailure::Build(_) => formatter.write_str("build claude request"),
            CompleteFailure::Stream(_) => formatter.write_str("stream claude message"),
            CompleteFailure::Accumulate(_) => {
                formatter.write_str("accumulate claude stream: claude response is invalid")
            }
            CompleteFailure::Validate(_) => formatter.write_str("validate claude response"),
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
            Self::Build(_) => formatter.write_str("build claude token count request"),
            Self::Provider(_) => formatter.write_str("count claude input tokens"),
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

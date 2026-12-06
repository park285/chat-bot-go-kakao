use std::error::Error;
use std::fmt;

use super::auth::TokenError;
use super::request::BuildError;
use super::stream::ChunkFailure;
use crate::ai::DeadlineExceeded;
use crate::ai::exchange::BodyError;
use crate::ai::{CompletionResult, Failure, StatusError, TransportError};
use crate::platform::plaintext::quoted;
use crate::youtube;

const PROVIDER_FAILED: &str = "vertex ai provider request failed";
const INVALID: &str = "vertex ai response is invalid";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum ClientError {
    ProjectRequired,
    LocationRequired,
    ModelRequired,
    GeminiKeyRequired,
    GeminiModelRequired,
    ThinkingLevel,
    ServiceTier,
    InvalidApiKey,
    BaseUrl,
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::ProjectRequired => "vertex ai project is required",
            Self::LocationRequired => "vertex ai location is required",
            Self::ModelRequired => "vertex ai model is required",
            Self::GeminiKeyRequired => "gemini api key is required",
            Self::GeminiModelRequired => "gemini api model is required",
            Self::ThinkingLevel => "vertex ai thinking level must be low, medium, or high",
            Self::ServiceTier => "vertex ai service tier must be standard or priority",
            Self::InvalidApiKey => "gemini api key is not a valid header value",
            Self::BaseUrl => "vertex ai base URL must be an absolute http or https URL",
        })
    }
}

impl Error for ClientError {}

#[derive(Debug)]
pub enum RequestFailure {
    Model,
    Body(BodyError),
    Chunk(ChunkFailure),
    StreamTooLarge,
    CountBody,
}

impl fmt::Display for RequestFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Model => formatter.write_str("vertex ai model parameter is invalid"),
            Self::Body(_) => formatter.write_str("read vertex ai response body"),
            Self::Chunk(_) => formatter.write_str("decode vertex ai stream chunk"),
            Self::StreamTooLarge => formatter.write_str("vertex ai stream exceeds limit"),
            Self::CountBody => formatter.write_str("decode vertex ai token count"),
        }
    }
}

impl Error for RequestFailure {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::Body(error) => Some(error),
            Self::Chunk(error) => Some(error),
            Self::CountBody | Self::Model | Self::StreamTooLarge => None,
        }
    }
}

#[derive(Debug)]
pub enum ProviderError {
    Status(Box<StatusError>),
    AgenticRejected(Box<StatusError>),
    Transport(TransportError),
    Deadline(DeadlineExceeded),
    Token(TokenError),
    Request(RequestFailure),
}

impl fmt::Display for ProviderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::AgenticRejected(_) => write!(
                formatter,
                "{}: {PROVIDER_FAILED}",
                Failure::AgenticVideoUnsupported
            ),
            Self::Status(_)
            | Self::Transport(_)
            | Self::Deadline(_)
            | Self::Token(_)
            | Self::Request(_) => formatter.write_str(PROVIDER_FAILED),
        }
    }
}

impl Error for ProviderError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::Status(error) | Self::AgenticRejected(error) => Some(error.as_ref()),
            Self::Transport(error) => Some(error),
            Self::Deadline(error) => Some(error),
            Self::Token(error) => Some(error),
            Self::Request(error) => Some(error),
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum Invalid {
    FinishReason(String),
    EmptyText,
    PromptBlocked(String),
    StaticVideo,
    AgenticVideo,
    SearchMissing,
}

impl fmt::Display for Invalid {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::FinishReason(reason) => {
                write!(
                    formatter,
                    "terminal finish reason {}: {INVALID}",
                    quoted(reason)
                )
            }
            Self::EmptyText => write!(formatter, "empty visible text: {INVALID}"),
            Self::PromptBlocked(reason) => {
                write!(formatter, "prompt blocked ({reason}): {INVALID}")
            }
            Self::StaticVideo => write!(
                formatter,
                "native static video input has no positive VIDEO prompt usage: {INVALID}"
            ),
            Self::AgenticVideo => write!(
                formatter,
                "native agentic video input has no media navigation evidence: {INVALID}"
            ),
            Self::SearchMissing => {
                write!(
                    formatter,
                    "required Google Search was not observed: {INVALID}"
                )
            }
        }
    }
}

impl Error for Invalid {}

#[derive(Debug)]
pub enum CompleteFailure {
    Build(BuildError),
    Stream(ProviderError),
    Parse(Invalid),
    Validate(Invalid),
    Video(Invalid),
    Grounding(Invalid),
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
        const CONSUME: &str = "consume vertex ai stream";
        formatter.write_str(match &self.failure {
            CompleteFailure::Build(_) => "build vertex ai completion request",
            CompleteFailure::Stream(_) => "consume vertex ai stream: stream vertex ai content",
            CompleteFailure::Parse(_) => "consume vertex ai stream: parse vertex ai stream chunk",
            CompleteFailure::Validate(_) => "consume vertex ai stream: validate vertex ai stream",
            CompleteFailure::Video(_) => CONSUME,
            CompleteFailure::Grounding(_) => "validate vertex ai grounding",
        })
    }
}

impl Error for CompleteError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match &self.failure {
            CompleteFailure::Build(error) => Some(error),
            CompleteFailure::Stream(error) => Some(error),
            CompleteFailure::Parse(error)
            | CompleteFailure::Validate(error)
            | CompleteFailure::Video(error)
            | CompleteFailure::Grounding(error) => Some(error),
        }
    }
}

#[derive(Debug)]
pub enum CountError {
    Build(BuildError),
    Provider(ProviderError),
    Invalid,
}

impl fmt::Display for CountError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Build(_) => formatter.write_str("build vertex ai token count request"),
            Self::Provider(_) => formatter.write_str("count vertex ai input tokens"),
            Self::Invalid => write!(formatter, "count tokens: {INVALID}"),
        }
    }
}

impl Error for CountError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::Build(error) => Some(error),
            Self::Provider(error) => Some(error),
            Self::Invalid => None,
        }
    }
}

#[derive(Debug)]
pub enum VideoCountError {
    Provider(ProviderError),
    Invalid,
}

impl fmt::Display for VideoCountError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Provider(_) => formatter.write_str("count vertex ai video tokens"),
            Self::Invalid => write!(formatter, "count video tokens: {INVALID}"),
        }
    }
}

impl Error for VideoCountError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::Provider(error) => Some(error),
            Self::Invalid => None,
        }
    }
}

#[derive(Debug)]
pub enum DurationError {
    ModelRequired,
    Video {
        index: usize,
        source: youtube::Error,
    },
    TooManyVideos,
    ClipInputs,
    Counts(Vec<VideoCountError>),
}

impl fmt::Display for DurationError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::ModelRequired => formatter.write_str("vertex ai model is required"),
            Self::Video { index, .. } => write!(formatter, "video input {index}"),
            Self::TooManyVideos => youtube::Error::TooManyVideos.fmt(formatter),
            Self::ClipInputs => formatter.write_str("video clip requires exactly one video input"),
            Self::Counts(errors) => {
                write!(
                    formatter,
                    "count video tokens: {} inputs failed",
                    errors.len()
                )
            }
        }
    }
}

impl Error for DurationError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        match self {
            Self::Video { source, .. } => Some(source),
            Self::Counts(errors) => errors.first().map(|error| error as &(dyn Error + 'static)),
            Self::ModelRequired | Self::TooManyVideos | Self::ClipInputs => None,
        }
    }
}

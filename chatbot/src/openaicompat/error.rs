use std::error::Error as StdError;
use std::fmt;

use crate::ai::llm::{OutputError, SequenceError};
use crate::ai::{DeadlineExceeded, Failure, StatusError, TransportError};

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Unsupported {
    VideoInput,
    ImageGeneration,
    ImageEdit,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum InvalidRequest {
    EmptyPrompt,
    EditImageCount,
    EditModelEmpty,
    EditMediaType,
    Body,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Malformed {
    Event,
    EventOrder,
    EventTooLarge,
    Completed,
    Delta,
    Chunk,
    Image,
    MissingSearchOutput,
    MediaType,
    TokenCount,
}

#[derive(Debug)]
pub enum Error {
    Unsupported(Unsupported),
    InvalidRequest(InvalidRequest),
    Instructions(SequenceError),
    Status(Box<StatusError>),
    Refused(Option<Box<StatusError>>),
    InputTokenCountUnavailable(Box<StatusError>),
    Transport(TransportError),
    StreamFailed(String),
    Malformed(Malformed),
    OutputTooLarge,
    StreamIncomplete,
    Output(OutputError),
    NoImage,
    ImageStreamIncomplete,
    WebSearchNotObserved,
    BreakerOpen,
    Deadline,
}

impl Error {
    pub const fn failure(&self) -> Option<Failure> {
        match self {
            Self::Unsupported(Unsupported::VideoInput) => Some(Failure::VideoInputUnsupported),
            Self::Refused(_) => Some(Failure::ImageGenerationRefused),
            Self::InputTokenCountUnavailable(_) => Some(Failure::InputTokenCountUnsupported),
            Self::StreamFailed(_) => Some(Failure::StreamFailed),
            Self::Malformed(_) => Some(Failure::MalformedProviderEnvelope),
            Self::OutputTooLarge => Some(Failure::ResponseOutputTooLarge),
            Self::StreamIncomplete => Some(Failure::StreamIncomplete),
            Self::NoImage => Some(Failure::NoGeneratedImage),
            Self::ImageStreamIncomplete => Some(Failure::IncompleteImageStream),
            _ => None,
        }
    }

    pub const fn is_deadline(&self) -> bool {
        matches!(self, Self::Deadline)
    }
}

impl fmt::Display for Unsupported {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::VideoInput => "provider does not support native video input",
            Self::ImageGeneration => "openaicompat image generation requires responses provider",
            Self::ImageEdit => "openaicompat image edit requires responses provider",
        })
    }
}

impl fmt::Display for InvalidRequest {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::EmptyPrompt => "image generation prompt is empty",
            Self::EditImageCount => "image edit requires exactly one in-memory input image",
            Self::EditModelEmpty => "image edit model is empty",
            Self::EditMediaType => "input image media type is unsupported",
            Self::Body => "request body could not be encoded",
        })
    }
}

impl fmt::Display for Malformed {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::Event => "decode response stream event",
            Self::EventOrder => "response stream event order",
            Self::EventTooLarge => "buffer sse event",
            Self::Completed => "validate response.completed",
            Self::Delta => "decode output_text.delta",
            Self::Chunk => "chat completion chunk",
            Self::Image => "decode generated image",
            Self::MissingSearchOutput => {
                "missing canonical response.completed output after web search"
            }
            Self::MediaType => "response is not text/event-stream",
            Self::TokenCount => "decode input token response",
        })
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Unsupported(unsupported) => unsupported.fmt(formatter),
            Self::InvalidRequest(invalid) => invalid.fmt(formatter),
            Self::Instructions(error) => write!(formatter, "adapt instruction messages: {error}"),
            Self::Status(status) => status.fmt(formatter),
            Self::Refused(Some(status)) => {
                write!(formatter, "{}: {status}", Failure::ImageGenerationRefused)
            }
            Self::Refused(None) => Failure::ImageGenerationRefused.fmt(formatter),
            Self::InputTokenCountUnavailable(status) => {
                write!(
                    formatter,
                    "{}: {status}",
                    Failure::InputTokenCountUnsupported
                )
            }
            Self::Transport(error) => error.fmt(formatter),
            Self::StreamFailed(description) => {
                write!(formatter, "{}: {description}", Failure::StreamFailed)
            }
            Self::Malformed(reason) => {
                write!(
                    formatter,
                    "{reason}: {}",
                    Failure::MalformedProviderEnvelope
                )
            }
            Self::Output(error) => error.fmt(formatter),
            Self::WebSearchNotObserved => {
                formatter.write_str("openaicompat required web_search was not observed")
            }
            Self::BreakerOpen => formatter.write_str("openaicompat response breaker open"),
            Self::Deadline => formatter.write_str("provider call deadline exceeded"),
            Self::OutputTooLarge
            | Self::StreamIncomplete
            | Self::NoImage
            | Self::ImageStreamIncomplete => self
                .failure()
                .map_or(Ok(()), |failure| failure.fmt(formatter)),
        }
    }
}

impl StdError for Error {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Status(status)
            | Self::InputTokenCountUnavailable(status)
            | Self::Refused(Some(status)) => Some(&**status),
            Self::Transport(error) => Some(error),
            Self::Instructions(error) => Some(error),
            Self::Output(error) => Some(error),
            Self::Deadline => Some(&DeadlineExceeded),
            _ => self.failure().map(sentinel),
        }
    }
}

const fn sentinel(failure: Failure) -> &'static (dyn StdError + 'static) {
    match failure {
        Failure::NoGeneratedImage => &Failure::NoGeneratedImage,
        Failure::ImageGenerationRefused => &Failure::ImageGenerationRefused,
        Failure::IncompleteImageStream => &Failure::IncompleteImageStream,
        Failure::StreamIncomplete => &Failure::StreamIncomplete,
        Failure::StreamFailed => &Failure::StreamFailed,
        Failure::MalformedProviderEnvelope => &Failure::MalformedProviderEnvelope,
        Failure::ResponseOutputTooLarge => &Failure::ResponseOutputTooLarge,
        Failure::MalformedModelOutput => &Failure::MalformedModelOutput,
        Failure::InputTokenCountUnsupported => &Failure::InputTokenCountUnsupported,
        Failure::VideoInputUnsupported => &Failure::VideoInputUnsupported,
        Failure::AgenticVideoUnsupported => &Failure::AgenticVideoUnsupported,
    }
}

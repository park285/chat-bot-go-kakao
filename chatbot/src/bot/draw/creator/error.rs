use std::fmt;

use crate::openaicompat;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum CreatorError {
    ImageGenerationUnsupported,
    WebSearchUnsupported,
}

#[derive(Debug)]
pub enum CreateError {
    Refused,
    NoImage,
    TooLarge(usize),
    Provider(openaicompat::Error),
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum GroundingError {
    Deadline,
    NotObserved,
    Status(u16),
    Request,
    Brief(BriefError),
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum BriefError {
    Size,
    Malformed,
    Empty(&'static str),
    TooMany(&'static str),
    Item(&'static str),
}

impl fmt::Display for CreatorError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::ImageGenerationUnsupported => "image client does not support image generation",
            Self::WebSearchUnsupported => "grounding client does not support web search",
        })
    }
}

impl fmt::Display for CreateError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Refused => formatter.write_str("image generation refused"),
            Self::NoImage => formatter.write_str("image generation returned no image"),
            Self::TooLarge(bytes) => write!(formatter, "generated image has {bytes} bytes"),
            Self::Provider(_) => formatter.write_str("image provider failed"),
        }
    }
}

impl fmt::Display for GroundingError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Deadline => formatter.write_str("image grounding deadline expired"),
            Self::NotObserved => formatter.write_str("image grounding web search was not observed"),
            Self::Status(status) => write!(
                formatter,
                "image grounding request failed with provider status {status}"
            ),
            Self::Request => formatter.write_str("image grounding request failed"),
            Self::Brief(_) => formatter.write_str("image grounding brief rejected"),
        }
    }
}

impl fmt::Display for BriefError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Size => formatter.write_str("response size is out of bounds"),
            Self::Malformed => formatter.write_str("response is malformed"),
            Self::Empty(label) => write!(formatter, "{label} list is empty"),
            Self::TooMany(label) => write!(formatter, "{label} list is too long"),
            Self::Item(label) => write!(formatter, "{label} is blank or too long"),
        }
    }
}

impl std::error::Error for CreatorError {}

impl std::error::Error for CreateError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Provider(source) => Some(source),
            _ => None,
        }
    }
}

impl std::error::Error for GroundingError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Brief(error) => Some(error),
            Self::Deadline | Self::NotObserved | Self::Status(_) | Self::Request => None,
        }
    }
}

impl std::error::Error for BriefError {}

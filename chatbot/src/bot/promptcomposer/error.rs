use std::fmt;

use crate::bot::persona::RegistryError;
use crate::platform::promptguard::CheckError;
use crate::prompt::PromptError;

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum SetupError {
    Prompt(PromptError),
    Blank(&'static str),
    Personas(RegistryError),
}

impl fmt::Display for SetupError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Prompt(source) => write!(formatter, "load composer prompt: {source}"),
            Self::Blank(key) => write!(formatter, "composer prompt {key:?} is blank"),
            Self::Personas(source) => write!(formatter, "load persona developer prompts: {source}"),
        }
    }
}

impl std::error::Error for SetupError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Prompt(source) => Some(source),
            Self::Blank(_) => None,
            Self::Personas(source) => Some(source),
        }
    }
}

#[derive(Clone, Debug, PartialEq)]
pub enum ComposeError {
    Guard(CheckError),
    Template(PromptError),
    Clock,
}

impl fmt::Display for ComposeError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Guard(source) => write!(formatter, "screen prompt bundle: {source}"),
            Self::Template(source) => write!(formatter, "render time context: {source}"),
            Self::Clock => formatter.write_str("current time is outside the supported range"),
        }
    }
}

impl std::error::Error for ComposeError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Guard(source) => Some(source),
            Self::Template(source) => Some(source),
            Self::Clock => None,
        }
    }
}

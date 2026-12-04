use std::fmt;

use crate::bot::usage;

#[derive(Debug)]
pub enum Error {
    IdentityRequired,
    LookupExpired,
    Usage(usage::Error),
}

impl Error {
    pub const fn usage(&self) -> Option<&usage::Error> {
        match self {
            Self::Usage(source) => Some(source),
            Self::IdentityRequired | Self::LookupExpired => None,
        }
    }

    pub const fn is_thread_binding_permanent(&self) -> bool {
        matches!(self, Self::Usage(usage::Error::Binding(source)) if source.is_thread_binding_permanent())
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::IdentityRequired => formatter
                .write_str("question reply requires canonical message, user and room identity"),
            Self::LookupExpired => formatter.write_str("question reply lookup deadline expired"),
            Self::Usage(source) => write!(formatter, "question reply: {source}"),
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Usage(source) => Some(source),
            Self::IdentityRequired | Self::LookupExpired => None,
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct SettlementFailed;

impl fmt::Display for SettlementFailed {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("question reply settlement failed and was logged")
    }
}

impl std::error::Error for SettlementFailed {}

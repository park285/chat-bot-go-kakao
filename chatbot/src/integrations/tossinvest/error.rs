use std::fmt;
use std::time::Duration;

use reqwest::StatusCode;

use super::MAX_RESPONSE_BYTES;
use super::limiter::Throttled;
use crate::platform::tls::ProviderError;

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub enum ErrorKind {
    BadRequest,
    Unauthorized,
    Forbidden,
    NotFound,
    RateLimited,
    Provider,
}

impl ErrorKind {
    pub const fn for_status(status: StatusCode) -> Self {
        match status {
            StatusCode::BAD_REQUEST => Self::BadRequest,
            StatusCode::UNAUTHORIZED => Self::Unauthorized,
            StatusCode::FORBIDDEN => Self::Forbidden,
            StatusCode::NOT_FOUND => Self::NotFound,
            StatusCode::TOO_MANY_REQUESTS => Self::RateLimited,
            _ => Self::Provider,
        }
    }

    pub const fn as_str(self) -> &'static str {
        match self {
            Self::BadRequest => "bad_request",
            Self::Unauthorized => "unauthorized",
            Self::Forbidden => "forbidden",
            Self::NotFound => "not_found",
            Self::RateLimited => "rate_limited",
            Self::Provider => "provider_error",
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct ApiError {
    pub operation: &'static str,
    pub kind: ErrorKind,
    pub status: StatusCode,
    pub code: String,
    pub request_id: String,
    pub retry_after: Duration,
}

impl fmt::Display for ApiError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(
            formatter,
            "tossinvest {} failed: status={} kind={}",
            self.operation,
            self.status.as_u16(),
            self.kind.as_str()
        )?;
        if self.code.is_empty() {
            return Ok(());
        }
        write!(formatter, " code={}", self.code)
    }
}

impl std::error::Error for ApiError {}

#[derive(Debug)]
pub enum ClientError {
    MissingCredentials,
    InvalidBaseUrl,
    Timeout,
    Tls(ProviderError),
    Http(reqwest::Error),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::MissingCredentials => {
                formatter.write_str("tossinvest client credentials are required")
            }
            Self::InvalidBaseUrl => formatter.write_str("tossinvest base URL is invalid"),
            Self::Timeout => formatter.write_str("tossinvest client timeout must be > 0"),
            Self::Tls(error) => write!(formatter, "install rustls crypto provider: {error}"),
            Self::Http(error) => write!(formatter, "build tossinvest http client: {error}"),
        }
    }
}

impl std::error::Error for ClientError {}

#[derive(Debug)]
pub enum TransportError {
    Throttled(Throttled),
    Build(reqwest::Error),
    Execute(reqwest::Error),
    ReadBody(reqwest::Error),
    BodyTooLarge,
    UnsupportedEncoding(String),
}

impl fmt::Display for TransportError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Throttled(throttled) => {
                write!(formatter, "wait for tossinvest API rate limit: {throttled}")
            }
            Self::Build(error) => write!(formatter, "build tossinvest request: {error}"),
            Self::Execute(error) => write!(formatter, "execute tossinvest request: {error}"),
            Self::ReadBody(error) => write!(formatter, "read tossinvest response: {error}"),
            Self::BodyTooLarge => write!(
                formatter,
                "read tossinvest response: body exceeds {MAX_RESPONSE_BYTES} bytes"
            ),
            Self::UnsupportedEncoding(encoding) => write!(
                formatter,
                "read tossinvest response: unsupported content encoding {encoding:?}"
            ),
        }
    }
}

impl std::error::Error for TransportError {}

#[derive(Debug)]
pub enum DecodeError {
    Json(serde_json::Error),
    MissingResult,
}

impl fmt::Display for DecodeError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Json(error) => error.fmt(formatter),
            Self::MissingResult => formatter.write_str("result is missing"),
        }
    }
}

impl std::error::Error for DecodeError {}

#[derive(Debug)]
pub enum TokenError {
    Transport(TransportError),
    Api(ApiError),
    Decode(serde_json::Error),
    Invalid(&'static str),
}

impl fmt::Display for TokenError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Transport(error) => write!(formatter, "execute oauth2 token request: {error}"),
            Self::Api(error) => write!(formatter, "oauth2 token request failed: {error}"),
            Self::Decode(error) => write!(formatter, "decode oauth2 token response: {error}"),
            Self::Invalid(reason) => write!(formatter, "validate oauth2 token response: {reason}"),
        }
    }
}

impl std::error::Error for TokenError {}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum InvalidRequest {
    SymbolCount,
    Symbol,
    CandleCount,
}

impl fmt::Display for InvalidRequest {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::SymbolCount => "symbol count is outside 1..200",
            Self::Symbol => "symbol is invalid",
            Self::CandleCount => "candle count is outside 1..200",
        })
    }
}

#[derive(Debug)]
pub enum Error {
    Invalid(InvalidRequest),
    Token {
        operation: &'static str,
        source: TokenError,
    },
    Transport {
        operation: &'static str,
        source: TransportError,
    },
    Api(ApiError),
    Decode {
        operation: &'static str,
        source: DecodeError,
    },
    Validate {
        operation: &'static str,
        reason: &'static str,
    },
}

impl Error {
    pub const fn api_error(&self) -> Option<&ApiError> {
        match self {
            Self::Api(error)
            | Self::Token {
                source: TokenError::Api(error),
                ..
            } => Some(error),
            _ => None,
        }
    }

    pub const fn throttled(&self) -> Option<Throttled> {
        match self {
            Self::Transport {
                source: TransportError::Throttled(throttled),
                ..
            }
            | Self::Token {
                source: TokenError::Transport(TransportError::Throttled(throttled)),
                ..
            } => Some(*throttled),
            _ => None,
        }
    }
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Invalid(reason) => write!(formatter, "invalid tossinvest request: {reason}"),
            Self::Token { operation, source } => {
                write!(formatter, "authorize {operation} request: {source}")
            }
            Self::Transport { operation, source } => {
                write!(formatter, "execute {operation} request: {source}")
            }
            Self::Api(error) => write!(formatter, "{} request failed: {error}", error.operation),
            Self::Decode { operation, source } => {
                write!(formatter, "decode {operation} success response: {source}")
            }
            Self::Validate { operation, reason } => {
                write!(formatter, "validate {operation} result: {reason}")
            }
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Token { source, .. } => Some(source),
            Self::Transport { source, .. } => Some(source),
            Self::Api(error) => Some(error),
            Self::Decode { source, .. } => Some(source),
            Self::Invalid(_) | Self::Validate { .. } => None,
        }
    }
}

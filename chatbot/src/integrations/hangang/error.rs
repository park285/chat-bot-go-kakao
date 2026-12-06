use std::fmt;
use std::io;

use reqwest::StatusCode;

use super::MAX_RESPONSE_BYTES;

#[derive(Debug)]
pub enum ClientError {
    Timeout,
    Http(reqwest::Error),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Timeout => formatter.write_str("hangang client timeout must be > 0"),
            Self::Http(_) => formatter.write_str("build hangang http client"),
        }
    }
}

impl std::error::Error for ClientError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Http(error) => Some(error),
            Self::Timeout => None,
        }
    }
}

#[derive(Debug)]
pub enum FetchError {
    Build(reqwest::Error),
    Execute(reqwest::Error),
    ReadBody(reqwest::Error),
    BodyTooLarge,
    UnexpectedStatus(StatusCode),
    Decode(serde_json::Error),
    ApiStatus(String),
    EmptyStations,
}

impl fmt::Display for FetchError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::ApiStatus(status) => write!(formatter, "hangang api status {status:?}"),
            Self::EmptyStations => formatter.write_str("hangang api returned empty stations"),
            request => write!(
                formatter,
                "fetch hangang temperature: {}",
                RequestDisplay(request)
            ),
        }
    }
}

struct RequestDisplay<'a>(&'a FetchError);

impl fmt::Display for RequestDisplay<'_> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self.0 {
            FetchError::Build(_) => formatter.write_str("build request"),
            FetchError::Execute(_) => formatter.write_str("execute request"),
            FetchError::ReadBody(_) => formatter.write_str("read response body"),
            FetchError::BodyTooLarge => write!(
                formatter,
                "read response body: httputil: response body exceeds limit: max_bytes={MAX_RESPONSE_BYTES}"
            ),
            FetchError::UnexpectedStatus(status) => write!(formatter, "unexpected status {status}"),
            FetchError::Decode(_) => formatter.write_str("decode response json"),
            FetchError::ApiStatus(_) | FetchError::EmptyStations => Ok(()),
        }
    }
}

impl std::error::Error for FetchError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Build(error) | Self::Execute(error) | Self::ReadBody(error) => Some(error),
            Self::Decode(error) => Some(error),
            Self::BodyTooLarge
            | Self::UnexpectedStatus(_)
            | Self::ApiStatus(_)
            | Self::EmptyStations => None,
        }
    }
}

#[derive(Debug)]
pub struct ReportError(pub FetchError);

impl fmt::Display for ReportError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("fetch hangang report")
    }
}

impl std::error::Error for ReportError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        Some(&self.0)
    }
}

#[derive(Debug)]
pub enum CommentsError {
    Read(io::Error),
    Decode(yaml_serde::Error),
    LoadPath(yaml_serde::Error),
}

impl fmt::Display for CommentsError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Read(_) => formatter.write_str("read hangang comments file"),
            Self::Decode(_) => formatter.write_str("unmarshal hangang comments"),
            Self::LoadPath(_) => {
                formatter.write_str("load hangang comments from path: unmarshal hangang comments")
            }
        }
    }
}

impl std::error::Error for CommentsError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Read(error) => Some(error),
            Self::Decode(error) | Self::LoadPath(error) => Some(error),
        }
    }
}

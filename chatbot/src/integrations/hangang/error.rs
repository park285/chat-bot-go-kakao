use std::fmt;
use std::io;

use reqwest::StatusCode;

use super::MAX_RESPONSE_BYTES;
use crate::platform::tls::ProviderError;

#[derive(Debug)]
pub enum ClientError {
    Timeout,
    Tls(ProviderError),
    Http(reqwest::Error),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Timeout => formatter.write_str("hangang client timeout must be > 0"),
            Self::Tls(error) => write!(formatter, "install rustls crypto provider: {error}"),
            Self::Http(error) => write!(formatter, "build hangang http client: {error}"),
        }
    }
}

impl std::error::Error for ClientError {}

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
            FetchError::Build(error) => write!(formatter, "build request: {error}"),
            FetchError::Execute(error) => write!(formatter, "execute request: {error}"),
            FetchError::ReadBody(error) => {
                write!(
                    formatter,
                    "read response body: httputil: read body: {error}"
                )
            }
            FetchError::BodyTooLarge => write!(
                formatter,
                "read response body: httputil: response body exceeds limit: max_bytes={MAX_RESPONSE_BYTES}"
            ),
            FetchError::UnexpectedStatus(status) => write!(formatter, "unexpected status {status}"),
            FetchError::Decode(error) => write!(formatter, "decode response json: {error}"),
            FetchError::ApiStatus(_) | FetchError::EmptyStations => Ok(()),
        }
    }
}

impl std::error::Error for FetchError {}

#[derive(Debug)]
pub struct ReportError(pub FetchError);

impl fmt::Display for ReportError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "fetch hangang report: {}", self.0)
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
    Unmarshal(yaml_serde::Error),
    LoadPath(yaml_serde::Error),
}

impl fmt::Display for CommentsError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Read(error) => write!(formatter, "read hangang comments file: {error}"),
            Self::Unmarshal(error) => write!(formatter, "unmarshal hangang comments: {error}"),
            Self::LoadPath(error) => write!(
                formatter,
                "load hangang comments from path: unmarshal hangang comments: {error}"
            ),
        }
    }
}

impl std::error::Error for CommentsError {}

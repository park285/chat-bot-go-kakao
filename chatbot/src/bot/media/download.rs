use std::fmt;
use std::time::Duration;

use reqwest::header::CONTENT_TYPE;
use reqwest::redirect::Policy;
use reqwest::{Client, StatusCode, Url};

use super::MAX_IMAGE_BYTES;
use super::url_syntax;
use crate::bot::types::ImageDownloadResult;
use crate::platform::tls::{ProviderError, install_ring_provider};
use crate::platform::workerbudget::REFERENCED_IMAGE_DOWNLOAD_TIMEOUT;

pub const IMAGE_DOWNLOAD_TIMEOUT: Duration = REFERENCED_IMAGE_DOWNLOAD_TIMEOUT;
pub const IMAGE_DOWNLOAD_ALLOWED_SUFFIXES: [&str; 2] = [".kakao.com", ".kakaocdn.net"];
pub const DOWNLOAD_USER_AGENT: &str = "Go-http-client/1.1";
const IMAGE_MIME_PREFIX: &str = "image/";
const REDIRECT_REFUSED: &str = "image download redirect not allowed";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct DownloadLimit(usize);

impl DownloadLimit {
    pub const DEFAULT: Self = Self(MAX_IMAGE_BYTES);

    pub const fn new(max_bytes: usize) -> Self {
        if max_bytes == 0 || max_bytes >= MAX_IMAGE_BYTES {
            Self::DEFAULT
        } else {
            Self(max_bytes)
        }
    }

    pub const fn bytes(self) -> usize {
        self.0
    }
}

impl Default for DownloadLimit {
    fn default() -> Self {
        Self::DEFAULT
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum UrlError {
    Invalid,
    NotHttps,
    HostDenied(String),
}

impl fmt::Display for UrlError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Invalid => formatter.write_str("parse image url: invalid URL"),
            Self::NotHttps => formatter.write_str("image download requires https"),
            Self::HostDenied(host) => write!(formatter, "image download host not allowed: {host}"),
        }
    }
}

impl std::error::Error for UrlError {}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct ContentTypeError(pub String);

impl fmt::Display for ContentTypeError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(
            formatter,
            "image download unexpected content type: {}",
            self.0
        )
    }
}

impl std::error::Error for ContentTypeError {}

#[derive(Debug)]
pub enum ClientError {
    Provider(ProviderError),
    Build(reqwest::Error),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Provider(source) => write!(formatter, "install TLS provider: {source}"),
            Self::Build(source) => write!(formatter, "build media HTTP client: {source}"),
        }
    }
}

impl std::error::Error for ClientError {}

#[derive(Debug)]
pub enum DownloadError<E> {
    Url(UrlError),
    Redirect,
    Request(reqwest::Error),
    Status(u16),
    TooLarge { limit: usize },
    Body(reqwest::Error),
    ContentType(E),
}

impl<E> DownloadError<E> {
    pub fn is_timeout(&self) -> bool {
        matches!(self, Self::Request(source) | Self::Body(source) if source.is_timeout())
    }
}

impl<E: fmt::Display> fmt::Display for DownloadError<E> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Url(source) => write!(formatter, "validate image url: {source}"),
            Self::Redirect => formatter.write_str(REDIRECT_REFUSED),
            Self::Request(source) => write!(formatter, "download image: {source}"),
            Self::Status(status) => write!(formatter, "download image status {status}"),
            Self::TooLarge { limit } => write!(formatter, "image exceeds {limit} bytes"),
            Self::Body(source) => write!(formatter, "read image body: {source}"),
            Self::ContentType(source) => write!(formatter, "resolve image content type: {source}"),
        }
    }
}

impl<E: fmt::Debug + fmt::Display> std::error::Error for DownloadError<E> {}

pub fn is_allowed_image_host(host: &str) -> bool {
    allowed_host_bytes(host.as_bytes())
}

fn allowed_host_bytes(host: &[u8]) -> bool {
    IMAGE_DOWNLOAD_ALLOWED_SUFFIXES
        .iter()
        .any(|suffix| host == &suffix.as_bytes()[1..] || host.ends_with(suffix.as_bytes()))
}

pub fn validate_image_download_url(raw: &str) -> Result<Url, UrlError> {
    let authority = url_syntax::parse(raw).map_err(|_| UrlError::Invalid)?;
    if authority.scheme != "https" {
        return Err(UrlError::NotHttps);
    }
    if !allowed_host_bytes(&authority.hostname) {
        let host = String::from_utf8_lossy(&authority.hostname).into_owned();
        return Err(UrlError::HostDenied(host));
    }
    let url = Url::parse(raw).map_err(|_| UrlError::Invalid)?;
    match url.host_str() {
        Some(host) if url.scheme() == "https" && is_allowed_image_host(host) => Ok(url),
        host => Err(UrlError::HostDenied(host.unwrap_or_default().to_owned())),
    }
}

pub fn image_content_type(raw: &str, _data: &[u8]) -> Result<String, ContentTypeError> {
    if raw.starts_with(IMAGE_MIME_PREFIX) {
        Ok(raw.to_owned())
    } else {
        Err(ContentTypeError(raw.to_owned()))
    }
}

pub fn media_http_client(redirect: Policy) -> Result<Client, ClientError> {
    install_ring_provider().map_err(ClientError::Provider)?;
    Client::builder()
        .timeout(IMAGE_DOWNLOAD_TIMEOUT)
        .redirect(redirect)
        .user_agent(DOWNLOAD_USER_AGENT)
        .build()
        .map_err(ClientError::Build)
}

pub fn image_http_client() -> Result<Client, ClientError> {
    media_http_client(Policy::custom(|attempt| attempt.error(REDIRECT_REFUSED)))
}

#[derive(Clone, Debug)]
pub struct ImageDownloader {
    client: Client,
}

impl ImageDownloader {
    pub fn new() -> Result<Self, ClientError> {
        image_http_client().map(|client| Self { client })
    }

    pub async fn download_image(
        &self,
        url: &str,
        limit: DownloadLimit,
    ) -> Result<ImageDownloadResult, DownloadError<ContentTypeError>> {
        self.download_media(url, limit, image_content_type).await
    }

    pub async fn download_media<E>(
        &self,
        url: &str,
        limit: DownloadLimit,
        resolve: impl FnOnce(&str, &[u8]) -> Result<String, E>,
    ) -> Result<ImageDownloadResult, DownloadError<E>> {
        let url = validate_image_download_url(url).map_err(DownloadError::Url)?;
        fetch(&self.client, url, limit, resolve).await
    }
}

pub async fn download_with_client<E>(
    client: &Client,
    url: &str,
    limit: DownloadLimit,
    resolve: impl FnOnce(&str, &[u8]) -> Result<String, E>,
) -> Result<ImageDownloadResult, DownloadError<E>> {
    let url = Url::parse(url).map_err(|_| DownloadError::Url(UrlError::Invalid))?;
    fetch(client, url, limit, resolve).await
}

async fn fetch<E>(
    client: &Client,
    url: Url,
    limit: DownloadLimit,
    resolve: impl FnOnce(&str, &[u8]) -> Result<String, E>,
) -> Result<ImageDownloadResult, DownloadError<E>> {
    let mut response = client.get(url).send().await.map_err(|error| {
        if error.is_redirect() {
            DownloadError::Redirect
        } else {
            DownloadError::Request(error)
        }
    })?;
    if response.status() != StatusCode::OK {
        return Err(DownloadError::Status(response.status().as_u16()));
    }
    let content_type = response
        .headers()
        .get(CONTENT_TYPE)
        .map_or_else(String::new, |value| {
            String::from_utf8_lossy(value.as_bytes()).into_owned()
        });
    let data = read_limited(&mut response, limit.bytes()).await?;
    let mime_type = resolve(&content_type, &data).map_err(DownloadError::ContentType)?;
    Ok(ImageDownloadResult { data, mime_type })
}

async fn read_limited<E>(
    response: &mut reqwest::Response,
    limit: usize,
) -> Result<Vec<u8>, DownloadError<E>> {
    let mut data = Vec::new();
    while let Some(chunk) = response.chunk().await.map_err(DownloadError::Body)? {
        if data.len().saturating_add(chunk.len()) > limit {
            return Err(DownloadError::TooLarge { limit });
        }
        data.extend_from_slice(&chunk);
    }
    Ok(data)
}

use std::fmt;
use std::time::Duration;

use crate::platform::tls::{ProviderError, install_aws_lc_provider};

#[derive(Debug)]
pub enum ClientError {
    Tls(ProviderError),
    Http(reqwest::Error),
}

impl fmt::Display for ClientError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Tls(error) => write!(formatter, "install provider tls: {error}"),
            Self::Http(error) => write!(formatter, "build provider http client: {error}"),
        }
    }
}

impl std::error::Error for ClientError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Tls(error) => Some(error),
            Self::Http(error) => Some(error),
        }
    }
}

pub fn client(
    connect_timeout: Duration,
    pool_idle_timeout: Duration,
    max_idle_per_host: usize,
) -> Result<reqwest::Client, ClientError> {
    install_aws_lc_provider().map_err(ClientError::Tls)?;
    reqwest::Client::builder()
        .connect_timeout(connect_timeout)
        .pool_idle_timeout(pool_idle_timeout)
        .pool_max_idle_per_host(max_idle_per_host)
        .redirect(reqwest::redirect::Policy::none())
        .build()
        .map_err(ClientError::Http)
}

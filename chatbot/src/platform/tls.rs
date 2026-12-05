#[cfg(test)]
mod tests;

use std::fmt;
use std::sync::OnceLock;

use rustls::SupportedCipherSuite;
use rustls::crypto::{CryptoProvider, aws_lc_rs};

#[derive(Clone, Copy, Debug, Eq, PartialEq)]
pub enum ProviderError {
    Foreign,
    Missing,
}

impl fmt::Display for ProviderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::Foreign => {
                "a rustls crypto provider other than aws-lc-rs is already installed in this process"
            }
            Self::Missing => "no rustls crypto provider could be installed",
        })
    }
}

impl std::error::Error for ProviderError {}

static INSTALLED: OnceLock<Result<(), ProviderError>> = OnceLock::new();

pub fn install_aws_lc_provider() -> Result<(), ProviderError> {
    *INSTALLED.get_or_init(|| {
        if aws_lc_rs::default_provider().install_default().is_ok() {
            return Ok(());
        }
        match CryptoProvider::get_default() {
            Some(installed) if is_aws_lc(installed) => Ok(()),
            Some(_) => Err(ProviderError::Foreign),
            None => Err(ProviderError::Missing),
        }
    })
}

fn is_aws_lc(provider: &CryptoProvider) -> bool {
    let expected = aws_lc_rs::default_provider();
    provider
        .cipher_suites
        .iter()
        .map(SupportedCipherSuite::suite)
        .eq(expected
            .cipher_suites
            .iter()
            .map(SupportedCipherSuite::suite))
        && provider
            .kx_groups
            .iter()
            .map(|group| group.name())
            .eq(expected.kx_groups.iter().map(|group| group.name()))
}

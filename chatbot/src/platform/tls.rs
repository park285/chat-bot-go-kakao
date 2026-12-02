#[cfg(test)]
mod tests;

use std::fmt;
use std::sync::OnceLock;

use rustls::crypto::{CryptoProvider, ring};

#[derive(Clone, Copy, Debug, Eq, PartialEq)]
pub enum ProviderError {
    Foreign,
    Missing,
}

impl fmt::Display for ProviderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::Foreign => {
                "a non-ring rustls crypto provider is already installed in this process"
            }
            Self::Missing => "no rustls crypto provider could be installed",
        })
    }
}

impl std::error::Error for ProviderError {}

static INSTALLED: OnceLock<Result<(), ProviderError>> = OnceLock::new();

pub fn install_ring_provider() -> Result<(), ProviderError> {
    *INSTALLED.get_or_init(|| {
        if ring::default_provider().install_default().is_ok() {
            return Ok(());
        }
        match CryptoProvider::get_default() {
            Some(installed) if is_ring(installed) => Ok(()),
            Some(_) => Err(ProviderError::Foreign),
            None => Err(ProviderError::Missing),
        }
    })
}

fn is_ring(provider: &CryptoProvider) -> bool {
    let expected = ring::default_provider();
    provider.cipher_suites.len() == expected.cipher_suites.len()
        && provider
            .cipher_suites
            .iter()
            .zip(&expected.cipher_suites)
            .all(|(installed, wanted)| installed.suite() == wanted.suite())
}

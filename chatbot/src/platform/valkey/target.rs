use std::fs::File;
use std::io::{self, Read};
use std::path::Path;
use std::{fmt, str};

use redis::{
    Client, ConnectionAddr, IntoConnectionInfo, RedisConnectionInfo, RedisError, TlsCertificates,
};
use rustls::RootCertStore;
use rustls::pki_types::CertificateDer;
use rustls::pki_types::pem::PemObject;

use super::address::{SplitError, join_host_port, split_host_port};
use crate::config;
use crate::platform::gourl::Url;
use crate::platform::tls::{ProviderError, install_ring_provider};

pub const DEFAULT_PORT: u16 = 6379;
pub const MAX_CA_FILE_BYTES: u64 = 1024 * 1024;

#[derive(Clone, Copy, Default)]
pub struct Settings<'a> {
    pub url: &'a str,
    pub username: &'a str,
    pub password: &'a str,
    pub tls_ca_file: Option<&'a Path>,
}

impl fmt::Debug for Settings<'_> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter
            .debug_struct("Settings")
            .field("url_configured", &!self.url.is_empty())
            .field("username", &self.username)
            .field("password_configured", &!self.password.is_empty())
            .field("tls_ca_file", &self.tls_ca_file)
            .finish_non_exhaustive()
    }
}

impl<'a> From<&'a config::Valkey> for Settings<'a> {
    fn from(valkey: &'a config::Valkey) -> Self {
        Self {
            url: valkey.url.expose(),
            username: &valkey.username,
            password: valkey.password.expose(),
            tls_ca_file: valkey.tls_ca_file.as_deref(),
        }
    }
}

#[derive(Debug)]
pub enum ConfigError {
    MissingUrl,
    IncompleteCredentials,
    InvalidUrl,
    UnsupportedEndpoint,
    InvalidAddress,
    InvalidDatabase,
    CredentialsInUrl,
    PasswordWithoutTls,
    CaFileWithoutTls,
    ReadCaFile(io::Error),
    CaFileTooLarge,
    NoCertificates,
    InvalidCertificate(String),
    TlsProvider(ProviderError),
}

impl fmt::Display for ConfigError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("invalid valkey connection configuration: ")?;
        let reason = match self {
            Self::ReadCaFile(error) => return write!(formatter, "read valkey CA file: {error}"),
            Self::InvalidCertificate(detail) => {
                return write!(formatter, "valkey CA file is not usable: {detail}");
            }
            Self::TlsProvider(error) => {
                return write!(formatter, "install rustls crypto provider: {error}");
            }
            Self::MissingUrl => "VALKEY_URL is required",
            Self::IncompleteCredentials => {
                "VALKEY_USERNAME and VALKEY_PASSWORD_FILE must be configured together"
            }
            Self::InvalidUrl => "invalid valkey endpoint URL",
            Self::UnsupportedEndpoint => {
                "valkey endpoint must be a redis or rediss URL without query or fragment"
            }
            Self::InvalidAddress => "invalid valkey endpoint address",
            Self::InvalidDatabase => "invalid valkey database number",
            Self::CredentialsInUrl => {
                "valkey URL must not contain credentials; use username and password-file settings"
            }
            Self::PasswordWithoutTls => "authenticated Valkey TCP connections require TLS",
            Self::CaFileWithoutTls => "VALKEY_TLS_CA_FILE requires a rediss endpoint",
            Self::CaFileTooLarge => "valkey CA file exceeds 1 MiB",
            Self::NoCertificates => "valkey CA file contains no certificates",
        };
        formatter.write_str(reason)
    }
}

impl std::error::Error for ConfigError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::ReadCaFile(error) => Some(error),
            Self::TlsProvider(error) => Some(error),
            _ => None,
        }
    }
}

#[derive(Clone, PartialEq, Eq)]
enum Trust {
    Native,
    Bundle(Vec<u8>),
}

#[derive(Clone, PartialEq, Eq)]
struct Credentials {
    username: String,
    password: String,
}

#[derive(Clone, PartialEq, Eq)]
pub struct Target {
    host: String,
    port: u16,
    database: i64,
    credentials: Option<Credentials>,
    trust: Option<Trust>,
}

impl fmt::Debug for Target {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter
            .debug_struct("Target")
            .field("endpoint", &self.endpoint())
            .field("database", &self.database)
            .field("tls", &self.uses_tls())
            .field("authenticated", &self.credentials.is_some())
            .finish_non_exhaustive()
    }
}

impl Target {
    pub fn parse(settings: &Settings<'_>) -> Result<Self, ConfigError> {
        let credentials = credentials(settings)?;
        let raw = settings.url.trim();
        let url = Url::parse(raw).map_err(|_| ConfigError::InvalidUrl)?;
        let secure = match url.scheme() {
            "redis" => false,
            "rediss" => true,
            _ => return Err(ConfigError::UnsupportedEndpoint),
        };
        if url.host().is_empty() || has_query_or_fragment(raw) {
            return Err(ConfigError::UnsupportedEndpoint);
        }
        let (host, port) = address(url.host())?;
        let database = database(url.path())?;
        if url.user().is_some() {
            return Err(ConfigError::CredentialsInUrl);
        }
        let trust = transport(settings, secure)?;
        let port = dial_port(&host, port)?;
        Ok(Self {
            host,
            port,
            database,
            credentials,
            trust,
        })
    }

    pub fn endpoint(&self) -> String {
        join_host_port(&self.host, self.port)
    }

    pub fn server_name(&self) -> Option<&str> {
        self.trust.as_ref().map(|_| self.host.as_str())
    }

    pub const fn database(&self) -> i64 {
        self.database
    }

    pub const fn uses_tls(&self) -> bool {
        self.trust.is_some()
    }

    pub const fn has_ca_bundle(&self) -> bool {
        matches!(self.trust, Some(Trust::Bundle(_)))
    }

    pub fn client(&self) -> Result<Client, ConfigError> {
        let addr = if self.uses_tls() {
            install_ring_provider().map_err(ConfigError::TlsProvider)?;
            ConnectionAddr::TcpTls {
                host: self.host.clone(),
                port: self.port,
                insecure: false,
                tls_params: None,
            }
        } else {
            ConnectionAddr::Tcp(self.host.clone(), self.port)
        };
        let mut redis = RedisConnectionInfo::default().set_db(self.database);
        if let Some(credentials) = &self.credentials {
            redis = redis
                .set_username(&credentials.username)
                .set_password(&credentials.password);
        }
        let info = addr
            .into_connection_info()
            .map_err(|error| invalid_certificate(&error))?
            .set_redis_settings(redis);
        match &self.trust {
            Some(Trust::Bundle(pem)) => {
                let certificates = TlsCertificates {
                    client_tls: None,
                    root_cert: Some(pem.clone()),
                };
                Client::build_with_tls(info, certificates)
                    .map_err(|error| invalid_certificate(&error))
            }
            _ => Client::open(info).map_err(|error| invalid_certificate(&error)),
        }
    }
}

fn invalid_certificate(error: &RedisError) -> ConfigError {
    ConfigError::InvalidCertificate(error.to_string())
}

fn credentials(settings: &Settings<'_>) -> Result<Option<Credentials>, ConfigError> {
    if settings.url.is_empty() {
        return Err(ConfigError::MissingUrl);
    }
    match (settings.username.is_empty(), settings.password.is_empty()) {
        (true, true) => Ok(None),
        (false, false) => Ok(Some(Credentials {
            username: settings.username.to_owned(),
            password: settings.password.to_owned(),
        })),
        _ => Err(ConfigError::IncompleteCredentials),
    }
}

fn has_query_or_fragment(raw: &str) -> bool {
    let (reference, fragment) = raw.split_once('#').unwrap_or((raw, ""));
    let query = reference.split_once('?').map_or("", |(_, query)| query);
    !fragment.is_empty() || !query.is_empty()
}

type Address = (String, Option<u16>);

fn address(host: &[u8]) -> Result<Address, ConfigError> {
    let host = str::from_utf8(host).map_err(|_| ConfigError::InvalidAddress)?;
    match split_host_port(host) {
        Ok((name, port)) => Ok((name.to_owned(), port.parse::<u16>().ok())),
        Err(SplitError::MissingPort) => {
            let name = host.strip_prefix('[').unwrap_or(host);
            let name = name.strip_suffix(']').unwrap_or(name);
            if name.is_empty() {
                return Err(ConfigError::InvalidAddress);
            }
            Ok((name.to_owned(), Some(DEFAULT_PORT)))
        }
        Err(_) => Err(ConfigError::InvalidAddress),
    }
}

const fn dial_port(host: &str, port: Option<u16>) -> Result<u16, ConfigError> {
    match port {
        Some(port @ 1..) if !host.is_empty() => Ok(port),
        _ => Err(ConfigError::InvalidAddress),
    }
}

fn database(path: &[u8]) -> Result<i64, ConfigError> {
    let path = path.strip_prefix(b"/").unwrap_or(path);
    if path.is_empty() {
        return Ok(0);
    }
    str::from_utf8(path)
        .ok()
        .and_then(|digits| digits.parse::<i64>().ok())
        .filter(|database| *database >= 0)
        .ok_or(ConfigError::InvalidDatabase)
}

fn transport(settings: &Settings<'_>, secure: bool) -> Result<Option<Trust>, ConfigError> {
    if !secure {
        if !settings.password.is_empty() {
            return Err(ConfigError::PasswordWithoutTls);
        }
        if settings.tls_ca_file.is_some() {
            return Err(ConfigError::CaFileWithoutTls);
        }
        return Ok(None);
    }
    settings
        .tls_ca_file
        .map_or(Ok(Trust::Native), |path| {
            read_bundle(path).map(Trust::Bundle)
        })
        .map(Some)
}

fn read_bundle(path: &Path) -> Result<Vec<u8>, ConfigError> {
    let mut pem = Vec::new();
    File::open(path)
        .and_then(|file| file.take(MAX_CA_FILE_BYTES + 1).read_to_end(&mut pem))
        .map_err(ConfigError::ReadCaFile)?;
    if u64::try_from(pem.len()).unwrap_or(u64::MAX) > MAX_CA_FILE_BYTES {
        return Err(ConfigError::CaFileTooLarge);
    }
    let mut roots = RootCertStore::empty();
    for certificate in CertificateDer::pem_slice_iter(&pem) {
        let certificate =
            certificate.map_err(|error| ConfigError::InvalidCertificate(error.to_string()))?;
        roots
            .add(certificate)
            .map_err(|error| ConfigError::InvalidCertificate(error.to_string()))?;
    }
    if roots.is_empty() {
        return Err(ConfigError::NoCertificates);
    }
    Ok(pem)
}

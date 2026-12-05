use std::fmt;
use std::path::Path;
use std::sync::atomic::{AtomicBool, Ordering};
use std::sync::{Arc, PoisonError, RwLock};
use std::time::{Duration, SystemTime, UNIX_EPOCH};

use aws_lc_rs::rand::SystemRandom;
use aws_lc_rs::signature::{RSA_PKCS1_SHA256, RsaKeyPair};
use base64ct::{Base64, Base64UrlUnpadded, Encoding};
use reqwest::header::{CONTENT_TYPE, HeaderValue};
use serde::{Deserialize, Serialize};
use tokio::sync::Mutex;
use tokio::time::{Instant, timeout};

use crate::ai::attempt::is_retryable_status;
use crate::ai::exchange::{BodyError, nullable, read_limited, status_error, transport_error};
use crate::ai::{StatusError, TransportError};

const SCOPE: &str = "https://www.googleapis.com/auth/cloud-platform";
const DEFAULT_TOKEN_URI: &str = "https://oauth2.googleapis.com/token";
const GRANT_TYPE: &str = "urn%3Aietf%3Aparams%3Aoauth%3Agrant-type%3Ajwt-bearer";
const ASSERTION_LIFETIME_SECS: u64 = 3600;
const REFRESH_MARGIN: Duration = Duration::from_secs(225);
const EXPIRY_SKEW: Duration = Duration::from_secs(10);
const FETCH_TIMEOUT: Duration = Duration::from_secs(10);
const MAX_TOKEN_LIFETIME: Duration = Duration::from_hours(12);
const TOKEN_OPERATION: &str = "vertex ai token";
const MAX_TOKEN_BYTES: usize = 64 << 10;

#[derive(Serialize)]
struct Header<'a> {
    alg: &'static str,
    typ: &'static str,
    #[serde(skip_serializing_if = "Option::is_none")]
    kid: Option<&'a str>,
}

#[derive(Serialize)]
struct Claims<'a> {
    iss: &'a str,
    scope: &'static str,
    exp: u64,
    iat: u64,
    aud: &'a str,
}

pub trait Signer: Send + Sync {
    fn sign(&self, message: &[u8]) -> Result<Vec<u8>, SignError>;
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct SignError;

impl fmt::Display for SignError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("sign vertex ai service account assertion")
    }
}

impl std::error::Error for SignError {}

pub struct RsaSigner {
    key: RsaKeyPair,
    random: SystemRandom,
}

impl RsaSigner {
    pub fn from_pem(pem: &str) -> Result<Self, CredentialsError> {
        let pem = pem_block(pem).ok_or(CredentialsError::PrivateKey)?;
        let key = match pem.label {
            "PRIVATE KEY" => RsaKeyPair::from_pkcs8(&pem.der),
            "RSA PRIVATE KEY" => RsaKeyPair::from_der(&pem.der),
            _ => return Err(CredentialsError::PrivateKey),
        }
        .map_err(|_| CredentialsError::PrivateKey)?;
        Ok(Self {
            key,
            random: SystemRandom::new(),
        })
    }
}

impl Signer for RsaSigner {
    fn sign(&self, message: &[u8]) -> Result<Vec<u8>, SignError> {
        let mut signature = vec![0; self.key.public_modulus_len()];
        self.key
            .sign(&RSA_PKCS1_SHA256, &self.random, message, &mut signature)
            .map_err(|_| SignError)?;
        Ok(signature)
    }
}

struct Pem<'a> {
    label: &'a str,
    der: Vec<u8>,
}

fn pem_block(pem: &str) -> Option<Pem<'_>> {
    let (_, rest) = pem.split_once("-----BEGIN ")?;
    let (label, rest) = rest.split_once("-----")?;
    let (body, _) = rest.split_once(&format!("-----END {label}-----"))?;
    let body: String = body
        .chars()
        .filter(|letter| !letter.is_ascii_whitespace())
        .collect();
    let der = Base64::decode_vec(&body).ok()?;
    Some(Pem { label, der })
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum CredentialsError {
    Read,
    Json,
    Type,
    Email,
    PrivateKey,
    RefreshToken,
}

impl fmt::Display for CredentialsError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::Read => "read vertex ai credentials",
            Self::Json => "decode vertex ai credentials",
            Self::Type => "vertex ai credentials must be a service account or an authorized user",
            Self::Email => "vertex ai service account email is missing",
            Self::PrivateKey => "vertex ai service account private key is invalid",
            Self::RefreshToken => "vertex ai authorized user credentials are incomplete",
        })
    }
}

impl std::error::Error for CredentialsError {}

#[derive(Deserialize)]
struct CredentialsFile {
    #[serde(default, rename = "type", deserialize_with = "nullable")]
    kind: String,
    #[serde(default, deserialize_with = "nullable")]
    client_email: String,
    #[serde(default, deserialize_with = "nullable")]
    private_key_id: String,
    #[serde(default, deserialize_with = "nullable")]
    private_key: String,
    #[serde(default, deserialize_with = "nullable")]
    token_uri: String,
    #[serde(default, deserialize_with = "nullable")]
    client_id: String,
    #[serde(default, deserialize_with = "nullable")]
    client_secret: String,
    #[serde(default, deserialize_with = "nullable")]
    refresh_token: String,
    #[serde(default, deserialize_with = "nullable")]
    quota_project_id: String,
}

impl CredentialsFile {
    fn token_uri(&self) -> &str {
        if self.token_uri.is_empty() {
            DEFAULT_TOKEN_URI
        } else {
            &self.token_uri
        }
    }
}

#[derive(Clone)]
pub struct AuthorizedUser {
    client_id: String,
    client_secret: String,
    refresh_token: String,
    token_uri: String,
}

impl AuthorizedUser {
    fn from_file(file: &CredentialsFile) -> Result<Self, CredentialsError> {
        if file.client_id.is_empty()
            || file.client_secret.is_empty()
            || file.refresh_token.is_empty()
        {
            return Err(CredentialsError::RefreshToken);
        }
        Ok(Self {
            client_id: file.client_id.clone(),
            client_secret: file.client_secret.clone(),
            refresh_token: file.refresh_token.clone(),
            token_uri: file.token_uri().to_owned(),
        })
    }

    fn grant(&self) -> String {
        url::form_urlencoded::Serializer::new(String::new())
            .append_pair("grant_type", "refresh_token")
            .append_pair("client_id", &self.client_id)
            .append_pair("client_secret", &self.client_secret)
            .append_pair("refresh_token", &self.refresh_token)
            .finish()
    }
}

#[derive(Clone)]
enum Identity {
    ServiceAccount(ServiceAccount),
    AuthorizedUser(AuthorizedUser),
}

#[derive(Clone)]
pub struct Credentials {
    identity: Identity,
    quota_project: Option<HeaderValue>,
}

impl Credentials {
    pub fn from_json(raw: &[u8]) -> Result<Self, CredentialsError> {
        let file: CredentialsFile =
            serde_json::from_slice(raw).map_err(|_| CredentialsError::Json)?;
        let identity = match file.kind.as_str() {
            "service_account" => Identity::ServiceAccount(ServiceAccount::from_file(&file)?),
            "authorized_user" => Identity::AuthorizedUser(AuthorizedUser::from_file(&file)?),
            _ => return Err(CredentialsError::Type),
        };
        let quota_project = Some(file.quota_project_id.as_str())
            .filter(|project| !project.is_empty())
            .map(HeaderValue::from_str)
            .transpose()
            .map_err(|_| CredentialsError::Json)?;
        Ok(Self {
            identity,
            quota_project,
        })
    }

    pub fn read(path: &Path) -> Result<Self, CredentialsError> {
        let raw = std::fs::read(path).map_err(|_| CredentialsError::Read)?;
        Self::from_json(&raw)
    }

    pub const fn quota_project(&self) -> Option<&HeaderValue> {
        self.quota_project.as_ref()
    }

    fn token_uri(&self) -> &str {
        match &self.identity {
            Identity::ServiceAccount(account) => &account.token_uri,
            Identity::AuthorizedUser(user) => &user.token_uri,
        }
    }

    fn grant(&self, issued_at: u64) -> Result<String, SignError> {
        match &self.identity {
            Identity::ServiceAccount(account) => {
                let assertion = account.assertion(issued_at)?;
                Ok(format!("assertion={assertion}&grant_type={GRANT_TYPE}"))
            }
            Identity::AuthorizedUser(user) => Ok(user.grant()),
        }
    }
}

impl From<ServiceAccount> for Credentials {
    fn from(account: ServiceAccount) -> Self {
        Self {
            identity: Identity::ServiceAccount(account),
            quota_project: None,
        }
    }
}

#[derive(Clone)]
pub struct ServiceAccount {
    email: String,
    key_id: String,
    token_uri: String,
    signer: Arc<dyn Signer>,
}

impl ServiceAccount {
    pub fn new(email: &str, key_id: &str, token_uri: &str, signer: Arc<dyn Signer>) -> Self {
        Self {
            email: email.to_owned(),
            key_id: key_id.to_owned(),
            token_uri: token_uri.to_owned(),
            signer,
        }
    }

    pub fn from_json(raw: &[u8]) -> Result<Self, CredentialsError> {
        let file: CredentialsFile =
            serde_json::from_slice(raw).map_err(|_| CredentialsError::Json)?;
        if file.kind != "service_account" {
            return Err(CredentialsError::Type);
        }
        Self::from_file(&file)
    }

    fn from_file(file: &CredentialsFile) -> Result<Self, CredentialsError> {
        if file.client_email.is_empty() {
            return Err(CredentialsError::Email);
        }
        let signer = RsaSigner::from_pem(&file.private_key)?;
        Ok(Self::new(
            &file.client_email,
            &file.private_key_id,
            file.token_uri(),
            Arc::new(signer),
        ))
    }

    pub fn assertion(&self, issued_at: u64) -> Result<String, SignError> {
        let header = Header {
            alg: "RS256",
            typ: "JWT",
            kid: (!self.key_id.is_empty()).then_some(self.key_id.as_str()),
        };
        let claims = Claims {
            iss: &self.email,
            scope: SCOPE,
            exp: issued_at + ASSERTION_LIFETIME_SECS,
            iat: issued_at,
            aud: &self.token_uri,
        };
        let header = serde_json::to_vec(&header).expect("JWT header serializes");
        let claims = serde_json::to_vec(&claims).expect("JWT claims serialize");
        let signing_input = format!(
            "{}.{}",
            Base64UrlUnpadded::encode_string(&header),
            Base64UrlUnpadded::encode_string(&claims)
        );
        let signature = self.signer.sign(signing_input.as_bytes())?;
        Ok(format!(
            "{signing_input}.{}",
            Base64UrlUnpadded::encode_string(&signature)
        ))
    }
}

#[derive(Debug)]
pub enum TokenError {
    Sign(SignError),
    Transport(TransportError),
    Status {
        status: Box<StatusError>,
        unavailable: Option<TransportError>,
    },
    Body(BodyError),
    Decode,
    Missing,
}

impl fmt::Display for TokenError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Sign(_) | Self::Transport(_) => {
                formatter.write_str("request vertex ai access token")
            }
            Self::Status { status, .. } => status.fmt(formatter),
            Self::Body(_) => formatter.write_str("read vertex ai access token"),
            Self::Decode => formatter.write_str("decode vertex ai access token"),
            Self::Missing => formatter.write_str("vertex ai access token is missing"),
        }
    }
}

impl std::error::Error for TokenError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Sign(error) => Some(error),
            Self::Transport(error) => Some(error),
            Self::Status { unavailable, .. } => unavailable
                .as_ref()
                .map(|error| error as &(dyn std::error::Error + 'static)),
            Self::Body(error) => Some(error),
            Self::Decode | Self::Missing => None,
        }
    }
}

#[derive(Deserialize)]
struct Granted {
    #[serde(default, deserialize_with = "nullable")]
    access_token: String,
    #[serde(default, deserialize_with = "nullable")]
    token_type: String,
    #[serde(default, deserialize_with = "nullable")]
    expires_in: i64,
}

impl Granted {
    fn cached(self, requested: Instant) -> Result<Cached, TokenError> {
        if self.access_token.is_empty() {
            return Err(TokenError::Missing);
        }
        let scheme = if self.token_type.is_empty() {
            "Bearer"
        } else {
            &self.token_type
        };
        let mut authorization = HeaderValue::from_str(&format!("{scheme} {}", self.access_token))
            .map_err(|_| TokenError::Missing)?;
        authorization.set_sensitive(true);
        let lifetime = Duration::from_secs(u64::try_from(self.expires_in).unwrap_or_default())
            .min(MAX_TOKEN_LIFETIME);
        Ok(Cached {
            authorization,
            refresh_at: requested + lifetime.saturating_sub(REFRESH_MARGIN),
            expires_at: requested + lifetime.saturating_sub(EXPIRY_SKEW),
        })
    }
}

struct Cached {
    authorization: HeaderValue,
    refresh_at: Instant,
    expires_at: Instant,
}

pub struct Tokens {
    credentials: Credentials,
    cached: RwLock<Option<Cached>>,
    fetching: Mutex<()>,
    refreshing: AtomicBool,
    fetch_timeout: Duration,
}

impl Tokens {
    pub fn new(credentials: impl Into<Credentials>) -> Self {
        Self {
            credentials: credentials.into(),
            cached: RwLock::new(None),
            fetching: Mutex::new(()),
            refreshing: AtomicBool::new(false),
            fetch_timeout: FETCH_TIMEOUT,
        }
    }

    #[cfg(test)]
    #[must_use]
    pub fn with_fetch_timeout(self, fetch_timeout: Duration) -> Self {
        Self {
            fetch_timeout,
            ..self
        }
    }

    pub const fn quota_project(&self) -> Option<&HeaderValue> {
        self.credentials.quota_project()
    }

    pub async fn authorization(
        self: &Arc<Self>,
        http: &reqwest::Client,
    ) -> Result<HeaderValue, TokenError> {
        if let Some(authorization) = self.valid(http) {
            return Ok(authorization);
        }
        let _fetching = self.fetching.lock().await;
        if let Some(authorization) = self.valid(http) {
            return Ok(authorization);
        }
        let fresh = self.bounded_fetch(http).await?;
        let authorization = fresh.authorization.clone();
        self.store(fresh);
        Ok(authorization)
    }

    fn valid(self: &Arc<Self>, http: &reqwest::Client) -> Option<HeaderValue> {
        let now = Instant::now();
        let (authorization, stale) = {
            let cached = self.cached.read().unwrap_or_else(PoisonError::into_inner);
            let current = cached.as_ref().filter(|current| now < current.expires_at)?;
            (current.authorization.clone(), now >= current.refresh_at)
        };
        if stale {
            self.refresh_in_background(http);
        }
        Some(authorization)
    }

    fn store(&self, fresh: Cached) {
        *self.cached.write().unwrap_or_else(PoisonError::into_inner) = Some(fresh);
    }

    fn refresh_in_background(self: &Arc<Self>, http: &reqwest::Client) {
        if self.refreshing.swap(true, Ordering::AcqRel) {
            return;
        }
        let tokens = Arc::clone(self);
        let http = http.clone();
        tokio::spawn(async move {
            match tokens.bounded_fetch(&http).await {
                Ok(fresh) => tokens.store(fresh),
                Err(error) => tracing::warn!(
                    error = &error as &(dyn std::error::Error + 'static),
                    "vertex_token_refresh_failed"
                ),
            }
            tokens.refreshing.store(false, Ordering::Release);
        });
    }

    async fn bounded_fetch(&self, http: &reqwest::Client) -> Result<Cached, TokenError> {
        let started = Instant::now();
        let fetched = timeout(self.fetch_timeout, self.fetch(http))
            .await
            .unwrap_or_else(|_| {
                Err(TokenError::Transport(TransportError::new(
                    TOKEN_OPERATION,
                    true,
                )))
            });
        let elapsed_ms = u64::try_from(started.elapsed().as_millis()).unwrap_or(u64::MAX);
        tracing::info!(elapsed_ms, ok = fetched.is_ok(), "vertex_token_fetched");
        fetched
    }

    async fn fetch(&self, http: &reqwest::Client) -> Result<Cached, TokenError> {
        let issued_at = SystemTime::now()
            .duration_since(UNIX_EPOCH)
            .map_or(0, |elapsed| elapsed.as_secs());
        let grant = self
            .credentials
            .grant(issued_at)
            .map_err(TokenError::Sign)?;
        let requested = Instant::now();
        let mut response = http
            .post(self.credentials.token_uri())
            .header(CONTENT_TYPE, "application/x-www-form-urlencoded")
            .body(grant)
            .send()
            .await
            .map_err(|error| TokenError::Transport(transport_error(TOKEN_OPERATION, &error)))?;
        if !response.status().is_success() {
            let status = status_error(TOKEN_OPERATION, &response);
            let unavailable = is_retryable_status(status.status)
                .then(|| TransportError::new(TOKEN_OPERATION, false));
            return Err(TokenError::Status {
                status: Box::new(status),
                unavailable,
            });
        }
        let raw = read_limited(&mut response, MAX_TOKEN_BYTES, None)
            .await
            .map_err(TokenError::Body)?;
        let granted: Granted = serde_json::from_slice(&raw).map_err(|_| TokenError::Decode)?;
        granted.cached(requested)
    }
}

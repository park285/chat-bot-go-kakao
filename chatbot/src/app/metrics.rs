use std::sync::Arc;
use std::time::{Instant, SystemTime};

use http::{HeaderMap, Response, StatusCode};
use iris_client::webhook::SignatureVersionDiagnostics;
use tokio_util::bytes::Bytes;
use workercontract::Registry;

use super::auth::BearerToken;
use super::response;
use crate::inbox::Diagnostics;
use crate::platform::observability::{Moment, Scrape};

pub use crate::platform::observability::Metrics as WebhookMetrics;
pub(super) use crate::platform::observability::WebhookObserver as Observer;
pub use crate::platform::observability::format_float;

pub(super) type SignatureSource = Box<dyn Fn() -> SignatureVersionDiagnostics + Send + Sync>;
pub(super) type InboxSource = Box<dyn Fn() -> Diagnostics + Send + Sync>;

const UNAVAILABLE: &str = r#"{"errorCode":"worker_registry_unavailable"}"#;

pub(super) struct Exposition {
    pub webhook: Arc<WebhookMetrics>,
    pub signatures: SignatureSource,
    pub inbox: Option<InboxSource>,
    pub registry: Option<Arc<Registry>>,
}

impl Exposition {
    pub(super) fn render(&self, now: SystemTime) -> Vec<u8> {
        let inbox = self.inbox.as_ref().map(|source| source());
        self.webhook.render(&Scrape {
            signatures: (self.signatures)(),
            inbox: inbox.as_ref(),
            workers: self.registry.as_deref(),
            at: Moment {
                wall: now,
                monotonic: Instant::now(),
            },
        })
    }

    pub(super) fn metrics(&self, token: &BearerToken, headers: &HeaderMap) -> Response<Bytes> {
        if !token.admits(headers) {
            return response::unauthorized();
        }
        let body = Bytes::from(self.render(SystemTime::now()));
        response::typed(StatusCode::OK, response::PROMETHEUS, body)
    }

    pub(super) fn workers(&self, token: &BearerToken, headers: &HeaderMap) -> Response<Bytes> {
        if !token.admits(headers) {
            return response::unauthorized();
        }
        self.registry
            .as_ref()
            .and_then(|registry| registry.response(SystemTime::now()).ok())
            .unwrap_or_else(|| response::json(StatusCode::SERVICE_UNAVAILABLE, UNAVAILABLE))
    }
}

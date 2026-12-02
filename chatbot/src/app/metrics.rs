mod text;
mod webhook;

use std::sync::Arc;
use std::time::SystemTime;

use http::{HeaderMap, Response, StatusCode};
use iris_client::webhook::SignatureVersionDiagnostics;
use tokio_util::bytes::Bytes;
use workercontract::{Registry, write_prometheus};

use super::auth::BearerToken;
use super::response;
use crate::inbox::Diagnostics;

pub use text::format_float;
pub(super) use webhook::Observer;
pub use webhook::WebhookMetrics;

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
        let mut out = String::new();
        self.webhook.write(&mut out);
        write_signatures(&mut out, (self.signatures)());
        if let Some(inbox) = &self.inbox {
            write_inbox(&mut out, &inbox());
        }
        let mut bytes = out.into_bytes();
        if let Some(registry) = &self.registry
            && let Err(error) = write_prometheus(&mut bytes, &registry.metrics(now))
        {
            tracing::warn!(error = %error, "stack_worker_metrics_write_failed");
        }
        bytes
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

fn write_signatures(out: &mut String, diagnostics: SignatureVersionDiagnostics) {
    for (name, help, value) in [
        (
            "chat_bot_webhook_signature_v3_validated_total",
            "Total webhook signature v3 requests whose HMAC comparison succeeded.",
            diagnostics.v3_validated,
        ),
        (
            "chat_bot_webhook_signature_unknown_rejected_total",
            "Total webhook requests rejected for an unknown signature version.",
            diagnostics.unknown_rejected,
        ),
        (
            "chat_bot_webhook_signature_malformed_rejected_total",
            "Total webhook requests rejected for a malformed signature version.",
            diagnostics.malformed_rejected,
        ),
    ] {
        text::counter(out, name, help, value);
    }
}

const TRANSITIONS: &str = "chat_bot_worker_inbox_transitions_total";
const DEAD: &str = "chat_bot_worker_inbox_dead_total";

fn write_inbox(out: &mut String, diagnostics: &Diagnostics) {
    text::header(
        out,
        TRANSITIONS,
        "Durable webhook inbox storage transitions by bounded kind.",
        "counter",
    );
    for (label, count) in diagnostics.transitions {
        let label = Some(("transition", label.as_str()));
        text::sample(out, TRANSITIONS, label, &count.to_string());
    }
    text::header(
        out,
        DEAD,
        "Durable webhook inbox dead-letter transitions by bounded reason.",
        "counter",
    );
    for (reason, count) in diagnostics.dead_reasons {
        text::sample(
            out,
            DEAD,
            Some(("reason", reason.as_str())),
            &count.to_string(),
        );
    }
    write_backlog(out, diagnostics);
}

fn write_backlog(out: &mut String, diagnostics: &Diagnostics) {
    let seconds = |age: std::time::Duration| format_float(age.as_secs_f64());
    for (name, help, value) in [
        (
            "chat_bot_worker_inbox_local_buffer_depth",
            "Locally claimed webhook inbox items waiting for handler start, excluding running attempts. Not additive with the independently sampled shared eligible depth.",
            diagnostics.local_buffered_depth.to_string(),
        ),
        (
            "chat_bot_worker_inbox_local_buffer_oldest_age_seconds",
            "Seconds since claim eligibility of the oldest locally buffered webhook inbox item, excluding running attempts.",
            seconds(diagnostics.oldest_local_buffered_age),
        ),
        (
            "chat_bot_worker_inbox_dead_rows",
            "Current durable webhook inbox rows retained in the dead state.",
            diagnostics.dead_rows.to_string(),
        ),
        (
            "chat_bot_worker_inbox_unresolved_dead_rows",
            "Current durable webhook inbox dead rows without an operational resolution.",
            diagnostics.unresolved_dead_rows.to_string(),
        ),
        (
            "chat_bot_worker_inbox_oldest_retry_age_seconds",
            "Seconds since admission (created_at) of the oldest durable webhook inbox row waiting in retry.",
            seconds(diagnostics.oldest_retry_age),
        ),
        (
            "chat_bot_worker_inbox_oldest_dead_age_seconds",
            "Seconds since the terminal transition (completed_at) of the oldest retained durable webhook inbox dead row.",
            seconds(diagnostics.oldest_dead_age),
        ),
    ] {
        text::gauge(out, name, help, &value);
    }
}

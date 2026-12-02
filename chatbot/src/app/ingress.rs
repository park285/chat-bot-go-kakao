use std::io;
use std::pin::Pin;
use std::sync::Arc;
use std::task::{Context, Poll};

use http::{Request, Response, StatusCode};
use hyper::body::{Body, Frame, SizeHint};
use iris_client::webhook::{BoxError, Handler};
use iris_h3::{DEFAULT_RELOAD_INTERVAL, Kind, RequestBody, Server, ServerOptions};
use tokio_util::bytes::Bytes;

use super::auth::BearerToken;
use super::metrics::Exposition;
use super::readiness::{self, Readiness};
use super::routes::{Route, Table, Target};
use super::settings::Settings;
use super::{address, response};
use crate::inbox::Inbox;
use crate::platform::observability::{Metrics, WebhookObserver};
use crate::storage::webhook_inbox::ReplayStore;

pub(super) type WebhookHandler = Handler<Inbox, ReplayStore>;

const HEALTH: &str = r#"{"status":"ok"}"#;

pub(super) fn webhook_handler(
    inbox: Inbox,
    replay: ReplayStore,
    settings: &Settings,
    metrics: &Arc<Metrics>,
) -> Result<WebhookHandler, iris_client::Error> {
    Handler::builder(inbox, replay)
        .token(settings.webhook_token.trim())
        .metrics(WebhookObserver(Arc::clone(metrics)))
        .nonce_timeout(settings.inbox.dedup_timeout)
        .max_body_bytes(usize::try_from(settings.inbox.max_body_bytes).unwrap_or(usize::MAX))
        .admit_timeout(settings.inbox.admit_timeout)
        .build()
}

pub(super) fn bind(settings: &Settings) -> Result<Server, String> {
    let address = address::resolve(&settings.h3.addr)
        .map_err(|error| format!("create h3 server: {error}"))?;
    let read = settings.http.read;
    Server::bind(&ServerOptions {
        address,
        cert_file: settings.h3.cert_file.clone(),
        key_file: settings.h3.key_file.clone(),
        reload_interval: DEFAULT_RELOAD_INTERVAL,
        body_read_timeout: (!read.is_zero()).then_some(read),
        drain_timeout: settings.http.shutdown,
    })
    .map_err(|error| format!("create h3 server: {error}"))
}

pub(super) struct TimedBody(pub RequestBody);

impl Body for TimedBody {
    type Data = Bytes;
    type Error = io::Error;

    fn poll_frame(
        self: Pin<&mut Self>,
        context: &mut Context<'_>,
    ) -> Poll<Option<Result<Frame<Bytes>, io::Error>>> {
        Pin::new(&mut self.get_mut().0)
            .poll_frame(context)
            .map_err(|error| {
                let kind = if error.kind() == Kind::TimedOut {
                    io::ErrorKind::TimedOut
                } else {
                    io::ErrorKind::Other
                };
                io::Error::new(kind, error)
            })
    }

    fn is_end_stream(&self) -> bool {
        self.0.is_end_stream()
    }

    fn size_hint(&self) -> SizeHint {
        self.0.size_hint()
    }
}

pub(super) struct Ingress {
    pub table: Table,
    pub handler: Arc<WebhookHandler>,
    pub readiness: Arc<Readiness>,
    pub exposition: Arc<Exposition>,
    pub token: BearerToken,
}

impl Ingress {
    pub(super) async fn respond<B>(&self, request: Request<B>) -> Response<Bytes>
    where
        B: Body,
        B::Error: Into<BoxError>,
    {
        match self.table.resolve(request.method(), request.uri()) {
            Target::Route(Route::Webhook) => {
                response::status_only(self.handler.handle(request).await)
            }
            Target::Route(Route::Health) => response::json(StatusCode::OK, HEALTH),
            Target::Route(Route::Ready) => readiness::respond(&self.readiness.public()),
            Target::Route(Route::ReadyRuntime) => {
                readiness::respond(&self.readiness.cached().await)
            }
            Target::Route(Route::Metrics) => {
                self.exposition.metrics(&self.token, request.headers())
            }
            Target::Redirect(location) => response::redirect(request.method(), &location),
            Target::Route(Route::Workers) | Target::Missing => response::not_found(),
        }
    }
}

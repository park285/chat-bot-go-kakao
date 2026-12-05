use std::sync::{Arc, Mutex, MutexGuard, PoisonError};

use iris_h3::{Drained, Server};
use tokio::net::TcpListener;
use tokio::sync::oneshot;
use tokio::task::JoinHandle;
use tokio::time::Instant;
use tokio_util::sync::CancellationToken;

use super::close::Step;
use super::ingress::{self, Ingress, TimedBody};
use super::listener::{self, Diagnostics, Listening};
use super::{Addresses, App, RunError};

#[derive(Default)]
pub(super) struct Servers {
    h3: Mutex<Option<H3Task>>,
    listener: Mutex<Option<Arc<Listening>>>,
    pub(super) exited: CancellationToken,
}

struct H3Task {
    stop: oneshot::Sender<Instant>,
    task: JoinHandle<()>,
}

fn lock<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

impl Servers {
    fn start_h3(&self, server: Server, ingress: Arc<Ingress>) {
        let (stop, deadline) = oneshot::channel();
        let shutdown = async move { deadline.await.unwrap_or_else(|_| Instant::now()) };
        let exited = self.exited.clone();
        let handler = move |request: http::Request<iris_h3::RequestBody>| {
            let ingress = Arc::clone(&ingress);
            async move { ingress.respond(request.map(TimedBody)).await }
        };
        let task = tokio::spawn(async move {
            if let Drained::Forced {
                requests,
                deliveries,
            } = server.serve(handler, shutdown).await
            {
                tracing::info!(
                    reason = "context deadline exceeded",
                    requests,
                    deliveries,
                    "h3_graceful_shutdown_forced_close"
                );
            }
            exited.cancel();
        });
        *lock(&self.h3) = Some(H3Task { stop, task });
    }

    async fn stop_h3(&self, deadline: Instant) {
        let Some(H3Task { stop, task }) = lock(&self.h3).take() else {
            return;
        };
        stop.send(deadline).ok();
        let _ = task.await;
    }

    async fn stop_listener(&self, deadline: Instant) -> Result<(), String> {
        let listening = lock(&self.listener).clone();
        match listening {
            Some(listening) => listening.shutdown(deadline).await,
            None => Ok(()),
        }
    }

    pub(super) fn h3_step(servers: &Arc<Self>) -> Step {
        let servers = Arc::clone(servers);
        Step::new("h3 ingress", move |deadline| {
            let servers = Arc::clone(&servers);
            Box::pin(async move {
                servers.stop_h3(deadline).await;
                Ok(())
            })
        })
    }

    pub(super) fn listener_step(servers: &Arc<Self>) -> Step {
        let servers = Arc::clone(servers);
        Step::new("metrics server", move |deadline| {
            let servers = Arc::clone(&servers);
            Box::pin(async move { servers.stop_listener(deadline).await })
        })
    }
}

pub(super) async fn listen(app: &App) -> Result<Addresses, RunError> {
    match bind(app).await {
        Ok(addresses) => Ok(addresses),
        Err(failure) => {
            let closed = app.close(app.close_deadline()).await.err();
            Err(RunError {
                failure: Some(failure),
                close: closed,
            })
        }
    }
}

async fn bind(app: &App) -> Result<Addresses, String> {
    let server = ingress::bind(&app.settings)?;
    let h3 = server
        .local_addr()
        .map_err(|error| format!("create h3 server: {error}"))?;
    let tcp = match app.settings.metrics_listen() {
        Some(listen) => Some(
            listener::bind(listen)
                .await
                .map_err(|error| format!("listen metrics server {listen}: {error}"))?,
        ),
        None => None,
    };
    let metrics = tcp
        .as_ref()
        .map(TcpListener::local_addr)
        .transpose()
        .map_err(|error| format!("listen metrics server: {error}"))?;
    app.servers.start_h3(server, Arc::clone(&app.ingress));
    tracing::info!(addr = %app.settings.h3.addr, "bot_h3_server_started");
    if let Some(tcp) = tcp {
        start_listener(app, tcp, Arc::clone(&app.diagnostics));
    }
    Ok(Addresses { h3, metrics })
}

fn start_listener(app: &App, tcp: TcpListener, router: Arc<Diagnostics>) {
    let listening = Listening::spawn(tcp, router, app.settings.http.read_header);
    *lock(&app.servers.listener) = Some(Arc::new(listening));
    tracing::info!(
        addr = app.settings.metrics_listen().unwrap_or_default(),
        "bot_metrics_server_started"
    );
}

pub(super) async fn wait(
    app: &App,
    shutdown: impl Future<Output = ()> + Send,
) -> Result<(), RunError> {
    let failure = tokio::select! {
        () = shutdown => None,
        () = app.servers.exited.cancelled() => {
            Some("h3 ingress server stopped accepting connections".to_owned())
        }
        () = app.inbox.failed() => {
            app.runtime.cancel();
            Some(format!(
                "durable inbox failed: {}",
                app.inbox.failure().unwrap_or_default()
            ))
        }
    };
    let closed = app.close(app.close_deadline()).await.err();
    RunError::check(failure, closed)
}

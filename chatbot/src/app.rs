mod address;
mod assemble;
mod auth;
mod background;
mod close;
mod console;
mod ingress;
mod inputs;
mod listener;
mod loops;
mod metrics;
mod readiness;
mod response;
mod routes;
mod serve;
mod settings;
#[cfg(test)]
pub(crate) mod tests;

use std::fmt;
use std::net::SocketAddr;
use std::sync::Arc;

use tokio::time::Instant;
use tokio_util::sync::CancellationToken;
use workercontract::{ProfileFileChecker, RegistryBuilder};

use crate::admin::audit::AuditLog;
use crate::inbox::{Dispatcher, Inbox};
use crate::platform::analytics;
use crate::platform::observability::Metrics;
use crate::storage::statedb::StateDb;
use crate::storage::webhook_inbox::{AdmissionRecorder, RecoveryReconciler};

pub use close::CloseError;
pub use console::Admin;
pub use inputs::{Drain, DrainFuture, MentionPrune, Sampler};
pub use readiness::{Dependency, DependencyFuture, Origin, ProbeError};
pub use settings::{Metrics as MetricsSettings, Settings};

pub struct Parts<D> {
    pub db: Arc<StateDb>,
    pub dispatcher: Arc<D>,
    pub reconciler: Arc<dyn RecoveryReconciler>,
    pub analytics: Arc<analytics::Repository>,
    pub writer: Arc<analytics::Writer>,
    pub registry: RegistryBuilder,
    pub checker: Arc<ProfileFileChecker>,
    pub audit: AuditLog,
    pub iris: Option<Arc<dyn Dependency>>,
    pub valkey: Option<Arc<dyn Dependency>>,
    pub metrics: Arc<Metrics>,
    pub admin: Option<Admin>,
    pub sampler: Option<Sampler>,
    pub mention_prune: Option<MentionPrune>,
    pub admission: Option<Arc<dyn AdmissionRecorder>>,
    pub drains: Vec<Drain>,
}

pub struct App {
    settings: Settings,
    ingress: Arc<ingress::Ingress>,
    diagnostics: Arc<listener::Diagnostics>,
    servers: Arc<serve::Servers>,
    inbox: Inbox,
    plan: close::Plan,
    runtime: CancellationToken,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Addresses {
    pub h3: SocketAddr,
    pub metrics: Option<SocketAddr>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct StartError(String);

impl fmt::Display for StartError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(&self.0)
    }
}

impl std::error::Error for StartError {}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct RunError {
    failure: Option<String>,
    close: Option<CloseError>,
}

impl RunError {
    fn check(failure: Option<String>, close: Option<CloseError>) -> Result<(), Self> {
        if failure.is_none() && close.is_none() {
            Ok(())
        } else {
            Err(Self { failure, close })
        }
    }

    pub fn failure(&self) -> Option<&str> {
        self.failure.as_deref()
    }

    pub const fn close(&self) -> Option<&CloseError> {
        self.close.as_ref()
    }
}

impl fmt::Display for RunError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match (&self.failure, &self.close) {
            (Some(failure), Some(close)) => {
                write!(
                    formatter,
                    "{failure}; close app after runtime failure: {close}"
                )
            }
            (Some(failure), None) => formatter.write_str(failure),
            (None, Some(close)) => write!(formatter, "close app after run: {close}"),
            (None, None) => formatter.write_str("app run failed"),
        }
    }
}

impl std::error::Error for RunError {}

impl App {
    pub async fn start<D: Dispatcher>(
        parts: Parts<D>,
        settings: Settings,
    ) -> Result<Self, StartError> {
        assemble::start(parts, settings).await
    }

    pub async fn listen(&self) -> Result<Addresses, RunError> {
        serve::listen(self).await
    }

    pub async fn wait(&self, shutdown: impl Future<Output = ()> + Send) -> Result<(), RunError> {
        serve::wait(self, shutdown).await
    }

    pub async fn run(&self, shutdown: impl Future<Output = ()> + Send) -> Result<(), RunError> {
        self.listen().await?;
        self.wait(shutdown).await
    }

    pub async fn close(&self, deadline: Instant) -> Result<(), CloseError> {
        self.plan.close(deadline).await
    }

    pub fn close_deadline(&self) -> Instant {
        Instant::now() + self.settings.close_budget()
    }
}

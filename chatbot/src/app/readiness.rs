use std::fmt;
use std::pin::Pin;
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};
use std::time::Duration;

use http::{Response, StatusCode};
use tokio::time::Instant;
use tokio_util::bytes::Bytes;
use tokio_util::task::TaskTracker;

use super::response;
use crate::storage::statedb::StateDb;

pub(super) const VALKEY: &str = "valkey";
pub(super) const IRIS: &str = "iris";
pub(super) const STATE_DB: &str = "state-db";
pub(super) const WEBHOOK_INBOX: &str = "webhook-inbox";
pub(super) const READY_CACHE: &str = "ready-cache";

pub type ProbeError = Box<dyn std::error::Error + Send + Sync>;
pub type DependencyFuture<'a, T> = Pin<Box<dyn Future<Output = T> + Send + 'a>>;
pub(super) type Problems = Vec<&'static str>;
pub(super) type RuntimeFailure = Box<dyn Fn() -> bool + Send + Sync>;

pub trait Dependency: Send + Sync {
    fn ping(&self) -> DependencyFuture<'_, Result<(), ProbeError>>;

    fn close(&self) -> DependencyFuture<'_, ()>;
}

impl Dependency for iris_client::Client {
    fn ping(&self) -> DependencyFuture<'_, Result<(), ProbeError>> {
        Box::pin(async move { Self::ping(self).await.map_err(ProbeError::from) })
    }

    fn close(&self) -> DependencyFuture<'_, ()> {
        Box::pin(Self::close(self))
    }
}

#[derive(Clone, Default)]
pub(super) struct ProbeReads(pub(super) TaskTracker);

impl ProbeReads {
    pub(super) async fn close_database(
        &self,
        db: &StateDb,
        deadline: Instant,
    ) -> Result<(), String> {
        self.0.close();
        tokio::time::timeout_at(deadline, self.0.wait())
            .await
            .map_err(|_| "wait for ready probe reads: context deadline exceeded".to_owned())?;
        db.close().await.map_err(|error| error.to_string())
    }
}

struct Origin {
    db: Arc<StateDb>,
    reads: ProbeReads,
}

impl Dependency for Origin {
    fn ping(&self) -> DependencyFuture<'_, Result<(), ProbeError>> {
        let db = Arc::clone(&self.db);
        let read = self
            .reads
            .0
            .spawn(async move { db.read_origin().await.map(drop) });
        Box::pin(async move { read.await?.map_err(ProbeError::from) })
    }

    fn close(&self) -> DependencyFuture<'_, ()> {
        Box::pin(async {})
    }
}

#[derive(Debug)]
struct Expired;

impl fmt::Display for Expired {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("ready probe deadline exceeded")
    }
}

impl std::error::Error for Expired {}

pub(super) struct Checks {
    pub valkey: Option<Arc<dyn Dependency>>,
    pub iris: Option<Arc<dyn Dependency>>,
    pub state: Arc<dyn Dependency>,
    pub runtime_failed: RuntimeFailure,
}

impl Checks {
    pub(super) fn state(db: Arc<StateDb>, reads: &ProbeReads) -> Arc<dyn Dependency> {
        Arc::new(Origin {
            db,
            reads: reads.clone(),
        })
    }
}

pub(super) struct Readiness {
    checks: Checks,
    iris: IrisState,
    cache: ReadyCache,
    timeout: Duration,
}

impl Readiness {
    pub(super) fn new(checks: Checks, cache_ttl: Duration, timeout: Duration) -> Self {
        Self {
            checks,
            iris: IrisState::default(),
            cache: ReadyCache::new(cache_ttl),
            timeout,
        }
    }

    pub(super) async fn evaluate(&self) -> Problems {
        let deadline = Instant::now() + self.timeout;
        let mut problems = Problems::with_capacity(4);
        if check(deadline, self.checks.valkey.as_deref())
            .await
            .is_err()
        {
            problems.push(VALKEY);
        }
        if !self.iris_ready(deadline).await {
            problems.push(IRIS);
        }
        if check(deadline, Some(&*self.checks.state)).await.is_err() {
            problems.push(STATE_DB);
        }
        self.with_runtime(problems)
    }

    pub(super) async fn cached(&self) -> Problems {
        let now = Instant::now();
        let problems = if let Some(problems) = self.cache.load(now) {
            problems
        } else {
            let problems = self.evaluate().await;
            self.cache.store(now, &problems);
            problems
        };
        self.with_runtime(problems)
    }

    pub(super) fn public(&self) -> Problems {
        self.cache
            .load(Instant::now())
            .map_or_else(|| vec![READY_CACHE], |problems| self.with_runtime(problems))
    }

    pub(super) async fn warm(&self) {
        let problems = self.evaluate().await;
        self.cache.store(Instant::now(), &problems);
    }

    fn with_runtime(&self, mut problems: Problems) -> Problems {
        if (self.checks.runtime_failed)() && !problems.contains(&WEBHOOK_INBOX) {
            problems.push(WEBHOOK_INBOX);
        }
        problems
    }

    async fn iris_ready(&self, deadline: Instant) -> bool {
        let Some(iris) = self.checks.iris.as_deref() else {
            return false;
        };
        match check(deadline, Some(iris)).await {
            Ok(()) => {
                self.iris.record_success();
                true
            }
            Err(error) => {
                self.iris.record_failure(&*error);
                false
            }
        }
    }
}

async fn check(deadline: Instant, dependency: Option<&dyn Dependency>) -> Result<(), ProbeError> {
    let Some(dependency) = dependency else {
        return Err(ProbeError::from(Expired));
    };
    if Instant::now() >= deadline {
        return Err(ProbeError::from(Expired));
    }
    tokio::time::timeout_at(deadline, dependency.ping())
        .await
        .unwrap_or_else(|_| Err(ProbeError::from(Expired)))
}

pub(super) const fn status_text(problems: &[&str]) -> &'static str {
    if problems.is_empty() {
        "ready"
    } else {
        "degraded"
    }
}

pub(super) fn respond(problems: &[&str]) -> Response<Bytes> {
    let text = status_text(problems);
    let status = if problems.is_empty() {
        StatusCode::OK
    } else {
        StatusCode::SERVICE_UNAVAILABLE
    };
    response::json(status, format!("{{\"status\":\"{text}\"}}"))
}

pub(super) const fn warm_interval(ttl: Duration) -> Duration {
    match ttl.checked_div(2) {
        Some(half) if !half.is_zero() => half,
        _ => ttl,
    }
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub(super) struct IrisOutage {
    failing: bool,
    failures: u64,
}

#[derive(Default)]
pub(super) struct IrisState(Mutex<IrisOutage>);

impl IrisState {
    fn lock(&self) -> MutexGuard<'_, IrisOutage> {
        self.0.lock().unwrap_or_else(PoisonError::into_inner)
    }

    pub(super) fn record_failure(&self, error: &(dyn std::error::Error + Send + Sync)) -> bool {
        let mut outage = self.lock();
        outage.failures += 1;
        if outage.failing {
            return false;
        }
        outage.failing = true;
        drop(outage);
        tracing::warn!(error = %error, "iris_ready_probe_failed");
        true
    }

    pub(super) fn record_success(&self) -> Option<u64> {
        let mut outage = self.lock();
        if !outage.failing {
            return None;
        }
        let failed = outage.failures;
        *outage = IrisOutage::default();
        drop(outage);
        tracing::info!(failed_probes = failed, "iris_ready_probe_recovered");
        Some(failed)
    }
}

type Entry = Option<(Instant, Problems)>;

pub(super) struct ReadyCache {
    ttl: Duration,
    entry: Mutex<Entry>,
}

impl ReadyCache {
    pub(super) const fn new(ttl: Duration) -> Self {
        Self {
            ttl,
            entry: Mutex::new(None),
        }
    }

    pub(super) fn load(&self, now: Instant) -> Option<Problems> {
        self.entry
            .lock()
            .unwrap_or_else(PoisonError::into_inner)
            .as_ref()
            .filter(|(expires_at, _)| now <= *expires_at)
            .map(|(_, problems)| problems.clone())
    }

    pub(super) fn store(&self, now: Instant, problems: &[&'static str]) {
        *self.entry.lock().unwrap_or_else(PoisonError::into_inner) =
            Some((now + self.ttl, problems.to_vec()));
    }
}

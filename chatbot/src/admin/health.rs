use std::future::Future;
use std::sync::Arc;
use std::time::Duration;

use serde::Serialize;
use tokio::sync::Mutex;
use tokio::time::Instant;

use crate::app::Dependency;

pub const VALKEY: &str = "valkey";
pub const IRIS: &str = "iris";
pub const STATE_DB: &str = "state-db";

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Serialize)]
pub struct DependencyStatus {
    pub valkey: bool,
    #[serde(rename = "stateDB")]
    pub state_db: bool,
    pub iris: bool,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct DependencySnapshot {
    pub dependencies: DependencyStatus,
    pub problems: Vec<&'static str>,
}

impl DependencySnapshot {
    pub fn from_problems(problems: Vec<&'static str>) -> Self {
        Self {
            dependencies: DependencyStatus {
                valkey: !problems.contains(&VALKEY),
                state_db: !problems.contains(&STATE_DB),
                iris: !problems.contains(&IRIS),
            },
            problems,
        }
    }

    pub const fn status_text(&self) -> &'static str {
        ready_status_text(self.problems.as_slice())
    }
}

pub const fn ready_status_text(problems: &[&str]) -> &'static str {
    if problems.is_empty() {
        "ready"
    } else {
        "degraded"
    }
}

pub trait StatusSource: Send + Sync {
    fn dependency_status(&self) -> impl Future<Output = DependencySnapshot> + Send;
}

type Check = (&'static str, Option<Arc<dyn Dependency>>);
type Cached = Option<(Instant, DependencySnapshot)>;

pub struct Probes {
    checks: [Check; 3],
    timeout: Duration,
    ttl: Duration,
    cached: Mutex<Cached>,
}

impl Probes {
    pub fn new(state: Arc<dyn Dependency>, timeout: Duration, ttl: Duration) -> Self {
        Self {
            checks: [(VALKEY, None), (IRIS, None), (STATE_DB, Some(state))],
            timeout,
            ttl,
            cached: Mutex::new(None),
        }
    }

    #[must_use]
    pub fn with_valkey(mut self, valkey: Arc<dyn Dependency>) -> Self {
        self.checks[0].1 = Some(valkey);
        self
    }

    #[must_use]
    pub fn with_iris(mut self, iris: Arc<dyn Dependency>) -> Self {
        self.checks[1].1 = Some(iris);
        self
    }

    async fn evaluate(&self) -> DependencySnapshot {
        let deadline = Instant::now() + self.timeout;
        let mut problems = Vec::with_capacity(self.checks.len());
        for (name, dependency) in &self.checks {
            let healthy = match dependency {
                Some(dependency) => tokio::time::timeout_at(deadline, dependency.ping())
                    .await
                    .is_ok_and(|outcome| outcome.is_ok()),
                None => false,
            };
            if !healthy {
                problems.push(*name);
            }
        }
        DependencySnapshot::from_problems(problems)
    }
}

impl StatusSource for Probes {
    async fn dependency_status(&self) -> DependencySnapshot {
        let mut cached = self.cached.lock().await;
        let now = Instant::now();
        if let Some((expires_at, snapshot)) = cached.as_ref()
            && now <= *expires_at
        {
            return snapshot.clone();
        }
        let snapshot = self.evaluate().await;
        *cached = Some((now + self.ttl, snapshot.clone()));
        snapshot
    }
}

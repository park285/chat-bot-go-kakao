use std::fmt;
use std::pin::Pin;
use std::sync::Arc;
use std::sync::atomic::{AtomicBool, Ordering};
use std::time::Duration;

use tokio::time::Instant;
use tokio_util::sync::CancellationToken;

use super::background::{BackgroundLoop, LoopTimeout};
use crate::platform::errorchain::Chain;

pub(super) type StepError = Box<dyn std::error::Error + Send + Sync>;
pub(super) type StepFuture = Pin<Box<dyn Future<Output = Result<(), StepError>> + Send>>;
type CloseFn = Box<dyn Fn(Instant) -> StepFuture + Send + Sync>;

pub(super) struct Step {
    pub(super) name: &'static str,
    done: AtomicBool,
    close: CloseFn,
}

impl Step {
    pub(super) fn new(
        name: &'static str,
        close: impl Fn(Instant) -> StepFuture + Send + Sync + 'static,
    ) -> Self {
        Self {
            name,
            done: AtomicBool::new(false),
            close: Box::new(close),
        }
    }

    async fn run(&self, deadline: Instant) -> Result<(), StepError> {
        if self.done.load(Ordering::Acquire) {
            return Ok(());
        }
        match (self.close)(deadline).await {
            Ok(()) => {
                self.done.store(true, Ordering::Release);
                Ok(())
            }
            Err(error) => {
                tracing::error!(
                    step = self.name,
                    error = &*error as &(dyn std::error::Error + 'static),
                    "close step failed"
                );
                Err(error)
            }
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub(super) struct Budgets {
    pub http: Duration,
    pub workers: Duration,
}

pub(super) struct Plan {
    pub ingress: Vec<Step>,
    pub admission: Vec<Step>,
    pub profile: Vec<Arc<BackgroundLoop>>,
    pub loops: Vec<Arc<BackgroundLoop>>,
    pub workers: Vec<Step>,
    pub resources: Vec<Step>,
    pub budgets: Budgets,
    pub runtime: CancellationToken,
}

#[derive(Debug)]
pub enum CloseFailure {
    Step {
        stage: &'static str,
        step: &'static str,
        error: StepError,
    },
    Loop(LoopTimeout),
}

impl fmt::Display for CloseFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Step { stage, step, error } => {
                write!(
                    formatter,
                    "{stage}: close {step}: {}",
                    Chain(error.as_ref())
                )
            }
            Self::Loop(timeout) => write!(formatter, "{timeout}"),
        }
    }
}

#[derive(Debug)]
pub struct CloseError {
    failures: Vec<CloseFailure>,
}

impl CloseError {
    pub fn failures(&self) -> &[CloseFailure] {
        &self.failures
    }
}

impl fmt::Display for CloseError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("close app: ")?;
        for (index, failure) in self.failures.iter().enumerate() {
            if index > 0 {
                formatter.write_str("; ")?;
            }
            write!(formatter, "{failure}")?;
        }
        Ok(())
    }
}

impl std::error::Error for CloseError {}

impl Plan {
    pub(super) async fn close(&self, deadline: Instant) -> Result<(), CloseError> {
        let Budgets { http, workers } = self.budgets;
        let mut failures = Vec::new();
        stage(
            &mut failures,
            "stop ingress",
            &self.ingress,
            budget(deadline, http),
        )
        .await;
        let admission = budget(deadline, workers);
        stage(
            &mut failures,
            "stop webhook admission",
            &self.admission,
            admission,
        )
        .await;
        let loops_stopped = self
            .stop_maintenance(&mut failures, budget(deadline, workers))
            .await;
        let worker_budget = budget(deadline, workers);
        let drained = stage(&mut failures, "stop workers", &self.workers, worker_budget).await;
        if drained {
            self.close_resources(&mut failures, loops_stopped, budget(deadline, http))
                .await;
        }
        self.runtime.cancel();
        if failures.is_empty() {
            Ok(())
        } else {
            Err(CloseError { failures })
        }
    }

    async fn stop_maintenance(&self, failures: &mut Vec<CloseFailure>, deadline: Instant) -> bool {
        for background in self.profile.iter().chain(&self.loops) {
            background.cancel();
        }
        failures.extend(stop_loops(&self.profile, deadline).await);
        let stuck = stop_loops(&self.loops, deadline).await;
        let stopped = stuck.is_empty();
        failures.extend(stuck);
        stopped
    }

    async fn close_resources(
        &self,
        failures: &mut Vec<CloseFailure>,
        loops_stopped: bool,
        deadline: Instant,
    ) {
        if !loops_stopped && !loops_ended(&self.loops, deadline).await {
            return;
        }
        stage(
            failures,
            "close runtime resources",
            &self.resources,
            deadline,
        )
        .await;
    }
}

fn budget(deadline: Instant, timeout: Duration) -> Instant {
    if timeout.is_zero() {
        deadline
    } else {
        deadline.min(Instant::now() + timeout)
    }
}

async fn stage(
    failures: &mut Vec<CloseFailure>,
    label: &'static str,
    steps: &[Step],
    deadline: Instant,
) -> bool {
    let before = failures.len();
    for step in steps {
        if let Err(error) = step.run(deadline).await {
            failures.push(CloseFailure::Step {
                stage: label,
                step: step.name,
                error,
            });
        }
    }
    failures.len() == before
}

async fn loops_ended(loops: &[Arc<BackgroundLoop>], deadline: Instant) -> bool {
    for background in loops {
        if !background.ended(deadline).await {
            return false;
        }
    }
    true
}

async fn stop_loops(loops: &[Arc<BackgroundLoop>], deadline: Instant) -> Vec<CloseFailure> {
    let mut failures = Vec::new();
    for background in loops {
        if let Err(error) = background.stop(deadline).await {
            failures.push(CloseFailure::Loop(error));
        }
    }
    failures
}

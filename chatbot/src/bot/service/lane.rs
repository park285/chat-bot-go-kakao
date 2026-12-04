mod admission;
#[cfg(test)]
mod tests;

use std::fmt;
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};
use std::time::{Duration, SystemTime};

use tokio::sync::{OwnedSemaphorePermit, Semaphore, oneshot};
use tokio::task::JoinHandle;
use tokio::time::{Instant, sleep_until, timeout_at};
use tokio_util::sync::CancellationToken;
use tokio_util::task::TaskTracker;
use workercontract::{
    AdmissionResult, AttemptOutcome, Counters, DiscardReason, ExecutorSnapshot, ExecutorTracker,
    QueueSnapshot, QueueValues, WorkerTotals,
};

use crate::bot::types::{
    ChildJob, JobFuture, JobOutcome, JobRun, JobSettle, MessageContext, PaidWork,
};
use crate::inbox::{Outcome, Processing};
use admission::{Board, Ticket};

use super::command::CommandStage;
use super::scope::Attribution;

pub use admission::SettingsError;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct LaneSettings {
    pub workers: usize,
    pub queue_capacity: usize,
    pub cleanup_timeout: Duration,
    pub finalize_concurrency: usize,
    pub finalize_capacity: usize,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct CloseError {
    pub lane: &'static str,
}

impl fmt::Display for CloseError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(
            formatter,
            "stop {} pool: close deadline exceeded",
            self.lane
        )
    }
}

impl std::error::Error for CloseError {}

#[derive(Clone)]
pub struct Lane(Arc<Shared>);

struct Shared {
    name: &'static str,
    cleanup_timeout: Duration,
    workers: Arc<Semaphore>,
    finalizers: Arc<Semaphore>,
    board: Mutex<Board>,
    stop: CancellationToken,
    draining: CancellationToken,
    tasks: TaskTracker,
    executor: ExecutorTracker,
    totals: Counters,
}

enum Wait {
    Worker(OwnedSemaphorePermit),
    Stale,
    Shutdown,
}

struct Child {
    kind: &'static str,
    meta: MessageContext,
    paid_work: Option<PaidWork>,
    settle: JobSettle,
    settled: oneshot::Sender<Outcome>,
    recorder: CommandStage,
}

struct Attempt {
    ticket: Ticket,
    timeout: Duration,
    max_queue_age: Duration,
}

impl Lane {
    pub fn start(name: &'static str, settings: LaneSettings) -> Result<Self, SettingsError> {
        settings.validate()?;
        Ok(Self::build(name, settings))
    }

    fn build(name: &'static str, settings: LaneSettings) -> Self {
        let executor = ExecutorTracker::default();
        executor.start_workers(u64::try_from(settings.workers).unwrap_or(u64::MAX));
        let stop = CancellationToken::new();
        let draining = stop.child_token();
        Self(Arc::new(Shared {
            name,
            cleanup_timeout: settings.cleanup_timeout,
            workers: Arc::new(Semaphore::new(settings.workers)),
            finalizers: Arc::new(Semaphore::new(settings.finalize_concurrency)),
            board: Mutex::new(Board::new(settings)),
            stop,
            draining,
            tasks: TaskTracker::new(),
            executor,
            totals: Counters::default(),
        }))
    }

    pub fn submit(&self, processing: &Processing, meta: &MessageContext, job: ChildJob) -> bool {
        let (settled, child) = oneshot::channel();
        processing.defer(child);
        let shared = Arc::clone(&self.0);
        let admitted = self.0.board().admit(Instant::now());
        let ChildJob {
            kind,
            timeout,
            max_queue_age,
            paid_work,
            run,
            settle,
        } = job;
        let recorder = CommandStage::default();
        let run = attributed(run, recorder.clone());
        let child = Child {
            kind,
            meta: meta.clone(),
            paid_work,
            settle,
            settled,
            recorder,
        };
        match admitted {
            Ok(ticket) => {
                shared.totals.record_admission(AdmissionResult::Accepted);
                let attempt = Attempt {
                    ticket,
                    timeout,
                    max_queue_age,
                };
                self.0.tasks.spawn(shared.execute(attempt, run, child));
                true
            }
            Err(refusal) => {
                tracing::warn!(
                    kind,
                    lane = self.0.name,
                    reason = refusal.as_str(),
                    "managed_worker_job_rejected"
                );
                shared.totals.record_admission(AdmissionResult::Rejected);
                self.0
                    .tasks
                    .spawn(async move { shared.finalize(child, JobOutcome::Rejected).await });
                false
            }
        }
    }

    pub fn disabled(name: &'static str, cleanup_timeout: Duration) -> Self {
        let settings = LaneSettings {
            workers: 1,
            queue_capacity: 1,
            cleanup_timeout: cleanup_timeout.max(Duration::from_secs(1)),
            finalize_concurrency: 1,
            finalize_capacity: 1,
        };
        let lane = Self::build(name, settings);
        lane.shut();
        lane
    }

    pub fn quiesce(&self) {
        self.0.draining.cancel();
    }

    pub fn shut(&self) {
        self.0.board().close();
        self.0.stop.cancel();
        self.0.tasks.close();
    }

    pub async fn drained(&self, deadline: Instant) -> Result<(), CloseError> {
        timeout_at(deadline, self.0.tasks.wait())
            .await
            .map_err(|_| CloseError { lane: self.0.name })
    }

    pub async fn close(&self, deadline: Instant) -> Result<(), CloseError> {
        self.shut();
        self.drained(deadline).await
    }

    pub fn executor_snapshot(&self) -> ExecutorSnapshot {
        self.0.executor.snapshot(std::time::Instant::now())
    }

    pub fn queue_snapshot(&self) -> QueueSnapshot {
        let (depth, oldest_queued_age) = self.0.board().queue_values(Instant::now());
        let values = QueueValues {
            depth: u64::try_from(depth).unwrap_or(u64::MAX),
            oldest_queued_age,
        };
        QueueSnapshot::current(values, SystemTime::now())
    }

    pub fn totals(&self) -> WorkerTotals {
        self.0.totals.snapshot()
    }

    pub fn name(&self) -> &'static str {
        self.0.name
    }
}

impl Shared {
    fn board(&self) -> MutexGuard<'_, Board> {
        self.board.lock().unwrap_or_else(PoisonError::into_inner)
    }

    async fn execute(self: Arc<Self>, attempt: Attempt, run: JobRun, child: Child) {
        let outcome = self.attempt(&attempt, child.meta.clone(), run).await;
        self.board().leave_queue(attempt.ticket);
        self.finalize(child, outcome).await;
        self.board().release_reservation();
    }

    async fn attempt(&self, attempt: &Attempt, meta: MessageContext, run: JobRun) -> JobOutcome {
        let expiry = (!attempt.max_queue_age.is_zero())
            .then(|| attempt.ticket.enqueued_at + attempt.max_queue_age);
        let permit = match self.wait_for_worker(expiry).await {
            Wait::Worker(permit) => permit,
            Wait::Stale => return self.discard(DiscardReason::Stale),
            Wait::Shutdown => return self.discard(DiscardReason::Shutdown),
        };
        if self.draining.is_cancelled() {
            return self.discard(DiscardReason::Shutdown);
        }
        if expiry.is_some_and(|expiry| Instant::now() >= expiry) {
            return self.discard(DiscardReason::Stale);
        }
        self.board().leave_queue(attempt.ticket);
        let id = self.executor.begin_attempt(std::time::Instant::now());
        let deadline = (!attempt.timeout.is_zero()).then(|| Instant::now() + attempt.timeout);
        let outcome = self.run(spawn_run(run, meta), deadline).await;
        self.executor.end_attempt(id);
        self.totals.record_attempt(attempt_outcome(outcome));
        drop(permit);
        outcome
    }

    async fn wait_for_worker(&self, expiry: Option<Instant>) -> Wait {
        let workers = Arc::clone(&self.workers);
        tokio::select! {
            biased;
            () = self.draining.cancelled() => Wait::Shutdown,
            permit = workers.acquire_owned() => permit.map_or(Wait::Shutdown, Wait::Worker),
            () = sleep_until_some(expiry) => Wait::Stale,
        }
    }

    fn discard(&self, reason: DiscardReason) -> JobOutcome {
        self.totals.record_discard(reason);
        match reason {
            DiscardReason::Stale => JobOutcome::Stale,
            DiscardReason::Shutdown => JobOutcome::Shutdown,
        }
    }

    async fn run(&self, mut handle: JoinHandle<()>, deadline: Option<Instant>) -> JobOutcome {
        let outcome = tokio::select! {
            biased;
            joined = &mut handle => return joined_outcome(self.name, joined.err()),
            () = self.stop.cancelled() => JobOutcome::Shutdown,
            () = sleep_until_some(deadline) => JobOutcome::Timeout,
        };
        handle.abort();
        drop(handle.await);
        outcome
    }

    async fn finalize(&self, child: Child, outcome: JobOutcome) {
        let Child {
            kind,
            meta,
            paid_work,
            settle,
            settled,
            recorder,
        } = child;
        let settling = Box::pin(Attribution::Job(recorder.clone()).scope(settle(meta, outcome)));
        let reported = self
            .settle(kind, settling, outcome)
            .await
            .combine(recorder.reported());
        drop(paid_work);
        settled.send(reported).ok();
    }

    async fn settle(
        &self,
        kind: &'static str,
        settle: JobFuture<Outcome>,
        outcome: JobOutcome,
    ) -> Outcome {
        let permit = Arc::clone(&self.finalizers).acquire_owned().await.ok();
        let deadline = Instant::now() + self.cleanup_timeout;
        let mut handle = tokio::spawn(settle);
        match timeout_at(deadline, &mut handle).await {
            Ok(Ok(settled)) => settled,
            Ok(Err(error)) => {
                tracing::error!(kind, outcome = outcome.as_str(), panic = %crate::inbox::panic_message(error.into_panic()), "managed_worker_finalize_panicked");
                Outcome::Unknown
            }
            Err(_) => {
                tracing::warn!(
                    kind,
                    outcome = outcome.as_str(),
                    "managed_worker_finalize_timed_out"
                );
                self.tasks.spawn(finish_late(kind, outcome, handle, permit));
                Outcome::Unknown
            }
        }
    }
}

async fn finish_late(
    kind: &'static str,
    outcome: JobOutcome,
    handle: JoinHandle<Outcome>,
    permit: Option<OwnedSemaphorePermit>,
) {
    if handle.await.is_ok() {
        tracing::warn!(
            kind,
            outcome = outcome.as_str(),
            "managed_worker_finalize_completed_late"
        );
    }
    drop(permit);
}

fn attributed(run: JobRun, recorder: CommandStage) -> JobRun {
    Box::new(move |meta| Box::pin(Attribution::Job(recorder).scope(run(meta))))
}

fn spawn_run(run: JobRun, meta: MessageContext) -> JoinHandle<()> {
    tokio::spawn(async move { run(meta).await })
}

async fn sleep_until_some(deadline: Option<Instant>) {
    match deadline {
        Some(deadline) => sleep_until(deadline).await,
        None => std::future::pending().await,
    }
}

fn joined_outcome(lane: &str, error: Option<tokio::task::JoinError>) -> JobOutcome {
    match error {
        None => JobOutcome::Success,
        Some(error) if error.is_panic() => {
            tracing::error!(lane, panic = %crate::inbox::panic_message(error.into_panic()), "managed_worker_job_panicked");
            JobOutcome::Panic
        }
        Some(_) => JobOutcome::Canceled,
    }
}

const fn attempt_outcome(outcome: JobOutcome) -> AttemptOutcome {
    match outcome {
        JobOutcome::Success => AttemptOutcome::Success,
        JobOutcome::Timeout => AttemptOutcome::Timeout,
        JobOutcome::Panic => AttemptOutcome::Panic,
        JobOutcome::Shutdown | JobOutcome::Canceled => AttemptOutcome::Canceled,
        JobOutcome::Rejected | JobOutcome::Stale => AttemptOutcome::OutcomeUnknown,
    }
}

use std::sync::Arc;
use std::sync::atomic::{AtomicUsize, Ordering};
use std::time::Duration;

use tokio::sync::{Notify, mpsc};
use tokio::time::{Instant, timeout};
use tokio_util::sync::CancellationToken;

use super::{Lane, LaneSettings, SettingsError};
use crate::bot::service::scope::Attribution;
use crate::bot::types::{ChildJob, JobOutcome, JobRun, MessageContext};
use crate::inbox::{Outcome, Processing};

const SECOND: Duration = Duration::from_secs(1);

fn settings(workers: usize, queue_capacity: usize) -> LaneSettings {
    LaneSettings {
        workers,
        queue_capacity,
        cleanup_timeout: SECOND,
        finalize_concurrency: 4,
        finalize_capacity: 4096,
    }
}

type Settled = mpsc::UnboundedSender<(JobOutcome, Outcome)>;

fn job(run: JobRun, settled: &Settled, timeout: Duration) -> ChildJob {
    let settled = settled.clone();
    ChildJob {
        kind: "test",
        timeout,
        max_queue_age: Duration::ZERO,
        paid_work: None,
        run,
        settle: Box::new(move |_, outcome| {
            Box::pin(async move {
                let reported =
                    Attribution::stage().map_or(Outcome::Unknown, |stage| stage.reported());
                settled.send((outcome, reported)).ok();
                outcome.into()
            })
        }),
    }
}

fn instant() -> JobRun {
    Box::new(|_| Box::pin(async {}))
}

fn blocked(gate: &Arc<Notify>) -> JobRun {
    let gate = Arc::clone(gate);
    Box::new(move |_| Box::pin(async move { gate.notified().await }))
}

fn entered(entered: &Arc<Notify>, gate: &Arc<Notify>) -> JobRun {
    let (entered, gate) = (Arc::clone(entered), Arc::clone(gate));
    Box::new(move |_| {
        Box::pin(async move {
            entered.notify_one();
            gate.notified().await;
        })
    })
}

fn counted(started: &Arc<AtomicUsize>) -> JobRun {
    let started = Arc::clone(started);
    Box::new(move |_| {
        Box::pin(async move {
            started.fetch_add(1, Ordering::SeqCst);
        })
    })
}

fn lane(workers: usize, queue_capacity: usize) -> Lane {
    Lane::start("test", settings(workers, queue_capacity)).unwrap_or_else(|error| panic!("{error}"))
}

#[tokio::test]
async fn successful_job_settles_once_with_its_reports() {
    let lane = lane(1, 4);
    let (tx, mut rx) = mpsc::unbounded_channel();
    let run: JobRun = Box::new(|_| Box::pin(async { Attribution::report(Outcome::Permanent) }));
    assert!(
        lane.submit(
            &Processing::default(),
            &MessageContext::default(),
            job(run, &tx, SECOND)
        )
        .await
    );
    assert_eq!(
        rx.recv().await,
        Some((JobOutcome::Success, Outcome::Permanent))
    );
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
    assert!(rx.try_recv().is_err());
}

#[tokio::test]
async fn closed_lane_rejects_and_still_settles_once() {
    let lane = lane(1, 4);
    lane.shut();
    let (tx, mut rx) = mpsc::unbounded_channel();
    assert!(
        !lane
            .submit(
                &Processing::default(),
                &MessageContext::default(),
                job(instant(), &tx, SECOND)
            )
            .await
    );
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Rejected)
    );
    assert_eq!(lane.drained(Instant::now() + SECOND).await, Ok(()));
    assert!(rx.try_recv().is_err());
}

#[tokio::test(start_paused = true)]
async fn queued_job_past_its_age_goes_stale() {
    let lane = lane(1, 4);
    let gate = Arc::new(Notify::new());
    let (tx, mut rx) = mpsc::unbounded_channel();
    let processing = Processing::default();
    assert!(
        lane.submit(
            &processing,
            &MessageContext::default(),
            job(blocked(&gate), &tx, Duration::from_secs(60))
        )
        .await
    );
    let mut aged = job(instant(), &tx, SECOND);
    aged.max_queue_age = Duration::from_millis(50);
    assert!(
        lane.submit(&processing, &MessageContext::default(), aged)
            .await
    );
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Stale)
    );
    gate.notify_one();
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Success)
    );
}

#[tokio::test(start_paused = true)]
async fn job_past_its_timeout_is_dropped_and_settles_timeout() {
    let lane = lane(1, 4);
    let gate = Arc::new(Notify::new());
    let (tx, mut rx) = mpsc::unbounded_channel();
    assert!(
        lane.submit(
            &Processing::default(),
            &MessageContext::default(),
            job(blocked(&gate), &tx, SECOND)
        )
        .await
    );
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Timeout)
    );
    assert_eq!(lane.totals().attempts.timeout, 1);
}

#[tokio::test]
async fn panicking_job_settles_panic() {
    let lane = lane(1, 4);
    let (tx, mut rx) = mpsc::unbounded_channel();
    let run: JobRun = Box::new(|_| Box::pin(async { panic!("job exploded") }));
    assert!(
        lane.submit(
            &Processing::default(),
            &MessageContext::default(),
            job(run, &tx, SECOND)
        )
        .await
    );
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Panic)
    );
}

#[tokio::test]
async fn close_cancels_running_job_with_shutdown() {
    let lane = lane(1, 4);
    let gate = Arc::new(Notify::new());
    let started = Arc::new(Notify::new());
    let (tx, mut rx) = mpsc::unbounded_channel();
    let signal = Arc::clone(&started);
    let waiting = Arc::clone(&gate);
    let run: JobRun = Box::new(move |_| {
        Box::pin(async move {
            signal.notify_one();
            waiting.notified().await;
        })
    });
    assert!(
        lane.submit(
            &Processing::default(),
            &MessageContext::default(),
            job(run, &tx, Duration::ZERO)
        )
        .await
    );
    started.notified().await;
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Shutdown)
    );
}

#[tokio::test(start_paused = true)]
async fn hanging_settle_is_abandoned_at_the_cleanup_deadline() {
    let lane = lane(1, 4);
    let settles = Arc::new(AtomicUsize::new(0));
    let counted = Arc::clone(&settles);
    let child = ChildJob {
        kind: "test",
        timeout: SECOND,
        max_queue_age: Duration::ZERO,
        paid_work: None,
        run: instant(),
        settle: Box::new(move |_, _| {
            Box::pin(async move {
                counted.fetch_add(1, Ordering::SeqCst);
                std::future::pending::<Outcome>().await
            })
        }),
    };
    assert!(
        lane.submit(&Processing::default(), &MessageContext::default(), child)
            .await
    );
    let closed = lane.close(Instant::now() + Duration::from_secs(5)).await;
    assert_eq!(closed.map_err(|error| error.lane), Err("test"));
    assert_eq!(settles.load(Ordering::SeqCst), 1);
}

#[tokio::test]
async fn admission_is_bounded_and_every_job_settles_once() {
    let lane = lane(2, 16);
    let gate = Arc::new(Notify::new());
    let (tx, mut rx) = mpsc::unbounded_channel();
    let (processing, meta) = (Processing::default(), MessageContext::default());
    let started = Instant::now();
    let mut accepted = 0;
    for _ in 0..1000 {
        let submitted = lane.submit(&processing, &meta, job(blocked(&gate), &tx, Duration::ZERO));
        if submitted.await {
            accepted += 1;
        }
    }
    assert!(accepted <= 18, "accepted {accepted}");
    let mut rejected = 0;
    while rejected < 1000 - accepted {
        if let Some((JobOutcome::Rejected, _)) = rx.recv().await {
            rejected += 1;
        }
    }
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
    let shutdown = std::iter::from_fn(|| rx.try_recv().ok()).count();
    assert_eq!(shutdown, accepted);
    assert!(started.elapsed() < Duration::from_secs(10));
}

#[test]
fn invalid_settings_are_refused_with_the_pool_messages() {
    let cases = [
        (
            LaneSettings {
                workers: 0,
                ..settings(1, 1)
            },
            "managed worker pool: workers must be in 1..4096",
        ),
        (
            LaneSettings {
                queue_capacity: 0,
                ..settings(1, 1)
            },
            "managed worker pool: queue size must be in 1..1048576",
        ),
        (
            LaneSettings {
                cleanup_timeout: Duration::ZERO,
                ..settings(1, 1)
            },
            "managed worker pool: finalize timeout must be positive",
        ),
        (
            LaneSettings {
                finalize_concurrency: 0,
                ..settings(1, 1)
            },
            "managed worker pool: finalize concurrency must be in 1..4096",
        ),
        (
            LaneSettings {
                finalize_capacity: 2,
                ..settings(1, 1)
            },
            "managed worker pool: finalize queue size must be in finalize concurrency..1048576",
        ),
    ];
    for (settings, message) in cases {
        let refused = settings
            .validate()
            .err()
            .map(|error: SettingsError| error.to_string());
        assert_eq!(refused.as_deref(), Some(message));
    }
}

#[tokio::test]
async fn quiesced_lane_finishes_running_jobs_and_starts_no_others() {
    let lane = lane(1, 4);
    let (running, gate) = (Arc::new(Notify::new()), Arc::new(Notify::new()));
    let started = Arc::new(AtomicUsize::new(0));
    let (tx, mut rx) = mpsc::unbounded_channel();
    let (processing, meta) = (Processing::default(), MessageContext::default());
    let long = Duration::from_secs(60);
    assert!(
        lane.submit(&processing, &meta, job(entered(&running, &gate), &tx, long))
            .await
    );
    running.notified().await;
    assert!(
        lane.submit(&processing, &meta, job(counted(&started), &tx, SECOND))
            .await
    );
    lane.quiesce();
    assert!(
        lane.submit(&processing, &meta, job(counted(&started), &tx, SECOND))
            .await
    );
    for _ in 0..2 {
        assert_eq!(
            rx.recv().await.map(|(outcome, _)| outcome),
            Some(JobOutcome::Shutdown)
        );
    }
    gate.notify_one();
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Success)
    );
    assert_eq!(started.load(Ordering::SeqCst), 0);
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
}

fn stalled(release: &CancellationToken, settled: &Settled) -> ChildJob {
    let (release, settled) = (release.clone(), settled.clone());
    ChildJob {
        kind: "test",
        timeout: SECOND,
        max_queue_age: Duration::ZERO,
        paid_work: None,
        run: instant(),
        settle: Box::new(move |_, outcome| {
            Box::pin(async move {
                release.cancelled().await;
                settled.send((outcome, Outcome::Unknown)).ok();
                outcome.into()
            })
        }),
    }
}

const LONG: Duration = Duration::from_secs(60);

async fn saturated(settled: &Settled) -> Lane {
    let settings = LaneSettings {
        cleanup_timeout: LONG,
        finalize_concurrency: 1,
        finalize_capacity: 3,
        ..settings(1, 1)
    };
    let lane = Lane::start("test", settings).unwrap_or_else(|error| panic!("{error}"));
    let (running, gate) = (Arc::new(Notify::new()), Arc::new(Notify::new()));
    let (processing, meta) = (Processing::default(), MessageContext::default());
    assert!(
        lane.submit(
            &processing,
            &meta,
            job(entered(&running, &gate), settled, LONG)
        )
        .await
    );
    running.notified().await;
    assert!(
        lane.submit(&processing, &meta, job(blocked(&gate), settled, LONG))
            .await
    );
    lane
}

#[tokio::test(start_paused = true)]
async fn refusals_past_the_finalizer_reservations_settle_before_submit_returns() {
    let release = CancellationToken::new();
    let (tx, mut rx) = mpsc::unbounded_channel();
    let lane = saturated(&tx).await;
    let (processing, meta) = (Processing::default(), MessageContext::default());
    let queue_full = lane.submit(&processing, &meta, stalled(&release, &tx));
    assert_eq!(timeout(SECOND, queue_full).await, Ok(false));
    tokio::time::sleep(Duration::from_millis(1)).await;
    let settled_without_a_permit = lane.submit(&processing, &meta, job(instant(), &tx, LONG));
    assert_eq!(timeout(SECOND, settled_without_a_permit).await, Ok(false));
    assert_eq!(
        rx.try_recv().map(|(outcome, _)| outcome),
        Ok(JobOutcome::Rejected)
    );
    let over_capacity = lane.submit(&processing, &meta, stalled(&release, &tx));
    tokio::pin!(over_capacity);
    assert!(timeout(SECOND, &mut over_capacity).await.is_err());
    release.cancel();
    assert!(!over_capacity.await);
    for _ in 0..2 {
        assert_eq!(
            rx.recv().await.map(|(outcome, _)| outcome),
            Some(JobOutcome::Rejected)
        );
    }
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
}

#[tokio::test(start_paused = true)]
async fn settled_queue_full_refusals_return_their_finalizer_reservation() {
    let release = CancellationToken::new();
    let (tx, mut rx) = mpsc::unbounded_channel();
    let lane = saturated(&tx).await;
    let (processing, meta) = (Processing::default(), MessageContext::default());
    assert!(
        !lane
            .submit(&processing, &meta, job(instant(), &tx, LONG))
            .await
    );
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Rejected)
    );
    tokio::time::sleep(Duration::from_millis(1)).await;
    let queue_full = lane.submit(&processing, &meta, stalled(&release, &tx));
    assert_eq!(timeout(SECOND, queue_full).await, Ok(false));
    release.cancel();
    assert_eq!(
        rx.recv().await.map(|(outcome, _)| outcome),
        Some(JobOutcome::Rejected)
    );
    assert_eq!(lane.close(Instant::now() + SECOND).await, Ok(()));
}

#[tokio::test(start_paused = true)]
async fn a_refused_settle_finishes_after_the_submitting_handler_is_aborted() {
    let lane = Lane::start(
        "test",
        LaneSettings {
            cleanup_timeout: LONG,
            ..settings(1, 4)
        },
    )
    .unwrap_or_else(|error| panic!("{error}"));
    lane.shut();
    let release = CancellationToken::new();
    let (tx, mut rx) = mpsc::unbounded_channel();
    let processing = Processing::default();
    let (submitter, registered, job) = (lane.clone(), processing.clone(), stalled(&release, &tx));
    let submitting = tokio::spawn(async move {
        submitter
            .submit(&registered, &MessageContext::default(), job)
            .await
    });
    tokio::time::sleep(Duration::from_millis(1)).await;
    submitting.abort();
    assert!(submitting.await.is_err_and(|error| error.is_cancelled()));
    release.cancel();
    assert_eq!(
        timeout(SECOND, rx.recv())
            .await
            .map(|settled| settled.map(|(outcome, _)| outcome)),
        Ok(Some(JobOutcome::Rejected))
    );
    assert_eq!(
        timeout(SECOND, processing.settled()).await,
        Ok(Outcome::Rejected)
    );
    assert_eq!(lane.drained(Instant::now() + SECOND).await, Ok(()));
}

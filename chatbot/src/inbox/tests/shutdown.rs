use std::time::Duration;

use iris_client::webhook::MessageAdmitter;
use tokio::sync::mpsc;
use tokio::time::Instant;
use tokio_util::bytes::Bytes;
use workercontract::{AttemptTotals, DiscardTotals};

use super::{Fixture, Handler, Job, Row, body, gated, message, next, settings};
use crate::inbox::{Dispatcher, Outcome, Processing, Settings};

struct Dropped(mpsc::UnboundedSender<()>);

impl Drop for Dropped {
    fn drop(&mut self) {
        self.0.send(()).ok();
    }
}

struct ReportOnDrop(Processing);

impl Drop for ReportOnDrop {
    fn drop(&mut self) {
        self.0.report(Outcome::Unknown);
    }
}

fn hanging() -> (
    impl Dispatcher,
    mpsc::UnboundedReceiver<()>,
    mpsc::UnboundedReceiver<()>,
) {
    let (started, starts) = mpsc::unbounded_channel();
    let (dropped, drops) = mpsc::unbounded_channel();
    let handler = Handler(move |_: Job| {
        let started = started.clone();
        let guard = Dropped(dropped.clone());
        async move {
            let _guard = guard;
            started.send(()).ok();
            std::future::pending::<()>().await;
        }
    });
    (handler, starts, drops)
}

fn short_jobs() -> Settings {
    Settings {
        job_timeout: Duration::from_millis(100),
        ..settings()
    }
}

#[tokio::test]
async fn timeout_aborts_a_silent_handler_and_retries() {
    let fixture = Fixture::open().await;
    fixture.admit("slow", "slow").await;
    let (handler, mut starts, mut drops) = hanging();
    let running = fixture.start(handler, short_jobs());
    next(&mut starts).await;
    next(&mut drops).await;
    fixture.settled("slow", &Row::pending(1, "timeout")).await;
    running.close().await;
    let attempts = running.inbox.totals().attempts;
    assert_eq!(
        attempts,
        AttemptTotals {
            timeout: 1,
            ..AttemptTotals::default()
        }
    );
    fixture.close().await;
}

#[tokio::test]
async fn timeout_lets_a_handler_finish_its_work_within_the_cleanup_grace() {
    let fixture = Fixture::open().await;
    fixture.admit("late", "late").await;
    let handler = Handler(|_: Job| async {
        tokio::time::sleep(Duration::from_millis(400)).await;
    });
    let running = fixture.start(handler, short_jobs());
    fixture.settled("late", &Row::completed()).await;
    running.close().await;
    assert_eq!(
        running.inbox.totals().attempts,
        AttemptTotals {
            success: 1,
            ..AttemptTotals::default()
        }
    );
    fixture.close().await;
}

#[tokio::test]
async fn shutdown_lets_a_running_handler_finish_its_work() {
    let fixture = Fixture::open().await;
    fixture.admit("busy", "busy").await;
    let (handler, mut starts) = gated();
    let running = fixture.start(handler, settings());
    let (_job, release) = next(&mut starts).await;
    let inbox = running.inbox.clone();
    let closing = tokio::spawn(async move { inbox.close(Instant::now() + super::PATIENCE).await });
    let shared = std::sync::Arc::clone(&running.inbox.shared);
    super::wait_until("shutdown", || shared.jobs.is_cancelled()).await;
    tokio::time::sleep(Duration::from_millis(50)).await;
    release.send(()).ok();
    closing.await.expect("close task").expect("close inbox");
    running.close().await;
    assert_eq!(fixture.row("busy").await, Row::completed());
    fixture.close().await;
}

#[tokio::test]
async fn drop_guard_reporting_unknown_dead_letters_the_aborted_attempt() {
    let fixture = Fixture::open().await;
    fixture.admit("guarded", "guarded").await;
    let handler = Handler(|job: Job| async move {
        let _guard = ReportOnDrop(job.processing.clone());
        std::future::pending::<()>().await;
    });
    let running = fixture.start(handler, short_jobs());
    fixture
        .settled("guarded", &Row::dead("outcome_unknown"))
        .await;
    running.close().await;
    assert_eq!(running.inbox.totals().attempts.outcome_unknown, 1);
    fixture.close().await;
}

#[tokio::test]
async fn parent_cancellation_stops_loops_and_admission_but_not_running_handlers() {
    let fixture = Fixture::open().await;
    fixture.admit("cancel", "cancel").await;
    let (handler, mut starts, mut drops) = hanging();
    let running = fixture.start(handler, settings());
    next(&mut starts).await;
    running.parent.cancel();
    let request = body("after", "after");
    let rejected = running
        .inbox
        .admit_message(&message(&request), &Bytes::from(request.clone()))
        .await
        .expect_err("stopped admission");
    assert_eq!(
        rejected.to_string(),
        "durable webhook admission stopped: context canceled"
    );
    let shared = std::sync::Arc::clone(&running.inbox.shared);
    super::wait_until("loops stopped", || shared.tasks.len() == 1).await;
    fixture.admit("later", "later").await;
    tokio::time::sleep(Duration::from_millis(50)).await;
    assert!(
        drops.try_recv().is_err(),
        "parent cancellation aborted a running handler"
    );
    assert_eq!(fixture.row("cancel").await.status, "processing");
    assert_eq!(fixture.row("later").await, Row::pending(0, ""));
    running.close().await;
    next(&mut drops).await;
    assert_eq!(fixture.row("cancel").await, Row::pending(1, "shutdown"));
    assert_eq!(running.inbox.failure(), None);
    assert_eq!(running.inbox.totals().admissions.rejected, 1);
    fixture.close().await;
}

#[tokio::test]
async fn close_deadline_still_cancels_running_jobs() {
    let fixture = Fixture::open().await;
    fixture.admit("closing", "closing").await;
    let (handler, mut starts, mut drops) = hanging();
    let running = fixture.start(handler, settings());
    next(&mut starts).await;
    let held = fixture.hold_writer().await;
    let error = running
        .inbox
        .close(Instant::now() + Duration::from_millis(20))
        .await
        .expect_err("close cannot finish while the writer is held");
    assert!(error.pending() > 0, "{error}");
    tokio::time::timeout(Duration::from_millis(100), drops.recv())
        .await
        .expect("running job was not canceled at the close deadline");
    held.release().await;
    running.close().await;
    assert_eq!(fixture.row("closing").await, Row::pending(1, "shutdown"));
    fixture.close().await;
}

#[tokio::test]
async fn shutdown_releases_queued_items_without_consuming_attempts() {
    let fixture = Fixture::open().await;
    fixture.admit("running", "running").await;
    fixture.admit("queued", "queued").await;
    let (handler, mut starts) = gated();
    let running = fixture.start(handler, settings());
    let (_job, _release) = next(&mut starts).await;
    let inbox = running.inbox.clone();
    super::wait_until("queued item", || {
        inbox.diagnostics().local_buffered_depth == 1
    })
    .await;
    running.close().await;
    assert_eq!(fixture.row("running").await, Row::pending(1, "shutdown"));
    assert_eq!(fixture.row("queued").await, Row::pending(0, ""));
    let totals = running.inbox.totals();
    assert_eq!(
        totals.discarded,
        DiscardTotals {
            stale: 0,
            shutdown: 2
        }
    );
    assert_eq!(totals.attempts, AttemptTotals::default());
    assert_eq!(super::settlements(&running.inbox.diagnostics()), 2);
    fixture.close().await;
}

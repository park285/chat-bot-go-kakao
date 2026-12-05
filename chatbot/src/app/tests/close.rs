use std::sync::{Arc, Mutex, PoisonError};
use std::time::Duration;

use tokio::sync::Notify;
use tokio::time::Instant;
use tokio_util::sync::CancellationToken;

use super::super::background::BackgroundLoop;
use super::super::close::{Budgets, Plan, Step, StepFuture};

type Journal = Arc<Mutex<Vec<&'static str>>>;

fn entries(journal: &Journal) -> Vec<&'static str> {
    journal
        .lock()
        .unwrap_or_else(PoisonError::into_inner)
        .clone()
}

fn recording(journal: &Journal, name: &'static str) -> Step {
    let journal = Arc::clone(journal);
    Step::new(name, move |_| {
        journal
            .lock()
            .unwrap_or_else(PoisonError::into_inner)
            .push(name);
        Box::pin(async { Ok(()) }) as StepFuture
    })
}

fn blocking(journal: &Journal, name: &'static str, release: &Arc<Notify>) -> Step {
    let (journal, release) = (Arc::clone(journal), Arc::clone(release));
    Step::new(name, move |deadline| {
        let (journal, release) = (Arc::clone(&journal), Arc::clone(&release));
        Box::pin(async move {
            tokio::time::timeout_at(deadline, release.notified())
                .await
                .map_err(|_| "close blocked: deadline exceeded".to_owned())?;
            journal
                .lock()
                .unwrap_or_else(PoisonError::into_inner)
                .push(name);
            Ok(())
        })
    })
}

fn plan(journal: &Journal, workers: Vec<Step>, loops: Vec<Arc<BackgroundLoop>>) -> Plan {
    Plan {
        ingress: vec![recording(journal, "h3 ingress")],
        admission: vec![recording(journal, "webhook admission")],
        profile: Vec::new(),
        loops,
        workers,
        resources: vec![
            recording(journal, "iris client"),
            recording(journal, "state database"),
        ],
        budgets: Budgets {
            http: Duration::from_millis(20),
            workers: Duration::from_millis(20),
        },
        runtime: CancellationToken::new(),
    }
}

fn far() -> Instant {
    Instant::now() + Duration::from_secs(5)
}

#[tokio::test]
async fn close_runs_stages_in_order_and_cancels_runtime_work() {
    let journal = Journal::default();
    let plan = plan(
        &journal,
        vec![
            recording(&journal, "webhook inbox"),
            recording(&journal, "analytics writer"),
        ],
        Vec::new(),
    );
    plan.close(far()).await.expect("close");
    assert_eq!(
        entries(&journal),
        [
            "h3 ingress",
            "webhook admission",
            "webhook inbox",
            "analytics writer",
            "iris client",
            "state database"
        ]
    );
    assert!(plan.runtime.is_cancelled());
    plan.close(far()).await.expect("second close");
    assert_eq!(entries(&journal).len(), 6);
}

#[tokio::test]
async fn close_retains_shared_resources_while_a_loop_keeps_running() {
    let journal = Journal::default();
    let release = Arc::new(Notify::new());
    let parent = CancellationToken::new();
    let stubborn = Arc::clone(&release);
    let background = BackgroundLoop::start(&parent, "state_expiry", |_cancel| async move {
        stubborn.notified().await;
    });
    let plan = plan(&journal, Vec::new(), vec![Arc::new(background)]);
    let error = plan.close(far()).await.expect_err("loop deadline");
    assert_eq!(
        error
            .failures()
            .iter()
            .map(ToString::to_string)
            .collect::<Vec<_>>(),
        ["stop state_expiry: deadline exceeded"]
    );
    assert!(!entries(&journal).contains(&"state database"));
    release.notify_one();
    plan.close(far()).await.expect("retry closes resources");
    assert!(entries(&journal).ends_with(&["iris client", "state database"]));
}

#[tokio::test]
async fn close_retains_worker_dependencies_until_workers_drain() {
    let journal = Journal::default();
    let release = Arc::new(Notify::new());
    let workers = vec![blocking(&journal, "bot", &release)];
    let plan = plan(&journal, workers, Vec::new());
    let error = plan.close(far()).await.expect_err("worker drain deadline");
    assert!(
        error
            .to_string()
            .contains("stop workers: close bot: close blocked"),
        "{error}"
    );
    assert!(!entries(&journal).contains(&"iris client"));
    release.notify_one();
    plan.close(far()).await.expect("retry drains");
    assert!(entries(&journal).ends_with(&["bot", "iris client", "state database"]));
}

#[tokio::test]
async fn background_loop_stop_reports_its_name_and_survives_panics() {
    let parent = CancellationToken::new();
    let panicking = BackgroundLoop::start(&parent, "ready_cache_warmer", |_cancel| async {
        panic!("warm failed");
    });
    panicking
        .stop(far())
        .await
        .expect("panicked loop is stopped");
    let cooperative = BackgroundLoop::start(&parent, "analytics_prune_loop", |cancel| async move {
        cancel.cancelled().await;
    });
    parent.cancel();
    cooperative.stop(far()).await.expect("cancelled loop stops");
}

#[tokio::test]
async fn background_loop_timeout_aborts_the_stuck_loop() {
    let parent = CancellationToken::new();
    let dropped = CancellationToken::new();
    let guard = dropped.clone().drop_guard();
    let stuck = BackgroundLoop::start(&parent, "state_expiry", |_cancel| async move {
        let _guard = guard;
        std::future::pending::<()>().await;
    });
    stuck
        .stop(Instant::now())
        .await
        .expect_err("deadline passed");
    tokio::time::timeout(Duration::from_secs(1), dropped.cancelled())
        .await
        .expect("stuck loop is aborted");
    stuck.stop(far()).await.expect("aborted loop is reaped");
}

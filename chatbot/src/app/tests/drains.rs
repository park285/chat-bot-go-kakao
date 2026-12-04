use std::sync::{Arc, Mutex, PoisonError};
use std::time::SystemTime;

use workercontract::{
    ExecutorSnapshot, QueueBackend, QueueScope, QueueSnapshot, QueueValues, Registration, Totals,
    WorkerTotals,
};

use super::super::{App, Drain, ProbeError};
use super::cert;
use super::support::{Clients, Dispatched, Harness, parts, settings};
use crate::inbox::WORKER_KIND;
use crate::tests::support::TempState;

type Journal = Arc<Mutex<Vec<&'static str>>>;

fn drain(journal: &Journal, name: &'static str, fails: bool) -> Drain {
    let journal = Arc::clone(journal);
    Drain::new(name, move |_deadline| {
        journal
            .lock()
            .unwrap_or_else(PoisonError::into_inner)
            .push(name);
        std::future::ready(if fails {
            Err(ProbeError::from("pool refused to stop"))
        } else {
            Ok(())
        })
    })
}

#[tokio::test]
async fn assembly_drains_run_in_order_and_failures_surface_on_close() {
    let journal: Journal = Arc::default();
    let drains = vec![
        drain(&journal, "bot", true),
        drain(&journal, "session compaction", false),
    ];
    let harness = Harness::start_with(|_| {}, |parts| parts.drains = drains).await;
    let app = &harness.app;
    let error = app
        .close(app.close_deadline())
        .await
        .expect_err("failing drain reported");
    assert!(
        error.to_string().contains("pool refused to stop"),
        "{error}"
    );
    assert_eq!(
        *journal.lock().unwrap_or_else(PoisonError::into_inner),
        ["bot", "session compaction"]
    );
}

#[tokio::test]
async fn failed_start_still_closes_every_assembly_drain() {
    let journal: Journal = Arc::default();
    let directory = tempfile::tempdir().expect("temporary directory");
    let identity = cert::localhost(directory.path());
    let state = TempState::open().await;
    let dispatched = Arc::new(Dispatched::default());
    let mut parts = parts(
        &state.db,
        &dispatched,
        &Clients::default(),
        directory.path(),
    );
    parts
        .registry
        .register(Registration {
            worker_id: WORKER_KIND.to_owned(),
            queue_backend: QueueBackend::Memory,
            queue_scope: QueueScope::Process,
            per_job_deadline_validated: true,
            executor: Some(Box::new(|| Some(ExecutorSnapshot::default()))),
            queue: Some(Box::new(|| {
                QueueSnapshot::current(QueueValues::default(), SystemTime::now())
            })),
            totals: Totals::Snapshot(Box::new(WorkerTotals::default)),
        })
        .expect("claim the inbox worker id first");
    parts.drains = vec![
        drain(&journal, "bot", true),
        drain(&journal, "session compaction", false),
    ];
    let error = App::start(parts, settings(&identity))
        .await
        .err()
        .expect("duplicate inbox worker rejects the start");
    let message = error.to_string();
    assert!(
        message.contains("register webhook inbox worker"),
        "{message}"
    );
    assert!(
        message.contains("close bot: pool refused to stop"),
        "{message}"
    );
    assert_eq!(
        *journal.lock().unwrap_or_else(PoisonError::into_inner),
        ["bot", "session compaction"]
    );
    state.close().await;
}

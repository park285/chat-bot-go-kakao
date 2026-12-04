use std::sync::{Arc, Mutex, PoisonError};

use super::super::{Drain, ProbeError};
use super::support::Harness;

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

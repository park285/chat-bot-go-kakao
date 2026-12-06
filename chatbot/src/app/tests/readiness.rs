use std::sync::Arc;
use std::sync::atomic::{AtomicBool, Ordering};
use std::time::Duration;

use http::StatusCode;
use tokio::time::Instant;

use super::super::readiness::{
    Checks, Dependency, IrisState, Readiness, ReadyCache, respond, status_text, warm_interval,
};
use super::support::Probe;

struct Fixture {
    readiness: Readiness,
    iris: Arc<Probe>,
    state: Arc<Probe>,
    inbox_failed: Arc<AtomicBool>,
}

fn fixture(valkey: bool) -> Fixture {
    let iris = Arc::new(Probe::default());
    let state = Arc::new(Probe::default());
    let inbox_failed = Arc::new(AtomicBool::new(false));
    let failed = Arc::clone(&inbox_failed);
    let valkey: Option<Arc<dyn Dependency>> =
        valkey.then(|| Arc::new(Probe::default()) as Arc<dyn Dependency>);
    let checks = Checks {
        valkey,
        iris: Some(Arc::clone(&iris) as Arc<dyn Dependency>),
        state: Arc::clone(&state) as Arc<dyn Dependency>,
        runtime_failed: Box::new(move || failed.load(Ordering::SeqCst)),
    };
    Fixture {
        readiness: Readiness::new(checks, Duration::from_secs(10), Duration::from_secs(1)),
        iris,
        state,
        inbox_failed,
    }
}

#[test]
fn warm_interval_halves_the_cache_ttl() {
    for (ttl, want) in [
        (Duration::from_secs(1), Duration::from_millis(500)),
        (Duration::from_secs(2), Duration::from_secs(1)),
        (Duration::from_nanos(1), Duration::from_nanos(1)),
    ] {
        assert_eq!(warm_interval(ttl), want);
    }
}

#[tokio::test(start_paused = true)]
async fn ready_cache_expires_after_its_ttl() {
    let cache = ReadyCache::new(Duration::from_secs(10));
    let now = Instant::now();
    assert_eq!(cache.load(now), None);
    cache.store(now, &["iris"]);
    assert_eq!(
        cache.load(now + Duration::from_secs(10)),
        Some(vec!["iris"])
    );
    assert_eq!(
        cache.load(now + Duration::from_secs(10) + Duration::from_nanos(1)),
        None
    );
}

#[tokio::test]
async fn public_ready_never_probes_on_a_cache_miss() {
    let fixture = fixture(true);
    assert_eq!(fixture.readiness.public(), ["ready-cache"]);
    assert_eq!(fixture.iris.pings.load(Ordering::SeqCst), 0);
    let reply = respond(&fixture.readiness.public());
    assert_eq!(reply.status(), StatusCode::SERVICE_UNAVAILABLE);
    assert_eq!(reply.body().as_ref(), br#"{"status":"degraded"}"#);
}

#[tokio::test]
async fn cached_status_probes_once_and_reuses_the_snapshot() {
    let fixture = fixture(true);
    let none: [&str; 0] = [];
    assert_eq!(fixture.readiness.cached().await, none);
    fixture.iris.failing.store(true, Ordering::SeqCst);
    assert_eq!(fixture.readiness.cached().await, none);
    assert_eq!(fixture.iris.pings.load(Ordering::SeqCst), 1);
    assert_eq!(fixture.readiness.public(), none);
    fixture.readiness.warm().await;
    assert_eq!(fixture.readiness.public(), ["iris"]);
}

#[tokio::test]
async fn problems_are_reported_in_check_order() {
    let fixture = fixture(false);
    fixture.iris.failing.store(true, Ordering::SeqCst);
    fixture.state.failing.store(true, Ordering::SeqCst);
    assert_eq!(
        fixture.readiness.evaluate().await,
        ["valkey", "iris", "state-db"]
    );
    assert_eq!(status_text(&["valkey"]), "degraded");
    assert_eq!(status_text(&[]), "ready");
}

#[tokio::test]
async fn inbox_failure_reaches_cached_and_public_readiness_once() {
    let fixture = fixture(true);
    fixture.readiness.warm().await;
    fixture.inbox_failed.store(true, Ordering::SeqCst);
    assert_eq!(fixture.readiness.public(), ["webhook-inbox"]);
    assert_eq!(fixture.readiness.cached().await, ["webhook-inbox"]);
    fixture.readiness.warm().await;
    assert_eq!(fixture.readiness.cached().await, ["webhook-inbox"]);
}

fn stalled_valkey(cache_ttl: Duration, timeout: Duration) -> Readiness {
    let valkey = Arc::new(Probe::default());
    valkey.stalled.store(true, Ordering::SeqCst);
    let checks = Checks {
        valkey: Some(valkey as Arc<dyn Dependency>),
        iris: Some(Arc::new(Probe::default()) as Arc<dyn Dependency>),
        state: Arc::new(Probe::default()) as Arc<dyn Dependency>,
        runtime_failed: Box::new(|| false),
    };
    Readiness::new(checks, cache_ttl, timeout)
}

#[tokio::test(start_paused = true)]
async fn a_stalled_valkey_does_not_fail_iris_or_the_state_db() {
    let readiness = stalled_valkey(Duration::from_secs(10), Duration::from_secs(1));
    assert_eq!(readiness.evaluate().await, ["valkey"]);
}

#[tokio::test(start_paused = true)]
async fn the_ready_cache_ages_from_the_end_of_the_evaluation() {
    let readiness = stalled_valkey(Duration::from_secs(1), Duration::from_secs(2));
    assert_eq!(readiness.cached().await, ["valkey"]);
    assert_eq!(readiness.public(), ["valkey"]);
}

#[test]
fn iris_probe_logs_only_on_outage_transitions() {
    let state = IrisState::default();
    let failure = std::io::Error::other("iris down");
    let failures: Vec<bool> = (0..3).map(|_| state.record_failure(&failure)).collect();
    assert_eq!(failures, [true, false, false]);
    assert_eq!(state.record_success(), Some(3));
    assert_eq!(state.record_success(), None);
    assert!(state.record_failure(&failure));
}

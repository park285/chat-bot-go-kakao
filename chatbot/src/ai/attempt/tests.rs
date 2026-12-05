use std::error::Error;
use std::fmt;
use std::future::{Ready, pending, ready};
use std::num::NonZeroU32;
use std::sync::Mutex;
use std::sync::atomic::{AtomicU32, Ordering};
use std::time::{Duration, SystemTime};

use http::HeaderMap;
use http::header::{HeaderValue, RETRY_AFTER};
use tokio::time::{Instant, sleep};

use super::{
    Abandonment, Attempt, Ended, Failed, Label, Observer, Policy, Probe, retry_after, run,
};
use crate::ai::{StatusError, TransportError};
use crate::platform::analytics::{Outcome, Provider};

const LABEL: Label = Label {
    provider: Provider::Vertex,
    operation: "generation",
};

fn policy(max_attempts: u32, hedge_after: Option<u64>) -> Policy {
    Policy {
        max_attempts: NonZeroU32::new(max_attempts).unwrap(),
        header_timeout: Duration::from_secs(30),
        hedge_after: hedge_after.map(Duration::from_secs),
        observer: None,
    }
}

fn status(code: u16, retry_after: Option<u64>) -> Rejected {
    Rejected(Box::new(StatusError {
        retry_after: retry_after.map(Duration::from_secs),
        ..StatusError::new("generation", code)
    }))
}

fn next(calls: &AtomicU32) -> u32 {
    calls.fetch_add(1, Ordering::Relaxed) + 1
}

fn deadline(seconds: u64) -> Instant {
    Instant::now() + Duration::from_secs(seconds)
}

struct Dropped<'a>(&'a AtomicU32);

impl Drop for Dropped<'_> {
    fn drop(&mut self) {
        self.0.fetch_add(1, Ordering::Relaxed);
    }
}

#[derive(Debug)]
struct Rejected(Box<StatusError>);

impl fmt::Display for Rejected {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "generation rejected: {}", self.0)
    }
}

impl Error for Rejected {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        Some(&*self.0)
    }
}

async fn respond(probe: Probe, value: u32, first_event: u64, done: u64) -> Result<u32, Rejected> {
    probe.headers(200);
    sleep(Duration::from_secs(first_event)).await;
    probe.first_event();
    sleep(Duration::from_secs(done - first_event)).await;
    Ok(value)
}

async fn stall(probe: Probe, headers: bool, drops: &AtomicU32) -> Result<u32, Rejected> {
    let _guard = Dropped(drops);
    if headers {
        probe.headers(200);
    }
    pending().await
}

fn fail(probe: &Probe, error: Rejected) -> Ready<Result<u32, Rejected>> {
    probe.headers(error.0.status);
    ready(Err(error))
}

#[tokio::test(start_paused = true)]
async fn first_event_before_the_hedge_threshold_keeps_a_single_attempt() {
    let calls = AtomicU32::new(0);
    let started = Instant::now();
    let result = run(policy(3, Some(20)), deadline(180), LABEL, |probe| {
        let number = next(&calls);
        respond(probe, number, 1, 60)
    })
    .await;
    assert_eq!(result.unwrap(), 1);
    assert_eq!(calls.load(Ordering::Relaxed), 1);
    assert_eq!(started.elapsed(), Duration::from_secs(60));
}

#[tokio::test(start_paused = true)]
async fn stalled_first_event_starts_one_hedge_and_drops_the_loser() {
    let (calls, drops) = (AtomicU32::new(0), AtomicU32::new(0));
    let drops = &drops;
    let started = Instant::now();
    let result = run(policy(3, Some(20)), deadline(180), LABEL, |probe| {
        let number = next(&calls);
        async move {
            match number {
                1 => stall(probe, true, drops).await,
                _ => respond(probe, number, 3, 4).await,
            }
        }
    })
    .await;
    assert_eq!(result.unwrap(), 2);
    assert_eq!(
        (calls.load(Ordering::Relaxed), drops.load(Ordering::Relaxed)),
        (2, 1)
    );
    assert_eq!(started.elapsed(), Duration::from_secs(24));
}

#[tokio::test(start_paused = true)]
async fn missing_headers_time_out_and_retry_at_once() {
    let (calls, drops) = (AtomicU32::new(0), AtomicU32::new(0));
    let drops = &drops;
    let started = Instant::now();
    let result = run(policy(3, None), deadline(180), LABEL, |probe| {
        let number = next(&calls);
        async move {
            match number {
                1 => stall(probe, false, drops).await,
                _ => respond(probe, number, 0, 1).await,
            }
        }
    })
    .await;
    assert_eq!(result.unwrap(), 2);
    assert_eq!(drops.load(Ordering::Relaxed), 1);
    assert_eq!(started.elapsed(), Duration::from_secs(31));
}

#[tokio::test(start_paused = true)]
async fn retryable_status_waits_for_retry_after() {
    let calls = AtomicU32::new(0);
    let started = Instant::now();
    let result = run(policy(3, None), deadline(180), LABEL, |probe| {
        let number = next(&calls);
        async move {
            match number {
                1 => fail(&probe, status(503, Some(3))).await,
                _ => respond(probe, number, 0, 1).await,
            }
        }
    })
    .await;
    assert_eq!(result.unwrap(), 2);
    assert_eq!(started.elapsed(), Duration::from_secs(4));
}

#[tokio::test(start_paused = true)]
async fn client_errors_are_returned_without_retry() {
    let calls = AtomicU32::new(0);
    let result = run(policy(3, None), deadline(180), LABEL, |probe| {
        next(&calls);
        fail(&probe, status(400, None))
    })
    .await;
    assert!(matches!(
        result,
        Err(Failed::Provider(Rejected(ref error))) if error.status == 400
    ));
    assert_eq!(calls.load(Ordering::Relaxed), 1);
}

#[tokio::test(start_paused = true)]
async fn retries_stop_at_the_attempt_limit_with_growing_backoff() {
    let calls = AtomicU32::new(0);
    let started = Instant::now();
    let result = run(policy(3, None), deadline(180), LABEL, |probe| {
        next(&calls);
        fail(&probe, status(503, None))
    })
    .await;
    assert!(matches!(
        result,
        Err(Failed::Provider(Rejected(ref error))) if error.status == 503
    ));
    assert_eq!(calls.load(Ordering::Relaxed), 3);
    assert_eq!(started.elapsed(), Duration::from_millis(750));
}

#[tokio::test(start_paused = true)]
async fn retry_after_past_the_deadline_returns_the_provider_error_now() {
    let calls = AtomicU32::new(0);
    let started = Instant::now();
    let result = run(policy(3, None), deadline(60), LABEL, |probe| {
        next(&calls);
        fail(&probe, status(429, Some(120)))
    })
    .await;
    assert!(matches!(
        result,
        Err(Failed::Provider(Rejected(ref error))) if error.status == 429
    ));
    assert_eq!(calls.load(Ordering::Relaxed), 1);
    assert_eq!(started.elapsed(), Duration::ZERO);
}

#[tokio::test(start_paused = true)]
async fn unrepresentable_retry_after_returns_the_provider_error_now() {
    for attempts in [1, 3] {
        let calls = AtomicU32::new(0);
        let started = Instant::now();
        let result = run(policy(attempts, None), deadline(180), LABEL, |probe| {
            next(&calls);
            fail(&probe, status(429, Some(u64::MAX)))
        })
        .await;
        assert!(matches!(
            result,
            Err(Failed::Provider(Rejected(ref error))) if error.status == 429
        ));
        assert_eq!(calls.load(Ordering::Relaxed), 1);
        assert_eq!(started.elapsed(), Duration::ZERO);
    }
}

#[tokio::test(start_paused = true)]
async fn deadline_cancels_the_running_attempt() {
    let drops = AtomicU32::new(0);
    let drops = &drops;
    let started = Instant::now();
    let result = run(policy(3, None), deadline(10), LABEL, |probe| {
        stall(probe, true, drops)
    })
    .await;
    assert!(matches!(result, Err(Failed::Deadline)));
    assert_eq!(drops.load(Ordering::Relaxed), 1);
    assert_eq!(started.elapsed(), Duration::from_secs(10));
}

#[tokio::test(start_paused = true)]
async fn transport_failures_retry_after_backoff() {
    let calls = AtomicU32::new(0);
    let started = Instant::now();
    let result = run(policy(2, None), deadline(180), LABEL, |_probe| {
        let number = next(&calls);
        ready(
            (number > 1)
                .then_some(number)
                .ok_or_else(|| TransportError::new("generation", false)),
        )
    })
    .await;
    assert_eq!(result.unwrap(), 2);
    assert_eq!(started.elapsed(), Duration::from_millis(250));
}

#[test]
fn retry_after_reads_delta_seconds_and_http_dates() {
    let at = |value: &'static str, now: u64| {
        let mut headers = HeaderMap::new();
        headers.insert(RETRY_AFTER, HeaderValue::from_static(value));
        retry_after(&headers, SystemTime::UNIX_EPOCH + Duration::from_secs(now))
    };
    let date = "Sun, 06 Nov 1994 08:49:37 GMT";
    assert_eq!(at("7", 0), Some(Duration::from_secs(7)));
    assert_eq!(at(date, 784_111_772), Some(Duration::from_secs(5)));
    assert_eq!(at(date, 784_111_900), Some(Duration::ZERO));
    assert_eq!(at("soon", 0), None);
    assert_eq!(retry_after(&HeaderMap::new(), SystemTime::UNIX_EPOCH), None);
}

type Cuts = Mutex<Vec<(Outcome, bool)>>;

struct Abandoned<'a>(Abandonment, &'a Cuts);

impl Drop for Abandoned<'_> {
    fn drop(&mut self) {
        let cut = (self.0.outcome(), self.0.header_timed_out());
        self.1.lock().unwrap().push(cut);
    }
}

async fn linger(probe: Probe, headers: bool, outcomes: &Cuts) -> Result<u32, Rejected> {
    let _guard = Abandoned(probe.abandonment(), outcomes);
    if headers {
        probe.headers(200);
    }
    pending().await
}

#[tokio::test(start_paused = true)]
async fn timed_out_attempts_are_failures_and_hedge_losers_are_canceled() {
    let outcomes = Mutex::new(Vec::new());
    let outcomes = &outcomes;
    let calls = AtomicU32::new(0);
    let hedged = run(policy(2, Some(20)), deadline(180), LABEL, |probe| {
        let number = next(&calls);
        async move {
            match number {
                1 => linger(probe, true, outcomes).await,
                _ => respond(probe, number, 0, 1).await,
            }
        }
    })
    .await;
    assert_eq!(hedged.unwrap(), 2);
    let silent = run(policy(1, None), deadline(180), LABEL, |probe| {
        linger(probe, false, outcomes)
    })
    .await;
    assert!(matches!(silent, Err(Failed::HeaderTimeout(_))));
    let late = run(policy(1, None), deadline(10), LABEL, |probe| {
        linger(probe, true, outcomes)
    })
    .await;
    assert!(matches!(late, Err(Failed::Deadline)));
    assert_eq!(
        *outcomes.lock().unwrap(),
        [
            (Outcome::Canceled, false),
            (Outcome::Failed, true),
            (Outcome::Failed, false)
        ]
    );
}

type Report = (Ended, bool, Option<u16>, Option<Duration>, Duration);

fn report(ended: Ended, hedge: bool, first_event: Option<u64>, total: u64) -> Report {
    (
        ended,
        hedge,
        Some(200),
        first_event.map(Duration::from_secs),
        Duration::from_secs(total),
    )
}

#[derive(Default)]
struct Recorded(Mutex<Vec<Report>>);

impl Observer for Recorded {
    fn observe(&self, attempt: &Attempt) {
        self.0.lock().unwrap().push((
            attempt.ended,
            attempt.hedge,
            attempt.status,
            attempt.first_event,
            attempt.total,
        ));
    }
}

#[tokio::test(start_paused = true)]
async fn every_attempt_is_reported_to_the_observer() {
    let recorded: &'static Recorded = Box::leak(Box::default());
    let (calls, drops) = (AtomicU32::new(0), AtomicU32::new(0));
    let drops = &drops;
    let hedged = run(
        policy(3, Some(20)).observed_by(recorded),
        deadline(180),
        LABEL,
        |probe| {
            let number = next(&calls);
            async move {
                match number {
                    1 => stall(probe, true, drops).await,
                    _ => respond(probe, number, 3, 4).await,
                }
            }
        },
    )
    .await;
    assert_eq!(hedged.unwrap(), 2);
    let late = run(
        policy(1, None).observed_by(recorded),
        deadline(10),
        LABEL,
        |probe| stall(probe, true, drops),
    )
    .await;
    assert!(matches!(late, Err(Failed::Deadline)));
    assert_eq!(
        *recorded.0.lock().unwrap(),
        [
            report(Ended::Canceled, false, None, 23),
            report(Ended::Succeeded, true, Some(3), 4),
            report(Ended::Deadline, false, None, 10),
        ]
    );
}

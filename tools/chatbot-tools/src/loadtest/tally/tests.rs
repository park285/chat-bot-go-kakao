use std::time::{Duration, Instant};

use http::StatusCode;

use super::{MAX_SAMPLES, Measurement, Run, Tally};

fn measured(millis: u64) -> Measurement {
    Measurement {
        latency: Duration::from_millis(millis),
        bytes: 10,
        status: StatusCode::OK,
    }
}

#[test]
fn percentiles_use_the_floor_index_of_the_sorted_samples() {
    let mut tally = Tally::default();
    for millis in (1..=100).rev() {
        tally.record(Ok(measured(millis)));
    }
    let [min, p50, p95, p99, max] = tally.percentiles();
    assert_eq!(
        [min, p50, p95, p99, max].map(|value| value.as_millis()),
        [1, 50, 95, 99, 100]
    );
    assert!(tally.passed());
}

#[test]
fn failures_keep_the_first_error_and_fail_the_run() {
    let mut tally = Tally::default();
    tally.record(Ok(measured(4)));
    tally.record(Ok(Measurement {
        latency: Duration::from_millis(1),
        bytes: 3,
        status: StatusCode::BAD_GATEWAY,
    }));
    tally.record(Err("connect refused".to_owned()));
    let run = Run {
        transport: "h3",
        url: "https://127.0.0.1:3001/ready",
        duration: Duration::from_secs(5),
        concurrency: 2,
    };
    assert!(!tally.passed());
    assert_eq!(
        tally.summary(&run, Duration::from_secs(2)),
        vec![
            "transport=h3 url=https://127.0.0.1:3001/ready duration=5s concurrency=2 total=3 ok=1 fail=2 status_fail=1 rps=0.50 bytes=10".to_owned(),
            "latency min=4ms p50=4ms p95=4ms p99=4ms max=4ms".to_owned(),
            "first_error=status 502".to_owned(),
        ]
    );
}

#[test]
fn an_empty_run_reports_zero_latencies() {
    let tally = Tally::default();
    assert!(!tally.passed());
    assert_eq!(tally.percentiles(), [Duration::ZERO; 5]);
}

#[test]
fn samples_stay_bounded_under_a_long_run() {
    let started = Instant::now();
    let mut tally = Tally::default();
    let total = 3 * MAX_SAMPLES as u64;
    for index in 0..total {
        tally.record(Ok(measured(index % 1000 + 1)));
    }
    let [min, p50, _, _, max] = tally.percentiles();
    assert_eq!(tally.samples.len(), MAX_SAMPLES);
    assert_eq!(tally.ok, total);
    assert_eq!((min.as_millis(), max.as_millis()), (1, 1000));
    assert!((400..=600).contains(&p50.as_millis()), "p50 {p50:?}");
    assert!(
        started.elapsed() < Duration::from_secs(60),
        "took {:?}",
        started.elapsed()
    );
}

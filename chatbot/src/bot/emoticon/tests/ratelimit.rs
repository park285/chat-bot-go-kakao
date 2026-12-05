use std::num::NonZeroUsize;
use std::sync::Barrier;
use std::sync::atomic::{AtomicUsize, Ordering};
use std::time::{Duration, Instant};

use crate::bot::emoticon::{Admission, DEFAULT_RATE_WINDOW, RateLimiter};

fn limiter(limit: usize) -> RateLimiter {
    RateLimiter::new(
        NonZeroUsize::new(limit).expect("limit"),
        DEFAULT_RATE_WINDOW,
    )
}

#[test]
fn sliding_window_admits_after_the_oldest_hit_expires() {
    let limiter = limiter(2);
    let start = Instant::now();
    assert_eq!(limiter.admit("r", "u", start), Admission::Allowed);
    assert_eq!(
        limiter.admit("r", "u", start + Duration::from_secs(10)),
        Admission::Allowed
    );
    assert_eq!(
        limiter.admit("r", "u", start + Duration::from_secs(20)),
        Admission::Limited {
            retry_after: Duration::from_secs(40)
        }
    );
    assert_eq!(
        limiter.admit("r", "other", start + Duration::from_secs(20)),
        Admission::Allowed
    );
    assert_eq!(
        limiter.admit("r", "u", start + Duration::from_secs(60)),
        Admission::Allowed
    );
    assert_eq!(
        limiter.admit("r", "u", start + Duration::from_secs(61)),
        Admission::Limited {
            retry_after: Duration::from_secs(9)
        }
    );
}

#[test]
fn unknown_or_empty_user_falls_back_to_the_room() {
    let limiter = limiter(1);
    let now = Instant::now();
    let allowed: Vec<bool> = [
        ("room", "unknown"),
        ("room", "  "),
        ("room", "UNKNOWN"),
        ("other", "unknown"),
        ("room", " real "),
        ("other-room", "real"),
    ]
    .into_iter()
    .map(|(room, user)| limiter.admit(room, user, now) == Admission::Allowed)
    .collect();
    assert_eq!(allowed, vec![true, false, false, true, true, false]);
}

#[test]
fn concurrent_burst_admits_exactly_the_limit() {
    let limiter = limiter(2);
    let now = Instant::now();
    let allowed = AtomicUsize::new(0);
    let start = Barrier::new(32);
    std::thread::scope(|scope| {
        for _ in 0..32 {
            scope.spawn(|| {
                start.wait();
                let admitted = limiter.admit("room", "user", now) == Admission::Allowed;
                allowed.fetch_add(usize::from(admitted), Ordering::Relaxed);
            });
        }
    });
    assert_eq!(allowed.into_inner(), 2);
}

#[test]
fn tracked_subjects_stay_bounded_under_many_distinct_users() {
    let limiter = limiter(2);
    let start = Instant::now();
    let budget = Instant::now();
    for index in 0..200_000_u64 {
        let user = format!("user-{index}");
        let _ = limiter.admit("room", &user, start + Duration::from_millis(index));
        assert!(limiter.tracked() <= 4096);
    }
    assert!(
        budget.elapsed() < Duration::from_secs(20),
        "{:?}",
        budget.elapsed()
    );
}

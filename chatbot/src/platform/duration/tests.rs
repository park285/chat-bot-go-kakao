use std::time::Duration;

use super::{format, parse};

#[test]
fn parses_and_formats_durations() {
    assert_eq!(parse("0"), Some(0));
    assert_eq!(parse("1m30s"), Some(90_000_000_000));
    assert_eq!(parse("-1.5s"), Some(-1_500_000_000));
    assert_eq!(parse("30sec"), None);
    assert_eq!(format(Duration::ZERO), "0s");
    assert_eq!(format(Duration::from_millis(1500)), "1.5s");
    assert_eq!(format(Duration::from_secs(3661)), "1h1m1s");
}

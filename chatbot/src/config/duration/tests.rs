use std::time::Duration;

use super::{parse, text};

const SECOND: i64 = 1_000_000_000;

#[test]
fn accepts_unit_suffixed_duration_syntax() {
    for (text, nanos) in [
        ("0", 0),
        ("-0", 0),
        ("+0", 0),
        ("0s", 0),
        ("5s", 5 * SECOND),
        ("1500ms", 1_500_000_000),
        ("1.5h", 5_400 * SECOND),
        ("1h30m", 5_400 * SECOND),
        (".5s", SECOND / 2),
        ("5.s", 5 * SECOND),
        ("-1s", -SECOND),
        ("+2m", 120 * SECOND),
        ("1\u{b5}s", 1_000),
        ("1\u{3bc}s", 1_000),
        ("3us", 3_000),
        ("7ns", 7),
        ("168h", 168 * 3_600 * SECOND),
        ("2562047h47m16.854775807s", i64::MAX),
        ("-2562047h47m16.854775808s", i64::MIN),
        ("1.000000000000000000001s", SECOND),
        ("0.0000000001s", 0),
    ] {
        assert_eq!(parse(text), Some(nanos), "{text}");
    }
}

#[test]
fn rejects_malformed_durations() {
    for text in [
        "",
        "-",
        "+",
        "1",
        "30sec",
        "s",
        ".s",
        "1.2.3s",
        "1 s",
        " 1s",
        "1s ",
        "1d",
        "1e3s",
        "--1s",
        "2562047h47m16.854775808s",
        "9223372036854775808ns",
        "99999999999999999999h",
    ] {
        assert_eq!(parse(text), None, "{text:?}");
    }
}

#[test]
fn durations_render_like_the_status_contract() {
    for (duration, want) in [
        (Duration::ZERO, "0s"),
        (Duration::from_nanos(1), "1ns"),
        (Duration::from_micros(1), "1\u{b5}s"),
        (Duration::from_millis(500), "500ms"),
        (Duration::from_millis(1500), "1.5s"),
        (Duration::from_secs(90), "1m30s"),
        (Duration::from_mins(2), "2m0s"),
        (Duration::from_millis(7_384_500), "2h3m4.5s"),
    ] {
        assert_eq!(text(duration), want);
    }
}

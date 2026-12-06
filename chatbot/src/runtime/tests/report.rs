use time::OffsetDateTime;
use time::macros::datetime;

use super::super::report::{self, RUN_FAILED};

#[test]
fn failure_lines_redact_credentials_on_every_stage() {
    let error = "dial redis://operator:valkey-password-canary@10.0.0.1:6379: Authorization: Bearer token-canary-value";
    for stage in [
        "load config",
        "build app",
        "open state database",
        "record fresh state origin",
    ] {
        let mut out = Vec::new();
        report::stage_text(&mut out, stage, error);
        let line = String::from_utf8(out).expect("utf-8 line");
        assert!(line.starts_with("{\"time\":\""), "{line}");
        assert!(
            line.contains(&format!(
                "\"msg\":\"{RUN_FAILED}\",\"error\":\"{stage}: dial redis://"
            )),
            "{line}"
        );
        for secret in ["valkey-password-canary", "token-canary-value"] {
            assert!(!line.contains(secret), "{line}");
        }
        assert!(line.ends_with("}\n"), "{line}");
    }
}

#[test]
fn failure_lines_keep_one_json_object_per_line() {
    let at: OffsetDateTime = datetime!(2025-12-04 04:27:54.5 UTC);
    let line = report::render(at, RUN_FAILED, "first\nsecond\u{2028}third");
    assert_eq!(
        line,
        "{\"time\":\"2025-12-04T04:27:54.5Z\",\"level\":\"ERROR\",\"msg\":\"app_run_failed\",\"error\":\"first\\nsecond\\u2028third\"}\n"
    );
}

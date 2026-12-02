use std::path::{Path, PathBuf};

use crate::platform::valkey::{ConfigError, MAX_CA_FILE_BYTES, Settings, Target};

const CA: &str = include_str!("../testdata/ca.pem");
const SECRET: &str = "hunter2-sentinel-value";

fn parse(url: &str) -> Result<Target, ConfigError> {
    Target::parse(&Settings {
        url,
        ..Settings::default()
    })
}

#[test]
fn endpoint_and_server_name_follow_go_address_rules() {
    for (url, endpoint, name) in [
        ("rediss://valkey", "valkey:6379", "valkey"),
        ("rediss://valkey:6380", "valkey:6380", "valkey"),
        ("rediss://127.0.0.1", "127.0.0.1:6379", "127.0.0.1"),
        ("rediss://[::1]", "[::1]:6379", "::1"),
        ("rediss://[::1]:6380", "[::1]:6380", "::1"),
        ("rediss://valkey:06379", "valkey:6379", "valkey"),
        ("  rediss://valkey:6380/  ", "valkey:6380", "valkey"),
    ] {
        let target = parse(url).unwrap_or_else(|error| panic!("{url}: {error}"));
        assert_eq!(target.endpoint(), endpoint, "{url}");
        assert_eq!(target.server_name(), Some(name), "{url}");
        assert!(target.uses_tls() && !target.has_ca_bundle());
    }
    let plain = parse("redis://valkey/7").expect("plain endpoint");
    assert_eq!(
        (plain.server_name(), plain.database(), plain.uses_tls()),
        (None, 7, false)
    );
    assert_eq!(parse("redis://valkey/").expect("root path").database(), 0);
}

fn reason(result: Result<Target, ConfigError>) -> String {
    result
        .expect_err("configuration must be rejected")
        .to_string()
}

const REJECTED: [(&str, &str); 13] = [
    ("https://localhost:6379", "redis or rediss URL"),
    (
        "redis://localhost:6379/-1",
        "invalid valkey database number",
    ),
    (
        "redis://localhost:6379/1/2",
        "invalid valkey database number",
    ),
    (
        "redis://localhost:6379?host=elsewhere",
        "without query or fragment",
    ),
    ("redis://localhost:6379#frag", "without query or fragment"),
    ("redis:///0", "without query or fragment"),
    ("redis://[::1", "invalid valkey endpoint URL"),
    ("redis://::1:6379", "invalid valkey endpoint"),
    ("redis://localhost:", "invalid valkey endpoint address"),
    ("redis://localhost:0", "invalid valkey endpoint address"),
    ("redis://localhost:65536", "invalid valkey endpoint address"),
    ("redis://:6379", "invalid valkey endpoint address"),
    ("redis://[]", "invalid valkey endpoint"),
];

#[test]
fn invalid_endpoints_are_rejected_with_go_reasons() {
    for (url, want) in REJECTED {
        let message = reason(parse(url));
        assert!(message.contains(want), "{url}: {message}");
    }
    assert!(reason(parse("")).contains("VALKEY_URL is required"));
    assert!(reason(parse("redis://localhost:0/x")).contains("invalid valkey database number"));
}

#[test]
fn credential_bearing_urls_fail_without_echoing_the_secret() {
    for (url, want) in [
        (
            format!("redis://user:{SECRET}%zz@localhost:6379"),
            "invalid valkey endpoint URL",
        ),
        (
            format!("redis://user:{SECRET}@localhost:6379"),
            "must not contain credentials",
        ),
    ] {
        let message = reason(parse(&url));
        assert!(message.contains(want), "{message}");
        assert!(!message.contains(SECRET), "{message}");
        let debug = format!(
            "{:?}",
            Settings {
                url: &url,
                ..Settings::default()
            }
        );
        assert!(!debug.contains(SECRET), "{debug}");
    }
}

#[test]
fn credentials_require_both_halves_and_tls() {
    let settings = |url, username, password| Settings {
        url,
        username,
        password,
        tls_ca_file: None,
    };
    for (url, username, password, want) in [
        (
            "rediss://127.0.0.1:6379",
            "cache",
            "",
            "configured together",
        ),
        ("rediss://127.0.0.1:6379", "", SECRET, "configured together"),
        ("redis://127.0.0.1:6379", "default", SECRET, "require TLS"),
    ] {
        let message = reason(Target::parse(&settings(url, username, password)));
        assert!(message.contains(want), "{message}");
        assert!(!message.contains(SECRET));
    }
    let authenticated = settings("rediss://127.0.0.1:6379", "default", SECRET);
    let debug = format!("{authenticated:?}");
    assert!(
        !debug.contains(SECRET) && debug.contains("password_configured: true"),
        "{debug}"
    );
    let target = Target::parse(&authenticated).expect("authenticated TLS endpoint");
    let debug = format!("{target:?}");
    assert!(
        !debug.contains(SECRET) && debug.contains("authenticated: true"),
        "{debug}"
    );
}

fn with_ca(url: &str, path: &Path) -> Result<Target, ConfigError> {
    Target::parse(&Settings {
        url,
        tls_ca_file: Some(path),
        ..Settings::default()
    })
}

fn fixture(directory: &Path, name: &str, body: &[u8]) -> PathBuf {
    let path = directory.join(name);
    std::fs::write(&path, body).expect("write CA fixture");
    path
}

const BAD_BLOCK: &str = "-----BEGIN CERTIFICATE-----\nAAAA\n-----END CERTIFICATE-----\n";

#[test]
fn ca_bundle_errors_surface_at_configuration_time() {
    let directory = tempfile::tempdir().expect("temp dir");
    let dir = directory.path();
    let oversized = vec![b'a'; usize::try_from(MAX_CA_FILE_BYTES).expect("fits") + 1];
    let cases = [
        (dir.join("missing.pem"), "read valkey CA file"),
        (dir.to_path_buf(), "read valkey CA file"),
        (fixture(dir, "empty.pem", b""), "contains no certificates"),
        (
            fixture(dir, "text.pem", b"not a certificate"),
            "contains no certificates",
        ),
        (
            fixture(
                dir,
                "garbage.pem",
                BAD_BLOCK.replace("AAAA", "!!!!").as_bytes(),
            ),
            "not usable",
        ),
        (fixture(dir, "der.pem", BAD_BLOCK.as_bytes()), "not usable"),
        (
            fixture(dir, "mixed.pem", format!("{CA}{BAD_BLOCK}").as_bytes()),
            "not usable",
        ),
        (fixture(dir, "large.pem", &oversized), "exceeds 1 MiB"),
    ];
    for (path, want) in cases {
        let message = reason(with_ca("rediss://127.0.0.1:6379", &path));
        assert!(message.contains(want), "{}: {message}", path.display());
    }
}

#[test]
fn valid_ca_bundle_and_native_roots_build_clients() {
    let directory = tempfile::tempdir().expect("temp dir");
    let ca = fixture(directory.path(), "ca.pem", CA.as_bytes());
    let message = reason(with_ca("redis://127.0.0.1:6379", &ca));
    assert!(message.contains("requires a rediss endpoint"), "{message}");
    let target = with_ca("rediss://127.0.0.1:6379", &ca).expect("valid CA bundle");
    assert!(target.has_ca_bundle());
    target.client().expect("TLS client with CA bundle");
    parse("rediss://127.0.0.1:6379")
        .expect("native roots")
        .client()
        .expect("TLS client with native roots");
    parse("redis://127.0.0.1:6379/3")
        .expect("plain")
        .client()
        .expect("plain client");
}

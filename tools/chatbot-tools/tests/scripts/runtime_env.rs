use std::fmt::Write as _;
use std::path::{Path, PathBuf};

use crate::support::{Outcome, bash, combined, quote_path, script, temp_dir, write_file};

const VALKEY_CACHE_ACCOUNT: &str = "chatbotgo-cache";
const VALKEY_DATA_FILE: &str = "/run/chatbotgo/secrets/valkey-cache-password";

pub fn env_lib(body: &str) -> Outcome {
    let lib = quote_path(&script("scripts/lib/chatbotgo-runtime-env.sh"));
    combined(bash(&format!("set -euo pipefail; source {lib}; {body}")))
}

pub fn secret(dir: &Path, name: &str, content: &str, mode: u32) -> PathBuf {
    let path = dir.join(name);
    write_file(&path, content, mode);
    path
}

pub fn env_file(dir: &Path, name: &str, content: &str) -> PathBuf {
    secret(dir, name, content, 0o600)
}

fn fixture(dir: &Path, values: &[(&str, &str)]) -> PathBuf {
    let content = values
        .iter()
        .fold(String::new(), |mut content, (key, value)| {
            let _ = writeln!(content, "{key}={value}");
            content
        });
    env_file(dir, "runtime.env", &content)
}

#[test]
fn accepts_valid_fixture() {
    let dir = temp_dir();
    let valid = quote_path(&fixture(
        dir.path(),
        &[
            ("IRIS_BASE_URL", "https://iris.example.test"),
            ("IRIS_BOT_TOKEN", "botfixture"),
            ("IRIS_WEBHOOK_TOKEN", "webhookfixture"),
            ("SERVER_PORT", "31001"),
            ("VALKEY_USERNAME", VALKEY_CACHE_ACCOUNT),
            ("VALKEY_PASSWORD_FILE", VALKEY_DATA_FILE),
            ("VALKEY_TLS_CA_FILE", "/run/chatbotgo/certs/iris-ca.pem"),
            ("VALKEY_URL", "rediss://100.100.1.8:16380/0"),
        ],
    ));
    for body in [
        format!(
            "validate_rendered_env_file {valid} IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL"
        ),
        format!("require_runtime_infra_endpoints {valid}"),
    ] {
        let outcome = env_lib(&body);
        assert!(outcome.ok(), "{body}: {}", outcome.output);
    }
}

#[test]
fn rejects_invalid_fixtures_without_leaking() {
    let cases = [
        (
            "IRIS_BASE_URL=https://iris.example.test\nIRIS_BOT_TOKEN=botfixture\nVALKEY_URL=redis://valkey:6379/0\n".to_owned(),
            "validate_rendered_env_file {} IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN VALKEY_URL",
        ),
        (
            "IRIS_BASE_URL=https://iris.example.test\nbad key=value\nVALKEY_URL=redis://valkey:6379/0\n".to_owned(),
            "validate_rendered_env_file {} IRIS_BASE_URL VALKEY_URL",
        ),
        (
            format!("VALKEY_URL=rediss://host.docker.internal:16380/0\nVALKEY_USERNAME={VALKEY_CACHE_ACCOUNT}\nVALKEY_PASSWORD_FILE={VALKEY_DATA_FILE}\nVALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem\n"),
            "require_runtime_infra_endpoints {}",
        ),
    ];
    for (content, template) in cases {
        let dir = temp_dir();
        let path = env_file(dir.path(), "runtime.env", &content);
        let outcome = env_lib(&template.replacen("{}", &quote_path(&path), 1));
        assert!(!outcome.ok(), "{template}: {}", outcome.output);
        for value in ["botfixture", "webhookfixture"] {
            assert!(
                !outcome.contains(value),
                "leaked {value}: {}",
                outcome.output
            );
        }
    }
}

fn effective_addr(common: &str, bot: &str) -> String {
    let dir = temp_dir();
    let common = env_file(dir.path(), "common.env", common);
    let bot = env_file(dir.path(), "bot.env", bot);
    let outcome = env_lib(&format!(
        "read_env_assignment_from_files CHATBOTGO_H3_ADDR {} {}",
        quote_path(&common),
        quote_path(&bot)
    ));
    assert!(outcome.ok(), "{}", outcome.output);
    outcome.output.trim().to_owned()
}

#[test]
fn later_file_without_key_keeps_earlier_value() {
    assert_eq!(
        effective_addr("CHATBOTGO_H3_ADDR=:9999\n", "SERVER_PORT=31001\n"),
        ":9999"
    );
}

#[test]
fn later_file_overrides_earlier_value() {
    assert_eq!(
        effective_addr("CHATBOTGO_H3_ADDR=:9999\n", "CHATBOTGO_H3_ADDR=:31001\n"),
        ":31001"
    );
}

type EndpointCase = (&'static str, &'static [(&'static str, &'static str)], bool);

const ENDPOINT_CASES: [EndpointCase; 10] = [
    ("authenticated direct TLS endpoint", &[], false),
    (
        "retired PostgreSQL endpoint ignored",
        &[(
            "DATABASE_URL",
            "postgres://chatbot_runtime@evil.example:6432/chatbot",
        )],
        false,
    ),
    (
        "plaintext",
        &[("VALKEY_URL", "redis://100.100.1.8:16380/0")],
        true,
    ),
    (
        "foreign node",
        &[("VALKEY_URL", "rediss://100.100.1.5:16380/0")],
        true,
    ),
    (
        "wrong database",
        &[("VALKEY_URL", "rediss://100.100.1.8:16380/1")],
        true,
    ),
    (
        "mixed discovery",
        &[("VALKEY_SENTINEL_ADDRS", "100.100.1.3:26379")],
        true,
    ),
    ("missing CA", &[("VALKEY_TLS_CA_FILE", "")], true),
    (
        "wrong account",
        &[("VALKEY_USERNAME", "chatbotgo-other")],
        true,
    ),
    (
        "wrong credential file",
        &[(
            "VALKEY_PASSWORD_FILE",
            "/run/chatbotgo/secrets/valkey-other-password",
        )],
        true,
    ),
    (
        "ambiguous endpoint",
        &[("VALKEY_URL_FILE", "/run/chatbotgo/secrets/old-url")],
        true,
    ),
];

#[test]
fn requires_central_endpoints() {
    for (name, overrides, rejected) in ENDPOINT_CASES {
        let mut values = vec![
            ("VALKEY_USERNAME", VALKEY_CACHE_ACCOUNT),
            ("VALKEY_PASSWORD_FILE", VALKEY_DATA_FILE),
            ("VALKEY_TLS_CA_FILE", "/run/chatbotgo/certs/iris-ca.pem"),
            ("VALKEY_URL", "rediss://100.100.1.8:16380"),
        ];
        for (key, value) in overrides {
            match values.iter_mut().find(|(existing, _)| existing == key) {
                Some(slot) => slot.1 = value,
                None => values.push((key, value)),
            }
        }
        let dir = temp_dir();
        let path = fixture(dir.path(), &values);
        let outcome = env_lib(&format!(
            "require_runtime_infra_endpoints {}",
            quote_path(&path)
        ));
        assert_eq!(!outcome.ok(), rejected, "{name}: {}", outcome.output);
    }
}

#[test]
fn preflight_maps_container_cert_paths_to_host_mount() {
    let dir = temp_dir();
    let certs = dir.path().join("host-certs");
    let token = secret(&certs, "metrics-auth-token", "metrics-token-fixture", 0o600);
    secret(&certs, "chatbotgo-h3.crt", "cert-pem-fixture", 0o644);
    secret(&certs, "chatbotgo-h3.key", "key-pem-fixture", 0o600);
    secret(&certs, "iris-ca.pem", "ca-pem-fixture", 0o644);
    let common = env_file(
        dir.path(),
        "common.env",
        &format!("CHATBOTGO_METRICS_AUTH_TOKEN_FILE={}\n", token.display()),
    );
    let bot = env_file(
        dir.path(),
        "bot.env",
        "CHATBOTGO_H3_CERT_FILE=/run/chatbotgo/certs/chatbotgo-h3.crt\nCHATBOTGO_H3_KEY_FILE=/run/chatbotgo/certs/chatbotgo-h3.key\n",
    );
    let outcome = env_lib(&format!(
        "CHATBOTGO_HOST_CERTS_DIR={} CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files {} {}",
        quote_path(&certs),
        quote_path(&common),
        quote_path(&bot)
    ));
    assert!(outcome.ok(), "{}", outcome.output);
}

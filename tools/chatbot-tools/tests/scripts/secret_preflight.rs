use std::fs;
use std::path::{Path, PathBuf};

use crate::runtime_env::{env_file, env_lib, secret};
use crate::support::{Outcome, quote_path, temp_dir};

const TOKEN_KEY: &str = "CHATBOTRS_METRICS_AUTH_TOKEN_FILE";

struct Preflight {
    dir: tempfile::TempDir,
    certs: PathBuf,
}

impl Preflight {
    fn new() -> Self {
        let dir = temp_dir();
        let certs = dir.path().join("compose-certs");
        secret(&certs, "chatbotrs-h3.crt", "cert-pem-fixture", 0o644);
        secret(&certs, "chatbotrs-h3.key", "key-pem-fixture", 0o600);
        secret(&certs, "iris-ca.pem", "ca-pem-fixture", 0o644);
        Self { dir, certs }
    }

    fn path(&self) -> &Path {
        self.dir.path()
    }

    fn token(&self) -> PathBuf {
        secret(
            self.path(),
            "metrics-auth-token",
            "metrics-token-fixture",
            0o600,
        )
    }

    fn common(&self, name: &str, token: &Path, extra: &str) -> PathBuf {
        env_file(
            self.path(),
            name,
            &format!("{TOKEN_KEY}={}\n{extra}", token.display()),
        )
    }

    fn run(&self, env: &str, common: &Path, bot: &Path) -> Outcome {
        env_lib(&format!(
            "CHATBOTRS_HOST_CERTS_DIR={} {TOKEN_KEY}= {env}require_runtime_secret_files {} {}",
            quote_path(&self.certs),
            quote_path(common),
            quote_path(bot)
        ))
    }
}

fn rejected(outcome: &Outcome, want: &str) {
    assert!(!outcome.ok(), "accepted, want {want}: {}", outcome.output);
    assert!(outcome.contains(want), "want {want}: {}", outcome.output);
}

#[test]
fn accepts_rendered_files_without_leaking() {
    let preflight = Preflight::new();
    let token = secret(
        preflight.path(),
        "metrics-auth-token",
        "canary-0123456789abcdef",
        0o640,
    );
    let admin = secret(
        preflight.path(),
        "admin-token",
        "admin-token-fixture",
        0o600,
    );
    let common = preflight.common("common.env", &token, "");
    let bot = env_file(
        preflight.path(),
        "bot.env",
        &format!("ADMIN_TOKEN_FILE={}\n", admin.display()),
    );
    let outcome = preflight.run("", &common, &bot);
    assert!(outcome.ok(), "{}", outcome.output);
    assert!(
        outcome.contains("runtime secret files preflight ok"),
        "{}",
        outcome.output
    );
    assert!(!outcome.contains("canary-0123456789abcdef"));
}

type Prepare = fn(&Path) -> PathBuf;

fn unready_cases() -> [(Prepare, &'static str); 8] {
    [
        (|dir| dir.join("absent-token"), "is missing"),
        (|dir| secret(dir, "empty-token", "", 0o600), "is empty"),
        (
            |dir| secret(dir, "whitespace-token", "\n", 0o600),
            "is whitespace-only",
        ),
        (
            |dir| secret(dir, "world-token", "token-fixture", 0o644),
            "has insecure permissions 644",
        ),
        (
            |dir| secret(dir, "group-token", "token-fixture", 0o660),
            "has insecure permissions 660",
        ),
        (
            |dir| secret(dir, "exec-token", "token-fixture", 0o700),
            "has insecure permissions 700",
        ),
        (
            |dir| {
                let path = dir.join("token-dir");
                fs::create_dir(&path).expect("token dir");
                path
            },
            "must be a regular file",
        ),
        (
            |dir| {
                let target = secret(dir, "symlink-target", "token-fixture", 0o600);
                let link = dir.join("symlink-token");
                std::os::unix::fs::symlink(target, &link).expect("symlink");
                link
            },
            "must not be a symlink",
        ),
    ]
}

#[test]
fn rejects_unready_files_before_mutation() {
    for (prepare, want) in unready_cases() {
        let preflight = Preflight::new();
        let common = preflight.common("common.env", &prepare(preflight.path()), "");
        let bot = env_file(preflight.path(), "bot.env", "SERVER_PORT=31001\n");
        let outcome = preflight.run("", &common, &bot);
        assert!(!outcome.ok(), "{want}: {}", outcome.output);
        assert!(
            outcome.contains(&format!("{TOKEN_KEY} {want}")),
            "{want}: {}",
            outcome.output
        );
        assert!(
            outcome.contains("refusing to mutate the running stack"),
            "{}",
            outcome.output
        );
    }
}

#[test]
fn checks_optional_keys_only_when_set() {
    let preflight = Preflight::new();
    let common = preflight.common("common.env", &preflight.token(), "");
    let unset = env_file(preflight.path(), "bot.env", "SERVER_PORT=31001\n");
    let outcome = preflight.run("", &common, &unset);
    assert!(outcome.ok(), "{}", outcome.output);
    let set = env_file(
        preflight.path(),
        "bot-admin.env",
        &format!(
            "ADMIN_TOKEN_FILE={}\n",
            preflight.path().join("absent-admin-token").display()
        ),
    );
    rejected(
        &preflight.run("", &common, &set),
        "ADMIN_TOKEN_FILE is missing",
    );
}

#[test]
fn rejects_whitespace_only_file_without_leaking() {
    let preflight = Preflight::new();
    let whitespace = secret(preflight.path(), "metrics-auth-token", "\n", 0o600);
    let admin = secret(
        preflight.path(),
        "admin-token",
        "canary-whitespace-0123456789",
        0o600,
    );
    let common = preflight.common("common.env", &whitespace, "");
    let bot = env_file(
        preflight.path(),
        "bot.env",
        &format!("ADMIN_TOKEN_FILE={}\n", admin.display()),
    );
    let outcome = preflight.run("", &common, &bot);
    assert!(!outcome.ok(), "{}", outcome.output);
    assert!(
        outcome.contains("CHATBOTRS_METRICS_AUTH_TOKEN_FILE is whitespace-only"),
        "{}",
        outcome.output
    );
    assert!(!outcome.contains("canary-whitespace-0123456789"));
}

#[test]
fn applies_secret_rules_to_collection_keys() {
    let preflight = Preflight::new();
    let common = preflight.common("common.env", &preflight.token(), "");
    let missing = env_file(
        preflight.path(),
        "bot-designated.env",
        &format!(
            "DESIGNATED_USER_NAMES_FILE={}\n",
            preflight.path().join("absent-names").display()
        ),
    );
    rejected(
        &preflight.run("", &common, &missing),
        "DESIGNATED_USER_NAMES_FILE is missing",
    );
    let insecure = secret(preflight.path(), "banned-users", "1000,2000", 0o644);
    let bot = env_file(
        preflight.path(),
        "bot-banned.env",
        &format!("BANNED_USER_IDS_FILE={}\n", insecure.display()),
    );
    rejected(
        &preflight.run("", &common, &bot),
        "BANNED_USER_IDS_FILE has insecure permissions 644",
    );
}

#[test]
fn checks_h3_files_with_boot_rules() {
    let preflight = Preflight::new();
    let common = preflight.common("common.env", &preflight.token(), "");
    let bot = env_file(preflight.path(), "bot.env", "SERVER_PORT=31001\n");
    let outcome = preflight.run("", &common, &bot);
    assert!(outcome.ok(), "{}", outcome.output);
    let cert = preflight.certs.join("chatbotrs-h3.crt");
    fs::remove_file(&cert).expect("remove cert");
    rejected(
        &preflight.run("", &common, &bot),
        "CHATBOTRS_H3_CERT_FILE is missing",
    );
    let target = secret(&preflight.certs, "target.crt", "cert-pem-fixture", 0o644);
    std::os::unix::fs::symlink(target, &cert).expect("symlink cert");
    rejected(
        &preflight.run("", &common, &bot),
        "CHATBOTRS_H3_CERT_FILE must not be a symlink",
    );
    fs::remove_file(&cert).expect("remove symlink");
    secret(
        &preflight.certs,
        "chatbotrs-h3.crt",
        "cert-pem-fixture",
        0o644,
    );
    secret(&preflight.certs, "chatbotrs-h3.key", "", 0o600);
    rejected(
        &preflight.run("", &common, &bot),
        "CHATBOTRS_H3_KEY_FILE is empty",
    );
}

#[test]
fn checks_healthcheck_ca_file_when_configured() {
    let preflight = Preflight::new();
    let token = preflight.token();
    let common = preflight.common("common.env", &token, "");
    let bot = env_file(preflight.path(), "bot.env", "SERVER_PORT=31001\n");
    let absent = format!(
        "CHATBOTRS_H3_CA_CERT_FILE={} ",
        quote_path(&preflight.path().join("absent-ca.pem"))
    );
    rejected(
        &preflight.run(&absent, &common, &bot),
        "HEALTHCHECK_CA_CERT_FILE must use the unit-owned",
    );
    let common_ca = preflight.common(
        "common-ca.env",
        &token,
        &format!(
            "CHATBOTRS_H3_CA_CERT_FILE={}\n",
            preflight.path().join("absent-common-ca.pem").display()
        ),
    );
    rejected(
        &preflight.run("", &common_ca, &bot),
        "HEALTHCHECK_CA_CERT_FILE must use the unit-owned",
    );
    let host_only = secret(
        preflight.path(),
        "host-only-ca.pem",
        "ca-pem-fixture",
        0o644,
    );
    let host_only = format!("CHATBOTRS_H3_CA_CERT_FILE={} ", quote_path(&host_only));
    rejected(
        &preflight.run(&host_only, &common, &bot),
        "must use the unit-owned",
    );
}

#[test]
fn resolves_compose_default_metrics_path() {
    let dir = temp_dir();
    let common = quote_path(&env_file(dir.path(), "common.env", "SERVER_PORT=31001\n"));
    let outcome = env_lib(&format!(
        "{TOKEN_KEY}= resolve_metrics_auth_token_file {common}"
    ));
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(
        outcome.output.trim(),
        "/etc/stack-secrets/chatbotrs/certs/metrics-auth-token"
    );
    let shell_override = dir.path().join("override-token");
    let outcome = env_lib(&format!(
        "{TOKEN_KEY}={} resolve_metrics_auth_token_file {common}",
        quote_path(&shell_override)
    ));
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(
        outcome.output.trim(),
        shell_override.to_str().expect("UTF-8 path")
    );
}

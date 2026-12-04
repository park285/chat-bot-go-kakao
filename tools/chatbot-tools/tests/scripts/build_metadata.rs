use std::os::unix::fs::MetadataExt;
use std::path::{Path, PathBuf};
use std::process::Command;
use std::time::{Duration, SystemTime};

use tempfile::TempDir;

use crate::support::{Outcome, bash, combined, script, temp_dir, write_file};

const CONFIGURE: &str =
    "\nset -euo pipefail\n. \"$LIB\"\nconfigure_chatbotgo_build_metadata \"$ROOT\"\n";

struct Checkout {
    _dir: TempDir,
    path: PathBuf,
}

fn checkout(name: &str) -> Checkout {
    let dir = temp_dir();
    let path = dir.path().join(name);
    write_file(&path.join("tracked.txt"), &format!("{name}\n"), 0o600);
    write_file(&path.join("VERSION"), "0.1.0\n", 0o600);
    let commit: &[&str] = &[
        "-c",
        "core.hooksPath=/dev/null",
        "-c",
        "user.name=Test User",
        "-c",
        "user.email=test@example.com",
        "commit",
        "-q",
        "-m",
        "initial",
    ];
    for args in [
        &["init", "-q"][..],
        &["add", "tracked.txt", "VERSION"],
        commit,
    ] {
        let mut command = Command::new("git");
        command.args(args).current_dir(&path);
        let outcome = combined(command);
        assert!(outcome.ok(), "git {}: {}", args.join(" "), outcome.output);
    }
    Checkout { _dir: dir, path }
}

fn configure(body: &str, root: &Path, env: &[(&str, &Path)]) -> Outcome {
    let mut command = bash(body);
    command
        .env("LIB", script("scripts/lib/chatbotgo-build-metadata.sh"))
        .env("ROOT", root);
    for (key, value) in env {
        command.env(key, value);
    }
    combined(command)
}

#[test]
fn uses_clean_application_revision() {
    let repo = checkout("chatbotgo");
    let outcome = configure(
        &format!("{CONFIGURE}printf '%s\\n' \"$VERSION\" \"$REVISION\" \"$CREATED\"\n"),
        &repo.path,
        &[],
    );
    assert!(outcome.ok(), "{}", outcome.output);
    let lines: Vec<&str> = outcome.output.trim().lines().collect();
    assert_eq!(lines.len(), 3, "{lines:?}");
    assert_eq!(lines[0], "0.1.0");
    assert_eq!(lines[1].len(), 40, "{}", lines[1]);
    assert!(
        !lines[2].is_empty() && lines[2] != "unknown",
        "{}",
        lines[2]
    );
}

#[test]
fn does_not_rewrite_index() {
    let repo = checkout("chatbotgo");
    let stale = SystemTime::now() - Duration::from_secs(3600);
    std::fs::File::options()
        .write(true)
        .open(repo.path.join("tracked.txt"))
        .and_then(|file| {
            file.set_times(
                std::fs::FileTimes::new()
                    .set_accessed(stale)
                    .set_modified(stale),
            )
        })
        .expect("age tracked file");
    let index = repo.path.join(".git/index");
    let identity = |path: &Path| {
        std::fs::metadata(path)
            .map(|meta| (meta.dev(), meta.ino()))
            .expect("index metadata")
    };
    let before = identity(&index);
    let outcome = configure(CONFIGURE, &repo.path, &[]);
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(
        identity(&index),
        before,
        "build metadata rewrote .git/index"
    );
}

#[test]
fn rejects_version_and_created_overrides() {
    for (key, value) in [("VERSION", "9.9.9"), ("CREATED", "2000-01-01T00:00:00Z")] {
        let repo = checkout("chatbotgo");
        let mut command = bash(CONFIGURE);
        command
            .env("LIB", script("scripts/lib/chatbotgo-build-metadata.sh"))
            .env("ROOT", &repo.path)
            .env(key, value);
        let outcome = combined(command);
        assert!(
            !outcome.ok(),
            "mismatched {key} accepted: {}",
            outcome.output
        );
    }
}

#[test]
fn ignores_sibling_workspaces() {
    let repo = checkout("chatbotgo");
    let shared = checkout("shared-go");
    let client = checkout("iris-client-go");
    write_file(&shared.path.join("dirty.txt"), "dirty\n", 0o600);
    let outcome = configure(
        CONFIGURE,
        &repo.path,
        &[
            ("SHARED_GO_WORKSPACE_PATH", &shared.path),
            ("IRIS_CLIENT_GO_WORKSPACE_PATH", &client.path),
        ],
    );
    assert!(outcome.ok(), "{}", outcome.output);
}

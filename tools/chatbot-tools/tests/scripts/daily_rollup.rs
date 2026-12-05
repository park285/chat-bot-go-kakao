use std::fs::{self, OpenOptions};
use std::io::Write;
use std::path::Path;
use std::process::Command;

use crate::support::{Outcome, combined, exists, read_text, script, temp_dir, write_file};

fn rollup(dir: &Path) -> Outcome {
    let mut command = Command::new("bash");
    command
        .arg(script("scripts/logs/daily-rollup-logs.sh"))
        .arg("once")
        .env("LOG_ROOT", dir.join("logs"))
        .env("LOG_ROLLUP_STATE_DIR", dir.join("state"))
        .env("LOG_ROLLUP_DATE", "2026-06-20")
        .env("LOG_ROLLUP_FILES", "*.log");
    combined(command)
}

#[test]
fn rollup_keeps_long_lived_writer_visible() {
    let dir = temp_dir();
    let log = dir.path().join("logs/bot-chatbotgo.log");
    fs::create_dir_all(dir.path().join("logs/archive")).expect("archive dir");
    write_file(&log, "before-rollup\n", 0o600);
    let mut held = OpenOptions::new().append(true).open(&log).expect("held fd");
    held.write_all(b"held-before\n").expect("held before");
    let outcome = rollup(dir.path());
    assert!(outcome.ok(), "{}", outcome.output);
    held.write_all(b"held-after\n").expect("held after");
    assert!(read_text(&log).contains("held-after\n"));
    assert!(exists(
        &dir.path()
            .join("logs/archive/bot-chatbotgo-2026-06-20.log.tar.gz")
    ));
}

#[test]
fn rollup_refuses_hard_linked_log() {
    let dir = temp_dir();
    let log = dir.path().join("logs/bot.log");
    let alias = dir.path().join("bot-hardlink.log");
    write_file(&log, "preserve-me\n", 0o600);
    fs::hard_link(&log, &alias).expect("hard link");
    let outcome = rollup(dir.path());
    assert!(
        !outcome.ok(),
        "accepted hard-linked log:\n{}",
        outcome.output
    );
    for path in [&log, &alias] {
        assert_eq!(read_text(path), "preserve-me\n");
    }
}

#[test]
fn rollup_leaves_symlink_target_untouched() {
    let dir = temp_dir();
    fs::create_dir_all(dir.path().join("logs/archive")).expect("archive dir");
    let regular = dir.path().join("logs/real-service.log");
    write_file(&regular, "real log line\n", 0o600);
    let target = dir.path().join("outside-target.log");
    write_file(&target, "sensitive-target-must-survive\n", 0o600);
    std::os::unix::fs::symlink(&target, dir.path().join("logs/evil-service.log")).expect("symlink");
    let outcome = rollup(dir.path());
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(read_text(&target), "sensitive-target-must-survive\n");
    assert_eq!(read_text(&regular), "");
}

#[test]
fn rollup_archives_dash_prefixed_log() {
    let dir = temp_dir();
    fs::create_dir_all(dir.path().join("logs/archive")).expect("archive dir");
    let log = dir.path().join("logs/--service.log");
    write_file(&log, "dash log line\n", 0o600);
    let outcome = rollup(dir.path());
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(read_text(&log), "");
    assert!(exists(
        &dir.path()
            .join("logs/archive/--service-2026-06-20.log.tar.gz")
    ));
}

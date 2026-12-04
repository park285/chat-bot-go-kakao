use std::collections::BTreeMap;
use std::path::Path;

use crate::support::{
    Outcome, bash, combined, exists, mode, quote_path, read_text, repo_root, temp_dir, write_file,
};

const QUADLET_GENERATOR: &str = "/usr/libexec/podman/quadlet";

pub fn deploy_libs(body: &str) -> Outcome {
    let root = repo_root();
    let mut prefix = format!("set -euo pipefail\nROOT_DIR={}\n", quote_path(&root));
    for lib in [
        "chatbotgo-runtime-env.sh",
        "chatbotgo-image-candidate.sh",
        "chatbotgo-quadlet.sh",
    ] {
        prefix.push_str("source ");
        prefix.push_str(&quote_path(&root.join("scripts/lib").join(lib)));
        prefix.push('\n');
    }
    combined(bash(&format!("{prefix}{body}")))
}

const INSTALL_AND_GENERATE: &str = r#"
install_chatbotgo_quadlet_units
for unit in chatbotgo-{bot,bot-preflight}; do
  dir="${CHATBOTGO_QUADLET_DIR%/*}/$unit.container.d"
  install -d -m 0755 "$dir"
  printf '[Container]\nSecurityLabelLevel=s0:c902,c903\n' | install -m 0644 /dev/stdin "$dir/50-mcs-level.conf"
done
mkdir "$attempt/live"
QUADLET_UNIT_DIRS="${CHATBOTGO_QUADLET_DIR%/*}" "$CHATBOTGO_QUADLET_GENERATOR" -no-kmsg-log "$attempt/live"
for unit in "$attempt/live/"*.service; do
  printf -- '---%s---\n' "${unit##*/}"
  grep '^ExecStart=' "$unit"
done
"#;

fn exec_starts(output: &str) -> BTreeMap<String, String> {
    let mut starts = BTreeMap::new();
    let mut unit = String::new();
    for line in output.lines() {
        if let Some(name) = line.strip_prefix("---") {
            name.trim_end_matches("---").clone_into(&mut unit);
        } else if let Some(args) = line.strip_prefix("ExecStart=").filter(|_| !unit.is_empty()) {
            starts.insert(unit.clone(), args.to_owned());
        }
    }
    starts
}

fn install_fixture() -> BTreeMap<String, String> {
    assert!(
        Path::new(QUADLET_GENERATOR).exists(),
        "Podman Quadlet generator required"
    );
    let dir = temp_dir();
    let attempt = temp_dir();
    let target = dir.path().join("etc/containers/systemd/chat-bot-go-kakao");
    let stale = target.join("chatbotgo-valkey.container");
    write_file(&stale, "[Container]\nImage=localhost/removed:1\n", 0o600);
    let outcome = deploy_libs(&format!(
        "CHATBOTGO_QUADLET_DIR={}\nattempt={}\n{INSTALL_AND_GENERATE}",
        quote_path(&target),
        quote_path(attempt.path())
    ));
    assert!(outcome.ok(), "install/dry-run failed: {}", outcome.output);
    assert!(!exists(&stale), "stale unit survived reinstall");
    exec_starts(&outcome.output)
}

fn assert_args(starts: &BTreeMap<String, String>, unit: &str, want: &[&str], forbidden: &[&str]) {
    let args = starts
        .get(unit)
        .unwrap_or_else(|| panic!("generator output is missing {unit}"));
    for fragment in want {
        assert!(args.contains(fragment), "{unit} is missing {fragment}");
    }
    for fragment in forbidden {
        assert!(
            !args.contains(fragment),
            "{unit} must not reference {fragment}"
        );
    }
}

#[test]
fn install_separates_credentials() {
    let starts = install_fixture();
    assert_eq!(
        starts.keys().map(String::as_str).collect::<Vec<_>>(),
        [
            "chatbotgo-bot-preflight.service",
            "chatbotgo-bot.service",
            "chatbotgo-network.service"
        ]
    );
    for unit in ["chatbotgo-bot.service", "chatbotgo-bot-preflight.service"] {
        assert_args(
            &starts,
            unit,
            &["--security-opt label=level:s0:c902,c903 "],
            &[],
        );
    }
    assert_args(
        &starts,
        "chatbotgo-bot.service",
        &[
            "--env-file /etc/stack-secrets/chatbotgo/bot.env",
            "--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env",
            "--user ${CHATBOTGO_UID}:${CHATBOTGO_GID}",
        ],
        &[
            "/etc/stack-secrets/chatbotgo/migrator",
            "common.env",
            "PGAPPNAME",
        ],
    );
    assert_args(
        &starts,
        "chatbotgo-bot-preflight.service",
        &[
            "--env-file /etc/stack-secrets/chatbotgo/bot.env",
            "--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env.candidate",
        ],
        &[
            "/etc/stack-secrets/chatbotgo/migrator",
            "common.env",
            "--publish",
        ],
    );
}

#[test]
fn install_keeps_previous_units_when_dry_run_fails() {
    let dir = temp_dir();
    let target = dir.path().join("systemd/chat-bot-go-kakao");
    let previous = target.join("chatbotgo-bot.container");
    write_file(&previous, "previous", 0o600);
    let outcome = deploy_libs(&format!(
        "CHATBOTGO_QUADLET_DIR={}\nCHATBOTGO_QUADLET_GENERATOR=false\ninstall_chatbotgo_quadlet_units\n",
        quote_path(&target)
    ));
    assert!(
        !outcome.ok() && outcome.contains("nothing was installed"),
        "{}",
        outcome.output
    );
    assert_eq!(read_text(&previous), "previous");
}

struct Rendering {
    common: &'static str,
    shell: &'static str,
    want: &'static [&'static str],
    error: &'static str,
}

impl Rendering {
    fn check(&self) {
        let dir = temp_dir();
        let common = dir.path().join("common.env");
        write_file(&common, self.common, 0o600);
        let out = dir.path().join("state/bot-interpolated.env");
        let outcome = deploy_libs(&format!(
            "CHATBOTGO_COMMON_ENV_FILE={}\n{}render_chatbotgo_bot_interpolated_env\nwrite_chatbotgo_bot_interpolated_env {}\n",
            quote_path(&common),
            self.shell,
            quote_path(&out)
        ));
        assert!(
            !outcome.contains("secret-canary") && !outcome.contains("superuser-canary"),
            "{}",
            outcome.output
        );
        if !self.error.is_empty() {
            assert!(
                !outcome.ok() && outcome.contains(self.error),
                "want {}: {}",
                self.error,
                outcome.output
            );
            return;
        }
        assert!(outcome.ok(), "{}", outcome.output);
        assert_rendered(&out, self.want);
    }
}

fn assert_rendered(out: &Path, want: &[&str]) {
    let rendered = read_text(out);
    for line in want {
        assert!(rendered.contains(line), "rendered env is missing {line:?}");
    }
    assert!(!rendered.contains("POSTGRES_PASSWORD"));
    assert_eq!(mode(out), 0o600);
}

#[test]
fn bot_interpolated_env_matches_compose_semantics() {
    let cases = [
        Rendering {
            common: "IMAGE_QUOTA_DAILY=\"10\"\nOPENAI_API_KEY='secret-canary'\nPOSTGRES_PASSWORD=superuser-canary\n",
            shell: "",
            want: &[
                "IMAGE_QUOTA_DAILY=10\n",
                "OPENAI_API_KEY=secret-canary\n",
                "LOG_MAX_SIZE_MB=5\n",
                "LOG_LEVEL=\n",
                "CHAT_PROVIDER=vertex\n",
                "CHAT_MODEL=gemini-4-neon\n",
                "HEALTHCHECK_SERVER_NAME=chatbotgo.kapu.ts.net\n",
            ],
            error: "",
        },
        Rendering {
            common: "IMAGE_QUOTA_DAILY=10\nCHAT_MODEL=leftover-model\nCHATBOTGO_CHAT_PROVIDER=openai\n",
            shell: "IMAGE_QUOTA_DAILY=25 ",
            want: &[
                "IMAGE_QUOTA_DAILY=25\n",
                "CHAT_PROVIDER=openai\n",
                "CHAT_MODEL=gemini-4-neon\n",
            ],
            error: "",
        },
        Rendering {
            common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=secret-canary\n",
            shell: "OPENAI_API_KEY= OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai ",
            want: &[
                "OPENAI_API_KEY=\n",
                "OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai\n",
            ],
            error: "",
        },
        Rendering {
            common: "LOG_LEVEL=debug\n",
            shell: "",
            want: &[],
            error: "IMAGE_QUOTA_DAILY must be set",
        },
    ];
    for case in &cases {
        case.check();
    }
}

const FAKE_PODMAN: &str = r#"
fixture_bot='cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc'
fixture_running='085329dbeb20e68f3eb57a46c47b3b38f9bf912163897e64d1a6dd6fab9c31d0'
podman() {
  case "$1 ${2:-}" in
    "inspect --format") printf '%s\n' "$fixture_running" ;;
    "image inspect")
      case "$4|$5" in
        '{{.Id}}|localhost/chat-bot-go-kakao-chatbotgo-bot:local') printf '%s\n' "$fixture_bot" ;;
        '{{.Id}}|'*) return 125 ;;
        '{{.Os}}/{{.Architecture}}|'*) printf '%s\n' "${FIXTURE_PLATFORM:-linux/arm64}" ;;
        *) return 98 ;;
      esac ;;
    *) return 99 ;;
  esac
}
verify_container_image_provenance() { :; }
CHATBOTGO_TARGET_PLATFORM=linux/arm64
CHATBOTGO_IMAGE_REF=localhost/chat-bot-go-kakao-chatbotgo-bot:local
"#;

#[test]
fn image_binding() {
    let cases = [
        (
            "resolve_and_bind_chatbotgo_candidate_image\n[[ $CHATBOTGO_CANDIDATE_IMAGE_ID == sha256:$fixture_bot ]]\n",
            "",
        ),
        (
            "FIXTURE_PLATFORM=linux/amd64\nresolve_and_bind_chatbotgo_candidate_image\n",
            "does not match target linux/arm64",
        ),
        (
            "fixture_running=$fixture_bot\nCHATBOTGO_CANDIDATE_IMAGE_ID=sha256:$fixture_bot\nverify_running_chatbotgo_candidate_image chatbotgo-bot\n",
            "",
        ),
        (
            "CHATBOTGO_CANDIDATE_IMAGE_ID=sha256:$fixture_bot\nverify_running_chatbotgo_candidate_image chatbotgo-bot\n",
            "differs from the bound candidate",
        ),
    ];
    for (body, error) in cases {
        let outcome = deploy_libs(&format!("{FAKE_PODMAN}{body}"));
        if error.is_empty() {
            assert!(outcome.ok(), "{body}: {}", outcome.output);
        } else {
            assert!(
                !outcome.ok() && outcome.contains(error),
                "want {error}: {}",
                outcome.output
            );
        }
    }
}

#[test]
fn state_file_rejects_unsafe_values() {
    let dir = temp_dir();
    let state = dir.path().join("state");
    let prefix = format!(
        "CHATBOTGO_STATE_DIR={}\nCHATBOTGO_STATE_FILE=\"$CHATBOTGO_STATE_DIR/quadlet.env\"\n",
        quote_path(&state)
    );
    let outcome = deploy_libs(&format!(
        "{prefix}write_chatbotgo_state_file CHATBOTGO_UID=1000 TAILSCALE_BIND_IP=192.0.2.10\n"
    ));
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(mode(&state.join("quadlet.env")), 0o600);
    for value in [
        "'CHATBOTGO_ROOT=/opt/with space'",
        "'CHATBOTGO_ROOT=$HOME'",
        "'CHATBOTGO_IMAGE='",
    ] {
        let outcome = deploy_libs(&format!("{prefix}write_chatbotgo_state_file {value}\n"));
        assert!(
            !outcome.ok(),
            "unsafe state {value} was accepted: {}",
            outcome.output
        );
    }
}

#[test]
fn writer_stop_distinguishes_container_presence() {
    let cases = [
        ("podman() { return 1; }", false),
        ("podman() { return 125; }", true),
        (
            "podman() { if [[ $1 == container ]]; then return 0; fi; printf exited; }",
            false,
        ),
        (
            "podman() { if [[ $1 == container ]]; then return 0; fi; printf running; }",
            true,
        ),
    ];
    for (fake, rejected) in cases {
        let outcome = deploy_libs(&format!(
            "systemctl() {{ :; }}\n{fake}\nstop_chatbotgo_writer\n"
        ));
        assert_eq!(!outcome.ok(), rejected, "{fake}: {}", outcome.output);
    }
}

#[test]
fn keeps_recovery_generation() {
    let dir = temp_dir();
    let state = dir.path();
    write_file(&state.join("quadlet.env"), "GENERATION=second\n", 0o600);
    write_file(&state.join("bot.env"), "IMAGE_QUOTA_DAILY=12\n", 0o600);
    let outcome = deploy_libs(&format!(
        r#"CHATBOTGO_STATE_DIR={}
CHATBOTGO_STATE_FILE="$CHATBOTGO_STATE_DIR/quadlet.env"
CHATBOTGO_BOT_INTERPOLATED_ENV_FILE="$CHATBOTGO_STATE_DIR/bot.env"
CHATBOTGO_QUADLET_DIR="$CHATBOTGO_STATE_DIR/systemd/chat-bot-go-kakao"
keep_previous_chatbotgo_host_files
printf 'GENERATION=third\n' >"$CHATBOTGO_STATE_FILE"
preserve_previous_chatbotgo_install
"#,
        quote_path(state)
    ));
    assert!(outcome.ok(), "{}", outcome.output);
    assert_eq!(
        read_text(&state.join("quadlet.env.rollback")),
        "GENERATION=second\n"
    );
    assert_eq!(
        read_text(&state.join("bot.env.rollback")),
        "IMAGE_QUOTA_DAILY=12\n"
    );
}

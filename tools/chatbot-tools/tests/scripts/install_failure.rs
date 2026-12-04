use crate::fakes;
use crate::flow::{Flow, NEW_IMAGE, OLD_IMAGE, absent, image};
use crate::support::{look_path, quote_path, write_file};

#[test]
fn restores_units_when_publication_fails() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    let marker = flow.quadlet_dir.join("previous-install");
    write_file(&marker, "retained", 0o600);
    let state_before = flow.state();
    flow.fake_bin(
        "mv",
        &format!(
            "#!/usr/bin/env bash\nset -euo pipefail\nif [[ \"${{2:-}}\" == */.chatbotgo-quadlet.* && \"${{2:-}}\" != */.chatbotgo-quadlet.previous ]]; then\n  echo 'injected unit publication failure' >&2\n  exit 73\nfi\nexec {} \"$@\"\n",
            quote_path(&look_path("mv"))
        ),
    );
    let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
    assert!(
        !outcome.ok() && outcome.contains("injected unit publication failure"),
        "{}",
        outcome.output
    );
    assert!(marker.exists());
    assert_eq!(flow.state(), state_before);
    assert!(flow.exists("bot-active"));
}

#[test]
fn rejects_partial_host_state_snapshot() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    let marker = flow.quadlet_dir.join("previous-install");
    write_file(&marker, "retained", 0o600);
    let state_before = flow.state();
    flow.fake_bin(
        "cp",
        &format!(
            "#!/usr/bin/env bash\nset -euo pipefail\nif [[ \"${{@: -2:1}}\" == \"$FAKE_STATE_FILE\" ]]; then\n  printf partial >\"${{@: -1}}\"\n  echo 'injected host snapshot failure' >&2\n  exit 73\nfi\nexec {} \"$@\"\n",
            quote_path(&look_path("cp"))
        ),
    );
    let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
    assert!(
        !outcome.ok() && outcome.contains("injected host snapshot failure"),
        "{}",
        outcome.output
    );
    assert!(marker.exists());
    assert_eq!(flow.state(), state_before);
    assert!(flow.exists("bot-active"));
    assert!(absent(&flow.state_dir().join("quadlet.env.previous")));
}

#[test]
fn publishes_no_units_when_initial_mask_fails() {
    let flow = Flow::new();
    flow.fake_bin(
        "systemctl",
        &fakes::SYSTEMCTL.replacen(
            "  mask)\n",
            "  mask)\n    echo 'injected initial mask failure' >&2; exit 73\n",
            1,
        ),
    );
    let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
    assert!(
        !outcome.ok() && outcome.contains("injected initial mask failure"),
        "{}",
        outcome.output
    );
    assert!(absent(&flow.quadlet_dir.join("chatbotgo-bot.container")));
    assert!(absent(&flow.state_file));
}

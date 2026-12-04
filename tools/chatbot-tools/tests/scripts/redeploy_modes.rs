use crate::flow::{BOT_SERVICE, Flow, NEW_IMAGE, OLD_IMAGE, absent, count, image};
use crate::support::{read_text, write_file};

#[test]
fn refuses_state_without_deployed_bot_image() {
    for image_line in [
        "",
        "CHATBOTGO_IMAGE=",
        "CHATBOTGO_IMAGE= ",
        &format!("CHATBOTGO_IMAGE=\"{OLD_IMAGE}\""),
    ] {
        let flow = Flow::new();
        flow.must_deploy(&[&image(OLD_IMAGE)]);
        let state = flow.state();
        let mut kept: Vec<&str> = state
            .trim_end_matches('\n')
            .split('\n')
            .filter(|line| !line.starts_with("CHATBOTGO_IMAGE="))
            .collect();
        if !image_line.is_empty() {
            kept.push(image_line);
        }
        write_file(&flow.state_file, &(kept.join("\n") + "\n"), 0o600);
        let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
        let events = flow.events();
        assert!(
            !outcome.ok() && outcome.contains("CHATBOTGO_IMAGE is unreadable"),
            "{image_line:?}: {}",
            outcome.output
        );
        assert_eq!(
            count(&events, "quadlet -dryrun") + count(&events, "systemctl"),
            0,
            "{}",
            events.join("\n")
        );
    }
}

#[test]
fn requires_host_mcs_policy_before_install() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    std::fs::remove_dir_all(flow.mcs_policy_dir("chatbotgo-bot-preflight")).expect("remove policy");
    let state_before = flow.state();
    let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
    assert!(
        !outcome.ok() && outcome.contains("chatbotgo-bot-preflight has no host MCS policy"),
        "{}",
        outcome.output
    );
    let events = flow.events();
    assert!(
        !events
            .iter()
            .any(|event| event.starts_with("quadlet ") || event.starts_with("systemctl mask")),
        "{}",
        events.join("\n")
    );
    assert_eq!(flow.state(), state_before);
    assert!(flow.exists("bot-active"));
}

#[test]
fn operator_mask_keeps_current_install_as_rollback() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(&"a".repeat(64))]);
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    let current = flow.state();
    std::fs::remove_file(flow.fake_state.join("bot-active")).expect("remove active");
    write_file(&flow.fake_state.join("bot-masked"), "", 0o600);
    let rollback = flow.state_file.with_extension("env.rollback");
    for attempt in 0..2 {
        let outcome = flow.deploy(&[&image(NEW_IMAGE), &format!("FAKE_FAIL_UNIT={BOT_SERVICE}")]);
        assert!(
            !outcome.ok() && flow.exists("bot-masked") && !flow.exists("bot-active"),
            "attempt {attempt}: {}",
            outcome.output
        );
        assert_eq!(read_text(&rollback), current, "attempt {attempt}");
    }
}

#[test]
fn retires_postgres_era_install() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    let legacy = format!(
        "POSTGRES_IMAGE=sha256:085329dbeb20e68f3eb57a46c47b3b38f9bf912163897e64d1a6dd6fab9c31d0\nCHATBOTGO_POSTGRES_CONFIG_DIGEST={}\n",
        "d".repeat(64)
    );
    write_file(&flow.state_file, &(flow.state() + &legacy), 0o600);
    let retired = [
        "chatbotgo-postgres.container",
        "chatbotgo-pgdata19.volume",
        "chatbotgo-db-migrate.container",
    ];
    for unit in retired {
        write_file(&flow.quadlet_dir.join(unit), "[Unit]\n", 0o644);
    }
    let policy = flow
        .mcs_policy_dir("chatbotgo-postgres")
        .join("50-mcs-level.conf");
    write_file(
        &policy,
        "[Container]\nSecurityLabelLevel=s0:c902,c903\n",
        0o644,
    );
    let events = flow.must_deploy(&[&image(NEW_IMAGE)]);
    assert_upgraded(&flow, &events, &retired);
    assert!(policy.is_file());
    assert!(
        read_text(&flow.state_dir().join("quadlet.env.rollback"))
            .contains("CHATBOTGO_POSTGRES_CONFIG_DIGEST=")
    );
}

fn assert_upgraded(flow: &Flow, events: &[String], retired: &[&str]) {
    assert_eq!(
        flow.state_image(),
        format!("sha256:{NEW_IMAGE}"),
        "{}",
        events.join("\n")
    );
    assert!(flow.exists("bot-active") && !flow.exists("bot-masked"));
    assert!(!flow.state().contains("POSTGRES"), "{}", flow.state());
    for unit in retired {
        assert!(
            absent(&flow.quadlet_dir.join(unit)),
            "retired unit {unit} stayed installed"
        );
    }
    assert!(
        !events.iter().any(|event| event.contains("postgres")),
        "{}",
        events.join("\n")
    );
}

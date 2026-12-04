use crate::flow::{
    BOT_SERVICE, FRESH_INSTALL, Flow, NEW_IMAGE, NO_BUILD, OLD_IMAGE, absent, image,
};
use crate::support::read_text;

fn rollback(flow: &Flow) -> String {
    read_text(&flow.state_dir().join("quadlet.env.rollback"))
}

#[test]
fn holds_candidate_after_activation_failure() {
    let cases = [
        ("FAKE_FAIL_UNMASK=1".to_owned(), 23),
        (format!("FAKE_FAIL_UNIT={BOT_SERVICE}"), 1),
        ("FAKE_BOT_HEALTH=unhealthy".to_owned(), 1),
        (format!("FAKE_RUNNING_BOT_IMAGE=sha256:{OLD_IMAGE}"), 1),
    ];
    for (env, code) in cases {
        let flow = Flow::new();
        flow.must_deploy(&[&image(OLD_IMAGE)]);
        let state_before = flow.state();
        let outcome = flow.deploy(&[&image(NEW_IMAGE), &env]);
        flow.assert_no_secret_exposure(&outcome.output);
        assert_eq!(outcome.code(), Some(code), "{env}: {}", outcome.output);
        assert!(
            !flow.exists("bot-active") && flow.exists("bot-masked"),
            "{env}: {}",
            outcome.output
        );
        assert_eq!(flow.state_image(), format!("sha256:{NEW_IMAGE}"));
        assert_eq!(rollback(&flow), state_before);
    }
}

#[test]
fn rerun_after_activation_failure_keeps_rollback_generation() {
    let flow = Flow::new();
    flow.must_deploy(&[&image(OLD_IMAGE)]);
    let state_before = flow.state();
    let outcome = flow.deploy(&[&image(NEW_IMAGE), &format!("FAKE_FAIL_UNIT={BOT_SERVICE}")]);
    assert!(
        !outcome.ok() && !flow.exists("bot-active"),
        "{}",
        outcome.output
    );
    let events = flow.must_deploy(&[&image(NEW_IMAGE)]);
    assert!(
        flow.exists("bot-active") && !flow.exists("bot-masked"),
        "{}",
        events.join("\n")
    );
    assert_eq!(flow.state_image(), format!("sha256:{NEW_IMAGE}"));
    assert_eq!(rollback(&flow), state_before);
    assert!(absent(&flow.state_dir().join(".activation.pending")));
}

#[test]
fn reports_unconfirmed_activation_hold() {
    let flow = Flow::new();
    let outcome = flow.deploy_with(
        &[NO_BUILD, FRESH_INSTALL],
        &[
            &image(NEW_IMAGE),
            &format!("FAKE_FAIL_UNIT={BOT_SERVICE}"),
            "FAKE_FAIL_ACTIVE_BOT_STOP=1",
        ],
    );
    flow.assert_no_secret_exposure(&outcome.output);
    assert_eq!(outcome.code(), Some(1), "{}", outcome.output);
    assert!(
        flow.exists("bot-active") && !flow.exists("bot-masked"),
        "{}",
        outcome.output
    );
    assert!(
        outcome.contains("writer hold is unconfirmed"),
        "{}",
        outcome.output
    );
}

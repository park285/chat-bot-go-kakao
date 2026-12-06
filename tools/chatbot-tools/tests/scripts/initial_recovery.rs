use crate::fakes;
use crate::flow::{
    FRESH_INSTALL, Flow, NEW_IMAGE, NO_BUILD, OLD_IMAGE, STATE_INIT, absent, count, image,
};
use crate::support::{look_path, quote_path, read_text, write_file};

#[derive(Clone, Copy)]
enum Absence {
    MissingDeployedState,
    MaskedDeployedState,
    RunningOrphan,
    UnknownContainer,
    FailedManager,
}

fn prepare(flow: &Flow, absence: Absence) -> (String, Vec<String>) {
    match absence {
        Absence::MissingDeployedState | Absence::MaskedDeployedState => {
            flow.must_deploy(&[&image(OLD_IMAGE)]);
            let unit = read_text(&flow.quadlet_dir.join("chatbotrs-bot.container"));
            std::fs::remove_file(&flow.state_file).expect("remove state");
            if matches!(absence, Absence::MaskedDeployedState) {
                write_file(&flow.fake_state.join("bot-masked"), "", 0o600);
                std::fs::remove_file(flow.fake_state.join("bot-active")).expect("remove active");
            }
            (unit, Vec::new())
        }
        Absence::RunningOrphan => {
            write_file(&flow.fake_state.join("bot-active"), "", 0o600);
            (String::new(), Vec::new())
        }
        Absence::UnknownContainer => (String::new(), vec!["FAKE_BOT_EXISTS_STATUS=125".to_owned()]),
        Absence::FailedManager => {
            flow.fake_bin(
                "systemctl",
                &fakes::SYSTEMCTL.replacen(
                    "  show)\n",
                    "  show)\n    echo not-found; exit 73\n",
                    1,
                ),
            );
            (String::new(), Vec::new())
        }
    }
}

#[test]
fn initial_installation_requires_confirmed_absence() {
    for absence in [
        Absence::MissingDeployedState,
        Absence::MaskedDeployedState,
        Absence::RunningOrphan,
        Absence::UnknownContainer,
        Absence::FailedManager,
    ] {
        let flow = Flow::new();
        let (unit, extras) = prepare(&flow, absence);
        let mut env = vec![image(NEW_IMAGE)];
        env.extend(extras);
        let env: Vec<&str> = env.iter().map(String::as_str).collect();
        let outcome = flow.deploy_with(&[NO_BUILD, FRESH_INSTALL], &env);
        assert!(
            !outcome.ok(),
            "unconfirmed absence classified as initial installation:\n{}",
            outcome.output
        );
        assert!(absent(&flow.state_file));
        assert_eq!(count(&flow.events(), "systemctl mask"), 0);
        if !unit.is_empty() {
            assert_eq!(
                read_text(&flow.quadlet_dir.join("chatbotrs-bot.container")),
                unit
            );
        }
    }
}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Boundary {
    Mask,
    MaskResult,
    UnitPublication,
}

fn interrupted(boundary: Boundary) -> Flow {
    let flow = Flow::new();
    let mut systemctl = fakes::SYSTEMCTL.to_owned();
    match boundary {
        Boundary::Mask => {
            systemctl = systemctl.replacen(
                "touch \"$s/bot-masked\"",
                "touch \"$s/bot-masked\"\n    kill -KILL \"$PPID\"",
                1,
            );
        }
        Boundary::MaskResult => {
            systemctl = systemctl.replacen(
                "touch \"$s/bot-masked\"",
                "touch \"$s/bot-masked\"\n    exit 73",
                1,
            );
        }
        Boundary::UnitPublication => {
            let mv = quote_path(&look_path("mv"));
            flow.fake_bin(
                "mv",
                &format!(
                    "#!/usr/bin/env bash\nset -euo pipefail\nif [[ \"${{!#}}\" == \"$FAKE_QUADLET_DIR\" ]]; then\n  {mv} \"$@\"\n  kill -KILL \"$PPID\"\n  exit 0\nfi\nexec {mv} \"$@\"\n"
                ),
            );
        }
    }
    flow.fake_bin("systemctl", &systemctl);
    let outcome = flow.deploy(&[&image(NEW_IMAGE)]);
    assert!(
        !outcome.ok() && flow.exists("bot-masked"),
        "interrupted boundary not reached: {}",
        outcome.output
    );
    assert!(absent(&flow.state_file));
    flow.fake_bin("systemctl", fakes::SYSTEMCTL);
    if boundary == Boundary::UnitPublication {
        std::fs::remove_file(flow.root.join("fake-bin/mv")).expect("remove fake mv");
    }
    flow
}

#[test]
fn initial_installation_resumes_recorded_preparation() {
    for boundary in [
        Boundary::Mask,
        Boundary::MaskResult,
        Boundary::UnitPublication,
    ] {
        let flow = interrupted(boundary);
        flow.must_deploy(&[&image(NEW_IMAGE)]);
        assert!(!flow.exists("bot-masked") && flow.exists("bot-active"));
        assert!(absent(&flow.state_dir().join(".fresh-install.pending")));
    }
}

#[test]
fn initial_installation_resumes_after_preflight_failure() {
    let flow = Flow::new();
    let args = [NO_BUILD, FRESH_INSTALL];
    let outcome = flow.deploy_with(
        &args,
        &[
            &image(NEW_IMAGE),
            "FAKE_FAIL_UNIT=chatbotrs-bot-preflight.service",
        ],
    );
    assert!(
        !outcome.ok()
            && !flow.exists("bot-active")
            && !flow.state_db_exists()
            && count(&flow.events(), STATE_INIT) == 0,
        "{}",
        outcome.output
    );
    flow.must_deploy_with(&args, &[&image(NEW_IMAGE)]);
    assert!(flow.exists("bot-active") && !flow.exists("bot-masked"));
    assert!(absent(&flow.state_dir().join(".fresh-install.pending")));
}

#[test]
fn initial_recovery_rejects_another_candidate() {
    let flow = interrupted(Boundary::Mask);
    let outcome = flow.deploy(&[&image(OLD_IMAGE)]);
    assert!(
        !outcome.ok() && outcome.contains("refusing fresh-install classification"),
        "{}",
        outcome.output
    );
    assert!(flow.exists("bot-masked"));
    assert_eq!(count(&flow.events(), "systemctl unmask"), 0);
}

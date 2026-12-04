use super::super::flags::{FlagSet, Kind, Rejection, Spec};

const SPECS: &[Spec] = &[
    Spec {
        name: "ids",
        kind: Kind::Text,
        usage: "ids",
    },
    Spec {
        name: "fresh-install",
        kind: Kind::Switch,
        usage: "fresh",
    },
];

fn parse(args: &[&str]) -> Result<super::super::flags::Parsed, Rejection> {
    let set = FlagSet {
        name: "bot",
        specs: SPECS,
    };
    let args: Vec<String> = args.iter().map(|arg| (*arg).to_owned()).collect();
    set.parse(&args)
}

#[test]
fn values_and_switches_parse_in_every_spelling() {
    let parsed = parse(&["--ids=1,2", "-fresh-install", "rest"]).expect("parse");
    assert_eq!(parsed.text("ids"), "1,2");
    assert!(parsed.switch("fresh-install"));
    assert_eq!(parsed.rest, ["rest"]);
    let spaced = parse(&["-ids", "-x", "--", "-fresh-install"]).expect("parse");
    assert_eq!(spaced.text("ids"), "-x");
    assert!(!spaced.switch("fresh-install"));
    assert_eq!(spaced.rest, ["-fresh-install"]);
}

#[test]
fn long_argument_lists_parse_in_linear_time() {
    let mut args = vec!["-fresh-install"; 200_000];
    args.push("--ids=1");
    let huge = "9".repeat(1 << 20);
    let with_huge = format!("-ids={huge}");
    args.push(&with_huge);
    let started = std::time::Instant::now();
    let parsed = parse(&args).expect("parse");
    let elapsed = started.elapsed();
    assert_eq!(parsed.text("ids").len(), 1 << 20);
    assert!(parsed.switch("fresh-install"));
    assert!(elapsed < std::time::Duration::from_secs(5), "{elapsed:?}");
}

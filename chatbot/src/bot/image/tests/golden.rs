use serde::Deserialize;
use tokio::task::JoinSet;

use super::scenario::{Case, Observed, run};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");

#[derive(Debug, Deserialize)]
#[serde(deny_unknown_fields)]
struct Entry {
    name: String,
    case: Case,
    expect: Observed,
    #[serde(default)]
    previous: Option<Observed>,
    #[serde(default)]
    reason: Option<String>,
}

fn entries() -> Vec<Entry> {
    GOLDEN
        .lines()
        .filter(|line| !line.trim().is_empty())
        .map(|line| serde_json::from_str(line).expect("golden entry"))
        .collect()
}

#[test]
fn intended_differences_carry_previous_and_reason() {
    let entries = entries();
    assert!(entries.len() >= 100, "golden file must stay populated");
    for entry in &entries {
        assert_eq!(
            entry.previous.is_some(),
            entry.reason.is_some(),
            "{}: an intended difference needs both previous and reason",
            entry.name
        );
        assert_ne!(
            entry.previous.as_ref(),
            Some(&entry.expect),
            "{}",
            entry.name
        );
    }
}

#[tokio::test]
async fn golden_cases_keep_their_recorded_outcomes() {
    let mut cases = JoinSet::new();
    for entry in entries() {
        cases.spawn(async move {
            let observed = run(&entry.case).await;
            (entry.name, entry.expect, observed)
        });
    }
    while let Some(joined) = cases.join_next().await {
        let (name, expect, observed) = joined.expect("golden case");
        assert_eq!(observed, expect, "{name}");
    }
}

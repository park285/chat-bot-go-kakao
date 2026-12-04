use std::collections::BTreeMap;

use serde::Deserialize;
use serde_json::Value;
use tokio_util::sync::CancellationToken;

use super::super::Production;
use super::support::{Fixture, run};

const GOLDEN: &str = include_str!("../testdata/startup.jsonl");

#[derive(Deserialize)]
struct Row {
    name: String,
    args: Vec<String>,
    #[serde(default)]
    unset: Vec<String>,
    #[serde(default)]
    set: BTreeMap<String, String>,
    #[serde(default)]
    fresh: Option<String>,
    code: u8,
    stderr: Vec<Value>,
    #[serde(default)]
    stdout: Option<Value>,
}

fn normalized(text: &str, directory: &str) -> Vec<Value> {
    text.lines()
        .filter(|line| !line.is_empty())
        .map(|line| {
            let line = line.replace(directory, "<DIR>");
            match serde_json::from_str::<Value>(&line) {
                Ok(Value::Object(mut fields)) => {
                    fields.remove("time");
                    fields.remove("source");
                    Value::Object(fields)
                }
                _ => Value::String(line),
            }
        })
        .collect()
}

async fn replay(row: &Row) -> Option<String> {
    let mut fixture = Fixture::new();
    for name in &row.unset {
        fixture.vars.remove(name);
    }
    for (name, value) in &row.set {
        fixture.set(name, value);
    }
    let args: Vec<&str> = std::iter::once("chat-bot")
        .chain(row.args.iter().map(String::as_str))
        .collect();
    if row.fresh.as_deref() == Some("existing") {
        let seeded = run(
            fixture.env(),
            &["chat-bot", "--fresh-install"],
            Production,
            CancellationToken::new(),
        )
        .await;
        assert_eq!(seeded.code, 0, "{}: {}", row.name, seeded.stderr);
    }
    let outcome = run(fixture.env(), &args, Production, CancellationToken::new()).await;
    let directory = fixture
        .directory
        .path()
        .to_str()
        .expect("utf-8 path")
        .to_owned();
    let stderr = normalized(&outcome.stderr, &directory);
    let stdout = row
        .stdout
        .as_ref()
        .map(|_| serde_json::from_str::<Value>(&outcome.stdout).expect("stdout json"));
    let observed = (outcome.code, &stderr, stdout.as_ref());
    (observed != (row.code, &row.stderr, row.stdout.as_ref()))
        .then(|| format!("{}: {observed:?}", row.name))
}

#[tokio::test]
async fn startup_outcomes_match_the_golden_corpus() {
    let mut mismatches = Vec::new();
    for line in GOLDEN.lines() {
        let row: Row = serde_json::from_str(line).expect("golden row");
        mismatches.extend(replay(&row).await);
    }
    assert_eq!(mismatches, Vec::<String>::new());
}

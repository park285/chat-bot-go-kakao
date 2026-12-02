use std::collections::HashMap;
use std::num::NonZeroUsize;
use std::sync::Mutex;
use std::thread;

use serde::Deserialize;

use super::super::{Evaluation, ProtectedGuard, check};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const GOLDEN_MAX_BYTES: usize = 256 << 10;
const _: () = assert!(GOLDEN.len() <= GOLDEN_MAX_BYTES);

type Sets = HashMap<String, Vec<String>>;

#[derive(Deserialize)]
#[serde(untagged)]
enum Record {
    Set { set: String, texts: Vec<String> },
    Case(Box<Case>),
}

#[derive(Deserialize)]
struct Case {
    id: String,
    set: Option<String>,
    text: String,
    repeat: Option<usize>,
    #[serde(flatten)]
    outcome: Outcome,
    origin: Origin,
    reason: Option<String>,
    go: Option<Outcome>,
}

#[derive(Deserialize, Clone, Copy, PartialEq, Eq)]
#[serde(rename_all = "lowercase")]
enum Origin {
    Go,
    Rust,
}

#[derive(Deserialize, Debug, Default, PartialEq, Eq)]
struct Outcome {
    #[serde(default)]
    bind_error: bool,
    #[serde(default)]
    decision: String,
    #[serde(default)]
    reasons: Vec<String>,
    #[serde(default)]
    rules: Vec<String>,
}

impl From<&Evaluation> for Outcome {
    fn from(evaluation: &Evaluation) -> Self {
        Self {
            bind_error: false,
            decision: evaluation.decision().as_str().to_owned(),
            reasons: evaluation
                .reason_codes
                .iter()
                .map(|reason| reason.as_str().to_owned())
                .collect(),
            rules: evaluation
                .rule_ids
                .iter()
                .map(|&rule| rule.to_owned())
                .collect(),
        }
    }
}

impl Case {
    fn has_provenance(&self) -> bool {
        match self.origin {
            Origin::Go => self.go.is_none(),
            Origin::Rust => {
                self.reason.is_some() && self.go.as_ref().is_some_and(|go| *go != self.outcome)
            }
        }
    }

    fn observe(&self, sets: &Sets) -> Outcome {
        let text = self.text.repeat(self.repeat.unwrap_or(1));
        match self
            .set
            .as_ref()
            .map(|name| ProtectedGuard::bind(&sets[name]))
        {
            None => Outcome::from(&check(&text)),
            Some(Ok(guard)) => Outcome::from(&guard.check(&text)),
            Some(Err(_)) => Outcome {
                bind_error: true,
                ..Outcome::default()
            },
        }
    }

    fn failure(&self, sets: &Sets) -> Option<String> {
        let observed = self.observe(sets);
        (!self.has_provenance() || observed != self.outcome).then(|| {
            format!(
                "{}: expected {:?}, observed {observed:?}",
                self.id, self.outcome
            )
        })
    }
}

fn load() -> (Sets, Vec<Case>) {
    let mut sets = Sets::new();
    let mut cases = Vec::new();
    for line in GOLDEN.lines() {
        match serde_json::from_str(line).expect("golden record") {
            Record::Set { set, texts } => {
                sets.insert(set, texts);
            }
            Record::Case(case) => cases.push(*case),
        }
    }
    (sets, cases)
}

#[test]
fn recorded_outcomes_hold() {
    let (sets, cases) = load();
    assert!(cases.iter().any(|case| case.origin == Origin::Rust));
    let workers = thread::available_parallelism().map_or(1, NonZeroUsize::get);
    let failures = Mutex::new(Vec::new());
    thread::scope(|scope| {
        for worker in 0..workers {
            let (sets, cases, failures) = (&sets, &cases, &failures);
            scope.spawn(move || {
                let found: Vec<String> = cases
                    .iter()
                    .skip(worker)
                    .step_by(workers)
                    .filter_map(|case| case.failure(sets))
                    .collect();
                failures.lock().expect("golden failures").extend(found);
            });
        }
    });
    let failures = failures.into_inner().expect("golden failures");
    assert!(failures.is_empty(), "{failures:#?}");
}

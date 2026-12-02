use std::collections::BTreeMap;

use serde::Deserialize;

use crate::bot::persona::{PersonaId, Registry, resolve, validate_shared_developer};
use crate::prompt::Store;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const GOLDEN_MAX_BYTES: usize = 24 << 10;
const _: () = assert!(GOLDEN.len() <= GOLDEN_MAX_BYTES);

#[derive(Deserialize)]
struct Case {
    id: String,
    #[serde(flatten)]
    input: Input,
    want: Outcome,
    origin: Origin,
    reason: Option<String>,
    go: Option<Outcome>,
}

#[derive(Deserialize)]
#[serde(tag = "kind", rename_all = "lowercase")]
enum Input {
    Resolve { name: String },
    Display { stored: String },
    Shared { text: String },
    Registry { personas: String, shared: String },
}

#[derive(Deserialize, Clone, Copy, PartialEq, Eq)]
#[serde(rename_all = "lowercase")]
enum Origin {
    Go,
    Rust,
}

#[derive(Deserialize, Debug, Default, PartialEq, Eq)]
#[serde(deny_unknown_fields)]
struct Outcome {
    stored: Option<String>,
    text: Option<String>,
    identities: Option<BTreeMap<String, String>>,
    error: Option<String>,
}

impl Outcome {
    fn text(text: &str) -> Self {
        Self {
            text: Some(text.to_owned()),
            ..Self::default()
        }
    }

    fn error(error: &impl std::fmt::Debug) -> Self {
        let debug = format!("{error:?}");
        Self {
            error: debug.split(['(', ' ']).next().map(str::to_owned),
            ..Self::default()
        }
    }

    fn identities(registry: &Registry) -> Self {
        let identities = PersonaId::ALL
            .into_iter()
            .map(|persona| {
                let parts = registry.structured_developer(persona);
                (persona.stored().to_owned(), parts.identity.clone())
            })
            .collect();
        Self {
            identities: Some(identities),
            ..Self::default()
        }
    }
}

impl Input {
    fn observe(&self) -> Outcome {
        match self {
            Self::Resolve { name } => {
                resolve(name).map_or_else(Outcome::default, |persona| Outcome {
                    stored: Some(persona.stored().to_owned()),
                    ..Outcome::default()
                })
            }
            Self::Display { stored } => Outcome::text(
                PersonaId::from_stored(stored)
                    .unwrap_or_default()
                    .display_name(),
            ),
            Self::Shared { text } => validate_shared_developer(text)
                .map_or_else(|error| Outcome::error(&error), Outcome::text),
            Self::Registry { personas, shared } => {
                let store = Store::from_yaml(personas).expect("persona yaml");
                Registry::new(&store, shared).map_or_else(
                    |error| Outcome::error(&error),
                    |registry| Outcome::identities(&registry),
                )
            }
        }
    }
}

impl Case {
    fn has_provenance(&self) -> bool {
        match self.origin {
            Origin::Go => self.go.is_none(),
            Origin::Rust => {
                self.reason.is_some() && self.go.as_ref().is_some_and(|go| *go != self.want)
            }
        }
    }

    fn failure(&self) -> Option<String> {
        let observed = self.input.observe();
        (!self.has_provenance() || observed != self.want).then(|| {
            format!(
                "{}: expected {:?}, observed {observed:?}",
                self.id, self.want
            )
        })
    }
}

#[test]
fn recorded_outcomes_hold() {
    let cases: Vec<Case> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden record"))
        .collect();
    assert!(cases.iter().any(|case| case.origin == Origin::Rust));
    let failures: Vec<String> = cases.iter().filter_map(Case::failure).collect();
    assert!(failures.is_empty(), "{failures:#?}");
}

use std::fs;

use serde::Deserialize;
use serde_json::{Map, Value};

use crate::ai::Role;
use crate::prompt::{
    ContextTitle, SchemaError, SchemaStore, Template, sanitize_context, untrusted_context_message,
};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const GOLDEN_MAX_BYTES: usize = 44 << 10;
const _: () = assert!(GOLDEN.len() <= GOLDEN_MAX_BYTES);

#[derive(Deserialize)]
struct Case {
    id: String,
    #[serde(flatten)]
    input: Input,
    repeat: Option<usize>,
    want: Outcome,
    origin: Origin,
    reason: Option<String>,
    go: Option<Outcome>,
}

#[derive(Deserialize)]
#[serde(tag = "kind", rename_all = "lowercase")]
enum Input {
    Render {
        template: String,
        values: Vec<(String, String)>,
    },
    Variables {
        template: String,
    },
    Static {
        template: String,
    },
    Sanitize {
        text: String,
        max: usize,
    },
    Untrusted {
        title: String,
        text: String,
    },
    Schema {
        head: String,
        body: String,
        tail: String,
    },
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
    text: Option<String>,
    list: Option<Vec<String>>,
    error: Option<String>,
    bytes: Option<usize>,
}

impl Outcome {
    fn text(text: String) -> Self {
        Self {
            text: Some(text),
            ..Self::default()
        }
    }

    fn of<T, E: std::fmt::Debug>(result: Result<T, E>, ok: impl FnOnce(T) -> Self) -> Self {
        result.map_or_else(
            |error| Self {
                error: Some(variant(&error)),
                ..Self::default()
            },
            ok,
        )
    }
}

fn load_schema(document: &str) -> Result<Map<String, Value>, SchemaError> {
    let directory = tempfile::tempdir().expect("temporary directory");
    fs::write(directory.path().join("s.json"), document).expect("write schema");
    SchemaStore::from_dir(directory.path())?.load("s")
}

fn schema_outcome(head: &str, body: &str, tail: &str, repeat: usize) -> Outcome {
    let document = format!("{head}{}{tail}", body.repeat(repeat));
    Outcome::of(load_schema(&document), |schema| Outcome {
        list: Some(schema.keys().cloned().collect()),
        ..Outcome::default()
    })
}

fn variant(error: &impl std::fmt::Debug) -> String {
    let debug = format!("{error:?}");
    debug
        .split(['(', ' '])
        .next()
        .unwrap_or_default()
        .to_owned()
}

impl Input {
    fn observe(&self, repeat: usize) -> Outcome {
        match self {
            Self::Render { template, values } => {
                let repeated: Vec<(&str, String)> = values
                    .iter()
                    .map(|(name, value)| (name.as_str(), value.repeat(repeat)))
                    .collect();
                let values: Vec<(&str, &str)> = repeated
                    .iter()
                    .map(|(name, value)| (*name, value.as_str()))
                    .collect();
                let rendered = Template::parse(template).and_then(|parsed| parsed.render(&values));
                Outcome::of(rendered, Outcome::text)
            }
            Self::Variables { template } => {
                Outcome::of(Template::parse(template), |parsed| Outcome {
                    list: Some(parsed.variables().into_iter().map(str::to_owned).collect()),
                    ..Outcome::default()
                })
            }
            Self::Static { template } => Outcome::of(
                Template::parse(template).and_then(|parsed| parsed.render_static()),
                Outcome::text,
            ),
            Self::Sanitize { text, max } => {
                Outcome::text(sanitize_context(&text.repeat(repeat), *max))
            }
            Self::Untrusted { title, text } => {
                let title = ContextTitle::new(String::leak(title.clone()));
                untrusted_context_message(title, text).map_or_else(Outcome::default, |message| {
                    assert_eq!(message.role, Role::User);
                    Outcome::text(message.content)
                })
            }
            Self::Schema { head, body, tail } => schema_outcome(head, body, tail, repeat),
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
        let observed = self.input.observe(self.repeat.unwrap_or(1));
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

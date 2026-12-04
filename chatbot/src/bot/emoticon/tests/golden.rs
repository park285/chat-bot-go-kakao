use std::collections::BTreeMap;
use std::time::{Duration, Instant};

use serde::Deserialize;
use serde_json::{Value, json};

use super::support::{Pack, decode_hex};
use crate::bot::emoticon::{
    DEFAULT_RATE_LIMIT, DEFAULT_RATE_WINDOW, Emoticons, RateLimiter, Request, Response, Settings,
    Store,
};
use crate::bot::parse::Command;
use crate::platform::digest::sha256_hex;

const GOLDEN: &str = include_str!("../testdata/respond.jsonl");
const FOLD: &str = "\u{200b}";
const FOLD_WIDTH: usize = 500;

#[derive(Deserialize)]
struct Step {
    text: String,
    user: String,
    room: String,
    at_ms: u64,
}

#[derive(Deserialize)]
struct Case {
    name: String,
    #[serde(default)]
    limit: usize,
    manifest: Option<String>,
    manifest_hex: Option<String>,
    #[serde(default)]
    files: BTreeMap<String, String>,
    #[serde(default)]
    links: BTreeMap<String, String>,
    steps: Vec<Step>,
    outputs: Vec<Vec<Value>>,
    #[serde(default)]
    previous: Option<Value>,
    #[serde(default)]
    reason: Option<String>,
}

impl Case {
    fn pack(&self) -> Pack<'_> {
        let manifest = self
            .manifest
            .as_ref()
            .map(|text| text.clone().into_bytes())
            .or_else(|| self.manifest_hex.as_deref().map(decode_hex));
        Pack {
            manifest,
            files: self
                .files
                .iter()
                .map(|(path, data)| (path.clone(), decode_hex(data)))
                .collect(),
            links: self
                .links
                .iter()
                .map(|(path, target)| (path.as_str(), target.as_str()))
                .collect(),
        }
    }

    fn emoticons(&self, base: &std::path::Path) -> Emoticons {
        let limit = std::num::NonZeroUsize::new(self.limit).unwrap_or(DEFAULT_RATE_LIMIT);
        let store = Store::new(base, Settings::default(), None).with_picker(|len| len / 2);
        Emoticons::new(store, RateLimiter::new(limit, DEFAULT_RATE_WINDOW))
    }

    fn replay(&self) -> Vec<Vec<Value>> {
        let directory = tempfile::tempdir().expect("temporary directory");
        self.pack().write(directory.path());
        let emoticons = self.emoticons(directory.path());
        let start = Instant::now();
        self.steps
            .iter()
            .map(|step| {
                let Some(Command::Emoticon(command)) = Command::parse(&step.text) else {
                    return vec![json!({"ignored": true})];
                };
                let request = Request {
                    pack: command.pack,
                    query: command.query().to_owned(),
                    sub_arg: command.sub_arg(),
                    room: step.room.clone(),
                    user: step.user.clone(),
                    at: start + Duration::from_millis(step.at_ms),
                };
                vec![event(emoticons.respond(&request))]
            })
            .collect()
    }
}

fn event(response: Response) -> Value {
    match response {
        Response::Text(reply) => {
            json!({"text": reply.text.replace(&FOLD.repeat(FOLD_WIDTH), "<fold>")})
        }
        Response::Image(image) => {
            json!({"image": sha256_hex(&image.data), "content_type": image.content_type})
        }
    }
}

#[test]
fn recorded_command_scenarios_produce_the_same_replies() {
    let mut failures = Vec::new();
    let mut checked = 0;
    for line in GOLDEN.lines() {
        let case: Case = serde_json::from_str(line).expect("golden line");
        assert_eq!(
            case.previous.is_some(),
            case.reason.is_some(),
            "{}",
            case.name
        );
        let actual = case.replay();
        if let Some((index, (got, want))) = actual
            .iter()
            .zip(&case.outputs)
            .enumerate()
            .find(|(_, (got, want))| got != want)
        {
            failures.push(format!(
                "{} step {index}: got {} want {}",
                case.name,
                Value::from(got.clone()),
                Value::from(want.clone())
            ));
        } else if actual.len() != case.outputs.len() {
            failures.push(format!("{}: step count differs", case.name));
        }
        checked += 1;
    }
    assert!(checked >= 100, "{checked}");
    assert_eq!(failures, Vec::<String>::new());
}

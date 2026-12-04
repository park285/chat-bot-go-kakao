use std::time::{Duration, Instant};

use serde::Deserialize;
use serde_json::{Value, json};

use crate::wire::provider::markers;
use crate::wire::record::{accepted, decode, line};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");

#[derive(Deserialize)]
#[serde(deny_unknown_fields)]
struct Case {
    kind: String,
    input: String,
    #[serde(default)]
    requested: String,
    previous: Value,
    #[serde(default)]
    expected: Option<Value>,
    #[serde(default)]
    reason: Option<String>,
}

impl Case {
    fn actual(&self) -> Value {
        let input = self.input.as_bytes();
        match self.kind.as_str() {
            "reply" => decode(input).map_or(Value::Null, |reply| {
                Value::String(line(&reply, &accepted(&reply)).expect("encode reply record"))
            }),
            "markers" => {
                markers(input).map_or(Value::Null, |(seed, followup)| json!([seed, followup]))
            }
            "message_id" => match crate::webhook_smoke::message_id(input, &self.requested) {
                Ok(id) => json!({ "ok": id }),
                Err(error) => json!({ "error": error }),
            },
            "duration" => {
                chatbot::config::parse_duration(&self.input).map_or(Value::Null, Value::from)
            }
            "float" => Value::String(crate::floats::general(
                self.input.parse().expect("float input"),
            )),
            other => panic!("unknown golden kind {other}"),
        }
    }

    fn want(&self) -> &Value {
        self.expected.as_ref().unwrap_or(&self.previous)
    }
}

#[test]
fn golden_cases_match() {
    let mismatches: Vec<String> = GOLDEN
        .lines()
        .enumerate()
        .filter_map(|(index, text)| {
            let case: Case = serde_json::from_str(text).expect("golden line");
            assert_eq!(
                case.expected.is_some(),
                case.reason.is_some(),
                "line {}",
                index + 1
            );
            let actual = case.actual();
            (actual != *case.want()).then(|| {
                format!(
                    "line {}: {} {:?} gave {actual}, want {}",
                    index + 1,
                    case.kind,
                    case.input,
                    case.want()
                )
            })
        })
        .collect();
    assert_eq!(mismatches, Vec::<String>::new());
}

const REPLY_BODY_LIMIT: usize = 16 << 20;

fn nested(depth: usize, open: &str, close: &str) -> Vec<u8> {
    let mut body = br#"{"messageId":"m1","input":"#.to_vec();
    body.extend(open.repeat(depth).bytes());
    body.extend(close.repeat(depth).bytes());
    body.push(b'}');
    body
}

#[test]
fn deeply_nested_bodies_are_rejected_without_exhausting_the_stack() {
    let started = Instant::now();
    for body in [nested(100_000, "[", "]"), nested(100_000, r#"{"a":"#, "}")] {
        assert_eq!(decode(&body), None);
        assert_eq!(markers(&body), None);
        assert_eq!(
            crate::webhook_smoke::message_id(&body, ""),
            Err("stdin must be valid JSON with a string messageId".to_owned())
        );
    }
    assert!(
        started.elapsed() < Duration::from_secs(30),
        "took {:?}",
        started.elapsed()
    );
}

#[test]
fn a_reply_at_the_body_limit_is_recorded_within_budget() {
    let prefix = br#"{"type":"text","room":"81","data":"x","mentions":["#;
    let count = (REPLY_BODY_LIMIT - prefix.len() - 2) / 3;
    let mut body = prefix.to_vec();
    body.extend("{},".repeat(count).bytes());
    body.truncate(body.len() - 1);
    body.extend(b"]}");
    assert!(body.len() <= REPLY_BODY_LIMIT);
    let started = Instant::now();
    let reply = decode(&body).expect("reply at the limit");
    let record = line(&reply, &accepted(&reply)).expect("encode record");
    assert_eq!(record.matches(r#"{"userId":0}"#).count(), count);
    assert!(
        started.elapsed() < Duration::from_secs(60),
        "took {:?}",
        started.elapsed()
    );
}

use std::borrow::Cow;
use std::collections::VecDeque;
use std::future::{Future, ready};
use std::sync::{Arc, LazyLock, Mutex};
use std::time::SystemTime;

use iris_client::webhook::{Message, MessageJson, WebhookMention};
use regex::Regex;
use serde_json::{Map, Number, Value, json};
use sqlitedb::rusqlite::types::ValueRef;

use super::super::{Controller, DigestSender, Disposition};
use super::{Fixture, Names, guard};
use crate::bot::irisreply::{
    DeliveryError, DeliveryOutcome, FailureClass, TextReply, TransportError,
};
use crate::bot::mentioninbox::Error;
use crate::bot::types::{IncomingMessage, MessageContext};
use crate::platform::digest::sha256_hex;
use crate::storage::statedb::{from_unix_ms, unix_ms};

static EPOCH_DAYS: LazyLock<Regex> =
    LazyLock::new(|| Regex::new(r"\d{5,}일 전").expect("epoch days pattern"));
const EPOCH_DAYS_TEXT: &str = "{epoch_days}일 전";

fn without_epoch_days(mut outcome: Value) -> Value {
    for request in outcome["requests"].as_array_mut().into_iter().flatten() {
        if let Some(body) = request["body"].as_str() {
            request["body"] =
                Value::from(EPOCH_DAYS.replace_all(body, EPOCH_DAYS_TEXT).into_owned());
        }
    }
    for claim in outcome["dump"]["claims"]
        .as_array_mut()
        .into_iter()
        .flatten()
    {
        let Some(markdown) = claim["markdown_body"].as_str() else {
            continue;
        };
        if let Cow::Owned(normalized) = EPOCH_DAYS.replace_all(markdown, EPOCH_DAYS_TEXT) {
            claim["body_sha256"] = Value::from(sha256_hex(normalized.as_bytes()));
            claim["markdown_body"] = Value::from(normalized);
        }
    }
    outcome
}

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const HOUR_MS: i64 = 3_600_000;
const FAR_MS: i64 = 1_000 * 86_400_000;
const MASKED: [&str; 5] = [
    "updated_at",
    "first_attempt_at",
    "last_attempt_at",
    "completed_at",
    "consumed_at",
];

fn text<'a>(value: &'a Value, key: &str) -> &'a str {
    value.get(key).and_then(Value::as_str).unwrap_or_default()
}

type Requests = Arc<Mutex<Vec<Value>>>;

struct Script {
    steps: Mutex<VecDeque<String>>,
    requests: Requests,
}

impl Script {
    fn respond(&self, reply: &TextReply) -> Result<DeliveryOutcome, DeliveryError> {
        let step = guard(&self.steps).pop_front().unwrap_or_default();
        let failure = |retryable: bool| {
            let class = FailureClass {
                retryable,
                permanent: !retryable,
                ..FailureClass::default()
            };
            Err(DeliveryError::Admission(TransportError::new(
                class, "scripted",
            )))
        };
        match step.as_str() {
            "retryable" => return failure(true),
            "permanent" => return failure(false),
            "conflict" => return Ok(DeliveryOutcome::Conflict),
            _ => {}
        }
        let options = reply.options();
        guard(&self.requests).push(json!({
            "room": reply.room_id(),
            "body": reply.body(),
            "rich": reply.rich_text(),
            "id": options.client_request_id.clone().unwrap_or_default(),
            "thread": options.thread_id.clone().unwrap_or_default(),
        }));
        Ok(if step == "duplicate" {
            DeliveryOutcome::Duplicate
        } else {
            DeliveryOutcome::Fresh
        })
    }
}

impl DigestSender for Script {
    fn send_digest(
        &self,
        reply: &TextReply,
    ) -> impl Future<Output = Result<DeliveryOutcome, DeliveryError>> + Send {
        ready(self.respond(reply))
    }
}

fn names(record: &Value) -> Names {
    let object = record["names"].as_object();
    let pairs: Vec<(&str, &str)> = object
        .into_iter()
        .flatten()
        .map(|(user, name)| (user.as_str(), name.as_str().unwrap_or_default()))
        .collect();
    Names {
        unavailable: pairs.iter().any(|(user, _)| *user == "!fail"),
        ..Names::with(&pairs)
    }
}

fn message(op: &Value) -> Message {
    let thread = text(op, "thread");
    let mentions = op["mentions"].as_array().into_iter().flatten();
    Message {
        room: super::ROOM.to_owned(),
        sender: Some(text(op, "sender").to_owned()),
        json: MessageJson {
            user_id: text(op, "user").to_owned(),
            chat_log_id: text(op, "log").to_owned(),
            thread_id: (!thread.is_empty()).then(|| thread.to_owned()),
            thread_scope: op["scope"].as_i64(),
            mentions: mentions
                .map(|user| WebhookMention {
                    user_id: user.as_str().unwrap_or_default().to_owned(),
                    ..WebhookMention::default()
                })
                .collect(),
            ..MessageJson::default()
        },
        ..Message::default()
    }
}

fn script(op: &Value, requests: &Requests) -> Script {
    let steps = op["script"].as_array().into_iter().flatten();
    Script {
        steps: Mutex::new(
            steps
                .map(|step| step.as_str().unwrap_or_default().to_owned())
                .collect(),
        ),
        requests: Arc::clone(requests),
    }
}

fn relative(name: &str, raw: i64, base: i64) -> Value {
    let delta = raw - base;
    if delta.abs() >= FAR_MS {
        return Value::from(raw);
    }
    match name {
        "created_at" => {
            let hours = (delta + HOUR_MS / 2).div_euclid(HOUR_MS);
            Value::from(format!("base{hours:+}h"))
        }
        "returned_at" | "mentioned_at" => Value::from(format!("base{delta:+}ms")),
        _ => Value::from(raw),
    }
}

fn cell(name: &str, value: ValueRef<'_>, base: i64) -> Value {
    if MASKED.contains(&name) {
        return Value::Bool(!matches!(value, ValueRef::Null));
    }
    match value {
        ValueRef::Null => Value::Null,
        ValueRef::Integer(raw) => relative(name, raw, base),
        ValueRef::Real(raw) => Number::from_f64(raw).map_or(Value::Null, Value::Number),
        ValueRef::Text(raw) | ValueRef::Blob(raw) => {
            Value::from(String::from_utf8_lossy(raw).into_owned())
        }
    }
}

async fn table(fixture: &Fixture, statement: &'static str, base: i64) -> Vec<Value> {
    fixture
        .state
        .db
        .read(move |connection| {
            let mut statement = connection.prepare(statement).map_err(Error::sql("dump"))?;
            let names: Vec<String> = statement.column_names().map(str::to_owned).collect();
            let rows = statement.query_map([], |row| {
                let mut object = Map::new();
                for (index, name) in names.iter().enumerate() {
                    object.insert(name.clone(), cell(name, row.get_ref(index)?, base));
                }
                Ok(Value::Object(object))
            });
            rows.map_err(Error::sql("dump"))?
                .collect::<Result<Vec<_>, _>>()
                .map_err(Error::sql("dump"))
        })
        .await
        .expect("dump rows")
}

struct Run<'a> {
    fixture: &'a Fixture,
    record: &'a Value,
    requests: Requests,
    base: i64,
}

impl Run<'_> {
    async fn deliver(&self, op: &Value) -> &'static str {
        let sender = script(op, &self.requests);
        let fixture = self.fixture;
        let deps = fixture.deps(fixture.repository(), sender, Some(names(self.record)));
        let incoming = IncomingMessage {
            room_id: super::ROOM.to_owned(),
            user_id: text(op, "user").to_owned(),
            chat_log_id: text(op, "log").to_owned(),
            ..IncomingMessage::default()
        };
        let meta = op["open"]
            .as_bool()
            .unwrap_or_default()
            .then(|| MessageContext {
                room_id: super::ROOM.to_owned(),
                user_id: text(op, "user").to_owned(),
                room_type: "OM".to_owned(),
                ..MessageContext::default()
            });
        match Controller::new(deps)
            .handle_return(&incoming, meta.as_ref())
            .await
        {
            Disposition::Continue => "continue",
            Disposition::RetryLater => "retry_later",
        }
    }

    async fn apply(&self, op: &Value) -> Option<&'static str> {
        match text(op, "op") {
            "admit" => {
                let at = from_unix_ms(self.base - op["ago"].as_i64().unwrap_or_default());
                self.fixture.admit(message(op), at).await;
                None
            }
            "sql" => {
                self.fixture.exec(text(op, "sql")).await;
                None
            }
            _ => Some(self.deliver(op).await),
        }
    }
}

fn metrics(fixture: &Fixture) -> Value {
    let sends: Vec<&str> = fixture
        .metrics
        .sends()
        .iter()
        .map(|result| result.as_str())
        .collect();
    let blocks: Vec<String> = fixture
        .metrics
        .blocks()
        .iter()
        .map(|(phase, scope, count)| format!("{phase}:{scope}:{count}"))
        .collect();
    json!({"sends": sends, "items": fixture.metrics.items(), "blocks": blocks})
}

async fn replay(record: &Value) -> Value {
    let fixture = Fixture::open().await;
    let run = Run {
        fixture: &fixture,
        record,
        requests: Requests::default(),
        base: unix_ms(SystemTime::now()),
    };
    let mut results = Vec::new();
    for op in record["ops"].as_array().expect("ops") {
        results.extend(run.apply(op).await);
    }
    let claims = table(
        &fixture,
        "SELECT * FROM mention_digest_claims ORDER BY rowid",
        run.base,
    )
    .await;
    let items = table(
        &fixture,
        "SELECT * FROM mention_inbox_items ORDER BY rowid",
        run.base,
    )
    .await;
    let mut observed = metrics(&fixture);
    observed["results"] = json!(results);
    observed["requests"] = json!(*guard(&run.requests));
    observed["dump"] = json!({"claims": claims, "items": items});
    drop(run);
    fixture.close().await;
    observed
}

#[tokio::test]
async fn golden_rows_written_by_go_replay_identically() {
    let mut failures = Vec::new();
    for (line, record) in GOLDEN.lines().enumerate() {
        let record: Value = serde_json::from_str(record).expect("golden record");
        assert!(
            !text(&record, "reason").is_empty(),
            "line {} lacks a reason",
            line + 1
        );
        let observed = without_epoch_days(replay(&record).await);
        if observed != without_epoch_days(record["want"].clone()) {
            failures.push((line + 1, text(&record, "reason").to_owned()));
        }
    }
    assert_eq!(failures, Vec::new());
}

use std::collections::{HashMap, HashSet};
use std::sync::Arc;

use serde_json::{Value, json};

use super::super::{Controller, Deps};
use super::{DEFAULT_TEMPLATES, Recorder};
use crate::bot::profile::{RoomNames, Roster};
use crate::bot::types::MessageContext;
use crate::messages::Catalog;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");

fn text<'a>(value: &'a Value, key: &str) -> &'a str {
    value.get(key).and_then(Value::as_str).unwrap_or_default()
}

fn catalog(case: &Value) -> Arc<Catalog> {
    let yaml = Some(text(case, "yaml")).filter(|yaml| !yaml.is_empty());
    Arc::new(Catalog::from_yaml(yaml.unwrap_or(DEFAULT_TEMPLATES)).expect("templates"))
}

fn roster(case: &Value) -> Roster {
    let mut designated: HashMap<String, RoomNames> = HashMap::new();
    for (room, users) in case["designated"].as_object().into_iter().flatten() {
        for (user, name) in users.as_object().into_iter().flatten() {
            let name = name.as_str().expect("designated name").to_owned();
            designated
                .entry(room.clone())
                .or_default()
                .insert(user.clone(), name);
        }
    }
    Roster::new(designated, HashMap::new())
}

fn banned(case: &Value) -> HashSet<String> {
    case["banned"]
        .as_array()
        .into_iter()
        .flatten()
        .map(|id| id.as_str().expect("banned id").to_owned())
        .collect()
}

fn context(event: &Value) -> MessageContext {
    MessageContext {
        room_id: text(event, "room").to_owned(),
        user_id: text(event, "user").to_owned(),
        thread_id: text(event, "thread").to_owned(),
        thread_scope: event["scope"].as_i64().unwrap_or_default(),
        ..MessageContext::default()
    }
}

async fn replay(case: &Value) -> Value {
    let recorder = Recorder::default();
    let controller = Controller::new(Deps {
        replier: recorder.clone(),
        catalog: catalog(case),
        roster: Arc::new(roster(case)),
        projection: Some(recorder.clone()),
        banned_user_ids: banned(case),
    });
    let mut handled = Vec::new();
    for event in case["events"].as_array().expect("events") {
        let meta = context(event);
        handled.push(
            controller
                .handle_event(text(event, "type"), text(event, "text"), &meta)
                .await,
        );
    }
    recorder.with(
        |recorded| json!({"handled": handled, "sends": recorded.sends, "heads": recorded.heads}),
    )
}

#[tokio::test]
async fn golden_cases_match_recorded_outputs() {
    let mut failures = Vec::new();
    for (line, record) in GOLDEN.lines().enumerate() {
        let record: Value = serde_json::from_str(record).expect("golden record");
        assert!(
            !text(&record, "reason").is_empty(),
            "line {} lacks a reason",
            line + 1
        );
        if replay(&record["case"]).await != record["want"] {
            failures.push(line + 1);
        }
    }
    assert_eq!(failures, Vec::<usize>::new());
}

use std::collections::HashMap;
use std::time::{Duration, SystemTime};

use serde_json::Value;

use crate::bot::mentioninbox::admission::input::is_system_profile_event;
use crate::bot::mentioninbox::render::{escape_display_name, relative_time};
use crate::bot::mentioninbox::{
    Claim, ClaimState, Item, ItemState, SourceLink, canonical_positive_id, claim_id,
    client_request_id, markdown_sha256, render_digest, short_claim_id,
};
use crate::platform::plaintext::display_name;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const ESCAPE: &str = include_str!("../testdata/escape.jsonl");

fn text<'a>(record: &'a Value, key: &str) -> &'a str {
    record[key].as_str().unwrap_or_default()
}

fn number(record: &Value, key: &str) -> i64 {
    record[key].as_i64().unwrap_or_default()
}

fn unix(seconds: i64) -> SystemTime {
    SystemTime::UNIX_EPOCH + Duration::from_secs(seconds.unsigned_abs())
}

fn optional(record: &Value, key: &str) -> Option<String> {
    record[key].as_str().map(str::to_owned)
}

fn check_claim(record: &Value) -> bool {
    let raw = text(record, "raw");
    claim_id(
        text(record, "room"),
        text(record, "target"),
        text(record, "message"),
    ) == text(record, "claim")
        && client_request_id(raw) == text(record, "request")
        && short_claim_id(raw) == text(record, "short")
        && markdown_sha256(text(record, "body")) == text(record, "digest")
}

fn check_link(record: &Value) -> bool {
    let resolved = SourceLink::resolve(
        text(record, "room"),
        text(record, "message"),
        text(record, "thread"),
        number(record, "scope"),
    );
    match resolved {
        Err(_) => record["error"] == true,
        Ok(link) => {
            record["error"] == false
                && link.label() == text(record, "label")
                && link.url().map(str::to_owned) == optional(record, "url")
        }
    }
}

fn check_relative(record: &Value) -> bool {
    let base = unix(1_700_000_000);
    let seconds = number(record, "seconds");
    let delta = Duration::from_secs(seconds.unsigned_abs());
    let mentioned = if seconds >= 0 {
        base - delta
    } else {
        base + delta
    };
    relative_time(base, mentioned) == text(record, "out")
}

fn rendered_item(room: &str, encoded: &Value) -> Item {
    let mentioned = unix(number(encoded, "mentioned"));
    Item {
        id: 1,
        room_id: room.to_owned(),
        target_user_id: "20".to_owned(),
        source_message_id: text(encoded, "message").to_owned(),
        source_thread_id: text(encoded, "thread").to_owned(),
        sender_user_id: text(encoded, "sender").to_owned(),
        sender_name_snapshot: text(encoded, "name").to_owned(),
        source_thread_scope: number(encoded, "scope"),
        mentioned_at: mentioned,
        state: ItemState::Claimed,
        claim_id: String::new(),
        resolution: None,
        consumed_at: None,
        created_at: mentioned,
        updated_at: mentioned,
    }
}

fn check_render(record: &Value) -> bool {
    let returned = unix(number(record, "returned"));
    let claim = Claim {
        id: String::new(),
        room_id: String::new(),
        target_user_id: String::new(),
        return_message_id: String::new(),
        reply_thread_id: String::new(),
        reply_thread_scope: 2,
        returned_at: returned,
        state: ClaimState::Preparing,
        markdown_body: String::new(),
        rich_text: true,
        body_sha256: String::new(),
        remaining_count: number(record, "remaining"),
        attempts: 0,
        first_attempt_at: None,
        last_attempt_at: None,
        completed_at: None,
        created_at: returned,
        updated_at: returned,
    };
    let room = text(record, "room");
    let items: Vec<Item> = record["items"]
        .as_array()
        .map_or_default(|items| items.iter().map(|item| rendered_item(room, item)).collect());
    let names: HashMap<String, String> = record["names"].as_object().map_or_default(|names| {
        names
            .iter()
            .map(|(key, value)| (key.clone(), value.as_str().unwrap_or_default().to_owned()))
            .collect()
    });
    match render_digest(&claim, &items, &names) {
        Ok(body) => record["error"] == false && body == text(record, "out"),
        Err(_) => record["error"] == true,
    }
}

fn check_profile(record: &Value) -> bool {
    let payload = Some(text(record, "payload")).filter(|payload| !payload.is_empty());
    Value::Bool(is_system_profile_event(text(record, "type"), payload)) == record["out"]
}

fn check(record: &Value) -> bool {
    match text(record, "kind") {
        "canonical" => canonical_positive_id(text(record, "raw")) == optional(record, "canonical"),
        "claim" => check_claim(record),
        "link" => check_link(record),
        "sanitize" => display_name(text(record, "in")) == text(record, "out"),
        "escape" => escape_display_name(text(record, "in")) == text(record, "out"),
        "relative" => check_relative(record),
        "render" => check_render(record),
        "profile" => check_profile(record),
        _ => false,
    }
}

#[test]
fn reference_vectors_match() {
    let records: Vec<Value> = GOLDEN
        .lines()
        .chain(ESCAPE.lines())
        .map(|line| serde_json::from_str(line).expect("golden line"))
        .collect();
    let mismatches: Vec<&Value> = records.iter().filter(|record| !check(record)).collect();
    assert!(records.len() > 100, "{}", records.len());
    let unexplained: Vec<&Value> = records
        .iter()
        .filter(|record| record.get("previous").is_some() && text(record, "reason").is_empty())
        .collect();
    assert!(unexplained.is_empty(), "{unexplained:?}");
    assert_eq!(
        mismatches.len(),
        0,
        "{} of {}: {:?}",
        mismatches.len(),
        records.len(),
        mismatches.iter().take(5).collect::<Vec<_>>()
    );
}

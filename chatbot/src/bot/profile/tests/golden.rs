use std::collections::HashMap;
use std::num::NonZeroUsize;
use std::sync::Arc;

use iris_client::{
    MemberInfo, NicknameHistoryEntry, NicknameHistorySearchMatch, NicknameHistorySearchResponse,
    RoomEventRecord,
};
use serde_json::{Value, json};
use tokio::runtime::Runtime;

use super::super::{
    HistoryEntry, IrisLookup, Lookup, LookupError, NickSearchMatch, NickSearchSource,
    NicknameMatch, designated_name_line, display_nickname, event_rows, format_history_timestamp,
    history_display_value, latest_nickname, log_ref, media_content_type, normalize_event_timestamp,
    render_designated_list, render_designated_search, render_nick_search, render_who_messages,
    sort_history, sort_nick_search_matches, source_log_id, truncate_who_reply,
};
use super::{Directory, Requests};

mod controller;
mod projection;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");

fn text<'a>(value: &'a Value, key: &str) -> &'a str {
    value.get(key).and_then(Value::as_str).unwrap_or_default()
}

fn integer(value: &Value, key: &str) -> i64 {
    text(value, key).parse().expect("decimal integer field")
}

fn list<'a>(value: &'a Value, key: &str) -> &'a [Value] {
    value
        .get(key)
        .and_then(Value::as_array)
        .map_or(&[], Vec::as_slice)
}

fn strings(value: &Value, key: &str) -> Vec<String> {
    list(value, key)
        .iter()
        .map(|item| item.as_str().expect("string item").to_owned())
        .collect()
}

fn names(value: &Value, key: &str) -> Option<HashMap<String, String>> {
    value.get(key).and_then(Value::as_object).map(|object| {
        object
            .iter()
            .map(|(user, name)| (user.clone(), name.as_str().expect("name").to_owned()))
            .collect()
    })
}

fn history(value: &Value, key: &str) -> Vec<HistoryEntry> {
    list(value, key)
        .iter()
        .map(|entry| HistoryEntry {
            old_nickname: text(entry, "o").to_owned(),
            new_nickname: text(entry, "n").to_owned(),
            timestamp: integer(entry, "ts"),
        })
        .collect()
}

fn encoded(history: &[HistoryEntry]) -> Value {
    history
        .iter()
        .map(|entry| {
            json!([
                entry.old_nickname,
                entry.new_nickname,
                entry.timestamp.to_string()
            ])
        })
        .collect()
}

fn matches(value: &Value) -> Vec<NicknameMatch> {
    list(value, "results")
        .iter()
        .map(|result| NicknameMatch {
            user_id: text(result, "user").to_owned(),
            nickname: text(result, "nick").to_owned(),
            history: history(result, "history"),
        })
        .collect()
}

fn source(raw: &Value) -> NickSearchSource {
    match raw.as_str() {
        Some("current") => NickSearchSource::Current,
        Some("past") => NickSearchSource::Past,
        _ => NickSearchSource::Designated,
    }
}

fn nick(case: &Value) -> Value {
    let mut found: Vec<NickSearchMatch> = list(case, "results")
        .iter()
        .map(|result| NickSearchMatch {
            user_id: text(result, "user").to_owned(),
            current_nick: text(result, "cur").to_owned(),
            sources: list(result, "sources").iter().map(source).collect(),
            history: history(result, "history"),
        })
        .collect();
    sort_nick_search_matches(&mut found);
    let order: Vec<&str> = found.iter().map(|found| found.user_id.as_str()).collect();
    let rendered = render_nick_search(text(case, "query"), &found, names(case, "names").as_ref());
    json!({"order": order, "text": rendered})
}

fn mime(case: &Value) -> Value {
    let hex = text(case, "hex");
    let data: Vec<u8> = (0..hex.len())
        .step_by(2)
        .map(|index| u8::from_str_radix(&hex[index..index + 2], 16).expect("hex byte"))
        .collect();
    media_content_type(text(case, "raw"), &data).map_or_else(
        |_| json!({"ok": false, "mt": ""}),
        |media_type| json!({"ok": true, "mt": media_type}),
    )
}

fn rows(case: &Value) -> Value {
    let found: Vec<NicknameMatch> = matches(case);
    let rows: Vec<Value> = event_rows(text(case, "room"), &found)
        .into_iter()
        .map(|row| {
            json!([
                row.user_id,
                row.source_log_id.to_string(),
                row.previous,
                row.current,
                row.created_at.to_string()
            ])
        })
        .collect();
    json!({"rows": rows})
}

fn latest(case: &Value) -> Value {
    let mut sorted = history(case, "history");
    sort_history(&mut sorted);
    json!({"sorted": encoded(&sorted), "latest": latest_nickname(&sorted)})
}

fn timestamp(case: &Value) -> Value {
    let ts = integer(case, "ts");
    json!({"norm": normalize_event_timestamp(ts).to_string(), "fmt": format_history_timestamp(ts)})
}

fn display(case: &Value) -> Value {
    let value = text(case, "v");
    json!({"dn": display_nickname(value), "dv": history_display_value(value, text(case, "ph"))})
}

fn designated_line(case: &Value) -> Value {
    let line = designated_name_line(
        text(case, "user"),
        text(case, "nick"),
        names(case, "names").as_ref(),
    );
    json!({"line": line.unwrap_or_default()})
}

fn hash(case: &Value) -> Value {
    let index = usize::try_from(case["idx"].as_u64().expect("index")).expect("index fits");
    let id = source_log_id(
        text(case, "room"),
        text(case, "user"),
        index,
        integer(case, "ts"),
    );
    json!({"h": id.to_string()})
}

fn designated_list(case: &Value) -> Value {
    let designated = names(case, "names").unwrap_or_default();
    let current = names(case, "current").unwrap_or_default();
    json!({"text": render_designated_list(&designated, &current)})
}

fn designated_search(case: &Value) -> Value {
    let current = names(case, "current").unwrap_or_default();
    json!({"text": render_designated_search(text(case, "query"), &strings(case, "ids"), &current)})
}

fn evaluate(case: &Value, runtime: &Runtime) -> Value {
    match text(case, "op") {
        "ts" => timestamp(case),
        "display" => display(case),
        "dline" => designated_line(case),
        "who" => {
            json!({"msgs": render_who_messages(&matches(case), names(case, "names").as_ref())})
        }
        "trunc" => json!({"out": truncate_who_reply(text(case, "msg").to_owned())}),
        "nick" => nick(case),
        "dlist" => designated_list(case),
        "dsearch" => designated_search(case),
        "mime" => mime(case),
        "hash" => hash(case),
        "rows" => rows(case),
        "latest" => latest(case),
        "ref" => json!({"r": log_ref(text(case, "v"))}),
        "ctl" => runtime.block_on(controller::evaluate(case)),
        "proj" => runtime.block_on(projection::evaluate(case)),
        _ => runtime.block_on(lookup(case)),
    }
}

fn search_entry(entry: &Value) -> NicknameHistoryEntry {
    let mut item = NicknameHistoryEntry::default();
    item.previous_display_name = text(entry, "prev").to_owned();
    item.current_display_name = text(entry, "cur").to_owned();
    item.source_log_id = integer(entry, "sid");
    item.created_at_ms = integer(entry, "ts");
    item
}

fn search_response(case: &Value) -> NicknameHistorySearchResponse {
    if text(case, "op") != "search" {
        return NicknameHistorySearchResponse::default();
    }
    let mut search = NicknameHistorySearchResponse::default();
    search.complete = case["complete"].as_bool().unwrap_or_default();
    search.truncated = case["truncated"].as_bool().unwrap_or_default();
    search.durable_head_source_log_id = integer(case, "head");
    search.matches = list(case, "matches")
        .iter()
        .map(|found| {
            let mut item = NicknameHistorySearchMatch::default();
            item.user_id = integer(found, "user_id");
            item.latest_nickname = text(found, "latest").to_owned();
            item.history = list(found, "history").iter().map(search_entry).collect();
            item
        })
        .collect();
    search
}

fn directory(case: &Value) -> Directory {
    let members = list(case, "members")
        .iter()
        .map(|member| {
            let mut info = MemberInfo::default();
            info.user_id = integer(member, "user_id");
            info.nickname = member
                .get("nick")
                .and_then(Value::as_str)
                .map(str::to_owned);
            info.profile_image_url = member.get("url").and_then(Value::as_str).map(str::to_owned);
            info
        })
        .collect();
    let records = list(case, "records")
        .iter()
        .map(|record| {
            let mut item = RoomEventRecord::default();
            item.event_type = text(record, "event_type").to_owned();
            item.user_id = integer(record, "user_id");
            item.payload = text(record, "payload").to_owned();
            item
        })
        .collect();
    Directory {
        members,
        records,
        search: search_response(case),
        requests: Requests::default(),
    }
}

const fn error_kind<T>(result: &Result<T, LookupError>) -> &'static str {
    match result {
        Ok(_) => "",
        Err(LookupError::ImageNotFound) => "not_found",
        Err(LookupError::SearchIncomplete) => "incomplete",
        Err(_) => "error",
    }
}

async fn nickname_history(lookup: &IrisLookup<Directory>, case: &Value) -> Value {
    let limit = usize::try_from(case["limit"].as_u64().expect("limit")).expect("limit fits");
    let limit = NonZeroUsize::new(limit).expect("positive limit");
    let found = lookup
        .nickname_history(text(case, "room"), text(case, "user"), limit)
        .await;
    json!({"err": error_kind(&found), "history": encoded(found.as_deref().unwrap_or_default())})
}

async fn search(lookup: &IrisLookup<Directory>, case: &Value) -> Value {
    let found = lookup
        .search_nickname_exact(text(case, "room"), text(case, "query"))
        .await;
    let results: Vec<Value> = found
        .as_deref()
        .unwrap_or_default()
        .iter()
        .map(|found| json!([found.user_id, found.nickname, encoded(&found.history)]))
        .collect();
    json!({"err": error_kind(&found), "results": results})
}

async fn members(lookup: &IrisLookup<Directory>, case: &Value) -> Value {
    let found = lookup
        .members_by_user_id(text(case, "room"), &strings(case, "ids"))
        .await;
    let members: Vec<Value> = found
        .as_deref()
        .unwrap_or_default()
        .iter()
        .map(|member| json!([member.user_id, member.nickname]))
        .collect();
    json!({"err": error_kind(&found), "members": members})
}

async fn profile_image(lookup: &IrisLookup<Directory>, case: &Value) -> Value {
    let found = lookup
        .profile_image(text(case, "room"), text(case, "user"))
        .await;
    json!({"err": error_kind(&found), "url": found.as_deref().unwrap_or_default()})
}

async fn lookup(case: &Value) -> Value {
    let directory = directory(case);
    let requests = Arc::clone(&directory.requests);
    let lookup = IrisLookup::new(directory);
    let mut out = match text(case, "op") {
        "hist" => nickname_history(&lookup, case).await,
        "search" => search(&lookup, case).await,
        "members" => members(&lookup, case).await,
        _ => profile_image(&lookup, case).await,
    };
    out["reqs"] = json!(*requests.lock().expect("requests"));
    out
}

#[test]
fn golden_cases_match_recorded_outputs() {
    let runtime = tokio::runtime::Builder::new_current_thread()
        .enable_all()
        .build()
        .expect("runtime");
    let mut failures = Vec::new();
    for (line, record) in GOLDEN.lines().enumerate() {
        let record: Value = serde_json::from_str(record).expect("golden record");
        assert!(
            !text(&record, "reason").is_empty(),
            "line {} lacks a reason",
            line + 1
        );
        if evaluate(&record["case"], &runtime) != record["want"] {
            failures.push(line + 1);
        }
    }
    assert_eq!(failures, Vec::<usize>::new());
}

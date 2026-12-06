use std::collections::{BTreeMap, HashMap};
use std::time::Duration;

use iris_client::{MemberStats, RecentMessage, RoomEventRecord, StatsResponse};
use serde::Deserialize;
use serde_json::{Value, json};
use sqlitedb::rusqlite;
use tokio::time::Instant;

use crate::bot::chatstats::{
    ChatStatsReport, CursorUpdate, CursorWrite, KstDay, MessageFilter, PeriodCounters,
    PromptMessage, Scope, SourceMessage, SummaryCursors, Tally, bar, grouped, history_timestamp,
    is_useful_message, member_stats_request, prompt_messages_json, recent_messages_request,
    render_chat_stats, render_summary_reply, render_volume, select_messages,
};
use crate::bot::profile::HistoryEntry;
use crate::platform::plaintext::display_name;
use crate::tests::support::TempState;

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const KINDS: [&str; 13] = [
    "aggregate",
    "bar",
    "cursor",
    "display",
    "grouped",
    "prompt",
    "reply",
    "request",
    "select",
    "stats",
    "ts",
    "useful",
    "volume",
];

#[derive(Deserialize)]
struct Row {
    k: String,
    i: Value,
    o: Value,
    previous: Option<Value>,
    reason: Option<String>,
}

#[tokio::test]
async fn golden_rows_hold_and_every_recorded_difference_has_a_reason() {
    let mut counts = BTreeMap::new();
    for line in GOLDEN.lines() {
        let row: Row = serde_json::from_str(line).unwrap_or_else(|error| panic!("{line}: {error}"));
        let got = if row.k == "cursor" {
            cursor(&row.i).await
        } else {
            pure(&row.k, &row.i)
        };
        assert_eq!(got, row.o, "{}: {}", row.k, row.i);
        if row
            .previous
            .as_ref()
            .is_some_and(|previous| *previous != row.o)
        {
            let reason = row.reason.as_deref().unwrap_or_default();
            assert!(!reason.is_empty(), "{}: {}", row.k, row.i);
        }
        *counts.entry(row.k).or_insert(0_usize) += 1;
    }
    assert_eq!(counts.keys().map(String::as_str).collect::<Vec<_>>(), KINDS);
}

fn pure(kind: &str, case: &Value) -> Value {
    match kind {
        "stats" => json!(render_chat_stats(&report(case))),
        "aggregate" => aggregate(case),
        "volume" => json!(render_volume(&volume(case))),
        "reply" => json!(render_summary_reply(
            usize::try_from(unsigned(case, "count")).unwrap_or_default(),
            text(case, "summary")
        )),
        "prompt" => prompt(case),
        "select" => select(case),
        "useful" => json!(is_useful_message(
            text(case, "text"),
            text(case, "progress")
        )),
        "bar" => json!(bar(unsigned(case, "count"), unsigned(case, "max"))),
        "grouped" => json!(grouped(unsigned(case, "value"))),
        "ts" => json!(history_timestamp(signed(case, "value"))),
        "display" => json!(display_name(text(case, "value"))),
        "request" => request(case),
        other => panic!("unknown kind {other}"),
    }
}

fn text<'a>(case: &'a Value, key: &str) -> &'a str {
    case[key].as_str().unwrap_or_default()
}

fn signed(case: &Value, key: &str) -> i64 {
    case[key].as_i64().unwrap_or_default()
}

fn unsigned(case: &Value, key: &str) -> u64 {
    case[key].as_u64().unwrap_or_default()
}

fn items<'a>(case: &'a Value, key: &str) -> impl Iterator<Item = &'a Value> {
    case[key].as_array().into_iter().flatten()
}

fn counters(case: &Value) -> PeriodCounters {
    PeriodCounters {
        messages: unsigned(case, "m"),
        chars: unsigned(case, "c"),
        files: unsigned(case, "f"),
    }
}

fn slots<const N: usize>(case: &Value) -> [u64; N] {
    let mut slots = [0; N];
    for (slot, value) in slots.iter_mut().zip(case.as_array().into_iter().flatten()) {
        *slot = value.as_u64().unwrap_or_default();
    }
    slots
}

fn report(case: &Value) -> ChatStatsReport {
    let history = items(case, "history")
        .map(|entry| HistoryEntry {
            old_nickname: text(entry, "old").to_owned(),
            new_nickname: text(entry, "new").to_owned(),
            timestamp: signed(entry, "ts"),
        })
        .collect();
    ChatStatsReport {
        nickname: text(case, "nickname").to_owned(),
        tally: Tally {
            today: counters(&case["today"]),
            total: counters(&case["total"]),
            hourly: slots(&case["hourly"]),
            weekday: slots(&case["weekday"]),
        },
        history,
        truncated: case["truncated"].as_bool().unwrap_or_default(),
    }
}

fn aggregate(case: &Value) -> Value {
    let today = KstDay::of_unix_ms(signed(case, "now_ms"));
    let mut tally = Tally::default();
    for event in items(case, "records") {
        let mut record = RoomEventRecord::default();
        record.id = signed(event, "id");
        record.user_id = signed(event, "user_id");
        record.event_type = text(event, "event_type").to_owned();
        record.payload = text(event, "payload").to_owned();
        record.created_at_ms = signed(event, "created_at_ms");
        if let Err(error) = tally.record(&record, signed(case, "target"), today) {
            return json!({ "error": error.to_string() });
        }
    }
    json!({
        "today": [tally.today.messages, tally.today.chars, tally.today.files],
        "total": [tally.total.messages, tally.total.chars, tally.total.files],
        "hourly": tally.hourly,
        "weekday": tally.weekday,
    })
}

fn volume(case: &Value) -> StatsResponse {
    let top_members = items(case, "members")
        .map(|member| {
            let mut stats = MemberStats::default();
            stats.user_id = signed(member, "user_id");
            stats.nickname = member["nickname"].as_str().map(str::to_owned);
            stats.message_count = signed(member, "count");
            stats
        })
        .collect();
    let mut stats = StatsResponse::default();
    stats.total_messages = signed(case, "total_messages");
    stats.active_members = signed(case, "active");
    stats.top_members = top_members;
    stats
}

fn recent(message: &Value) -> RecentMessage {
    let mut item = RecentMessage::default();
    item.sequence_id = signed(message, "seq");
    item.chat_log_id = text(message, "chat_log_id").to_owned();
    item.user_id = signed(message, "user_id");
    item.message = text(message, "message").to_owned();
    item.created_at = signed(message, "created_at");
    item
}

fn prompt(case: &Value) -> Value {
    let nicknames: HashMap<i64, &str> = case["nicknames"]
        .as_object()
        .into_iter()
        .flatten()
        .filter_map(|(user, nickname)| {
            let nickname = nickname.as_str().unwrap_or_default().trim();
            (!nickname.is_empty()).then(|| (user.parse().unwrap_or_default(), nickname))
        })
        .collect();
    let entries: Vec<PromptMessage> = items(case, "messages")
        .map(recent)
        .map(|message| {
            let speaker = nicknames.get(&message.user_id).map_or_else(
                || format!("user:{}", message.user_id),
                |nickname| (*nickname).to_owned(),
            );
            PromptMessage::from_source(&SourceMessage::from_recent(&message, &speaker))
        })
        .collect();
    json!(prompt_messages_json(&entries))
}

fn select(case: &Value) -> Value {
    let page = items(case, "messages").map(recent).collect();
    let filter = MessageFilter {
        after: signed(case, "after"),
        trigger_chat_log_id: text(case, "trigger"),
        progress: text(case, "progress"),
    };
    let selected = select_messages(page, filter, signed(case, "now"));
    let kept: Vec<[i64; 2]> = selected
        .messages
        .iter()
        .map(|message| [message.sequence_id, message.created_at])
        .collect();
    json!({ "kept": kept, "rebase": selected.rebase })
}

fn request(case: &Value) -> Value {
    let chat_id = signed(case, "chat_id");
    let scope = Scope::new("1", "2", text(case, "thread"));
    let recent = recent_messages_request(chat_id, &scope, signed(case, "now"));
    json!({
        "recent": serde_json::to_string(&recent).expect("encode recent request"),
        "member_stats": serde_json::to_string(&member_stats_request(chat_id)).expect("encode stats request"),
    })
}

async fn cursor(case: &Value) -> Value {
    let state = TempState::open().await;
    let cursors = SummaryCursors::new(state.db.clone());
    let mut loads = Vec::new();
    for op in items(case, "ops") {
        let scope = Scope::new(text(op, "room"), text(op, "user"), text(op, "thread"));
        let kind = match text(op, "op") {
            "store" => CursorWrite::Advance,
            "rebase" => CursorWrite::Rebase,
            _ => {
                loads.push(
                    cursors
                        .load(&scope)
                        .await
                        .map_or_else(|_| json!("error"), |cursor| json!(cursor)),
                );
                continue;
            }
        };
        let update = CursorUpdate {
            scope,
            cursor: signed(op, "cursor"),
            kind,
        };
        if cursors
            .write(&update, Instant::now() + Duration::from_secs(5))
            .await
            .is_err()
        {
            loads.push(json!("error"));
        }
    }
    json!({ "loads": loads, "rows": cursor_rows(&state).await })
}

async fn cursor_rows(state: &TempState) -> Vec<String> {
    state
        .db
        .read(|connection| {
            let mut statement = connection.prepare(
                "SELECT room_id, user_id, thread_id, last_message_id FROM chat_summary_cursors ORDER BY room_id, user_id, thread_id",
            )?;
            let rows = statement
                .query_map([], |row| {
                    let (room, user, thread, cursor): (String, String, String, i64) =
                        (row.get(0)?, row.get(1)?, row.get(2)?, row.get(3)?);
                    Ok(format!("{room}/{user}/{thread}={cursor}"))
                })?
                .collect::<Result<Vec<_>, rusqlite::Error>>()?;
            Ok::<_, sqlitedb::Error>(rows)
        })
        .await
        .expect("read cursor rows")
}

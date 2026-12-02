use std::sync::Arc;

use serde_json::{Value, json};
use sqlitedb::rusqlite::types::Value as SqlValue;
use sqlitedb::rusqlite::{self, Connection, Row};

use super::{encoded, history, integer, list, text};
use crate::bot::profile::{
    NicknameMatch, NicknameProjection, ProjectionError, ProjectionStore, SearchSnapshot,
};
use crate::tests::support::TempState;

const BLANK_EVENT: &str = "INSERT OR REPLACE INTO nickname_projection_events (room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms) VALUES (?1, ?2, ?3, ' ', '', ?4)";
const EVENTS: &str = "SELECT room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms FROM nickname_projection_events ORDER BY room_id, user_id, source_log_id";
const NEGATIVES: &str = "SELECT room_id, query, observed_head, expires_at > 0 FROM nickname_projection_negative_queries ORDER BY room_id, query";
const STATES: &str = "SELECT room_id, as_of_source_log_id, iris_head_source_log_id, complete, status, last_error, expires_at - built_at FROM nickname_projection_sync_state ORDER BY room_id";

fn snapshot(op: &Value) -> SearchSnapshot {
    SearchSnapshot {
        complete: op["complete"].as_bool().unwrap_or_default(),
        durable_head: integer(op, "head"),
        query: text(op, "query").to_owned(),
        matches: list(op, "matches")
            .iter()
            .map(|found| NicknameMatch {
                user_id: text(found, "user").to_owned(),
                nickname: text(found, "nick").to_owned(),
                history: history(found, "history"),
            })
            .collect(),
    }
}

async fn blank(state: &TempState, op: &Value) -> Result<usize, rusqlite::Error> {
    let args = vec![
        SqlValue::Text(text(op, "room").to_owned()),
        SqlValue::Integer(integer(op, "sid")),
        SqlValue::Text(text(op, "user").to_owned()),
        SqlValue::Integer(integer(op, "head")),
    ];
    state.exec(BLANK_EVENT, args).await
}

async fn lookup(projection: &NicknameProjection, op: &Value) -> Value {
    match projection.lookup(text(op, "room"), text(op, "name")).await {
        Ok(found) => {
            let results: Vec<Value> = found
                .as_deref()
                .unwrap_or_default()
                .iter()
                .map(|found| json!([found.user_id, found.nickname, encoded(&found.history)]))
                .collect();
            json!({"err": false, "hit": found.is_some(), "results": results})
        }
        Err(_) => json!({"err": true, "hit": false, "results": []}),
    }
}

async fn negative(projection: &NicknameProjection, op: &Value) -> Value {
    let found = projection
        .negative_lookup(text(op, "room"), text(op, "query"))
        .await;
    json!({"err": found.is_err(), "hit": found.unwrap_or_default()})
}

async fn apply(projection: &NicknameProjection, state: &TempState, op: &Value) -> Value {
    let room = text(op, "room");
    match text(op, "op") {
        "write" => {
            let written = projection.write_through(room, snapshot(op)).await;
            json!({"err": written.is_err()})
        }
        "advance" => {
            let advanced = projection.advance_head(room, integer(op, "sid")).await;
            json!({"err": advanced.is_err()})
        }
        "blank" => json!({"err": blank(state, op).await.is_err()}),
        "lookup" => lookup(projection, op).await,
        _ => negative(projection, op).await,
    }
}

fn event(row: &Row<'_>) -> rusqlite::Result<Value> {
    Ok(json!([
        row.get::<_, String>(0)?,
        row.get::<_, i64>(1)?.to_string(),
        row.get::<_, String>(2)?,
        row.get::<_, Option<String>>(3)?,
        row.get::<_, Option<String>>(4)?,
        row.get::<_, i64>(5)?.to_string(),
    ]))
}

fn negative_row(row: &Row<'_>) -> rusqlite::Result<Value> {
    Ok(json!([
        row.get::<_, String>(0)?,
        row.get::<_, String>(1)?,
        row.get::<_, i64>(2)?.to_string(),
        row.get::<_, bool>(3)?,
    ]))
}

fn sync_state(row: &Row<'_>) -> rusqlite::Result<Value> {
    Ok(json!([
        row.get::<_, String>(0)?,
        row.get::<_, i64>(1)?.to_string(),
        row.get::<_, i64>(2)?.to_string(),
        row.get::<_, i64>(3)?,
        row.get::<_, String>(4)?,
        row.get::<_, Option<String>>(5)?,
        row.get::<_, i64>(6)?,
    ]))
}

type Mapper = fn(&Row<'_>) -> rusqlite::Result<Value>;

fn rows(connection: &Connection, statement: &str, mapper: Mapper) -> rusqlite::Result<Vec<Value>> {
    let mut statement = connection.prepare(statement)?;
    let rows = statement.query_map([], mapper)?;
    rows.collect()
}

fn tables(connection: &Connection) -> rusqlite::Result<Value> {
    Ok(json!({
        "events": rows(connection, EVENTS, event)?,
        "negatives": rows(connection, NEGATIVES, negative_row)?,
        "states": rows(connection, STATES, sync_state)?,
    }))
}

pub(super) async fn evaluate(case: &Value) -> Value {
    let state = TempState::open().await;
    let projection = NicknameProjection::new(Arc::clone(&state.db));
    let mut outs = Vec::new();
    for op in list(case, "ops") {
        outs.push(apply(&projection, &state, op).await);
    }
    let dump = state
        .db
        .read(|connection| {
            tables(connection).map_err(|error| ProjectionError::Sql("golden dump", error))
        })
        .await
        .expect("projection tables");
    drop(projection);
    state.close().await;
    json!({"outs": outs, "dump": dump})
}

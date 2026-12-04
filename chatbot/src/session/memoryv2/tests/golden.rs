use std::collections::BTreeMap;
use std::sync::Arc;
use std::time::Duration;

use serde::Serialize;
use serde::de::DeserializeOwned;
use serde_json::{Value, json};
use tokio::time::Instant;

use super::super::memtypes::{
    BudgetPolicy, CanonicalState, Patch, RecentMeta, Role as TurnRole, StateMeta, Turn,
};
use super::super::{
    Budget, PatchError, PatchGenerator, PatchInput, PrefixTargets, PrunePolicy, TriggerDecision,
    build_existing_index, choose_prefix_to_compact, composite_key, decode, decode_patch,
    decode_turn, encode, estimate_tokens, filter_chat_log, filter_patch, merge_patch,
    normalize_key, prune_state, render_brief, validate_patch,
};
use super::{MarkerGuard, StubGenerator, turn};
use crate::ai::{ContextWindowResolver, Role};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const GOLDEN_CASES: usize = 288;

fn text<'a>(case: &'a Value, key: &str) -> &'a str {
    case[key].as_str().unwrap_or_default()
}

fn int(case: &Value, key: &str) -> i64 {
    case[key].as_i64().unwrap_or_default()
}

fn strings(case: &Value, key: &str) -> Vec<String> {
    case[key].as_array().map_or_else(Vec::new, |items| {
        items
            .iter()
            .map(|item| item.as_str().unwrap_or_default().to_owned())
            .collect()
    })
}

fn sorted(value: &Value) -> Value {
    match value {
        Value::Object(map) => {
            let ordered: BTreeMap<&String, Value> =
                map.iter().map(|(key, item)| (key, sorted(item))).collect();
            Value::Object(
                ordered
                    .into_iter()
                    .map(|(key, item)| (key.clone(), item))
                    .collect(),
            )
        }
        Value::Array(items) => Value::Array(items.iter().map(sorted).collect()),
        other => other.clone(),
    }
}

fn json_text(value: &Value) -> Option<String> {
    serde_json::to_string(&sorted(value)).ok()
}

fn stored<T: DeserializeOwned + Serialize + Default>(raw: &str) -> Option<String> {
    decode::<T>(raw).ok().and_then(|value| encode(&value).ok())
}

fn decision(value: &TriggerDecision) -> Option<String> {
    json_text(&json!({
        "should_compact": value.should_compact(),
        "reason": value.reason.map_or("", |reason| reason.as_str()),
        "model": value.model,
        "context_window": value.context_window,
        "soft_budget": value.soft_budget,
        "emergency": value.emergency,
        "admission_limit": value.admission_limit,
        "last_input": value.last_input,
        "projected_next_input": value.projected_next_input,
        "used_fallback_window": value.used_fallback_window,
    }))
}

fn windows(case: &Value) -> ContextWindowResolver {
    let overrides: BTreeMap<String, u64> =
        case["overrides"]
            .as_object()
            .map_or_else(BTreeMap::new, |map| {
                map.iter()
                    .map(|(model, tokens)| (model.clone(), tokens.as_u64().unwrap_or_default()))
                    .collect()
            });
    ContextWindowResolver::new(
        &overrides,
        Some(case["fallback"].as_u64().unwrap_or_default()),
    )
}

fn policy(case: &Value) -> BudgetPolicy {
    let mut policy = BudgetPolicy::default();
    if let Some(ratio) = case["ratio"].as_f64().filter(|ratio| *ratio != 0.0) {
        policy.soft_budget_ratio = ratio;
    }
    policy
}

fn budget_case(case: &Value) -> Option<String> {
    let policy = policy(case);
    let windows = windows(case);
    let budget = Budget {
        policy: &policy,
        windows: &windows,
    };
    let model = text(case, "model");
    if case["kind"] == "thresholds" {
        let limits = policy.thresholds(int(case, "window"), case["reasoning"] == true);
        return json_text(&json!([limits.hard, limits.soft, limits.emergency]));
    }
    let meta = decode::<RecentMeta>(text(case, "raw")).ok()?;
    match text(case, "kind") {
        "trigger" => decision(&budget.should_compact(&meta, model)),
        "current_trigger" => {
            decision(&budget.should_compact_current_input(&meta, model, int(case, "input")))
        }
        _ => Some(budget.input_admission_limit(model).to_string()),
    }
}

fn prefix_case(case: &Value) -> Option<String> {
    let turns: Vec<Turn> = case["turns"]
        .as_array()?
        .iter()
        .map(|spec| {
            turn(
                int(spec, "turn_id"),
                int(spec, "exchange_id"),
                int(spec, "replay"),
            )
        })
        .collect();
    let targets: Vec<i64> = case["targets"]
        .as_array()?
        .iter()
        .filter_map(Value::as_i64)
        .collect();
    let prefix = choose_prefix_to_compact(
        &turns,
        PrefixTargets {
            tail_exchanges: targets[0],
            tail_tokens: targets[1],
            min_replay: targets[2],
            max_replay: targets[3],
        },
    );
    let ids: Vec<i64> = prefix.turns.iter().map(|turn| turn.turn_id).collect();
    json_text(&json!({"ids": ids, "replay": prefix.replay}))
}

fn validate_case(case: &Value) -> Option<String> {
    let patch = decode::<Patch>(text(case, "raw")).ok()?;
    let state = decode::<CanonicalState>(text(case, "raw2")).ok()?;
    let turns: Vec<Turn> = case["turn_ids"]
        .as_array()?
        .iter()
        .map(|id| turn(id.as_i64().unwrap_or_default(), 0, 0))
        .collect();
    let outcome = match validate_patch(&patch, &state, &turns) {
        Ok(()) => "ok",
        Err(PatchError::Schema) => "schema",
        Err(PatchError::Evidence) => "evidence",
        Err(PatchError::Target) => "target",
    };
    Some(outcome.to_owned())
}

fn merge_case(case: &Value) -> Option<String> {
    let patch = decode::<Patch>(text(case, "raw")).ok()?;
    let state = decode::<CanonicalState>(text(case, "raw2")).ok()?;
    let merged = merge_patch(&state, &patch);
    let mut pruned = merged.clone();
    prune_state(&mut pruned, PrunePolicy::default());
    json_text(&json!({
        "merged": encode(&merged).ok()?,
        "pruned": encode(&pruned).ok()?,
        "index": encode(&build_existing_index(&pruned)).ok()?,
        "brief": render_brief(&pruned),
    }))
}

fn guard_case(case: &Value) -> Option<String> {
    let guard = MarkerGuard::default();
    if case["kind"] == "filter" {
        let patch = decode::<Patch>(text(case, "raw")).ok()?;
        let filtered = filter_patch(&guard, &patch);
        return json_text(&filtered.map_or_else(
            |_| json!({"err": true, "calls": guard.calls()}),
            |kept| {
                json!({
                    "patch": encode(&kept.patch).unwrap_or_default(),
                    "fields": kept.rejected_fields,
                    "items": kept.rejected_items,
                    "fallback": kept.aggregate_fallback,
                    "calls": guard.calls(),
                })
            },
        ));
    }
    let turns: Vec<Turn> = strings(case, "texts")
        .into_iter()
        .zip(1_i64..)
        .map(|(content, id)| Turn {
            role: TurnRole::User,
            content,
            ..turn(id, (id - 1) / 2 + 1, 0)
        })
        .collect();
    let filtered = filter_chat_log(&guard, &turns);
    json_text(&filtered.map_or_else(
        |_| json!({"err": true, "calls": guard.calls()}),
        |kept| {
            let contents: Vec<&str> = kept.turns.iter().map(|turn| turn.content.as_str()).collect();
            json!({"contents": contents, "rejected": kept.rejected_messages, "calls": guard.calls()})
        },
    ))
}

const fn role_name(role: Role) -> &'static str {
    match role {
        Role::System => "system",
        Role::Developer => "developer",
        Role::User => "user",
        Role::Assistant => "assistant",
    }
}

fn request_case(case: &Value) -> Option<String> {
    let state = decode::<CanonicalState>(text(case, "raw2")).ok()?;
    let turns = strings(case, "raws")
        .iter()
        .map(|raw| decode_turn(raw).ok())
        .collect::<Option<Vec<Turn>>>()?;
    let stub = Arc::new(StubGenerator::default());
    let timeout = Duration::from_millis(case["timeout_ms"].as_u64()?);
    let generator =
        PatchGenerator::new(stub.clone(), text(case, "model").to_owned(), timeout).ok()?;
    let index = build_existing_index(&state);
    let input = PatchInput {
        state: &state,
        index: &index,
        turns: &turns,
    };
    let request = generator.request(input).ok()?;
    let runtime = tokio::runtime::Builder::new_current_thread()
        .enable_time()
        .build()
        .ok()?;
    let far = Instant::now() + Duration::from_secs(3600);
    let output = runtime.block_on(generator.complete(&request, far)).ok()?;
    let patch = generator.parse(&output).ok()?;
    let (seen, deadline, operation) = stub.take()?;
    let remaining = deadline.saturating_duration_since(Instant::now()) + Duration::from_millis(500);
    let format = seen.response_format?;
    let messages: Vec<Value> = seen
        .messages
        .iter()
        .map(|message| json!({"role": role_name(message.role), "content": message.content}))
        .collect();
    json_text(&json!({
        "messages": messages, "model": seen.model, "effort": seen.reasoning_effort,
        "format": format.name, "strict": format.strict,
        "schema": json_text(&Value::Object(format.schema))?,
        "operation": operation.unwrap_or_default(), "timeout_s": remaining.as_secs(),
        "patch": encode(&patch).ok()?,
    }))
}

fn dispatch(case: &Value) -> Option<String> {
    let raw = text(case, "raw");
    match text(case, "kind") {
        "turn" => decode_turn(raw).ok().and_then(|turn| encode(&turn).ok()),
        "recent_meta" => stored::<RecentMeta>(raw),
        "state" => stored::<CanonicalState>(raw),
        "state_meta" => stored::<StateMeta>(raw),
        "patch" => decode_patch(raw).ok().and_then(|patch| encode(&patch).ok()),
        "estimate" => Some(estimate_tokens(text(case, "text")).to_string()),
        "normalize" => {
            let parts = strings(case, "texts");
            let refs: Vec<&str> = parts.iter().map(String::as_str).collect();
            Some(format!(
                "{}\u{0}{}",
                normalize_key(text(case, "text")),
                composite_key(&refs)
            ))
        }
        "thresholds" | "trigger" | "current_trigger" | "admission" => budget_case(case),
        "prefix" => prefix_case(case),
        "validate" => validate_case(case),
        "merge" => merge_case(case),
        "brief" => decode::<CanonicalState>(text(case, "raw2"))
            .ok()
            .map(|state| render_brief(&state)),
        "filter" | "chatlog" => guard_case(case),
        "request" => request_case(case),
        other => Some(format!("unknown kind {other}")),
    }
}

#[test]
fn golden_cases_match_recorded_outputs() {
    let mut failures = Vec::new();
    let mut cases = 0;
    for (line, record) in GOLDEN.lines().enumerate() {
        let case: Value = serde_json::from_str(record).unwrap();
        let want_err = case["want"]["err"] == true;
        let matched = match dispatch(&case) {
            None => want_err,
            Some(out) => !want_err && case["want"]["out"] == Value::String(out),
        };
        if !matched {
            failures.push(format!("line {} kind {}", line + 1, text(&case, "kind")));
        }
        cases += 1;
    }
    assert_eq!(cases, GOLDEN_CASES);
    assert!(failures.is_empty(), "{failures:#?}");
}

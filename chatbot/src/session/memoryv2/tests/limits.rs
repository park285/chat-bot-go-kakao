use std::time::{Duration, Instant};

use super::super::memtypes::{CanonicalState, Patch};
use super::super::{
    MAX_PATCH_JSON_DEPTH, MAX_PATCH_OUTPUT_BYTES, PatchDecodeError, PrunePolicy, decode,
    decode_patch, estimate_tokens, merge_patch, normalize_key, prune_state, render_brief,
    validate_patch,
};
use super::turn;

const WORST_CASE_BUDGET: Duration = Duration::from_secs(5);

fn bounded<T>(work: impl FnOnce() -> T) -> T {
    let started = Instant::now();
    let value = work();
    assert!(
        started.elapsed() < WORST_CASE_BUDGET,
        "{:?}",
        started.elapsed()
    );
    value
}

#[test]
fn patch_output_size_and_depth_are_capped_before_parsing() {
    let oversized = " ".repeat(MAX_PATCH_OUTPUT_BYTES + 1);
    assert!(matches!(
        decode_patch(&oversized),
        Err(PatchDecodeError::TooLarge { bytes }) if bytes == MAX_PATCH_OUTPUT_BYTES + 1
    ));
    let deep = format!(
        "{}{}",
        "[".repeat(MAX_PATCH_JSON_DEPTH + 1),
        "]".repeat(MAX_PATCH_JSON_DEPTH + 1)
    );
    assert!(matches!(
        decode_patch(&deep),
        Err(PatchDecodeError::TooDeep)
    ));
    let nested_strings = format!(r#"{{"segment_summary":"{}"}}"#, "[[[[[[[[[[".repeat(10));
    assert!(decode_patch(&nested_strings).is_ok());
}

#[test]
fn patch_decode_errors_do_not_carry_model_output() {
    let sentinel = "INVALID_PATCH_CONTENT_SENTINEL";
    for raw in [
        format!(r#"{{"patch_schema_version":"{sentinel}"}}"#),
        format!(r#"{{"upsert_facts":[{{"evidence_turn_ids":["{sentinel}"]}}]}}"#),
        format!(r#"{{"{sentinel}":1,"{sentinel}":2}}"#),
        format!(r#"{{"upsert_facts":[{{"{sentinel}":1,"{sentinel}":2}}]}}"#),
    ] {
        let error = decode_patch(&raw).unwrap_err();
        assert!(!error.to_string().contains(sentinel), "{error}");
        assert!(!format!("{error:?}").contains(sentinel));
    }
}

#[test]
fn worst_case_patch_inputs_finish_within_budget() {
    let opening = r#"{"upsert_facts":[{"evidence_turn_ids":["#;
    let mut wide = String::from(opening);
    while wide.len() < MAX_PATCH_OUTPUT_BYTES - 16 {
        wide.push_str("1,");
    }
    wide.push_str("1]}]}");
    let patch = bounded(|| decode_patch(&wide)).unwrap();
    assert!(patch.upsert_facts[0].evidence_turn_ids.len() > 400_000);
    let deep = "[".repeat(MAX_PATCH_OUTPUT_BYTES);
    assert!(bounded(|| decode_patch(&deep)).is_err());
    let escaped = format!(r#"{{"segment_summary":"{}"}}"#, r"\u00e9".repeat(170_000));
    assert!(bounded(|| decode_patch(&escaped)).is_ok());
}

#[test]
fn worst_case_merge_and_render_finish_within_budget() {
    let text = "가 ".repeat(900);
    let facts: Vec<serde_json::Value> = (1..=64)
        .map(|n| serde_json::json!({"text": format!("{text}{n}"), "status": "active", "priority": "normal", "evidence_turn_ids": (1..=200).collect::<Vec<i64>>()}))
        .collect();
    let raw = serde_json::json!({
        "patch_schema_version": 1, "merge_version": 1,
        "upsert_facts": facts, "upsert_constraints": facts,
        "segment_summary": "s",
    })
    .to_string();
    let patch: Patch = bounded(|| decode_patch(&raw)).unwrap();
    let turns: Vec<_> = (1..=200).map(|id| turn(id, (id + 1) / 2, 0)).collect();
    let mut state = CanonicalState::default();
    for _ in 0..3 {
        assert!(validate_patch(&patch, &state, &turns).is_ok());
        state = bounded(|| merge_patch(&state, &patch));
        bounded(|| prune_state(&mut state, PrunePolicy::default()));
    }
    let brief = bounded(|| render_brief(&state));
    assert_ne!(brief, "");
    let stored = serde_json::to_string(&state).unwrap();
    let reread: CanonicalState = bounded(|| decode(&stored)).unwrap();
    assert_eq!(reread, state);
    let spaces = " \u{a0}\u{3000}x".repeat(250_000);
    assert_ne!(bounded(|| normalize_key(&spaces)), "");
    assert!(bounded(|| estimate_tokens(&spaces)) > 0);
}

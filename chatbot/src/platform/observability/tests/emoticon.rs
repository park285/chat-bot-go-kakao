use std::time::Duration;

use iris_client::webhook::SignatureVersionDiagnostics;
use serde::Deserialize;
use serde_json::Value;

use crate::bot::emoticon::{CachePath, Eviction, LoadOutcome, Lookup, Observer};
use crate::platform::observability::{Metrics, Moment, Scrape};

const GOLDEN: &str = include_str!("../testdata/emoticon.jsonl");
const FIRST: &str = "# HELP chat_bot_emoticon_cache_requests_total ";
const NEXT: &str = "# HELP chat_bot_mention_inbox_record_total ";

#[derive(Deserialize)]
struct Case {
    name: String,
    ops: Vec<Vec<Value>>,
    section: String,
}

fn label<T: Copy>(all: &[T], name: fn(T) -> &'static str, value: &Value) -> T {
    let text = value.as_str().expect("label text");
    *all.iter()
        .find(|label| name(**label) == text)
        .expect("known label")
}

fn count(value: &Value) -> usize {
    usize::try_from(value.as_u64().expect("count")).expect("count fits")
}

fn apply(metrics: &Metrics, op: &[Value]) {
    let path = || label(CachePath::ALL, CachePath::as_str, &op[1]);
    match op[0].as_str().expect("op name") {
        "lookup" => {
            metrics.observe_emoticon_lookup(path(), label(Lookup::ALL, Lookup::as_str, &op[2]));
        }
        "evict" => {
            metrics.observe_emoticon_eviction(label(Eviction::ALL, Eviction::as_str, &op[1]));
        }
        "state" => metrics.observe_emoticon_cache_state(count(&op[1]), count(&op[2])),
        "load" => metrics.observe_emoticon_load(
            path(),
            label(LoadOutcome::ALL, LoadOutcome::as_str, &op[2]),
            Duration::from_nanos(op[3].as_u64().expect("nanoseconds")),
        ),
        other => panic!("unknown op {other}"),
    }
}

fn section(metrics: &Metrics) -> String {
    let scrape = Scrape {
        signatures: SignatureVersionDiagnostics::default(),
        inbox: None,
        workers: None,
        at: Moment::now(),
    };
    let text = String::from_utf8(metrics.render(&scrape)).expect("exposition is UTF-8");
    let start = text.find(FIRST).expect("emoticon families rendered");
    let end = text.find(NEXT).expect("mention families follow");
    text[start..end].to_owned()
}

#[test]
fn emoticon_observations_render_the_recorded_families() {
    let mut differing = Vec::new();
    let mut checked = 0;
    for line in GOLDEN.lines() {
        let case: Case = serde_json::from_str(line).expect("golden row");
        let metrics = Metrics::default();
        for op in &case.ops {
            apply(&metrics, op);
        }
        if section(&metrics) != case.section {
            differing.push(case.name);
        }
        checked += 1;
    }
    assert!(checked >= 10, "{checked}");
    assert_eq!(differing, Vec::<String>::new());
}

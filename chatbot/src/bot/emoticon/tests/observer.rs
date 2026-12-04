use std::collections::BTreeMap;
use std::fs;
use std::path::Path;
use std::sync::Arc;
use std::sync::atomic::AtomicBool;
use std::time::{Duration, Instant, SystemTime};

use serde::Deserialize;
use serde_json::{Value, json};

use super::support::{Recorder, sample_pack};
use crate::bot::emoticon::{Settings, Store};

const GOLDEN: &str = include_str!("../testdata/observer.jsonl");

#[derive(Deserialize)]
struct Case {
    name: String,
    max_bytes: usize,
    max_entries: usize,
    ops: Vec<String>,
    results: Vec<Value>,
    lookups: BTreeMap<String, usize>,
    outcomes: BTreeMap<String, usize>,
    evictions: BTreeMap<String, usize>,
    state: (usize, usize),
}

struct Run<'a> {
    store: Store,
    base: &'a Path,
    touches: u64,
}

impl Run<'_> {
    fn apply(&mut self, op: &str) -> Value {
        let mut fields = op.splitn(3, ' ');
        match (fields.next(), fields.next(), fields.next()) {
            (Some("warm"), ..) => {
                let deadline = Instant::now() + Duration::from_secs(30);
                self.store
                    .warm("packcon", &AtomicBool::new(false), deadline)
                    .map_or_else(|_| json!("err"), |warmed| json!(warmed))
            }
            (Some("select"), Some(room), query) => self
                .store
                .prepare("packcon", query.unwrap_or_default())
                .and_then(|selection| self.store.select(&selection, room))
                .map_or_else(|_| json!("err"), |image| json!(&*image.file)),
            (Some("touch"), ..) => {
                self.touches += 1;
                let manifest = self.base.join("packcon/manifest.json");
                let when = SystemTime::now() + Duration::from_secs(2 * self.touches);
                let file = fs::File::options()
                    .write(true)
                    .open(manifest)
                    .expect("open manifest");
                file.set_modified(when).expect("touch manifest");
                Value::Null
            }
            (Some("remove"), Some(path), _) => {
                let _ = fs::remove_file(self.base.join("packcon").join(path));
                Value::Null
            }
            _ => panic!("unknown op {op}"),
        }
    }
}

impl Case {
    fn settings(&self) -> Settings {
        let defaults = Settings::default();
        Settings {
            max_cache_bytes: if self.max_bytes == 0 {
                defaults.max_cache_bytes
            } else {
                self.max_bytes
            },
            max_cache_entries: if self.max_entries == 0 {
                defaults.max_cache_entries
            } else {
                self.max_entries
            },
            ..defaults
        }
    }

    fn mismatch(&self) -> Option<String> {
        let directory = tempfile::tempdir().expect("tempdir");
        sample_pack().write(directory.path());
        let recorder = Arc::new(Recorder::default());
        let store = Store::new(directory.path(), self.settings(), Some(recorder.clone()))
            .with_picker(|len| len / 2);
        let mut run = Run {
            store,
            base: directory.path(),
            touches: 0,
        };
        let results: Vec<Value> = self.ops.iter().map(|op| run.apply(op)).collect();
        let seen = recorder.take();
        let evictions: BTreeMap<String, usize> = seen
            .evictions
            .into_iter()
            .map(|(reason, count)| (reason.to_owned(), count))
            .collect();
        let actual = (results, seen.lookups, seen.outcomes, evictions, seen.state);
        let expected = (
            self.results.clone(),
            self.lookups.clone(),
            self.outcomes.clone(),
            self.evictions.clone(),
            self.state,
        );
        (actual != expected).then(|| format!("{}: {actual:?} != {expected:?}", self.name))
    }
}

#[test]
fn store_operations_report_the_recorded_cache_observations() {
    let cases: Vec<Case> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden row"))
        .collect();
    let failures: Vec<String> = cases.iter().filter_map(Case::mismatch).collect();
    assert!(cases.len() >= 20, "{}", cases.len());
    assert_eq!(failures, Vec::<String>::new());
}

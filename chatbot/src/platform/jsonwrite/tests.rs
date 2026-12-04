use serde::Deserialize;

use super::{float_json, float_text};

#[derive(Deserialize)]
struct Row {
    bits: String,
    json: String,
    verb: String,
}

#[test]
fn floats_render_like_go_encoding_json_and_fmt_verb_v() {
    let mut mismatches = Vec::new();
    let mut rows = 0;
    for line in include_str!("testdata/floats.jsonl").lines() {
        let row: Row = serde_json::from_str(line).unwrap_or_else(|error| panic!("{error}: {line}"));
        let bits = u64::from_str_radix(&row.bits, 16).unwrap_or_else(|error| panic!("{error}"));
        let value = f64::from_bits(bits);
        let observed = (float_json(value), float_text(value));
        if observed != (row.json.clone(), row.verb.clone()) {
            mismatches.push(format!(
                "{}: {observed:?} want {:?} {:?}",
                row.bits, row.json, row.verb
            ));
        }
        rows += 1;
    }
    let shown: Vec<_> = mismatches.iter().take(12).collect();
    assert!(rows > 0);
    assert!(
        mismatches.is_empty(),
        "{} of {rows} differ: {shown:#?}",
        mismatches.len()
    );
}

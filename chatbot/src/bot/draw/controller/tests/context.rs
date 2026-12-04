use serde::Deserialize;

use crate::bot::draw::controller::request::cut;

const CONTEXT: &str = include_str!("../../testdata/context.json");

#[derive(Deserialize)]
struct Golden {
    previous: Previous,
}

#[derive(Deserialize)]
struct Previous {
    cuts: Vec<Sample>,
}

#[derive(Deserialize)]
struct Sample {
    text: String,
    limit: usize,
    cut: String,
}

#[test]
fn context_cuts_match_the_previous_implementation() {
    let golden: Golden = serde_json::from_str(CONTEXT).expect("context golden");
    for sample in golden.previous.cuts {
        assert_eq!(
            cut(&sample.text, sample.limit),
            sample.cut,
            "{:?}",
            sample.text
        );
    }
}

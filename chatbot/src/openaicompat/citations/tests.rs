use super::{extract, strip_tracking_params};
use crate::openaicompat::wire::OutputItem;

#[test]
fn tracking_parameters_are_removed_from_https_links() {
    for (text, expected) in [
        (
            "see https://example.com/a?utm_source=openai now",
            "see https://example.com/a now",
        ),
        (
            "https://example.com/a?utm_source=openai&k=v",
            "https://example.com/a?k=v",
        ),
        (
            "https://example.com/a?k=v&utm_source=OpenAI",
            "https://example.com/a?k=v",
        ),
        (
            "http://example.com/a?utm_source=openai",
            "http://example.com/a?utm_source=openai",
        ),
        (
            "https://example.com/a?utm_source=other",
            "https://example.com/a?utm_source=other",
        ),
        (
            "(https://example.com/a?utm_source=openai)",
            "(https://example.com/a)",
        ),
    ] {
        assert_eq!(strip_tracking_params(text), expected, "{text}");
    }
}

#[test]
fn url_citations_become_sources() {
    let output: Vec<OutputItem> = serde_json::from_str(r#"[{"type":"message","status":"completed","content":[{"type":"output_text","text":"answer","annotations":[
        {"type":"url_citation","title":" Doc ","url":"https://example.com/a?utm_source=openai"},
        {"type":"file_citation","title":"f"},
        {"type":"url_citation","title":"bad","url":"not a url"}
    ]}]}]"#)
    .expect("output");
    let refs: Vec<&OutputItem> = output.iter().collect();
    let citations = extract(&refs, "answer");
    assert_eq!(citations.len(), 1);
    assert_eq!(citations[0].url, "https://example.com/a");
}

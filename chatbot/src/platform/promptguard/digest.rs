use std::fmt::Write as _;

use aws_lc_rs::digest::{SHA256, digest};

use super::policy::CompiledPolicy;
use super::rulepack::{CompiledRule, RULEPACK_VERSION};

pub const ENGINE_VERSION: &str = "promptguard-engine-v3.2.7";

pub fn policy_digest(policy: &CompiledPolicy, rules: &[CompiledRule]) -> String {
    let mut document = String::with_capacity(16 * 1024);
    document.push_str("{\"engine_version\":");
    push_string(&mut document, ENGINE_VERSION);
    let _ = write!(
        document,
        ",\"rulepack_version\":{RULEPACK_VERSION},\"policy\":"
    );
    push_policy(&mut document, policy);
    document.push_str(",\"rules\":[");
    let mut sorted: Vec<&CompiledRule> = rules.iter().collect();
    sorted.sort_by(|left, right| left.id.cmp(&right.id));
    for (index, rule) in sorted.into_iter().enumerate() {
        if index > 0 {
            document.push(',');
        }
        push_rule(&mut document, rule);
    }
    document.push_str("]}");
    hex(digest(&SHA256, document.as_bytes()).as_ref())
}

pub fn hex(bytes: &[u8]) -> String {
    bytes
        .iter()
        .fold(String::with_capacity(bytes.len() * 2), |mut text, byte| {
            let _ = write!(text, "{byte:02x}");
            text
        })
}

fn push_string(document: &mut String, value: &str) {
    document.push_str(&serde_json::to_string(value).unwrap_or_default());
}

fn push_entries(document: &mut String, entries: &[(&str, f64)]) {
    document.push('[');
    for (index, (name, value)) in entries.iter().enumerate() {
        if index > 0 {
            document.push(',');
        }
        document.push_str("{\"name\":");
        push_string(document, name);
        let _ = write!(
            document,
            ",\"value\":{}}}",
            gotext::float::format_json(*value).unwrap_or_default()
        );
    }
    document.push(']');
}

fn push_policy(document: &mut String, policy: &CompiledPolicy) {
    let _ = write!(
        document,
        "{{\"review_threshold\":{},\"block_threshold\":{},\"min_block_families\":{},\"segment_multipliers\":",
        gotext::float::format_json(policy.review_threshold).unwrap_or_default(),
        gotext::float::format_json(policy.block_threshold).unwrap_or_default(),
        policy.min_block_families
    );
    push_entries(document, &policy.segment_entries());
    document.push_str(",\"view_multipliers\":");
    push_entries(document, &policy.view_entries());
    document.push('}');
}

fn push_strings(document: &mut String, values: &[String]) {
    document.push('[');
    for (index, value) in values.iter().enumerate() {
        if index > 0 {
            document.push(',');
        }
        push_string(document, value);
    }
    document.push(']');
}

fn push_field(document: &mut String, name: &str, value: &str) {
    let _ = write!(document, ",\"{name}\":");
    push_string(document, value);
}

fn push_rule(document: &mut String, rule: &CompiledRule) {
    document.push_str("{\"id\":");
    push_string(document, &rule.id);
    push_field(document, "family", &rule.family);
    push_field(document, "type", rule.rule_type.as_str());
    push_field(document, "action", rule.action.as_str());
    push_field(document, "view", rule.view.as_str());
    let mut segments: Vec<String> = super::policy::SegmentKind::ALL
        .into_iter()
        .filter(|kind| rule.segments.contains(*kind))
        .map(|kind| kind.as_str().to_owned())
        .collect();
    segments.sort();
    document.push_str(",\"segments\":");
    push_strings(document, &segments);
    if let Some(pattern) = rule
        .pattern
        .as_ref()
        .filter(|pattern| !pattern.as_str().is_empty())
    {
        push_field(document, "pattern", pattern.as_str());
    }
    if !rule.phrases.is_empty() {
        let mut phrases = rule.phrases.clone();
        phrases.sort();
        document.push_str(",\"phrases\":");
        push_strings(document, &phrases);
    }
    let _ = write!(
        document,
        ",\"weight\":{}",
        gotext::float::format_json(rule.weight).unwrap_or_default()
    );
    if !rule.match_mode.as_str().is_empty() {
        push_field(document, "match_mode", rule.match_mode.as_str());
    }
    let _ = write!(document, ",\"max_occurrences\":{}", rule.max_occurrences);
    if !rule.exclude.is_empty() {
        let exclude: Vec<String> = rule
            .exclude
            .iter()
            .map(|regex| regex.as_str().to_owned())
            .collect();
        document.push_str(",\"exclude\":");
        push_strings(document, &exclude);
    }
    let _ = write!(document, ",\"sentence_break\":{}}}", rule.sentence_break);
}

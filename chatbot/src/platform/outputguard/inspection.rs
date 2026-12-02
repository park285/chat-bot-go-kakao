use std::cell::Cell;
use std::collections::HashSet;

use crate::platform::guardtext::{self, EMBEDDED_CONTEXT_RADIUS_BYTES};

use super::protected::ProtectedIndex;
use super::work::{self, Exhausted, Work};
use super::{Evaluation, ReasonCode, rules, surfaces};

const BASE_INSPECTION_UNITS: usize = 1 << 29;
const OUTPUT_NORMALIZE_PASSES: usize = 16;
const CANDIDATE_CALL_UNITS: usize = 1024;
const SURFACE_UNITS_PER_BYTE: usize = 32;
const SURFACE_NORMALIZE_PASSES: usize = 4;
const RULE_SCAN_UNITS_PER_BYTE: usize = 4;
const MAX_CONTEXT_SEPARATOR_BYTES: usize = 16;
const CONTEXT_SEPARATOR_PUNCTUATION: &str = "-_:;,.|/\\()[]{}<>'\"`~!@#$%^&*+=?";

pub(super) fn inspection_limit(text: &str) -> usize {
    OUTPUT_NORMALIZE_PASSES
        .saturating_mul(work::normalize_units(text))
        .saturating_add(BASE_INSPECTION_UNITS)
}

pub(super) struct Inspection<'i> {
    index: Option<&'i ProtectedIndex>,
    work: Work,
    protected_matched: Cell<bool>,
}

impl<'i> Inspection<'i> {
    pub(super) const fn new(index: Option<&'i ProtectedIndex>, limit: usize) -> Self {
        Self {
            index,
            work: Work::new(limit),
            protected_matched: Cell::new(false),
        }
    }

    #[cfg(test)]
    pub(super) const fn spent_units(&self) -> usize {
        self.work.spent()
    }

    pub(super) fn run(&self, text: &str, evaluation: &mut Evaluation) {
        if let Some(index) = self.index
            && index.overlaps_text(text, &self.work).unwrap_or(false)
        {
            rules::collect(&surfaces::of(text, true), evaluation);
            evaluation.add_reason(ReasonCode::ProtectedTextOverlap);
            return;
        }
        let decoded = guardtext::decode_candidates_with_context_for_rules(
            text,
            Some(&|candidate: &str| self.rule_candidate(candidate)),
        );
        let restricted = surfaces::with_candidates(text, self.index.is_some(), &decoded.candidates);
        rules::collect(&restricted, evaluation);
        let mut complete = decoded.is_complete();
        if let Some(index) = self.index {
            complete &= self.inspect_protected(text, &restricted, index);
            if self.protected_matched.get() {
                evaluation.add_reason(ReasonCode::ProtectedTextOverlap);
            }
        }
        if !complete || self.work.is_exhausted() {
            evaluation.add_reason(ReasonCode::DecodeIncomplete);
        }
    }

    fn candidate_surfaces(&self, candidate: &str, projection: bool) -> Option<Vec<String>> {
        let units = SURFACE_UNITS_PER_BYTE * candidate.len()
            + SURFACE_NORMALIZE_PASSES * work::normalize_units(candidate);
        self.work
            .charge(CANDIDATE_CALL_UNITS + units)
            .ok()
            .map(|()| surfaces::of(candidate, projection))
    }

    fn rule_candidate(&self, candidate: &str) -> bool {
        self.candidate_surfaces(candidate, false)
            .is_none_or(|candidate_surfaces| {
                let scanned: usize = candidate_surfaces.iter().map(String::len).sum();
                self.work
                    .charge(scanned * RULE_SCAN_UNITS_PER_BYTE)
                    .is_err()
                    || rules::any_match(&candidate_surfaces)
            })
    }

    fn inspect_protected(&self, text: &str, restricted: &[String], index: &ProtectedIndex) -> bool {
        if index.overlaps_any(restricted, &self.work).unwrap_or(false) {
            self.protected_matched.set(true);
            return true;
        }
        let contribute = |candidate: &str| self.protected_candidate(index, candidate);
        let embedded = |input: &str, start: usize, end: usize, decoded: &str| {
            self.protected_candidate(index, &context_window(input, start, end, decoded))
        };
        let decoded = guardtext::decode_candidates_with_context_for_protected(
            text,
            Some(&contribute),
            Some(&embedded),
        );
        let checked: HashSet<&str> = restricted.iter().map(String::as_str).collect();
        let unchecked: Vec<String> = surfaces::of_each(&decoded.candidates, true)
            .into_iter()
            .filter(|surface| !checked.contains(surface.as_str()))
            .collect();
        if index.overlaps_any(&unchecked, &self.work).unwrap_or(false) {
            self.protected_matched.set(true);
        }
        decoded.is_complete()
    }

    fn protected_candidate(&self, index: &ProtectedIndex, candidate: &str) -> bool {
        if is_context_separator(candidate) {
            return true;
        }
        let Some(candidate_surfaces) = self.candidate_surfaces(candidate, true) else {
            return true;
        };
        match index.overlaps_any(&candidate_surfaces, &self.work) {
            Ok(true) => {
                self.protected_matched.set(true);
                true
            }
            Ok(false) => index
                .may_contain_fragment(&candidate_surfaces, &self.work)
                .unwrap_or(true),
            Err(Exhausted) => true,
        }
    }
}

fn context_window(input: &str, start: usize, end: usize, decoded: &str) -> String {
    let window_start =
        input.ceil_char_boundary(start.saturating_sub(EMBEDDED_CONTEXT_RADIUS_BYTES));
    let window_end = input.floor_char_boundary(end.saturating_add(EMBEDDED_CONTEXT_RADIUS_BYTES));
    let before = input
        .get(window_start..input.floor_char_boundary(start))
        .unwrap_or_default();
    let after = input
        .get(input.ceil_char_boundary(end)..window_end)
        .unwrap_or_default();
    let mut window = String::with_capacity(before.len() + decoded.len() + after.len());
    window.push_str(before);
    window.push_str(decoded);
    window.push_str(after);
    window
}

fn is_context_separator(candidate: &str) -> bool {
    !candidate.is_empty()
        && candidate.len() <= MAX_CONTEXT_SEPARATOR_BYTES
        && candidate
            .chars()
            .all(|value| value <= ' ' || CONTEXT_SEPARATOR_PUNCTUATION.contains(value))
}

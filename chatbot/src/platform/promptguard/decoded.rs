use std::collections::{HashMap, HashSet};
use std::rc::Rc;

use crate::platform::guardtext::{
    DecodeStatus, RegionContext, RuleDecodeRegion, RuleRegionDecoder, has_independent_rule_regions,
    prepare_rule_input, rule_decode_inputs, rule_region_context,
};

use super::evaluation::{EvaluationState, mark_incomplete};
use super::graph::{
    Path, PathNode, SourcePart, Thread, ViewGraph, build_view_graph, decode_source_parts,
    match_view_graph, materialize_path, path_key,
};
use super::policy::View;
use super::scan::{Scan, partition, plain_segment};
use super::segments::TextSegment;
use super::types::{Evaluation, Match};

#[derive(Debug)]
struct RegionHits {
    start: usize,
    end: usize,
    hits: Vec<Match>,
}

#[derive(Debug, Default)]
struct RuleEvidence {
    base: Vec<Match>,
    best: Vec<Match>,
    regions: Vec<RegionHits>,
    graph: Vec<Match>,
    original: Option<Vec<Match>>,
    confirmed: Path,
    seen: HashSet<usize>,
    seen_paths: Vec<Rc<PathNode>>,
}

impl RuleEvidence {
    fn reset_root(&mut self) {
        self.regions.clear();
        self.graph.clear();
        self.original = None;
        self.confirmed = None;
        self.seen.clear();
        self.seen_paths.clear();
    }

    fn saturated(&self, max: usize) -> bool {
        let count = self.base.len()
            + self
                .regions
                .iter()
                .map(|region| region.hits.len())
                .sum::<usize>();
        count
            .max(self.graph.len())
            .max(self.base.len() + self.best.len())
            >= max
    }

    fn commit_root(&mut self, max: usize) {
        let remaining = max.saturating_sub(self.base.len());
        let mut matches: Vec<Match> = Vec::new();
        for region in &self.regions {
            let count = remaining
                .saturating_sub(matches.len())
                .min(region.hits.len());
            matches.extend_from_slice(&region.hits[..count]);
        }
        if self.graph.len() > self.base.len() + matches.len() {
            matches = self.graph[self.base.len()..].to_vec();
        }
        if matches.len() > self.best.len() {
            self.best = matches;
        }
    }

    fn record_region(&mut self, start: usize, end: usize, matches: Vec<Match>) {
        if let Some(region) = self
            .regions
            .iter_mut()
            .find(|region| region.start == start && region.end == end)
        {
            if matches.len() > region.hits.len() {
                region.hits = matches;
            }
            return;
        }
        self.regions.push(RegionHits {
            start,
            end,
            hits: matches,
        });
    }
}

struct Observed<'o> {
    root: &'o str,
    span: (usize, usize),
    segment: &'o Rc<TextSegment>,
}

struct RootInput<'r> {
    root: &'r str,
    parts: Vec<SourcePart>,
    graphs: HashMap<View, ViewGraph>,
}

struct DecodedRegions<'s, 'e> {
    scan: &'s Scan<'e>,
    rules: Vec<RuleEvidence>,
    decoder: RuleRegionDecoder,
    status: DecodeStatus,
}

impl Scan<'_> {
    pub fn evaluate_decoded_regions(&self, input: &str, base: Evaluation) -> Option<Evaluation> {
        if !has_independent_rule_regions(input) {
            return None;
        }
        let may = |candidate: &str| self.candidate_may_contribute(candidate);
        let (prepared, semantic) = prepare_rule_input(input, Some(&may));
        let mut base = base;
        if !semantic.candidates.is_empty() {
            let (mut scored, overflow) = partition(&semantic);
            scored.extend(self.blocking_overflow_segments(&base, &scored, &overflow));
            base = self.evaluate_segments_with_base(&base, &scored);
        }
        let mut scan = DecodedRegions {
            scan: self,
            rules: self.decode_evidence(&base),
            decoder: RuleRegionDecoder::new(),
            status: semantic.status,
        };
        for root in rule_decode_inputs(&prepared) {
            scan.evaluate_root(&root);
        }
        Some(scan.evaluation())
    }

    fn decode_evidence(&self, base: &Evaluation) -> Vec<RuleEvidence> {
        let mut position = 0;
        self.engine
            .rules
            .iter()
            .map(|rule| {
                let start = position;
                while base.hits.get(position).is_some_and(|hit| hit.id == rule.id) {
                    position += 1;
                }
                RuleEvidence {
                    base: base.hits[start..position].to_vec(),
                    ..RuleEvidence::default()
                }
            })
            .collect()
    }
}

impl DecodedRegions<'_, '_> {
    fn max(&self, rule: usize) -> usize {
        self.scan.engine.rules[rule].max_occurrences
    }

    fn evaluate_root(&mut self, root: &str) {
        for entry in &mut self.rules {
            entry.reset_root();
        }
        let regions = self.decode_root(root);
        let mut input = RootInput {
            root,
            parts: decode_source_parts(root, &regions),
            graphs: HashMap::new(),
        };
        let match_graph = !regions.is_empty();
        let scan = self.scan;
        let mut proof = scan.engine.proof.proof();
        if match_graph && scan.engine.proof.is_active() {
            for part in &input.parts {
                let values: Vec<&str> = part.values.iter().map(AsRef::as_ref).collect();
                proof.visit(&values, &scan.words);
            }
        }
        for rule in 0..self.rules.len() {
            let max = self.max(rule);
            if match_graph && !self.rules[rule].saturated(max) && proof.rule_may_contribute(rule) {
                self.match_rule(&mut input, rule);
            }
            self.rules[rule].commit_root(max);
        }
    }

    fn decode_root(&mut self, root: &str) -> Vec<RuleDecodeRegion> {
        let mut regions = Vec::new();
        let mut position = 0;
        while let Some(step) = self.decoder.next_region(root, &mut position) {
            for value in &step.observed {
                let segment = plain_segment(value);
                self.observe_segment(root, (step.region.start, step.region.end), &segment);
            }
            self.status |= step.status;
            if step.region.readings.is_empty() {
                continue;
            }
            let region = self.filter_region(root, step.region);
            if !region.readings.is_empty() {
                regions.push(region);
            }
        }
        regions
    }

    fn filter_region(&mut self, root: &str, mut region: RuleDecodeRegion) -> RuleDecodeRegion {
        let readings = std::mem::take(&mut region.readings);
        for reading in readings {
            match rule_region_context(root, &region, &reading) {
                RegionContext::Unbounded => self.status |= DecodeStatus::BYTE_LIMIT,
                RegionContext::Coupled(context) if !context.is_empty() => {
                    self.observe_coupled_context(root, &region, &context);
                }
                RegionContext::Coupled(_) | RegionContext::Independent => {
                    region.readings.push(reading);
                }
            }
        }
        region
    }

    fn observe_coupled_context(&mut self, root: &str, region: &RuleDecodeRegion, context: &str) {
        let (segments, status) = self.scan.decoded_segments_with_raw(
            context,
            &Evaluation::default(),
            Some(&mut self.decoder),
        );
        self.status |= status;
        let span = (region.start, region.end);
        for segment in &segments {
            self.observe_segment(root, span, segment);
        }
        let segment = plain_segment(context);
        self.observe_segment(root, span, &segment);
    }

    fn observe_segment(&mut self, root: &str, span: (usize, usize), segment: &Rc<TextSegment>) {
        let observed = Observed {
            root,
            span,
            segment,
        };
        for rule in 0..self.rules.len() {
            self.observe_region(&observed, rule);
        }
    }

    fn observe_region(&mut self, observed: &Observed<'_>, rule: usize) {
        let remaining = self.max(rule).saturating_sub(self.rules[rule].base.len());
        if remaining == 0 {
            return;
        }
        let matches = self.scan.rule_matches(rule, observed.segment, remaining);
        if matches.is_empty() {
            return;
        }
        let (start, end) = observed.span;
        let original =
            self.scan
                .rule_matches(rule, &plain_segment(&observed.root[start..end]), remaining);
        let matches = matches[original.len().min(matches.len())..].to_vec();
        if !matches.is_empty() {
            self.rules[rule].record_region(start, end, matches);
        }
    }

    fn match_rule(&mut self, input: &mut RootInput<'_>, rule: usize) {
        let scan = self.scan;
        let compiled = &scan.engine.rules[rule];
        let views: &[View] = if compiled.view == View::Raw {
            &[View::Raw, View::Norm]
        } else {
            &[compiled.view]
        };
        for &view in views {
            let graph = input
                .graphs
                .entry(view)
                .or_insert_with(|| build_view_graph(&input.parts, view));
            if self.match_programs(input.root, graph, rule) {
                return;
            }
        }
    }

    fn match_programs(&mut self, root: &str, graph: &ViewGraph, rule: usize) -> bool {
        let scan = self.scan;
        for program in &scan.engine.rules[rule].decode_programs {
            match_view_graph(graph, program, &mut |thread| {
                self.observe_graph(root, rule, thread)
            });
            if self.rules[rule].saturated(self.max(rule)) {
                return true;
            }
        }
        false
    }

    fn observe_graph(&mut self, root: &str, rule: usize, thread: &Thread) -> bool {
        let max = self.max(rule);
        if self.rules[rule].saturated(max) {
            return true;
        }
        let Some(path) = thread.path.as_ref() else {
            return false;
        };
        let entry = &mut self.rules[rule];
        if !entry.seen.insert(path_key(&thread.path)) {
            return false;
        }
        entry.seen_paths.push(Rc::clone(path));
        let status = self.decoder.reserve_context(2 * root.len());
        self.status |= status;
        if !status.is_complete() {
            return true;
        }
        self.confirm_witness(root, rule, thread)
    }

    fn confirm_witness(&mut self, root: &str, rule: usize, thread: &Thread) -> bool {
        let max = self.max(rule);
        let (witness, combined) = materialize_path(
            root,
            &thread.path,
            &self.rules[rule].confirmed,
            thread.start,
        );
        let matches = self.scan.rule_matches(rule, &plain_segment(&witness), max);
        if self.rules[rule].original.is_none() {
            let original = self.scan.rule_matches(rule, &plain_segment(root), max);
            self.rules[rule].original = Some(original);
        }
        let entry = &mut self.rules[rule];
        let original = entry.original.as_deref().unwrap_or_default();
        let same = matches.len() == original.len()
            && matches
                .iter()
                .zip(original)
                .all(|(left, right)| left.span == right.span);
        if same {
            return false;
        }
        if matches.len() > entry.graph.len() {
            entry.graph = matches;
            entry.confirmed = combined;
        }
        entry.saturated(max)
    }

    fn evaluation(self) -> Evaluation {
        let mut state = EvaluationState::default();
        for entry in &self.rules {
            state.apply_hits(&entry.base);
            state.apply_hits(&entry.best);
        }
        let mut evaluation = state.evaluation(&self.scan.engine.policy);
        mark_incomplete(&mut evaluation, self.status);
        evaluation
    }
}

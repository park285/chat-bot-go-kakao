use std::collections::BTreeMap;
use std::str::FromStr;
use std::sync::Arc;
use std::time::{Duration, Instant, UNIX_EPOCH};

use iris_client::webhook::{Metrics as _, SignatureVersionDiagnostics};
use serde_json::Value;

use crate::ai::TokenUsage;
use crate::bot::answer::deliverylatency::Observer;
use crate::bot::mentioninbox::{
    AdmissionMetrics, ClaimResult, PolicyPhase, PolicyScope, RecordResult, RepositoryMetrics,
    Resolution, SendResult,
};
use crate::inbox::{Diagnostics, TransitionLabel};
use crate::platform::observability::answermetrics::{
    DeliveryPhase, FirstProgressObservation, FirstProgressOutcome, FirstProgressPhase,
    FirstProgressPhaseObservation, PromiseCorrectionObservation, PromiseCorrectionStatus,
};
use crate::platform::observability::labels::{
    ArtifactFormat, ArtifactStatus, EscalationStage, FeedDegraded, GroundingStatus, GuardDecision,
    GuardEvaluation, GuardSource, ThreadBindingCode,
};
use crate::platform::observability::llmmetrics::{
    FailureReason, InputTokenPreflight, InputTokenPreflightOutcome, InputTokenPreflightReason,
};
use crate::platform::observability::{Event, Metrics, Moment, Scrape, WebhookObserver};
use crate::storage::webhook_inbox::DeadReason;

const GOLDEN: &str = include_str!("../testdata/exposition.jsonl");
const RUST_ONLY: [&str; 2] = ["chat_bot_llm_attempt", "process_"];
const EPOCH_SECONDS: u64 = 1_700_000_000;
const DEAD_REASONS: [DeadReason; 4] = [
    DeadReason::Permanent,
    DeadReason::MaxAttempts,
    DeadReason::DecodeFailure,
    DeadReason::OutcomeUnknown,
];

struct Replay {
    metrics: Arc<Metrics>,
    signatures: SignatureVersionDiagnostics,
    inbox: Option<Diagnostics>,
    scrape: Duration,
    base: Instant,
}

type Handler = fn(&mut Replay, &[Value]);

const HANDLERS: [(&str, Handler); 29] = [
    ("webhook", webhook),
    ("handler", |r, a| {
        WebhookObserver(Arc::clone(&r.metrics)).observe_handler_duration(nanos(a, 0));
    }),
    ("decode", |r, a| {
        WebhookObserver(Arc::clone(&r.metrics)).observe_decode_latency(nanos(a, 0));
    }),
    ("event", event),
    ("generation", generation),
    ("guard", guard),
    ("escalation", |r, a| {
        if let Some(stage) = EscalationStage::parse(text(a, 0)) {
            r.metrics.observe_guard_escalation_fail_open(stage);
        }
    }),
    ("search_calls", |r, a| {
        r.metrics.observe_web_search_calls(unsigned(a, 0));
    }),
    ("grounding", |r, a| {
        let status = GroundingStatus::parse(text(a, 0)).expect("grounding status");
        r.metrics.observe_web_search_grounding(status);
    }),
    ("correction", correction),
    ("first_progress", first_progress),
    ("artifact", |r, a| {
        if let (Some(format), Some(status)) = (
            ArtifactFormat::parse(text(a, 0)),
            ArtifactStatus::parse(text(a, 1)),
        ) {
            r.metrics.observe_artifact_delivery(format, status);
        }
    }),
    ("post_generation", |r, a| {
        r.metrics.observe_answer_post_generation(nanos(a, 0));
    }),
    ("delivery_phase", |r, a| {
        let phase = pick(&DeliveryPhase::ALL, text(a, 0), DeliveryPhase::as_str);
        r.metrics.observe_answer_delivery_phase(phase, nanos(a, 1));
    }),
    ("record", |r, a| {
        r.metrics
            .observe_mention_inbox_record(parsed::<RecordResult>(a), count(a, 1));
    }),
    ("resolve", |r, a| {
        AdmissionMetrics::observe_mention_inbox_resolve(
            &*r.metrics,
            parsed::<Resolution>(a),
            count(a, 1),
        );
    }),
    ("claim", |r, a| {
        r.metrics
            .observe_mention_digest_claim(parsed::<ClaimResult>(a));
    }),
    ("send", |r, a| {
        r.metrics
            .observe_mention_digest_send(parsed::<SendResult>(a));
    }),
    ("policy", |r, a| {
        let phase = PolicyPhase::from_str(text(a, 0)).expect("policy phase");
        let scope = PolicyScope::from_str(text(a, 1)).expect("policy scope");
        r.metrics
            .observe_mention_inbox_policy_block(phase, scope, count(a, 2));
    }),
    ("items", |r, a| {
        r.metrics.observe_mention_digest_items(count(a, 0));
    }),
    ("pending", |r, a| {
        r.metrics.set_mention_digest_pending(count(a, 0));
    }),
    ("feed", |r, a| {
        if let Some(status) = FeedDegraded::parse(text(a, 0)) {
            r.metrics.observe_kakao_feed_degraded(status);
        }
    }),
    ("thread", |r, a| {
        r.metrics
            .observe_session_thread_binding_failure(ThreadBindingCode::classify(text(a, 0)));
    }),
    ("llm_failure", |r, a| {
        let reason = pick(&FailureReason::ALL, text(a, 0), FailureReason::as_str);
        r.metrics.observe_llm_generation_failure(reason);
    }),
    ("preflight", preflight),
    ("valkey", |r, a| {
        let at = r.moment(Duration::from_millis(unsigned(a, 2)));
        r.metrics
            .observe_valkey_info(text(a, 0), text(a, 1), at)
            .ok();
    }),
    ("valkey_unavailable", |r, _| {
        r.metrics.observe_valkey_unavailable();
    }),
    ("signatures", |r, a| {
        r.signatures = SignatureVersionDiagnostics {
            v3_validated: unsigned(a, 0),
            unknown_rejected: unsigned(a, 1),
            malformed_rejected: unsigned(a, 2),
        };
    }),
    ("inbox", inbox),
];

fn text(args: &[Value], index: usize) -> &str {
    args[index].as_str().expect("string argument")
}

fn unsigned(args: &[Value], index: usize) -> u64 {
    args[index].as_u64().expect("unsigned argument")
}

fn signed(args: &[Value], index: usize) -> i64 {
    args[index].as_i64().expect("integer argument")
}

fn count(args: &[Value], index: usize) -> usize {
    usize::try_from(unsigned(args, index)).expect("count fits usize")
}

fn nanos(args: &[Value], index: usize) -> Duration {
    Duration::from_nanos(unsigned(args, index))
}

fn parsed<T: FromStr>(args: &[Value]) -> T {
    T::from_str(text(args, 0)).ok().expect("closed label")
}

fn pick<T: Copy>(all: &[T], name: &str, label: fn(T) -> &'static str) -> T {
    all.iter()
        .copied()
        .find(|value| label(*value) == name)
        .unwrap_or_else(|| panic!("unknown label {name}"))
}

fn webhook(replay: &mut Replay, args: &[Value]) {
    let observer = WebhookObserver(Arc::clone(&replay.metrics));
    match text(args, 0) {
        "request" => observer.observe_request(),
        "unauthorized" => observer.observe_unauthorized(),
        "bad_request" => observer.observe_bad_request(),
        "duplicate" => observer.observe_duplicate(),
        "enqueue_failure" => observer.observe_enqueue_failure(),
        "accepted" => observer.observe_accepted(),
        other => panic!("unknown webhook observation {other}"),
    }
}

fn event(replay: &mut Replay, args: &[Value]) {
    let name = text(args, 0);
    let event = Event::ALL
        .into_iter()
        .find(|event| format!("{event:?}") == name)
        .unwrap_or_else(|| panic!("unknown event {name}"));
    replay.metrics.count(event);
}

fn generation(replay: &mut Replay, args: &[Value]) {
    let usage = TokenUsage {
        input: signed(args, 1),
        cached_input: signed(args, 2),
        cache_write: signed(args, 3),
        ..TokenUsage::default()
    };
    replay
        .metrics
        .observe_llm_generation(nanos(args, 0), &usage);
}

fn guard(replay: &mut Replay, args: &[Value]) {
    if let (Some(source), Some(decision)) = (
        GuardSource::parse(text(args, 0)),
        GuardDecision::parse(text(args, 1)),
    ) {
        replay.metrics.observe_guard_evaluation(GuardEvaluation {
            source,
            decision,
            cache_hit: args[2].as_bool().expect("cache hit"),
        });
    }
}

fn correction(replay: &mut Replay, args: &[Value]) {
    replay
        .metrics
        .observe_promise_correction(&PromiseCorrectionObservation {
            status: pick(
                &PromiseCorrectionStatus::ALL,
                text(args, 0),
                PromiseCorrectionStatus::as_str,
            ),
            called: args[1].as_bool().expect("called"),
            duration: nanos(args, 2),
        });
}

fn first_progress(replay: &mut Replay, args: &[Value]) {
    let phases = args[2]
        .as_array()
        .expect("phases")
        .iter()
        .map(|phase| {
            let phase = phase.as_array().expect("phase pair");
            FirstProgressPhaseObservation {
                phase: pick(
                    &FirstProgressPhase::ALL,
                    text(phase, 0),
                    FirstProgressPhase::as_str,
                ),
                duration: nanos(phase, 1),
            }
        })
        .collect();
    replay
        .metrics
        .observe_question_first_progress(&FirstProgressObservation {
            outcome: pick(
                &FirstProgressOutcome::ALL,
                text(args, 0),
                FirstProgressOutcome::as_str,
            ),
            e2e_duration: nanos(args, 1),
            phases,
        });
}

fn preflight(replay: &mut Replay, args: &[Value]) {
    let outcome = pick(
        &InputTokenPreflightOutcome::ALL,
        text(args, 0),
        InputTokenPreflightOutcome::as_str,
    );
    let reason = pick(
        &InputTokenPreflightReason::ALL,
        text(args, 1),
        InputTokenPreflightReason::as_str,
    );
    if let Some(preflight) = InputTokenPreflight::new(outcome, reason) {
        replay.metrics.observe_input_token_preflight(preflight);
    }
}

fn inbox(replay: &mut Replay, args: &[Value]) {
    let counts = |index: usize| -> Vec<u64> {
        args[index]
            .as_array()
            .expect("counts")
            .iter()
            .map(|count| count.as_u64().expect("count"))
            .collect()
    };
    let (transitions, dead) = (counts(0), counts(1));
    replay.inbox = Some(Diagnostics {
        transitions: std::array::from_fn(|index| (TransitionLabel::ALL[index], transitions[index])),
        dead_reasons: std::array::from_fn(|index| (DEAD_REASONS[index], dead[index])),
        dead_rows: count(args, 2),
        unresolved_dead_rows: count(args, 3),
        oldest_retry_age: nanos(args, 4),
        oldest_dead_age: nanos(args, 5),
        local_buffered_depth: count(args, 6),
        oldest_local_buffered_age: nanos(args, 7),
    });
}

impl Replay {
    fn moment(&self, offset: Duration) -> Moment {
        Moment {
            wall: UNIX_EPOCH + Duration::from_secs(EPOCH_SECONDS) + offset,
            monotonic: self.base + offset,
        }
    }

    fn run(ops: &Value) -> String {
        let mut replay = Self {
            metrics: Arc::new(Metrics::default()),
            signatures: SignatureVersionDiagnostics::default(),
            inbox: None,
            scrape: Duration::ZERO,
            base: Instant::now(),
        };
        for op in ops.as_array().expect("ops") {
            let op = op.as_array().expect("op");
            let name = op[0].as_str().expect("op name");
            if name == "scrape" {
                replay.scrape = Duration::from_millis(unsigned(&op[1..], 0));
                continue;
            }
            let (_, handler) = HANDLERS
                .iter()
                .find(|(candidate, _)| *candidate == name)
                .unwrap_or_else(|| panic!("unknown op {name}"));
            handler(&mut replay, &op[1..]);
        }
        let scrape = Scrape {
            signatures: replay.signatures,
            inbox: replay.inbox.as_ref(),
            workers: None,
            at: replay.moment(replay.scrape),
        };
        let rendered = String::from_utf8(replay.metrics.render(&scrape)).expect("UTF-8");
        families(&rendered)
            .into_iter()
            .filter(|(name, _)| !RUST_ONLY.iter().any(|prefix| name.starts_with(prefix)))
            .map(|(_, block)| block)
            .collect()
    }
}

fn families(text: &str) -> Vec<(String, String)> {
    let mut families: Vec<(String, String)> = Vec::new();
    for line in text.split_inclusive('\n') {
        if let Some(help) = line.strip_prefix("# HELP ") {
            let name = help.split(' ').next().expect("family name").to_owned();
            families.push((name, String::new()));
        }
        families
            .last_mut()
            .expect("line inside a family")
            .1
            .push_str(line);
    }
    families
}

fn mismatch(name: &str, expected: &str, actual: &str) -> String {
    let line = expected
        .lines()
        .zip(actual.lines())
        .find(|(want, got)| want != got)
        .map_or_else(
            || "length differs".to_owned(),
            |(want, got)| format!("want {want:?} got {got:?}"),
        );
    format!("{name}: {line}")
}

fn delta_mismatch(
    name: &str,
    row: &Value,
    baseline: &BTreeMap<String, String>,
    actual: &str,
) -> Option<String> {
    let mut expected = baseline.clone();
    for (family, block) in row["families"].as_object().expect("family delta") {
        match block.as_str().expect("family block") {
            "" => expected.remove(family),
            block => expected.insert(family.clone(), block.to_owned()),
        };
    }
    let actual: BTreeMap<String, String> = families(actual).into_iter().collect();
    (actual != expected).then(|| {
        let differing = expected
            .iter()
            .find(|(family, block)| actual.get(*family) != Some(*block))
            .map_or("family set differs", |(family, _)| family.as_str());
        format!("{name}: {differing}")
    })
}

#[test]
fn replayed_observations_render_the_recorded_go_exposition() {
    let mut baseline: Option<BTreeMap<String, String>> = None;
    let mut failures = Vec::new();
    let rows: Vec<Value> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden row is JSON"))
        .collect();
    for row in &rows {
        let name = row["name"].as_str().expect("row name");
        let actual = Replay::run(&row["ops"]);
        let failure = if let Some(expected) = row["text"].as_str() {
            baseline.get_or_insert_with(|| families(expected).into_iter().collect());
            (actual != expected).then(|| mismatch(name, expected, &actual))
        } else {
            let baseline = baseline.as_ref().expect("first golden row is complete");
            delta_mismatch(name, row, baseline, &actual)
        };
        failures.extend(failure);
    }
    assert!(rows.len() > 2, "golden corpus is empty");
    assert!(
        failures.is_empty(),
        "{} of {} rows differ:\n{}",
        failures.len(),
        rows.len(),
        failures.join("\n")
    );
}

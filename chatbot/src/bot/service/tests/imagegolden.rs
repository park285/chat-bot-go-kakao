use std::sync::Arc;

use serde::{Deserialize, Serialize};
use serde_json::Value;
use tokio::task::JoinSet;
use tracing::instrument::WithSubscriber;

use super::fixture::{ANSWER, Fixture, IrisState, ROOM, Recorder, Setup, locked};
use crate::bot::service::access::AccessLists;
use crate::bot::service::scope::Attribution;
use crate::bot::types::IncomingMessage;
use crate::inbox::Processing;
use crate::platform::irisroute::OBSERVER;
use crate::platform::observability::Metrics;
use crate::tests::support::logs::Logs;

const CASES: &str = include_str!("../testdata/images.jsonl");
const BANNED_USER: &str = "666";
const CONCURRENT_CASES: usize = 8;
const STATUS_CARD_PREFIX: &str = "════";

#[derive(Clone, Deserialize)]
#[serde(default)]
#[derive(Default)]
struct Message {
    id: String,
    text: String,
    #[serde(rename = "type")]
    kind: String,
    attachment: String,
    thread_id: String,
    thread_scope: i64,
    user_id: String,
    route: String,
    room_type: String,
}

impl Message {
    fn incoming(&self) -> IncomingMessage {
        IncomingMessage {
            text: self.text.clone(),
            route: self.route.clone(),
            room_id: ROOM.to_owned(),
            user_id: self.user_id.clone(),
            sender_name: "보낸이".to_owned(),
            chat_log_id: format!("{}0", self.id),
            room_type: self.room_type.clone(),
            thread_id: self.thread_id.clone(),
            thread_scope: self.thread_scope,
            message_type: self.kind.clone(),
            attachment: self.attachment.clone(),
            message_id: format!("message-{}", self.id),
            canonical_message_id: format!("canonical-{}", self.id),
            source_generation_id: Some(3),
            raw_source_log_id: Some(2),
            source_log_id: self.id.parse().ok(),
            ..IncomingMessage::default()
        }
    }
}

#[derive(Clone, Debug, Default, PartialEq, Eq, Serialize, Deserialize)]
struct Observed {
    replies: Vec<String>,
    generations: Vec<usize>,
    fetches: Vec<String>,
    ignored: u64,
    accepted: u64,
    grounding: usize,
    observer: Vec<String>,
}

#[derive(Clone, Deserialize)]
struct Case {
    name: String,
    messages: Vec<Message>,
    #[serde(flatten)]
    expected: Observed,
    previous: Option<Value>,
    reason: Option<String>,
}

struct Probe {
    iris: Arc<IrisState>,
    generator: Arc<Recorder>,
    metrics: Arc<Metrics>,
}

impl Probe {
    fn of(fixture: &Fixture) -> Self {
        Self {
            iris: Arc::clone(&fixture.iris.0),
            generator: Arc::clone(&fixture.generator),
            metrics: Arc::clone(&fixture.metrics),
        }
    }

    fn observed(&self, keys: &[String], logs: &Logs, observer: Vec<String>) -> Observed {
        let catalog = super::catalog();
        let label = |body: String| {
            keys.iter()
                .find(|key| catalog.get(key, &[]) == body)
                .cloned()
                .unwrap_or_else(|| answer_label(&body).to_owned())
        };
        let chunks = locked(&self.iris.chunks);
        Observed {
            replies: self
                .iris
                .transport
                .sent()
                .into_iter()
                .map(|sent| label(sent.body))
                .collect(),
            generations: locked(&self.generator.requests)
                .iter()
                .map(|request| request.input_images.len())
                .collect(),
            fetches: chunks
                .iter()
                .map(|chunk| {
                    format!(
                        "{}/{}/{}/{}",
                        chunk.kind(),
                        chunk.message_id(),
                        chunk.chat_log_id(),
                        chunk.media_index()
                    )
                })
                .collect(),
            ignored: super::counter(&self.metrics, "chat_bot_bot_ignored_total"),
            accepted: super::counter(&self.metrics, "chat_bot_bot_ask_accepted_total"),
            grounding: logs.count("referenced_context_grounding"),
            observer,
        }
    }
}

fn answer_label(body: &str) -> &'static str {
    if body.starts_with(STATUS_CARD_PREFIX) {
        "status"
    } else if body.contains(ANSWER) {
        "answer"
    } else {
        "raw"
    }
}

async fn deliver(fixture: &Fixture, messages: &[Message]) -> Vec<String> {
    let mut observer = Vec::new();
    for message in messages {
        let incoming = message.incoming();
        let processing = Processing::default();
        if message.route == OBSERVER {
            Attribution::Message(processing.clone())
                .scope(fixture.service.observe_observer(&incoming))
                .await;
            observer.push(processing.reported().as_str().to_owned());
        } else {
            fixture.service.handle_incoming(&processing, incoming).await;
        }
    }
    observer
}

async fn replay(case: Case, keys: Arc<Vec<String>>) -> Option<String> {
    assert_eq!(
        case.previous.is_some(),
        case.reason.is_some(),
        "{}",
        case.name
    );
    let none: [&str; 0] = [];
    let fixture = Fixture::start(Setup {
        access: AccessLists::new(&[BANNED_USER], &none, &none, &none),
        ..Setup::default()
    })
    .await;
    let logs = Logs::default();
    let outcomes = deliver(&fixture, &case.messages)
        .with_subscriber(logs.clone())
        .await;
    fixture.until(Fixture::idle).await;
    let probe = Probe::of(&fixture);
    fixture.close().await;
    let observed = probe.observed(&keys, &logs, outcomes);
    (observed != case.expected).then(|| {
        format!(
            "{}: expected {}, observed {}",
            case.name,
            serde_json::to_string(&case.expected).unwrap_or_default(),
            serde_json::to_string(&observed).unwrap_or_default()
        )
    })
}

#[tokio::test]
async fn image_dispatch_and_observation_follow_the_recorded_outcomes() {
    let (_capture, _guard) = Logs::capture();
    let cases: Vec<Case> = CASES
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden row"))
        .collect();
    let mut keys: Vec<String> = cases
        .iter()
        .flat_map(|case| case.expected.replies.iter().cloned())
        .filter(|reply| reply.starts_with("bot."))
        .collect();
    keys.sort();
    keys.dedup();
    let keys = Arc::new(keys);
    let mut pending = cases.into_iter();
    let mut running = JoinSet::new();
    let mut mismatches = Vec::new();
    loop {
        while running.len() < CONCURRENT_CASES
            && let Some(case) = pending.next()
        {
            running.spawn(replay(case, Arc::clone(&keys)));
        }
        let Some(done) = running.join_next().await else {
            break;
        };
        mismatches.extend(done.expect("case finishes"));
    }
    mismatches.sort();
    assert_eq!(mismatches, Vec::<String>::new());
}

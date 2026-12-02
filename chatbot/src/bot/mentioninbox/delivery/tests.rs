mod cancel;
mod flow;
mod golden;
mod lock;
mod privacy;
mod reload;
mod retry;
mod validation;

use std::collections::{BTreeMap, VecDeque};
use std::fmt;
use std::future::{Future, ready};
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};
use std::time::{Duration, SystemTime};

use iris_client::webhook::{Message, MessageJson, WebhookMention};
use iris_client::{ReplyAcceptedResponse, ReplyStatusSnapshot, SendOptions};
use sqlitedb::WriteOptions;
use sqlitedb::rusqlite::OptionalExtension;
use tokio::time::Instant;

use super::{Controller, DeliveryMetrics, Deps};
use crate::bot::irisreply::{
    ConflictCode, FailureClass, Payload, ReplyTransport, Sender, TransportError,
};
use crate::bot::mentioninbox::{
    AccessPolicy, AdmissionMetrics, AdmissionRecorder, Claim, ClaimResult, ClaimState, Error, Item,
    ItemState, Policy, PolicyPhase, PolicyScope, RecordResult, RepositoryMetrics, Resolution,
    SendResult, StateRepository, claim_id, markdown_sha256,
};
use crate::bot::profile::{HistoryEntry, Lookup, LookupError, Member, NicknameMatch};
use crate::bot::types::IncomingMessage;
use crate::storage::statedb::from_unix_ms;
use crate::tests::support::TempState;
use tracing::field::{Field, Visit};
use tracing::span::{Attributes, Id, Record};
use tracing::subscriber::DefaultGuard;
use tracing::{Event, Metadata, Subscriber};

const ROOM: &str = "100";
const TARGET: &str = "20";
const RETURN_LOG: &str = "2000";
const GO_ZERO_TIME_MS: i64 = -62_135_596_800_000;

fn guard<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

fn go_zero_time() -> SystemTime {
    from_unix_ms(GO_ZERO_TIME_MS)
}

#[derive(Default)]
struct Observed {
    sends: Vec<SendResult>,
    items: Vec<usize>,
    blocks: Vec<(PolicyPhase, PolicyScope, usize)>,
}

#[derive(Default)]
struct Metrics(Mutex<Observed>);

impl Metrics {
    fn sends(&self) -> Vec<SendResult> {
        guard(&self.0).sends.clone()
    }

    fn items(&self) -> Vec<usize> {
        guard(&self.0).items.clone()
    }

    fn blocks(&self) -> Vec<(PolicyPhase, PolicyScope, usize)> {
        guard(&self.0).blocks.clone()
    }
}

impl AdmissionMetrics for Metrics {
    fn observe_mention_inbox_record(&self, _: RecordResult, _: usize) {}

    fn observe_mention_inbox_resolve(&self, _: Resolution, _: usize) {}

    fn observe_mention_digest_claim(&self, _: ClaimResult) {}

    fn observe_mention_inbox_policy_block(&self, _: PolicyPhase, _: PolicyScope, _: usize) {}
}

impl RepositoryMetrics for Metrics {
    fn observe_mention_inbox_resolve(&self, _: Resolution, _: usize) {}

    fn set_mention_digest_pending(&self, _: usize) {}
}

impl DeliveryMetrics for Metrics {
    fn observe_mention_digest_send(&self, result: SendResult) {
        guard(&self.0).sends.push(result);
    }

    fn observe_mention_digest_items(&self, count: usize) {
        guard(&self.0).items.push(count);
    }

    fn observe_mention_inbox_policy_block(
        &self,
        phase: PolicyPhase,
        scope: PolicyScope,
        count: usize,
    ) {
        guard(&self.0).blocks.push((phase, scope, count));
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
struct Visible {
    request_id: String,
    body: String,
    rich_text: bool,
    thread_id: Option<String>,
}

#[derive(Default)]
struct IrisState {
    failures: VecDeque<TransportError>,
    visible: Vec<Visible>,
    attempts: Vec<Instant>,
}

#[derive(Clone, Default)]
struct FakeIris(Arc<Mutex<IrisState>>);

impl FakeIris {
    fn fail_next(&self, failures: impl IntoIterator<Item = TransportError>) {
        guard(&self.0).failures.extend(failures);
    }

    fn seed(&self, visible: Visible) {
        guard(&self.0).visible.push(visible);
    }

    fn visible(&self) -> Vec<Visible> {
        guard(&self.0).visible.clone()
    }

    fn attempts(&self) -> Vec<Instant> {
        guard(&self.0).attempts.clone()
    }

    fn accept(
        &self,
        room: &str,
        payload: Payload<'_>,
        options: &SendOptions,
    ) -> Result<ReplyAcceptedResponse, TransportError> {
        let mut state = guard(&self.0);
        state.attempts.push(Instant::now());
        if let Some(failure) = state.failures.pop_front() {
            return Err(failure);
        }
        let (body, rich_text) = match payload {
            Payload::Text(body) => (body, false),
            Payload::RichText(body) => (body, true),
            Payload::Image(_) | Payload::Images(_) | Payload::File(_) => {
                return Err(permanent());
            }
        };
        let request_id = options.client_request_id.clone().unwrap_or_default();
        let duplicate = match state
            .visible
            .iter()
            .find(|seen| seen.request_id == request_id)
        {
            Some(seen) if seen.body == body => true,
            Some(_) => return Err(conflict()),
            None => {
                state.visible.push(Visible {
                    request_id: request_id.clone(),
                    body: body.to_owned(),
                    rich_text,
                    thread_id: options.thread_id.clone(),
                });
                false
            }
        };
        Ok(ReplyAcceptedResponse {
            success: true,
            delivery: "handoff_completed".to_owned(),
            request_id: format!("iris-{request_id}"),
            room: room.to_owned(),
            kind: "message".to_owned(),
            duplicate: duplicate.then_some(true),
        })
    }
}

impl ReplyTransport for FakeIris {
    fn send(
        &self,
        room: &str,
        payload: Payload<'_>,
        options: &SendOptions,
    ) -> impl Future<Output = Result<ReplyAcceptedResponse, TransportError>> + Send {
        ready(self.accept(room, payload, options))
    }

    fn reply_status(
        &self,
        _: &str,
    ) -> impl Future<Output = Result<ReplyStatusSnapshot, TransportError>> + Send {
        ready(Err(permanent()))
    }
}

fn retryable() -> TransportError {
    TransportError::new(
        FailureClass {
            retryable: true,
            ..FailureClass::default()
        },
        "503 service unavailable",
    )
}

fn permanent() -> TransportError {
    TransportError::new(
        FailureClass {
            permanent: true,
            ..FailureClass::default()
        },
        "400 bad request",
    )
}

fn conflict() -> TransportError {
    TransportError::new(
        FailureClass {
            permanent: true,
            conflict: Some(ConflictCode::PayloadMismatch),
            ..FailureClass::default()
        },
        ConflictCode::PayloadMismatch.as_str(),
    )
}

#[derive(Default)]
struct Names {
    members: Vec<Member>,
    unavailable: bool,
    requests: Mutex<Vec<Vec<String>>>,
}

impl Names {
    fn with(members: &[(&str, &str)]) -> Self {
        Self {
            members: members
                .iter()
                .map(|(user_id, nickname)| Member {
                    user_id: (*user_id).to_owned(),
                    nickname: (*nickname).to_owned(),
                })
                .collect(),
            ..Self::default()
        }
    }

    fn requests(&self) -> Vec<Vec<String>> {
        guard(&self.requests).clone()
    }
}

impl Lookup for Names {
    fn profile_image(
        &self,
        _: &str,
        _: &str,
    ) -> impl Future<Output = Result<String, LookupError>> + Send {
        ready(Err(LookupError::ImageNotFound))
    }

    fn members(&self, _: &str) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        ready(Ok(self.members.clone()))
    }

    fn members_by_user_id(
        &self,
        _: &str,
        user_ids: &[String],
    ) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        guard(&self.requests).push(user_ids.to_vec());
        ready(if self.unavailable {
            Err(LookupError::SearchIncomplete)
        } else {
            Ok(self.members.clone())
        })
    }

    fn nickname_history(
        &self,
        _: &str,
        _: &str,
        _: std::num::NonZeroUsize,
    ) -> impl Future<Output = Result<Vec<HistoryEntry>, LookupError>> + Send {
        ready(Ok(Vec::new()))
    }

    fn search_nickname_exact(
        &self,
        _: &str,
        _: &str,
    ) -> impl Future<Output = Result<Vec<NicknameMatch>, LookupError>> + Send {
        ready(Ok(Vec::new()))
    }
}

fn policy() -> Policy {
    Policy {
        enabled: true,
        recent_window: Duration::from_mins(10),
        retention: Duration::from_hours(24 * 7),
        claim_limit: 50,
        ..Policy::default()
    }
}

fn ago(duration: Duration) -> SystemTime {
    SystemTime::now() - duration
}

fn webhook(user: &str, chat_log_id: &str, mentions: &[&str]) -> Message {
    Message {
        room: ROOM.to_owned(),
        sender: Some(format!("name-{user}")),
        json: MessageJson {
            user_id: user.to_owned(),
            chat_log_id: chat_log_id.to_owned(),
            mentions: mentions
                .iter()
                .map(|target| WebhookMention {
                    user_id: (*target).to_owned(),
                    ..WebhookMention::default()
                })
                .collect(),
            ..MessageJson::default()
        },
        ..Message::default()
    }
}

fn returning() -> IncomingMessage {
    IncomingMessage {
        room_id: ROOM.to_owned(),
        user_id: TARGET.to_owned(),
        chat_log_id: RETURN_LOG.to_owned(),
        ..IncomingMessage::default()
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
struct ClaimRow {
    state: String,
    attempts: i64,
    body: Option<String>,
    started: bool,
}

type Delivery = Controller<StateRepository, Sender<FakeIris>, Names>;

struct Fixture {
    state: TempState,
    metrics: Arc<Metrics>,
    recorder: Arc<AdmissionRecorder>,
    iris: FakeIris,
}

impl Fixture {
    async fn open() -> Self {
        let state = TempState::open().await;
        let metrics = Arc::new(Metrics::default());
        let recorder =
            AdmissionRecorder::new(&policy(), Arc::clone(&metrics) as Arc<dyn AdmissionMetrics>)
                .expect("recorder");
        Self {
            state,
            metrics,
            recorder: Arc::new(recorder),
            iris: FakeIris::default(),
        }
    }

    async fn admit(&self, message: Message, admitted_at: SystemTime) {
        let recorder = Arc::clone(&self.recorder);
        let hook = self
            .state
            .db
            .write(WriteOptions::default(), move |tx| {
                recorder.record(tx, &message, admitted_at)
            })
            .await
            .expect("record admission");
        hook();
    }

    async fn claim_with(&self, senders: &[&str]) -> String {
        for (offset, sender) in (1001_u32..).zip(senders) {
            let message = webhook(sender, &offset.to_string(), &[TARGET]);
            self.admit(message, ago(Duration::from_mins(30))).await;
        }
        self.admit(
            webhook(TARGET, RETURN_LOG, &[]),
            ago(Duration::from_mins(1)),
        )
        .await;
        claim_id(ROOM, TARGET, RETURN_LOG)
    }

    fn repository(&self) -> StateRepository {
        StateRepository::new(
            Arc::clone(&self.state.db),
            Arc::clone(&self.metrics) as Arc<dyn RepositoryMetrics>,
        )
    }

    fn deps<S, R, L>(&self, store: S, sender: R, lookup: Option<L>) -> Deps<S, R, L> {
        Deps {
            store,
            sender,
            lookup,
            metrics: Arc::clone(&self.metrics) as Arc<dyn DeliveryMetrics>,
            access: AccessPolicy::new(true, &[] as &[&str], &[]),
            banned_user_ids: std::collections::HashSet::new(),
            banned_room_ids: std::collections::HashSet::new(),
        }
    }

    fn controller(&self, lookup: Option<Names>) -> Delivery {
        let sender = Sender::new(self.iris.clone());
        Controller::new(self.deps(self.repository(), sender, lookup))
    }

    async fn exec(&self, statement: &str) {
        self.state
            .exec(statement, Vec::new())
            .await
            .expect("test statement");
    }

    async fn claim_row(&self, claim_id: &str) -> Option<ClaimRow> {
        let claim_id = claim_id.to_owned();
        self.state
            .db
            .read(move |connection| {
                connection
                    .query_row(
                        "SELECT state, attempts, markdown_body, first_attempt_at IS NOT NULL \
                         FROM mention_digest_claims WHERE id = ?1",
                        [claim_id],
                        |row| {
                            Ok(ClaimRow {
                                state: row.get(0)?,
                                attempts: row.get(1)?,
                                body: row.get(2)?,
                                started: row.get(3)?,
                            })
                        },
                    )
                    .optional()
                    .map_err(Error::sql("test claim"))
            })
            .await
            .expect("claim row")
    }

    async fn item_states(&self) -> Vec<(String, String)> {
        self.state
            .db
            .read(|connection| {
                let mut statement = connection
                    .prepare("SELECT state, resolution_reason FROM mention_inbox_items ORDER BY id")
                    .map_err(Error::sql("test items"))?;
                statement
                    .query_map([], |row| Ok((row.get(0)?, row.get(1)?)))
                    .map_err(Error::sql("test items"))?
                    .collect::<Result<_, _>>()
                    .map_err(Error::sql("test items"))
            })
            .await
            .expect("item rows")
    }

    async fn assert_delivered_once(&self, claim_id: &str) {
        let row = self.claim_row(claim_id).await.expect("claim row");
        assert_eq!(row.state, "delivered");
        let visible = self.iris.visible();
        assert_eq!(visible.len(), 1, "exactly one visible digest");
        assert_eq!(
            visible[0].request_id,
            crate::bot::mentioninbox::client_request_id(claim_id)
        );
        for (state, reason) in self.item_states().await {
            assert_eq!(
                (state.as_str(), reason.as_str()),
                ("delivered", "delivered")
            );
        }
    }

    async fn close(self) {
        drop(self.recorder);
        self.state.close().await;
    }
}

fn sample_claim() -> Claim {
    let body = "**놓친 멘션 1건**".to_owned();
    let now = SystemTime::now();
    Claim {
        id: claim_id(ROOM, TARGET, RETURN_LOG),
        room_id: ROOM.to_owned(),
        target_user_id: TARGET.to_owned(),
        return_message_id: RETURN_LOG.to_owned(),
        reply_thread_id: RETURN_LOG.to_owned(),
        reply_thread_scope: 2,
        returned_at: now,
        state: ClaimState::Ready,
        body_sha256: markdown_sha256(&body),
        markdown_body: body,
        rich_text: false,
        remaining_count: 0,
        attempts: 0,
        first_attempt_at: None,
        last_attempt_at: None,
        completed_at: None,
        created_at: now,
        updated_at: now,
    }
}

fn sample_item(claim: &Claim, id: i64) -> Item {
    Item {
        id,
        room_id: claim.room_id.clone(),
        target_user_id: claim.target_user_id.clone(),
        source_message_id: (1000 + id).to_string(),
        source_thread_id: String::new(),
        sender_user_id: "10".to_owned(),
        sender_name_snapshot: "name-10".to_owned(),
        source_thread_scope: 0,
        mentioned_at: claim.returned_at - Duration::from_mins(5),
        state: ItemState::Claimed,
        claim_id: claim.id.clone(),
        resolution: None,
        consumed_at: None,
        created_at: claim.returned_at,
        updated_at: claim.returned_at,
    }
}

#[derive(Default)]
struct Line {
    message: String,
    fields: BTreeMap<&'static str, String>,
}

impl Line {
    fn put(&mut self, name: &'static str, value: String) {
        if name == "message" {
            self.message = value;
        } else {
            self.fields.insert(name, value);
        }
    }
}

impl Visit for Line {
    fn record_str(&mut self, field: &Field, value: &str) {
        self.put(field.name(), value.to_owned());
    }

    fn record_debug(&mut self, field: &Field, value: &dyn fmt::Debug) {
        self.put(field.name(), format!("{value:?}"));
    }
}

#[derive(Clone, Default)]
struct Logs(Arc<Mutex<Vec<Line>>>);

impl Logs {
    fn capture() -> (Self, DefaultGuard) {
        let logs = Self::default();
        let capture = tracing::subscriber::set_default(logs.clone());
        (logs, capture)
    }

    fn messages(&self) -> Vec<String> {
        guard(&self.0)
            .iter()
            .map(|line| line.message.clone())
            .collect()
    }

    fn field(&self, message: &str, name: &str) -> String {
        guard(&self.0)
            .iter()
            .find(|line| line.message == message)
            .and_then(|line| line.fields.get(name).cloned())
            .unwrap_or_default()
    }

    fn assert_absent(&self, canaries: &[&str]) {
        let lines = guard(&self.0);
        let dump: Vec<String> = lines
            .iter()
            .map(|line| format!("{} {:?}", line.message, line.fields))
            .collect();
        for canary in canaries {
            let leaked: Vec<&String> = dump.iter().filter(|line| line.contains(canary)).collect();
            assert_eq!(leaked, Vec::<&String>::new(), "{canary} leaked into logs");
        }
    }
}

impl Subscriber for Logs {
    fn enabled(&self, _: &Metadata<'_>) -> bool {
        true
    }

    fn new_span(&self, _: &Attributes<'_>) -> Id {
        Id::from_u64(1)
    }

    fn record(&self, _: &Id, _: &Record<'_>) {}

    fn record_follows_from(&self, _: &Id, _: &Id) {}

    fn event(&self, event: &Event<'_>) {
        let mut line = Line::default();
        event.record(&mut line);
        guard(&self.0).push(line);
    }

    fn enter(&self, _: &Id) {}

    fn exit(&self, _: &Id) {}
}

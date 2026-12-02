mod error;
mod queries;
mod recovery;
mod replay;
mod resolution;
mod settle;
mod snapshot;
mod store;
#[cfg(test)]
mod tests;

use std::fmt::Write as _;
use std::mem;
use std::sync::Arc;
use std::time::{Duration, SystemTime};

use iris_client::REPLY_ADMISSION_RETENTION;
use iris_client::webhook::Message;
use ring::digest::{SHA256, digest};
use ring::rand::{SecureRandom, SystemRandom};
use sqlitedb::{Priority, WriteError, WriteOptions};
use tokio::time::Instant;
use workercontract::AdmissionResult;

use crate::storage::statedb::{StateDb, Tx, duration_ms};

pub use error::{AdmitError, BoxError, Error};
pub use recovery::{DrawEvidence, ExpiredClaims, RecoveryReconciler, RecoveryResult};
pub use replay::{ReplayStore, prune_nonce};
pub use resolution::{DeadResolution, ResolveDeadError, resolve_dead};
pub use settle::{DeadReason, OUTCOME_UNKNOWN, PERMANENT_FAILURE, Settlement, Transition};
pub use snapshot::{ActiveBacklog, ReadySnapshot, TerminalBacklog};

use store::{AdmissionRow, AdmitAbort, ClaimBatch};

pub const SCOPE: &str = "chatbotgo";

const CLAIM_RELEASE_TIMEOUT: Duration = Duration::from_secs(5);

pub type PartitionResolver = fn(&Message) -> Option<String>;

pub type AfterCommit = Box<dyn FnOnce() + Send>;

pub trait AdmissionRecorder: Send + Sync {
    fn record_admission(
        &self,
        tx: &Tx<'_>,
        message: &Message,
        admitted_at: SystemTime,
    ) -> Result<AfterCommit, BoxError>;
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct InboxPolicy {
    pub lease: Duration,
    pub terminal_retention: Duration,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Item {
    pub id: i64,
    pub message_id: String,
    pub message: Message,
    pub attempts: i64,
    pub created_at: SystemTime,
    pub eligible_at: SystemTime,
    pub claim_token: String,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct ClaimResult {
    pub items: Vec<Item>,
    pub decode_failed_row_ids: Vec<i64>,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Admitted {
    Accepted,
    Duplicate,
}

pub struct Repository {
    db: Arc<StateDb>,
    policy: InboxPolicy,
    reconciler: Arc<dyn RecoveryReconciler>,
    recorder: Option<Arc<dyn AdmissionRecorder>>,
    resolver: Option<PartitionResolver>,
}

impl Repository {
    pub fn new(
        db: Arc<StateDb>,
        policy: InboxPolicy,
        reconciler: Arc<dyn RecoveryReconciler>,
    ) -> Result<Self, Error> {
        if policy.lease.is_zero() || policy.terminal_retention.is_zero() {
            return Err(Error::Invalid(
                "webhook inbox policy requires positive lease and terminal retention",
            ));
        }
        if policy.terminal_retention <= REPLY_ADMISSION_RETENTION {
            return Err(Error::Invalid(
                "webhook inbox terminal retention must exceed the Iris admission retention; a redelivered webhook would re-execute instead of dedup",
            ));
        }
        Ok(Self {
            db,
            policy,
            reconciler,
            recorder: None,
            resolver: None,
        })
    }

    #[must_use]
    pub fn with_admission_recorder(mut self, recorder: Arc<dyn AdmissionRecorder>) -> Self {
        self.recorder = Some(recorder);
        self
    }

    #[must_use]
    pub fn with_partition_resolver(mut self, resolver: PartitionResolver) -> Self {
        self.resolver = Some(resolver);
        self
    }

    pub const fn policy(&self) -> InboxPolicy {
        self.policy
    }

    pub async fn admit(
        &self,
        message: &Message,
        body: &[u8],
        deadline: Option<Instant>,
    ) -> Result<Admitted, AdmitError> {
        let row = self.admission_row(message, body)?;
        let recorder = self.recorder.clone();
        let message = message.clone();
        let options = WriteOptions {
            priority: Priority::Normal,
            deadline,
        };
        let outcome = self
            .db
            .write(options, move |tx| {
                store::admit(tx, &row, recorder.as_deref(), &message)
            })
            .await;
        match outcome {
            Ok(after_commit) => {
                if let Some(after_commit) = after_commit {
                    after_commit();
                }
                Ok(Admitted::Accepted)
            }
            Err(WriteError::Aborted(AdmitAbort::Duplicate)) => Ok(Admitted::Duplicate),
            Err(WriteError::Aborted(AdmitAbort::Failed(source))) => {
                Err(AdmitError::new(AdmissionResult::Failed, source))
            }
            Err(WriteError::CommitUnknown(source)) => Err(AdmitError::new(
                AdmissionResult::OutcomeUnknown,
                Error::CommitUnknown(source),
            )),
            Err(WriteError::NotStarted(source)) => Err(AdmitError::new(
                AdmissionResult::Failed,
                Error::not_started(source),
            )),
            Err(WriteError::Expired) => {
                Err(AdmitError::new(AdmissionResult::Failed, Error::Expired))
            }
        }
    }

    fn admission_row(&self, message: &Message, body: &[u8]) -> Result<AdmissionRow, AdmitError> {
        let failed = |source| AdmitError::new(AdmissionResult::Failed, source);
        if body.is_empty() {
            return Err(failed(Error::Invalid(
                "webhook inbox message body is empty",
            )));
        }
        let message_id =
            stable_message_id(message).ok_or_else(|| failed(Error::MissingIdentity))?;
        let payload = std::str::from_utf8(body).map_err(|_| {
            AdmitError::new(
                AdmissionResult::Rejected,
                Error::Invalid("webhook inbox message body is not UTF-8"),
            )
        })?;
        let ordering_key = stable_ordering_key(message);
        let partition = self
            .resolver
            .and_then(|resolve| resolve(message))
            .as_deref()
            .map(str::trim)
            .filter(|key| !key.is_empty())
            .map_or_else(|| ordering_key.clone(), ordering_digest);
        Ok(AdmissionRow {
            message_id,
            ordering_key: format!("{ordering_key}:{partition}"),
            payload: payload.to_owned(),
        })
    }

    pub async fn claim(&self, limit: usize) -> Result<ClaimResult, Error> {
        if limit == 0 {
            return Ok(ClaimResult::default());
        }
        let token = claim_token()?;
        let guard = ReleaseGuard {
            db: Some(Arc::clone(&self.db)),
            token: token.clone(),
        };
        let batch = ClaimBatch {
            token,
            lease_ms: duration_ms(self.policy.lease),
            limit,
        };
        let outcome = self
            .db
            .write(WriteOptions::default(), move |tx| store::claim(tx, &batch))
            .await;
        let token = guard.disarm();
        match outcome {
            Ok(claimed) => Ok(claimed),
            Err(WriteError::CommitUnknown(source)) => Err(Error::ClaimUnknown {
                source,
                release: release_token(&self.db, token).await.err().map(Box::new),
            }),
            Err(other) => Err(Error::from_write(other)),
        }
    }

    pub async fn prune_terminal_before(
        &self,
        before: SystemTime,
        limit: usize,
        deadline: Option<Instant>,
    ) -> Result<usize, Error> {
        if limit == 0 {
            return Ok(0);
        }
        let retention_ms = duration_ms(self.policy.terminal_retention);
        let before_ms = crate::storage::statedb::unix_ms(before);
        self.db
            .write(recovery::maintenance(deadline), move |tx| {
                store::prune_terminal(tx, retention_ms, before_ms, limit)
            })
            .await
            .map_err(Error::from_write)
    }
}

pub fn stable_message_id(message: &Message) -> Option<String> {
    let id = message.json.message_id.trim();
    (!id.is_empty()).then(|| format!("message:{id}"))
}

pub fn stable_ordering_key(message: &Message) -> String {
    let room = message.room.trim();
    let thread = message.json.thread_id.as_deref().map_or("", str::trim);
    if room.is_empty() || thread.is_empty() {
        ordering_digest(room)
    } else {
        ordering_digest(&format!("{room}\x1f{thread}"))
    }
}

fn ordering_digest(value: &str) -> String {
    format!("sha256:{}", sha256_hex(value))
}

fn sha256_hex(value: &str) -> String {
    hex(digest(&SHA256, value.as_bytes()).as_ref())
}

fn hex(bytes: &[u8]) -> String {
    bytes
        .iter()
        .fold(String::with_capacity(bytes.len() * 2), |mut text, byte| {
            let _ = write!(text, "{byte:02x}");
            text
        })
}

fn claim_token() -> Result<String, Error> {
    let mut bytes = [0_u8; 16];
    SystemRandom::new()
        .fill(&mut bytes)
        .map_err(|_| Error::Invalid("generate webhook inbox claim token"))?;
    Ok(hex(&bytes))
}

struct ReleaseGuard {
    db: Option<Arc<StateDb>>,
    token: String,
}

impl ReleaseGuard {
    fn disarm(mut self) -> String {
        self.db = None;
        mem::take(&mut self.token)
    }
}

impl Drop for ReleaseGuard {
    fn drop(&mut self) {
        let Some(db) = self.db.take() else {
            return;
        };
        let Ok(runtime) = tokio::runtime::Handle::try_current() else {
            tracing::warn!("webhook_inbox_claim_dropped_outside_runtime");
            return;
        };
        let token = mem::take(&mut self.token);
        runtime.spawn(async move {
            if let Err(error) = release_token(&db, token).await {
                tracing::warn!(%error, "webhook_inbox_claim_release_failed");
            }
        });
    }
}

async fn release_token(db: &StateDb, token: String) -> Result<usize, Error> {
    let options = WriteOptions {
        priority: Priority::High,
        deadline: Some(Instant::now() + CLAIM_RELEASE_TIMEOUT),
    };
    db.write(options, move |tx| store::release_claim_token(tx, &token))
        .await
        .map_err(Error::from_write)
}

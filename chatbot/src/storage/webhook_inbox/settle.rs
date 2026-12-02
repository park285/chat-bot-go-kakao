use std::time::SystemTime;

use sqlitedb::{Priority, WriteOptions};
use tokio::time::Instant;

use super::recovery::{Candidates, RecoveryResult};
use super::store::{self, Change, ClaimRef, Step};
use super::{Error, Item, Repository};
use crate::storage::statedb::unix_ms;

pub const OUTCOME_UNKNOWN: &str = "outcome_unknown";
pub const PERMANENT_FAILURE: &str = "permanent";

const MAX_ERROR_CHARS: usize = 1000;
const EXHAUSTED_REASON: &str = "max attempts exhausted";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Settlement<'a> {
    Succeeded,
    Retry {
        detail: &'a str,
        available_at: SystemTime,
        max_attempts: i64,
    },
    Unattempted {
        available_at: SystemTime,
    },
    StaleClaim,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Transition {
    Succeeded,
    Retry,
    Dead(DeadReason),
    Stale,
    Released,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum DeadReason {
    Permanent,
    MaxAttempts,
    DecodeFailure,
    OutcomeUnknown,
}

impl DeadReason {
    pub const fn as_str(self) -> &'static str {
        match self {
            Self::Permanent => PERMANENT_FAILURE,
            Self::MaxAttempts => "max_attempts",
            Self::DecodeFailure => "decode_failure",
            Self::OutcomeUnknown => OUTCOME_UNKNOWN,
        }
    }
}

impl Repository {
    pub async fn settle(
        &self,
        item: &Item,
        settlement: Settlement<'_>,
        deadline: Option<Instant>,
    ) -> Result<Transition, Error> {
        let options = WriteOptions {
            priority: Priority::High,
            deadline,
        };
        let claim = ClaimRef::of(item);
        let (change, transition) = match settlement {
            Settlement::Succeeded => (
                change(Step::Complete, Some(String::new()), false),
                Transition::Succeeded,
            ),
            Settlement::Retry {
                detail,
                available_at,
                max_attempts,
            } => retry(
                detail,
                available_at,
                dead_reason(detail, item.attempts, max_attempts),
            ),
            Settlement::Unattempted { available_at } => (
                change(Step::DeferUntil(unix_ms(available_at)), None, false),
                Transition::Released,
            ),
            Settlement::StaleClaim => {
                let recovered = self.reconcile(Candidates::Claim(claim), options).await?;
                return stale_transition(recovered);
            }
        };
        self.db
            .write(options, move |tx| store::transition(tx, &claim, &change))
            .await
            .map(|()| transition)
            .map_err(Error::from_write)
    }
}

const fn change(step: Step, detail: Option<String>, retry: bool) -> Change {
    Change {
        step,
        detail,
        retry,
    }
}

fn retry(detail: &str, available_at: SystemTime, dead: Option<DeadReason>) -> (Change, Transition) {
    match dead {
        Some(reason) => (dead_change(detail), Transition::Dead(reason)),
        None => (
            change(
                Step::ReleaseAt(unix_ms(available_at)),
                Some(truncate(detail)),
                true,
            ),
            Transition::Retry,
        ),
    }
}

fn dead_reason(detail: &str, attempts: i64, max_attempts: i64) -> Option<DeadReason> {
    match detail.trim() {
        OUTCOME_UNKNOWN => Some(DeadReason::OutcomeUnknown),
        PERMANENT_FAILURE => Some(DeadReason::Permanent),
        _ if max_attempts > 0 && attempts >= max_attempts => Some(DeadReason::MaxAttempts),
        _ => None,
    }
}

pub(super) fn dead_change(detail: &str) -> Change {
    let detail = truncate(detail);
    let reason = if detail.is_empty() {
        EXHAUSTED_REASON.to_owned()
    } else {
        detail.clone()
    };
    change(Step::ManualReview(reason), Some(detail), false)
}

fn truncate(detail: &str) -> String {
    detail.trim().chars().take(MAX_ERROR_CHARS).collect()
}

const fn stale_transition(recovered: RecoveryResult) -> Result<Transition, Error> {
    if recovered.count() == 0 {
        Err(Error::ClaimLost)
    } else if recovered.unknown > 0 {
        Ok(Transition::Dead(DeadReason::OutcomeUnknown))
    } else if recovered.completed > 0 {
        Ok(Transition::Succeeded)
    } else {
        Ok(Transition::Stale)
    }
}

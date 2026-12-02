mod dedupe;
mod golden;
mod notify;
mod privacy;

use std::collections::BTreeMap;
use std::fmt;
use std::future::{Future, ready};
use std::io;
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};

use serde_json::{Value, json};
use tracing::field::{Field, Visit};
use tracing::span::{Attributes, Id, Record};
use tracing::subscriber::DefaultGuard;
use tracing::{Event, Metadata, Subscriber};

use super::ProjectionInvalidator;
use crate::bot::types::{MessageContext, PolicyReplier, ReplyPolicy};

const DEFAULT_TEMPLATES: &str = "bot:\n  profile:\n    nickname_changed: |-\n      닉네임이 변경되었어요!\n      이전 닉네임: {OldNickname}\n      현재 닉네임: {NewNickname}\n";

fn guard<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

#[derive(Default)]
struct Recorded {
    sends: Vec<Value>,
    heads: Vec<String>,
    refuse_heads: bool,
}

#[derive(Clone, Default)]
struct Recorder(Arc<Mutex<Recorded>>);

impl Recorder {
    fn with<T>(&self, apply: impl FnOnce(&mut Recorded) -> T) -> T {
        apply(&mut self.0.lock().unwrap_or_else(PoisonError::into_inner))
    }
}

impl PolicyReplier for Recorder {
    fn send_reply_with_policy(
        &self,
        context: &MessageContext,
        message: &str,
        policy: ReplyPolicy,
    ) -> impl Future<Output = bool> + Send {
        let send = json!({
            "room": context.room_id,
            "user": context.user_id,
            "thread": context.thread_id,
            "scope": context.thread_scope,
            "message": message,
            "log": policy.failure_log,
        });
        self.with(|recorded| recorded.sends.push(send));
        ready(true)
    }
}

impl ProjectionInvalidator for Recorder {
    type Error = io::Error;

    fn advance_head(
        &self,
        room_id: &str,
        source_log_id: i64,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send {
        let head = format!("{room_id}:{source_log_id}");
        let refused = self.with(|recorded| {
            recorded.heads.push(head);
            recorded.refuse_heads
        });
        ready(if refused {
            Err(io::Error::other("projection store closed"))
        } else {
            Ok(())
        })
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

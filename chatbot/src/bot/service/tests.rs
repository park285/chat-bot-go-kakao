mod commands;
mod control;
mod emoticon;
mod fixture;
mod golden;
mod handlers;
mod imagegolden;
mod images;
mod referenced;
mod replies;
mod routes;
mod split;
mod wiring;

use std::collections::VecDeque;
use std::future::{Future, pending};
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};

use iris_client::webhook::SignatureVersionDiagnostics;
use iris_client::{ReplyAcceptedResponse, ReplyStatusSnapshot, SendOptions};

use super::reply::Replies;
use crate::bot::irisreply::{FailureClass, Payload, ReplyTransport, Sender, TransportError};
use crate::bot::types::MessageContext;
use crate::messages::Catalog;
use crate::platform::observability::{Metrics, Moment, Scrape};

const MESSAGES: &str = include_str!("../../../../configs/messages.ko.yml");

#[derive(Clone, Debug, PartialEq, Eq)]
struct Sent {
    room: String,
    kind: &'static str,
    body: String,
    request_id: String,
    thread_id: String,
    mentions: usize,
}

#[derive(Default)]
struct Script {
    failures: VecDeque<bool>,
    sent: Vec<Sent>,
    hang: bool,
}

#[derive(Default)]
struct Transport(Mutex<Script>);

impl Transport {
    fn failing(pattern: impl IntoIterator<Item = bool>) -> Self {
        Self(Mutex::new(Script {
            failures: pattern.into_iter().collect(),
            ..Script::default()
        }))
    }

    fn hanging() -> Self {
        Self(Mutex::new(Script {
            hang: true,
            ..Script::default()
        }))
    }

    fn script(&self) -> MutexGuard<'_, Script> {
        self.0.lock().unwrap_or_else(PoisonError::into_inner)
    }

    fn sent(&self) -> Vec<Sent> {
        self.script().sent.clone()
    }
}

fn rejection() -> TransportError {
    TransportError::new(
        FailureClass {
            permanent: true,
            ..FailureClass::default()
        },
        "rejected by fake transport",
    )
}

impl ReplyTransport for Transport {
    fn send(
        &self,
        room: &str,
        payload: Payload<'_>,
        options: &SendOptions,
    ) -> impl Future<Output = Result<ReplyAcceptedResponse, TransportError>> + Send {
        let body = match payload {
            Payload::Text(text) | Payload::RichText(text) => text.to_owned(),
            _ => String::new(),
        };
        let mut script = self.script();
        script.sent.push(Sent {
            room: room.to_owned(),
            kind: payload.kind(),
            body,
            request_id: options.client_request_id.clone().unwrap_or_default(),
            thread_id: options.thread_id.clone().unwrap_or_default(),
            mentions: options.mentions.len(),
        });
        let failed = script.failures.pop_front().unwrap_or(false);
        let hang = script.hang;
        let result = if failed {
            Err(rejection())
        } else {
            Ok(ReplyAcceptedResponse {
                success: true,
                delivery: "handoff_completed".to_owned(),
                request_id: options.client_request_id.clone().unwrap_or_default(),
                room: room.to_owned(),
                kind: payload.kind().to_owned(),
                duplicate: None,
            })
        };
        async move {
            if hang {
                pending::<()>().await;
            }
            result
        }
    }

    fn reply_status(
        &self,
        _request_id: &str,
    ) -> impl Future<Output = Result<ReplyStatusSnapshot, TransportError>> + Send {
        std::future::ready(Err(rejection()))
    }
}

fn catalog() -> Arc<Catalog> {
    Arc::new(Catalog::from_yaml(MESSAGES).expect("production message catalog"))
}

fn replies(transport: Transport) -> Replies<Transport> {
    Replies::new(
        Sender::new(transport),
        catalog(),
        Arc::new(Metrics::default()),
    )
}

fn sent(replies: &Replies<Transport>) -> Vec<Sent> {
    replies.sender().transport().sent()
}

fn bodies(replies: &Replies<Transport>) -> Vec<String> {
    sent(replies).into_iter().map(|sent| sent.body).collect()
}

fn exposition(metrics: &Metrics) -> String {
    let scrape = Scrape {
        signatures: SignatureVersionDiagnostics::default(),
        inbox: None,
        workers: None,
        at: Moment::now(),
    };
    String::from_utf8(metrics.render(&scrape)).expect("exposition is UTF-8")
}

fn counter(metrics: &Metrics, name: &str) -> u64 {
    exposition(metrics)
        .lines()
        .filter_map(|line| line.strip_prefix(name))
        .filter(|rest| rest.starts_with([' ', '{']))
        .filter_map(|rest| rest.rsplit(' ').next())
        .map(|value| value.parse::<u64>().expect("counter value"))
        .sum()
}

fn meta() -> MessageContext {
    MessageContext {
        room_id: "505".to_owned(),
        user_id: "12345".to_owned(),
        sender_name: "보낸이".to_owned(),
        canonical_message_id: "msg-1".to_owned(),
        ..MessageContext::default()
    }
}

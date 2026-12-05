#[cfg(test)]
mod tests;

use serde::Deserialize;
use serde_json::Value;

use super::error::{Error, Malformed};
use super::wire::Exact;
use crate::platform::jsonstrict::{JsonObject, reject_duplicate_names};
use crate::platform::sse::Event;

pub const MAX_TEXT_BYTES: usize = 1 << 20;
pub const OUTPUT_TEXT_DELTA: &str = "response.output_text.delta";
pub const RESPONSE_COMPLETED: &str = "response.completed";
const DONE: &str = "[DONE]";
const BARE_ERROR: &str = "error";
const FAILURE_TYPES: [&str; 4] = [
    BARE_ERROR,
    "response.error",
    "response.failed",
    "response.incomplete",
];
const MAX_FAILURE_CODE_BYTES: usize = 64;
const REFUSAL_CODES: [&str; 2] = ["moderation_blocked", "image_content_policy_violation"];

pub trait Handler {
    fn handles(&self, kind: &str) -> bool;
    fn handle(&mut self, kind: &str, envelope: &Envelope, payload: &[u8]) -> Result<bool, Error>;
    fn failure(&mut self, payload: &[u8]);
}

#[derive(Default, Deserialize)]
pub struct Envelope {
    #[serde(rename = "type", default)]
    pub kind: Option<String>,
    #[serde(default)]
    pub delta: Option<Value>,
    #[serde(default)]
    error: Option<Value>,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct Order {
    terminal: bool,
    done: bool,
}

impl Order {
    pub const fn terminal(self) -> bool {
        self.terminal
    }

    pub fn dispatch(&mut self, event: &Event, handler: &mut impl Handler) -> Result<(), Error> {
        let header = std::str::from_utf8(&event.event_type).map(str::trim);
        if std::str::from_utf8(&event.data).map(str::trim) == Ok(DONE) {
            if header != Ok("") || !self.terminal || self.done {
                return Err(Error::Malformed(Malformed::EventOrder));
            }
            self.done = true;
            return Ok(());
        }
        if self.terminal {
            return Err(Error::Malformed(Malformed::EventOrder));
        }
        self.terminal = process(header.ok(), &event.data, handler)?;
        Ok(())
    }
}

fn process(
    header: Option<&str>,
    payload: &[u8],
    handler: &mut impl Handler,
) -> Result<bool, Error> {
    if let Some(kind) = header.filter(|kind| FAILURE_TYPES.contains(kind)) {
        return Err(fail(handler, kind, payload));
    }
    let envelope = parse::<Envelope>(payload).ok_or(Error::Malformed(Malformed::Event))?;
    let kind = envelope.kind.as_deref().unwrap_or_default().trim();
    if kind.is_empty() {
        return if matches!(envelope.error, Some(Value::Object(_))) {
            Err(fail(handler, BARE_ERROR, payload))
        } else {
            Err(Error::Malformed(Malformed::Event))
        };
    }
    if header.is_none_or(|header| !header.is_empty() && header != kind) {
        return Err(Error::Malformed(Malformed::Event));
    }
    if FAILURE_TYPES.contains(&kind) {
        return Err(fail(handler, kind, payload));
    }
    if handler.handles(kind) {
        return handler.handle(kind, &envelope, payload);
    }
    if payload.trim_ascii_start().first() == Some(&b'{') {
        Ok(false)
    } else {
        Err(Error::Malformed(Malformed::Event))
    }
}

pub fn parse<'a, T: Deserialize<'a>>(payload: &'a [u8]) -> Option<T> {
    reject_duplicate_names(payload).ok()?;
    serde_json::from_slice::<JsonObject<T>>(payload)
        .ok()
        .map(|JsonObject(value)| value)
}

fn fail(handler: &mut impl Handler, kind: &str, payload: &[u8]) -> Error {
    handler.failure(payload);
    Error::StreamFailed(describe_failure(kind, payload))
}

pub fn describe_failure(kind: &str, payload: &[u8]) -> String {
    failure_code(payload).map_or_else(|| kind.to_owned(), |code| format!("{kind} ({code})"))
}

pub fn refusal_code(payload: &[u8]) -> Option<String> {
    failure_code(payload).filter(|code| REFUSAL_CODES.contains(&code.as_str()))
}

#[derive(Default, Deserialize)]
struct FailureEnvelope {
    #[serde(default)]
    code: Option<String>,
    #[serde(default, rename = "message")]
    _message: Option<String>,
    #[serde(default)]
    error: Exact<Described>,
    #[serde(default)]
    response: Exact<FailureResponse>,
}

#[derive(Default, Deserialize)]
struct Described {
    #[serde(default)]
    code: Option<String>,
    #[serde(default, rename = "message")]
    _message: Option<String>,
}

#[derive(Default, Deserialize)]
struct Coded {
    #[serde(default)]
    code: Option<String>,
}

#[derive(Default, Deserialize)]
struct FailureResponse {
    #[serde(default)]
    error: Exact<Coded>,
    #[serde(default)]
    incomplete_details: Exact<Incomplete>,
}

#[derive(Default, Deserialize)]
struct Incomplete {
    #[serde(default)]
    reason: Option<String>,
}

fn failure_code(payload: &[u8]) -> Option<String> {
    let envelope = parse::<FailureEnvelope>(payload)?;
    let response = envelope.response.0.unwrap_or_default();
    [
        envelope.code,
        envelope.error.0.and_then(|error| error.code),
        response.error.0.and_then(|error| error.code),
        response
            .incomplete_details
            .0
            .and_then(|details| details.reason),
    ]
    .into_iter()
    .flatten()
    .find_map(|code| sanitize_code(&code))
}

fn sanitize_code(code: &str) -> Option<String> {
    let code = code.trim();
    let valid = !code.is_empty()
        && code.len() <= MAX_FAILURE_CODE_BYTES
        && code
            .bytes()
            .all(|byte| byte.is_ascii_alphanumeric() || matches!(byte, b'_' | b'-' | b'.'));
    valid.then(|| code.to_owned())
}

#[derive(Debug, Default)]
pub struct Bounded(String);

impl Bounded {
    pub fn push(&mut self, delta: &str) -> Result<(), Error> {
        if delta.len() > MAX_TEXT_BYTES - self.0.len() {
            return Err(Error::OutputTooLarge);
        }
        self.0.push_str(delta);
        Ok(())
    }

    pub fn as_str(&self) -> &str {
        &self.0
    }

    pub fn clear(&mut self) {
        self.0.clear();
    }
}

pub fn delta_text(envelope: &Envelope) -> Result<&str, Error> {
    if envelope.kind.as_deref() != Some(OUTPUT_TEXT_DELTA) {
        return Err(Error::Malformed(Malformed::Delta));
    }
    match &envelope.delta {
        None => Ok(""),
        Some(Value::String(delta)) => Ok(delta),
        Some(_) => Err(Error::Malformed(Malformed::Delta)),
    }
}

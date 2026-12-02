use std::num::NonZeroUsize;
use std::time::{Duration, SystemTime};

use reqwest::{RequestBuilder, Response};
use serde::Deserialize;

use super::error::{Error, Malformed};
use super::wire::{Object, Text};
use crate::ai::attempt::{Probe, retry_after};
use crate::ai::{StatusError, TransportError};
use crate::platform::jsonstrict::reject_duplicate_names;
use crate::platform::sse::{Decoder, Event, Limits};

pub const ERROR_BODY_LIMIT: usize = 64 << 10;
const ERROR_BODY_TIMEOUT: Duration = Duration::from_secs(5);
const REQUEST_ID: &str = "x-request-id";
const EVENT_LIMITS: Limits = Limits::new(
    NonZeroUsize::new(10 << 20).expect("event bytes"),
    NonZeroUsize::new(256).expect("event type bytes"),
    NonZeroUsize::new(1024).expect("event data lines"),
);

pub struct Rejection {
    pub status: StatusError,
    pub detail: ErrorFields,
}

#[derive(Debug, Default, Deserialize)]
pub struct ErrorFields {
    #[serde(default)]
    pub code: Text,
    #[serde(rename = "type", default)]
    pub kind: Text,
    #[serde(default)]
    pub param: Text,
    #[serde(default)]
    pub moderation_details: Object<ModerationDetails>,
}

#[derive(Debug, Default, Deserialize)]
pub struct ModerationDetails {
    #[serde(default)]
    pub moderation_stage: Text,
    #[serde(default)]
    pub categories: super::wire::List<Text>,
}

#[derive(Default, Deserialize)]
struct ErrorEnvelope {
    #[serde(default)]
    error: Object<ErrorFields>,
}

pub fn transport(operation: &'static str, error: &reqwest::Error) -> Error {
    Error::Transport(TransportError::new(operation, error.is_timeout()))
}

pub async fn send(
    request: RequestBuilder,
    operation: &'static str,
    probe: &Probe,
    error_limit: usize,
) -> Result<Result<Response, Rejection>, Error> {
    let response = request
        .send()
        .await
        .map_err(|error| transport(operation, &error))?;
    let status = response.status().as_u16();
    probe.headers(status);
    if status == 200 {
        return Ok(Ok(response));
    }
    Ok(Err(reject(response, operation, error_limit).await))
}

async fn reject(mut response: Response, operation: &'static str, limit: usize) -> Rejection {
    let mut status = StatusError::new(operation, response.status().as_u16());
    status.retry_after = retry_after(response.headers(), SystemTime::now());
    if let Some(id) = response
        .headers()
        .get(REQUEST_ID)
        .and_then(|value| value.to_str().ok())
    {
        id.clone_into(&mut status.request_id);
    }
    let body = tokio::time::timeout(ERROR_BODY_TIMEOUT, read_bounded(&mut response, limit, None))
        .await
        .ok()
        .and_then(Result::ok)
        .flatten();
    let detail = body.as_deref().and_then(error_fields).unwrap_or_default();
    detail.code.as_str().clone_into(&mut status.code);
    detail.kind.as_str().clone_into(&mut status.error_type);
    detail.param.as_str().clone_into(&mut status.param);
    Rejection { status, detail }
}

pub fn error_fields(body: &[u8]) -> Option<ErrorFields> {
    reject_duplicate_names(body).ok()?;
    serde_json::from_slice::<ErrorEnvelope>(body).ok()?.error.0
}

pub fn log_refusal(event: &'static str, code: &str, detail: Option<&ErrorFields>) {
    let moderation = detail.and_then(|detail| detail.moderation_details.0.as_ref());
    let stage = moderation.map_or("", |details| details.moderation_stage.as_str().trim());
    let categories = moderation
        .and_then(|details| details.categories.0.as_deref())
        .unwrap_or_default()
        .iter()
        .map(Text::as_str)
        .collect::<Vec<_>>()
        .join(",");
    tracing::warn!(code, moderation_stage = stage, categories, "{event}");
}

pub async fn read_bounded(
    response: &mut Response,
    limit: usize,
    probe: Option<&Probe>,
) -> Result<Option<Vec<u8>>, reqwest::Error> {
    let mut body = Vec::new();
    while let Some(chunk) = response.chunk().await? {
        if let Some(probe) = probe {
            probe.first_event();
        }
        if chunk.len() > limit - body.len() {
            return Ok(None);
        }
        body.extend_from_slice(&chunk);
    }
    Ok(Some(body))
}

pub struct Events<'a> {
    response: Response,
    decoder: Decoder,
    ended: bool,
    operation: &'static str,
    probe: &'a Probe,
}

impl<'a> Events<'a> {
    pub const fn new(response: Response, operation: &'static str, probe: &'a Probe) -> Self {
        Self {
            response,
            decoder: Decoder::new(EVENT_LIMITS),
            ended: false,
            operation,
            probe,
        }
    }

    pub async fn next(&mut self) -> Result<Option<Event>, Error> {
        loop {
            match self.decoder.next_event() {
                Ok(Some(event)) => {
                    self.probe.first_event();
                    return Ok(Some(event));
                }
                Ok(None) if self.ended => return Ok(None),
                Ok(None) => {}
                Err(_) => return Err(Error::Malformed(Malformed::EventTooLarge)),
            }
            match self.response.chunk().await {
                Ok(Some(chunk)) => self.decoder.feed(&chunk),
                Ok(None) => {
                    self.ended = true;
                    self.decoder.finish();
                }
                Err(error) => return Err(transport(self.operation, &error)),
            }
        }
    }
}

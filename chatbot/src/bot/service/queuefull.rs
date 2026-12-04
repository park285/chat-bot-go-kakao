use std::fmt;
use std::future::Future;
use std::time::Duration;

use ring::rand::{SecureRandom, SystemRandom};

use crate::bot::irisreply::ReplyTransport;
use crate::bot::types::MessageContext;
use crate::platform::digest::hex;
use crate::platform::ttlwindow::{self, ValkeyStore};

use super::reply::Replies;

pub const SUPPRESS_WINDOW: Duration = Duration::from_mins(1);
pub const RELEASE_TIMEOUT: Duration = Duration::from_secs(1);

pub trait Windows: Sync {
    type Error: fmt::Display + Send;

    fn reserve(
        &self,
        key: &str,
        token: &str,
        ttl: Duration,
    ) -> impl Future<Output = Result<bool, Self::Error>> + Send;

    fn release(
        &self,
        key: &str,
        token: &str,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send;
}

impl Windows for ValkeyStore {
    type Error = ttlwindow::Error;

    async fn reserve(
        &self,
        key: &str,
        token: &str,
        ttl: Duration,
    ) -> Result<bool, ttlwindow::Error> {
        Self::reserve(self, key, token, ttl).await
    }

    async fn release(&self, key: &str, token: &str) -> Result<(), ttlwindow::Error> {
        Self::release(self, key, token).await
    }
}

pub fn queue_full_notice_key(room_id: &str, message_key: &str) -> String {
    format!("chatbot:queue-full-notice:{{{room_id}}}:{message_key}")
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Notice {
    pub message_key: &'static str,
    pub failure_log: &'static str,
}

pub struct QueueFullNotices<W> {
    windows: W,
}

impl<W: Windows> QueueFullNotices<W> {
    pub const fn new(windows: W) -> Self {
        Self { windows }
    }

    pub async fn notify<T: ReplyTransport>(
        &self,
        replies: &Replies<T>,
        meta: &MessageContext,
        notice: Notice,
    ) {
        let Notice {
            message_key,
            failure_log,
        } = notice;
        let key = queue_full_notice_key(&meta.room_id, message_key);
        let token = notice_token();
        match self.windows.reserve(&key, &token, SUPPRESS_WINDOW).await {
            Ok(false) => return,
            Ok(true) => {}
            Err(error) => warn("queue_full_notice_gate_failed", meta, message_key, &error),
        }
        if replies.send_message(meta, message_key, failure_log).await {
            return;
        }
        match tokio::time::timeout(RELEASE_TIMEOUT, self.windows.release(&key, &token)).await {
            Ok(Ok(())) => {}
            Ok(Err(error)) => warn(
                "queue_full_notice_release_failed",
                meta,
                message_key,
                &error,
            ),
            Err(_) => warn(
                "queue_full_notice_release_failed",
                meta,
                message_key,
                &"release deadline exceeded",
            ),
        }
    }
}

fn notice_token() -> String {
    let mut bytes = [0_u8; 16];
    if SystemRandom::new().fill(&mut bytes).is_err() {
        tracing::warn!("queue_full_notice_token_unavailable");
    }
    hex(&bytes)
}

fn warn(event: &str, meta: &MessageContext, message_key: &str, error: &dyn fmt::Display) {
    tracing::warn!(room = %meta.room_id, message_key, error = %error, "{event}");
}

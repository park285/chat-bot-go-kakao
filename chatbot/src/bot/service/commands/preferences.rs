use std::future::Future;
use std::time::Duration;

use crate::bot::irisreply::ReplyTransport;
use crate::bot::quota::Enforcer;
use crate::bot::service::reply::Replies;
use crate::bot::types::MessageContext;
use crate::inbox::Outcome;
use crate::storage::userprefs::{self, Store};

pub const STATUS_UNAVAILABLE: &str = "확인 불가";
const IMAGE_DISABLED: &str = "비활성";
const IMAGE_EXEMPT: &str = "한도 제외";
const TOGGLE_FAILED_KEY: &str = "bot.thread.toggle_failed";

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct StatusSnapshot {
    pub thread: String,
    pub image: String,
    pub usage: String,
}

pub trait QuestionStatus: Sync {
    fn usage_status(&self, meta: &MessageContext) -> impl Future<Output = String> + Send;

    fn render_dashboard(
        &self,
        meta: &MessageContext,
        include_help: bool,
        status: &StatusSnapshot,
    ) -> String;
}

pub struct ImageQuota<'a> {
    pub enforcer: Option<&'a Enforcer>,
    pub exempt: bool,
}

pub const fn on_off(enabled: bool) -> &'static str {
    if enabled { "ON" } else { "OFF" }
}

pub struct Preferences {
    store: Store,
    lookup_timeout: Duration,
}

impl Preferences {
    pub const fn new(store: Store, lookup_timeout: Duration) -> Self {
        Self {
            store,
            lookup_timeout,
        }
    }

    pub async fn lookup(&self, meta: &MessageContext) -> Option<userprefs::Preferences> {
        let looked_up =
            tokio::time::timeout(self.lookup_timeout, self.store.preferences(&meta.user_id)).await;
        match looked_up {
            Ok(Ok(preferences)) => Some(preferences),
            Ok(Err(error)) => {
                tracing::warn!(room = %meta.room_id, error = %error, "user_preference_lookup_failed");
                None
            }
            Err(_) => {
                tracing::warn!(room = %meta.room_id, error = "lookup deadline exceeded", "user_preference_lookup_failed");
                None
            }
        }
    }

    pub async fn load(&self, meta: &mut MessageContext, thread_replies: bool, persona: bool) {
        if !thread_replies && !persona {
            return;
        }
        let Some(preferences) = self.lookup(meta).await else {
            return;
        };
        if thread_replies {
            meta.thread_replies = Some(preferences.thread_replies_enabled);
        }
        if persona {
            meta.persona_id = Some(preferences.persona_id);
        }
    }

    pub async fn set_persona(&self, meta: &MessageContext, persona_id: &str) -> Result<(), String> {
        let written = tokio::time::timeout(
            self.lookup_timeout,
            self.store.set_persona_id(&meta.user_id, persona_id),
        )
        .await;
        match written {
            Ok(Ok(())) => Ok(()),
            Ok(Err(error)) => Err(error.to_string()),
            Err(_) => Err("preference write deadline exceeded".to_owned()),
        }
    }

    pub async fn toggle_thread_replies<T: ReplyTransport>(
        &self,
        replies: &Replies<T>,
        meta: &mut MessageContext,
        enabled: bool,
    ) -> Outcome {
        let written = tokio::time::timeout(
            self.lookup_timeout,
            self.store
                .set_thread_replies_enabled(&meta.user_id, enabled),
        )
        .await;
        if !matches!(written, Ok(Ok(()))) {
            replies
                .send_message(
                    meta,
                    TOGGLE_FAILED_KEY,
                    "send_thread_toggle_failure_message_failed",
                )
                .await;
            return Outcome::Success;
        }
        meta.thread_replies = Some(enabled);
        let key = if enabled {
            "bot.thread.enabled"
        } else {
            "bot.thread.disabled"
        };
        if replies
            .send_message(meta, key, "send_thread_toggle_confirmation_failed")
            .await
        {
            Outcome::Success
        } else {
            Outcome::Failed
        }
    }
}

pub struct StatusBoard<'a, Q> {
    pub preferences: &'a Preferences,
    pub status: &'a Q,
    pub quota: ImageQuota<'a>,
}

impl<Q: QuestionStatus> StatusBoard<'_, Q> {
    pub async fn render(&self, meta: &mut MessageContext, include_help: bool) -> String {
        let deadline = tokio::time::Instant::now() + self.preferences.lookup_timeout;
        let (preferences, image, usage) = tokio::join!(
            tokio::time::timeout_at(deadline, self.preferences.lookup(meta)),
            tokio::time::timeout_at(deadline, self.quota.status(meta)),
            tokio::time::timeout_at(deadline, self.status.usage_status(meta)),
        );
        let unavailable = || STATUS_UNAVAILABLE.to_owned();
        let thread = preferences.ok().flatten().map(|preferences| {
            meta.thread_replies = Some(preferences.thread_replies_enabled);
            on_off(preferences.thread_replies_enabled).to_owned()
        });
        let snapshot = StatusSnapshot {
            thread: thread.unwrap_or_else(unavailable),
            image: image.unwrap_or_else(|_| unavailable()),
            usage: usage.unwrap_or_else(|_| unavailable()),
        };
        self.status.render_dashboard(meta, include_help, &snapshot)
    }
}

impl ImageQuota<'_> {
    async fn status(&self, meta: &MessageContext) -> String {
        let Some(enforcer) = self.enforcer.filter(|enforcer| enforcer.limit() > 0) else {
            return IMAGE_DISABLED.to_owned();
        };
        if self.exempt {
            return IMAGE_EXEMPT.to_owned();
        }
        enforcer.snapshot(&meta.user_id).await.map_or_else(
            |_| STATUS_UNAVAILABLE.to_owned(),
            |snapshot| format!("{}/{}", snapshot.used, snapshot.limit),
        )
    }
}

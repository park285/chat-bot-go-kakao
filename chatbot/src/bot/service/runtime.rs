mod answer;
mod image;
mod jobs;

use std::time::Duration;

use crate::admin::DependencySnapshot;
use crate::admin::audit::{self, ListOptions, ListPage};
use crate::admin::{AuditTrail, SessionTargets, StatusSource, Target, TargetError};
use crate::bot::irisreply::DeliveryError;
use crate::bot::profile::MediaDownloader;
use crate::bot::sessioncmd;
use crate::bot::types::{
    ImageDownloadResult, ImageReplyCommand, LockScope, Locker, MessageContext, PolicyReplier,
    ReplyPolicy, ReplySender,
};
use crate::bot::userlock::LockGuard;
use crate::platform::digest::log_ref;
use crate::platform::observability::Event;
use crate::session::Session;

use super::core::Handle;
use super::mention::canonical_nickname;
use super::ports::Ports;

pub use answer::{ErrorReply, QuestionSettlement, settle_detached};
pub use jobs::{admit_reported, refusal_outcome};

const GENERATION_FAILED_KEY: &str = "bot.errors.generation_failed";

impl<P: Ports> PolicyReplier for Handle<P> {
    async fn send_reply_with_policy(
        &self,
        context: &MessageContext,
        message: &str,
        policy: ReplyPolicy,
    ) -> bool {
        self.replies
            .send_reply_with_policy(context, message, policy)
            .await
    }
}

impl<P: Ports> Locker for Handle<P> {
    type Guard = LockGuard;

    async fn acquire_lock(
        &self,
        context: &MessageContext,
        scope: LockScope,
        ttl: Duration,
    ) -> Option<LockGuard> {
        self.basic.locks.acquire_lock(context, scope, ttl).await
    }
}

impl<P: Ports> ReplySender for Handle<P> {
    type Error = DeliveryError;

    async fn send_image_reply(&self, command: ImageReplyCommand) -> Result<(), DeliveryError> {
        self.replies.sender().send_image_reply(command).await
    }
}

impl<P: Ports> MediaDownloader for Handle<P> {
    type Error = <crate::bot::media::ImageDownloader as MediaDownloader>::Error;

    async fn download_profile_media(&self, url: &str) -> Result<ImageDownloadResult, Self::Error> {
        self.media.download_profile_media(url).await
    }
}

impl<P: Ports> StatusSource for Handle<P> {
    async fn dependency_status(&self) -> DependencySnapshot {
        self.status.dependency_status().await
    }
}

impl<P: Ports> AuditTrail for Handle<P> {
    async fn append_audit(&self, event: audit::Event) -> Result<(), audit::Error> {
        self.audit.append_audit(event).await
    }

    async fn list_audit(&self, options: ListOptions) -> Result<ListPage, audit::Error> {
        self.audit.list_audit(options).await
    }
}

fn target_context(target: &Target) -> MessageContext {
    MessageContext {
        room_id: target.room_id.clone(),
        thread_id: target.thread_id.clone(),
        user_id: target.user_id.clone(),
        ..MessageContext::default()
    }
}

fn target_error(error: &sessioncmd::Error) -> TargetError {
    match error {
        sessioncmd::Error::TargetBusy(_) => TargetError::Busy,
        other => TargetError::Failed(other.to_string().into()),
    }
}

impl<P: Ports> SessionTargets for Handle<P> {
    async fn load_session_target(&self, target: &Target) -> Result<Session, TargetError> {
        let resolved = self
            .targets
            .snapshot_target(&target_context(target))
            .await
            .map_err(|error| target_error(&error))?;
        if resolved.active_session_id.is_empty() {
            return Ok(Session::default());
        }
        self.memory
            .load(&resolved.active_session_id)
            .await
            .map_err(|error| TargetError::Failed(error.to_string().into()))
    }

    async fn reset_session_target(&self, target: &Target) -> Result<(), TargetError> {
        self.targets
            .reset_target(&target_context(target))
            .await
            .map_err(|error| target_error(&error))
    }
}

impl<P: Ports> Handle<P> {
    pub async fn send_sender_mention(&self, context: &MessageContext, failure_log: &'static str) {
        let nickname = canonical_nickname(&self.lookup, context).await;
        self.replies
            .send_mention(context, &nickname, failure_log)
            .await;
    }

    pub async fn resolve_question_session(
        &self,
        context: &MessageContext,
    ) -> Option<MessageContext> {
        let _session = self
            .acquire_lock(context, LockScope::Session, Duration::ZERO)
            .await?;
        let mut resolved = context.clone();
        let outcome = self.sessions.resolve_question_session(&mut resolved).await;
        self.session_resolved(&resolved, outcome)
            .await
            .then_some(resolved)
    }

    pub async fn resolve_active_session(&self, context: &MessageContext) -> Option<MessageContext> {
        let _session = self
            .acquire_lock(context, LockScope::Session, Duration::ZERO)
            .await?;
        let mut resolved = context.clone();
        let outcome = self.sessions.resolve_active_session(&mut resolved).await;
        self.session_resolved(&resolved, outcome)
            .await
            .then_some(resolved)
    }

    pub async fn session_resolved(
        &self,
        context: &MessageContext,
        outcome: Result<(), sessioncmd::Error>,
    ) -> bool {
        let Err(error) = outcome else {
            return true;
        };
        tracing::warn!(error = %error, room = %context.room_id, user_id = %log_ref(&context.user_id), "resolve_active_session_failed");
        self.replies
            .send_message(
                context,
                GENERATION_FAILED_KEY,
                "send_resolve_session_failure_message_failed",
            )
            .await;
        false
    }

    pub async fn load_session(&self, session_id: &str) -> Option<Session> {
        match self.memory.load(session_id).await {
            Ok(session) => Some(session),
            Err(error) => {
                tracing::warn!(%error, "session_load_failed");
                None
            }
        }
    }

    pub async fn answer_blocked(
        &self,
        context: &MessageContext,
        detail: &(dyn std::fmt::Display + Sync),
    ) {
        self.replies.metrics().count(Event::BotSafetyBlocked);
        tracing::warn!(error = %detail, room = %context.room_id, "answer_output_blocked");
        self.replies
            .send_message(
                context,
                "bot.errors.answer_blocked",
                "send_answer_blocked_message_failed",
            )
            .await;
    }
}

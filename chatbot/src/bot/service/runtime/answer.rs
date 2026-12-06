use tokio_util::task::TaskTracker;

use crate::bot::answer::{self, Outgoing, Staging};
use crate::bot::irisreply::{DeliveryOutcome, ReplyTransport};
use crate::bot::question::{self, Draft};
use crate::bot::service::mention::prepare_mentioned_answer;
use crate::bot::service::scope::Attribution;
use crate::bot::service::staged::{self, Confirmed, Unconfirmed};
use crate::bot::types::MessageContext;
use crate::bot::usage::{self, Content, ReplyState, StoredReply};
use crate::inbox::Outcome;
use crate::platform::digest::log_ref;
use crate::platform::observability::labels::ThreadBindingCode;
use crate::platform::promptguard::CheckError;

use super::super::core::Handle;
use super::super::mention::canonical_nickname;
use super::super::ports::Ports;
use super::super::reply::Replies;
use super::GENERATION_FAILED_KEY;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum QuestionSettlement {
    Delivered,
    Cleared,
    Blocked,
}

impl QuestionSettlement {
    async fn apply(self, questions: &question::Replies, context: &MessageContext) -> bool {
        let settled = match self {
            Self::Delivered => questions.mark_delivered(context).await,
            Self::Cleared => questions.clear(context).await,
            Self::Blocked => questions.block(context).await,
        };
        settled.is_ok()
    }
}

const fn delivery_outcome(delivery: staged::Delivery) -> Option<DeliveryOutcome> {
    match delivery {
        Ok(Confirmed::Fresh) => Some(DeliveryOutcome::Fresh),
        Ok(Confirmed::Duplicate) => Some(DeliveryOutcome::Duplicate),
        Err(Unconfirmed::Conflict) => Some(DeliveryOutcome::Conflict),
        Err(Unconfirmed::Unknown) => None,
    }
}

fn canceled_with_session(stored: &StoredReply) -> bool {
    stored.state == ReplyState::Canceled
        && stored
            .reply
            .content
            .answer()
            .is_some_and(|answer| !answer.active_session_id.is_empty())
}

pub async fn settle_detached(
    tracker: &TaskTracker,
    questions: &question::Replies,
    context: &MessageContext,
    settlement: QuestionSettlement,
) -> bool {
    let questions = questions.clone();
    let context = context.clone();
    tracker
        .spawn(async move { settlement.apply(&questions, &context).await })
        .await
        .unwrap_or(false)
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum ErrorReply<'a> {
    ThreadBinding {
        sqlstate: &'a str,
    },
    Notice {
        key: &'static str,
        failure_log: &'static str,
    },
    Unreported,
}

impl<'a> ErrorReply<'a> {
    pub fn of(error: &'a question::Error) -> Self {
        if error.is_thread_binding_permanent() {
            let sqlstate = match error.usage() {
                Some(usage::Error::Binding(source)) => source.thread_binding_sql_state(),
                _ => None,
            };
            return Self::ThreadBinding {
                sqlstate: sqlstate.unwrap_or_default(),
            };
        }
        match error.usage() {
            Some(usage::Error::SessionDeletionInProgress) => Self::Notice {
                key: "bot.session.errors.delete_retry_required",
                failure_log: "send_session_deletion_in_progress_message_failed",
            },
            Some(usage::Error::SessionDeleted) => Self::Notice {
                key: "bot.session.errors.deleted_active",
                failure_log: "send_deleted_active_session_message_failed",
            },
            _ => Self::Unreported,
        }
    }
}

const fn sent_outcome(sent: bool) -> Outcome {
    if sent {
        Outcome::Permanent
    } else {
        Outcome::Failed
    }
}

impl<P: Ports> Handle<P> {
    pub async fn settle_question(
        &self,
        context: &MessageContext,
        settlement: QuestionSettlement,
    ) -> bool {
        settle_detached(&self.settlements, &self.questions, context, settlement).await
    }
}

impl<T: ReplyTransport> Replies<T> {
    pub async fn question_error(&self, context: &MessageContext, error: &question::Error) {
        let (key, failure_log) = match ErrorReply::of(error) {
            ErrorReply::ThreadBinding { sqlstate } => {
                self.metrics()
                    .observe_session_thread_binding_failure(ThreadBindingCode::classify(sqlstate));
                tracing::warn!(error = error as &(dyn std::error::Error + 'static), room = %context.room_id, user_id = %log_ref(&context.user_id), sqlstate, "question_thread_binding_permanent_failure");
                self.send_message(
                    context,
                    GENERATION_FAILED_KEY,
                    "send_thread_binding_failure_message_failed",
                )
                .await;
                return Attribution::report(Outcome::Permanent);
            }
            ErrorReply::Notice { key, failure_log } => (key, failure_log),
            ErrorReply::Unreported => return Attribution::report(Outcome::Failed),
        };
        let sent = self.send_message(context, key, failure_log).await;
        Attribution::report(sent_outcome(sent));
    }
}

impl<P: Ports> answer::Runtime for Handle<P> {
    type OutboxError = question::Error;

    async fn load_reply(
        &self,
        context: &MessageContext,
    ) -> Result<Option<StoredReply>, question::Error> {
        self.questions.load_reply(context).await
    }

    async fn stage_reply(
        &self,
        context: &MessageContext,
        staging: Staging,
    ) -> Result<StoredReply, question::Error> {
        let rich_text = staging.content != Content::Notice && context.is_open_chat();
        let draft = Draft {
            rich_text,
            reply_text: staging.reply_text,
            content: staging.content,
        };
        if [
            &context.canonical_message_id,
            &context.user_id,
            &context.room_id,
        ]
        .iter()
        .all(|field| !field.trim().is_empty())
        {
            Attribution::reply_stage_started();
        }
        let stored = self.questions.stage_reply(context, draft, None).await?;
        if canceled_with_session(&stored) {
            return Err(question::Error::Usage(usage::Error::SessionDeleted));
        }
        Ok(stored)
    }

    async fn mark_reply_delivered(&self, context: &MessageContext) -> bool {
        self.settle_question(context, QuestionSettlement::Delivered)
            .await
    }

    async fn clear_reply(&self, context: &MessageContext) -> bool {
        self.settle_question(context, QuestionSettlement::Cleared)
            .await
    }

    async fn send_answer(
        &self,
        context: &MessageContext,
        outgoing: Outgoing<'_>,
    ) -> Option<DeliveryOutcome> {
        let options = staged::Outgoing {
            mention: outgoing.mention,
            latency: outgoing.latency,
        };
        let delivery = self
            .replies
            .deliver_staged(context, &outgoing.reply.reply, options)
            .await;
        delivery_outcome(delivery)
    }

    async fn outbox_failure(&self, context: &MessageContext, error: &question::Error) {
        self.replies.question_error(context, error).await;
    }

    async fn report_usage_failure(&self, _context: &MessageContext) {
        Attribution::report(Outcome::Failed);
    }

    async fn report_delivery_conflict(&self, context: &MessageContext) {
        let blocked = self
            .settle_question(context, QuestionSettlement::Blocked)
            .await;
        Attribution::report(sent_outcome(blocked));
    }

    async fn mention_answer(&self, context: &MessageContext, answer: String) -> String {
        let nickname = canonical_nickname(&self.lookup, context).await;
        prepare_mentioned_answer(context, &nickname, &answer)
    }

    async fn send_mention(&self, context: &MessageContext) {
        self.send_sender_mention(context, "send_answer_mention_failed")
            .await;
    }

    async fn guard_failure(&self, context: &MessageContext, error: &CheckError) {
        self.escalation
            .handle_guard_failure(&self.replies, context, error)
            .await;
    }
}

use std::sync::Arc;

use iris_client::webhook::MESSAGE_TYPE_PHOTO;
use tokio::sync::Semaphore;

use crate::bot::answer::{self, Question, Staging};
use crate::bot::parse::Command;
use crate::bot::types::{IncomingMessage, MessageContext};
use crate::bot::usage::Content;
use crate::inbox::{Job, Outcome, Processing};
use crate::platform::digest::log_ref;
use crate::platform::observability::Event;

use super::assembly::Service;
use super::commands::longtext::{CommandShape, LongText, Restored};
use super::dispatch::Dispatch;
use super::ports::Ports;
use super::referenced::{Reference, ReferencedReply};
use super::routing::{Feed, Routed, observe_feed, route_job};
use super::scope::Attribution;

const INLINE_ATTACHMENT_BYTES: usize = 4 << 10;
static REFERENCE_PARSES: Semaphore = Semaphore::const_new(2);

pub async fn parse_reference(message: &IncomingMessage) -> Option<ReferencedReply> {
    if message.attachment.len() <= INLINE_ATTACHMENT_BYTES {
        return ReferencedReply::parse(message);
    }
    let permit = REFERENCE_PARSES.acquire().await;
    let owned = Arc::new(message.clone());
    let shared = Arc::clone(&owned);
    let parsed = tokio::task::spawn_blocking(move || {
        let parsed = ReferencedReply::parse(&shared);
        drop(permit);
        parsed
    })
    .await;
    parsed.unwrap_or_else(|_| ReferencedReply::parse(&owned))
}

struct Incoming<'a> {
    message: &'a IncomingMessage,
    command: Option<Command<'a>>,
    question: String,
    reference: Option<ReferencedReply>,
}

impl Incoming<'_> {
    fn question_kind(&self) -> Option<crate::bot::parse::CommandKind> {
        self.command
            .as_ref()
            .map(Command::kind)
            .filter(|kind| kind.is_question())
    }

    fn asks_question(&self) -> bool {
        self.question_kind().is_some() && !self.question.trim().is_empty()
    }

    fn thread_reference(&self) -> Option<(bool, bool)> {
        let reference = self.reference.as_ref()?;
        match reference.reference {
            Reference::Thread { matches } => Some((matches, !reference.source_text.is_empty())),
            Reference::Explicit => None,
        }
    }
}

fn command_shape(command: Option<&Command<'_>>) -> CommandShape {
    let kind = command.map(Command::kind);
    CommandShape {
        question: kind.is_some_and(crate::bot::parse::CommandKind::is_question),
        thread_preference: kind.is_some_and(loads_thread_preference),
    }
}

const fn loads_thread_preference(kind: crate::bot::parse::CommandKind) -> bool {
    use crate::bot::parse::CommandKind;
    !matches!(
        kind,
        CommandKind::AskUsage
            | CommandKind::AskUsageText
            | CommandKind::ThreadRepliesOn
            | CommandKind::ThreadRepliesOff
    )
}

fn log_incoming(incoming: &Incoming<'_>, meta: &MessageContext) {
    let kind = incoming.command.as_ref().map(Command::kind);
    let asked = matches!(kind, Some(crate::bot::parse::CommandKind::Ask));
    let question_length = asked.then(|| incoming.question.trim().chars().count());
    let plain_photo = kind.is_none() && incoming.message.message_type.trim() == MESSAGE_TYPE_PHOTO;
    macro_rules! received {
        ($level:ident) => {
            tracing::$level!(
                room = %meta.room_id,
                thread_id = %meta.thread_id,
                session_thread_id = %meta.session_thread_key(),
                thread_scope = meta.thread_scope,
                user_id = %log_ref(&meta.user_id),
                command_accepted = kind.is_some(),
                command_kind = kind.map_or("", |kind| kind.as_str()),
                question_received = asked,
                incoming_length = incoming.message.text.trim().chars().count(),
                question_length,
                "bot_message_received"
            )
        };
    }
    if plain_photo {
        received!(debug);
    } else {
        received!(info);
    }
}

fn log_grounding(reference: &ReferencedReply) {
    let kind = match reference.reference {
        Reference::Explicit => "explicit",
        Reference::Thread { .. } => "thread",
    };
    tracing::info!(
        reference_kind = kind,
        source_type = reference.source_type.map_or("", |source| source.code()),
        image_count = reference.image_count(),
        text_present = !reference.source_text.is_empty(),
        visual_declared = reference.visual_declared,
        truncated = reference.truncated,
        "referenced_context_grounding"
    );
}

impl<P: Ports> crate::inbox::Dispatcher for Service<P> {
    async fn dispatch(&self, job: Job) {
        let processing = job.processing.clone();
        Attribution::Message(processing.clone())
            .scope(self.route(&processing, &job))
            .await;
    }
}

impl<P: Ports> Service<P> {
    async fn route(&self, processing: &Processing, job: &Job) {
        let metrics = self.handle.replies.metrics();
        if observe_feed(metrics, &job.message) != Feed::NotFeed {
            return;
        }
        let (message, primary) = match route_job(metrics, job) {
            Routed::Rejected(outcome) => return processing.report(outcome),
            Routed::Observer(message) => (message, false),
            Routed::Primary(message) => (message, true),
        };
        if !self.mention_returned(&message).await || !primary {
            return;
        }
        self.handle_incoming(processing, message).await;
    }

    async fn mention_returned(&self, message: &IncomingMessage) -> bool {
        let Some(mentions) = &self.controllers.mentions else {
            return true;
        };
        let meta = MessageContext::from_incoming(message);
        match mentions.handle_return(message, Some(&meta)).await {
            crate::bot::mentioninbox::delivery::Disposition::Continue => true,
            crate::bot::mentioninbox::delivery::Disposition::RetryLater => {
                Attribution::report(Outcome::Failed);
                false
            }
        }
    }

    pub async fn handle_incoming(&self, processing: &Processing, mut message: IncomingMessage) {
        if message.text.trim().is_empty() && message.room_id.trim().is_empty() {
            return;
        }
        let mut meta = MessageContext::from_incoming(&message);
        let shape = command_shape(Command::parse(&message.text).as_ref());
        let long_text = LongText {
            replies: &self.handle.replies,
            resolver: &self.controllers.long_text,
            ledger: &self.handle.usage,
            preferences: &self.handle.preferences,
        };
        match long_text.restore(&message, &mut meta, shape).await {
            Restored::Unchanged => {}
            Restored::Text(text) => message.text = text,
            Restored::Failed(outcome) => return Attribution::report(outcome),
        }
        self.handle_command(processing, &message, meta).await;
    }

    async fn handle_command(
        &self,
        processing: &Processing,
        message: &IncomingMessage,
        mut meta: MessageContext,
    ) {
        let command = Command::parse(&message.text);
        meta.question_progress_eligible = matches!(command, Some(Command::Ask(_)));
        let own = command
            .as_ref()
            .and_then(Command::prompt)
            .unwrap_or_default();
        let mut incoming = Incoming {
            message,
            question: own.to_owned(),
            reference: parse_reference(message).await,
            command,
        };
        if incoming.question_kind().is_some()
            && let Some(quoted) = incoming
                .reference
                .as_ref()
                .and_then(|reference| reference.quoted_prompt(own))
        {
            incoming.question = quoted;
            if incoming.thread_reference().is_some() {
                meta.thread_quote_prompt = true;
                own.clone_into(&mut meta.own_question_prompt);
            }
        }
        if self.screened(&incoming, &meta).await {
            return;
        }
        self.prepared(processing, incoming, meta).await;
    }

    async fn screened(&self, incoming: &Incoming<'_>, meta: &MessageContext) -> bool {
        let message = incoming.message;
        if self
            .controllers
            .identities
            .handle_event(&message.message_type, &message.text, meta)
            .await
        {
            return true;
        }
        if incoming.command.is_none() {
            return false;
        }
        if self.handle.escalation.reject_if_muted(meta).await {
            return true;
        }
        if !self
            .handle
            .access
            .reject_if_banned(self.handle.replies.metrics(), meta)
        {
            return false;
        }
        log_incoming(incoming, meta);
        true
    }

    async fn prepared(
        &self,
        processing: &Processing,
        incoming: Incoming<'_>,
        mut meta: MessageContext,
    ) {
        let shape = command_shape(incoming.command.as_ref());
        self.handle
            .preferences
            .load(&mut meta, shape.thread_preference, shape.question)
            .await;
        if incoming.asks_question() && self.resumed_preparation(&incoming, &meta).await {
            log_incoming(&incoming, &meta);
            return;
        }
        log_incoming(&incoming, &meta);
        if incoming.command.is_none() {
            self.handle.replies.metrics().count(Event::BotIgnored);
            return;
        }
        if self.unavailable_thread_reference(&incoming, &meta).await {
            return;
        }
        let Incoming {
            command: Some(command),
            question,
            ..
        } = incoming
        else {
            return;
        };
        let dispatch = Dispatch {
            processing,
            meta: &mut meta,
            question: &question,
        };
        if !self.dispatch(dispatch, command).await {
            self.handle.replies.metrics().count(Event::BotIgnored);
        }
    }

    async fn resumed_preparation(&self, incoming: &Incoming<'_>, meta: &MessageContext) -> bool {
        if meta.user_id.trim().is_empty() {
            return false;
        }
        let Some(kind) = incoming.question_kind() else {
            return false;
        };
        match self.handle.questions.load_preparation_notice(meta).await {
            Ok(None) => false,
            Ok(Some(stored)) => {
                let question = Question {
                    context: meta,
                    prompt: &incoming.question,
                    kind,
                };
                self.controllers.answer.resume(question, &stored).await;
                true
            }
            Err(error) => {
                self.handle.question_reply_error(meta, &error).await;
                true
            }
        }
    }

    async fn unavailable_thread_reference(
        &self,
        incoming: &Incoming<'_>,
        meta: &MessageContext,
    ) -> bool {
        let (Some((matches, text_present)), Some(kind)) =
            (incoming.thread_reference(), incoming.question_kind())
        else {
            return false;
        };
        if incoming.question.trim().is_empty() {
            return false;
        }
        if matches && text_present {
            if let Some(reference) = &incoming.reference {
                log_grounding(reference);
            }
            return false;
        }
        if meta.user_id.trim().is_empty() || self.handle.escalation.reject_if_muted(meta).await {
            return true;
        }
        tracing::warn!(
            source_matches_thread = matches,
            text_present,
            "thread_reference_unavailable"
        );
        self.thread_reference_notice(
            meta,
            Question {
                context: meta,
                prompt: &incoming.question,
                kind,
            },
        )
        .await;
        true
    }

    async fn thread_reference_notice(&self, meta: &MessageContext, question: Question<'_>) {
        let handle = &self.handle;
        if !matches!(handle.questions.load_reply(meta).await, Ok(None)) {
            return Attribution::report(Outcome::Failed);
        }
        let staging = Staging {
            reply_text: handle
                .replies
                .messages()
                .get("bot.errors.thread_reference_unavailable", &[]),
            content: Content::Notice,
        };
        match answer::Runtime::stage_reply(handle, meta, staging).await {
            Ok(stored) => self.controllers.answer.resume(question, &stored).await,
            Err(error) => handle.question_reply_error(meta, &error).await,
        }
    }
}

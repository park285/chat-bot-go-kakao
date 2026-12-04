use std::future::Future;

use crate::bot::answer::{Ask, ImagePreparation};
use crate::bot::draw;
use crate::bot::image::{self, UrlDownload};
use crate::bot::media::DownloadLimit;
use crate::bot::service::queuefull::Notice;
use crate::bot::service::scope::Attribution;
use crate::bot::types::{JobOutcome, MessageContext};
use crate::inbox::{Outcome, Processing};
use crate::platform::promptguard::CheckError;

use super::super::core::Handle;
use super::super::ports::Ports;

pub const DRAW_UNAVAILABLE_KEY: &str = "bot.draw.unavailable";
pub const DRAW_UNAVAILABLE_LOG: &str = "send_draw_unavailable_message_failed";

impl<P: Ports> image::Runtime for Handle<P> {
    async fn resolve_session(&self, context: &MessageContext) -> Option<MessageContext> {
        self.resolve_question_session(context).await
    }

    async fn guard_failure(&self, context: &MessageContext, error: &CheckError) {
        self.escalation
            .handle_guard_failure(&self.replies, context, error)
            .await;
    }

    async fn notify_queue_full(
        &self,
        context: &MessageContext,
        message_key: &'static str,
        failure_log: &'static str,
    ) {
        let notice = Notice {
            message_key,
            failure_log,
        };
        self.notices.notify(&self.replies, context, notice).await;
    }

    async fn download_image(&self, url: &str, limit: DownloadLimit) -> UrlDownload {
        self.media.download_image(url, limit).await
    }

    async fn ask_image<Prepare>(&self, ask: Ask<'_>, prepare: Prepare)
    where
        Prepare: Future<Output = ImagePreparation> + Send,
    {
        if let Some(controller) = self.answer_controller() {
            controller.ask_image(ask, prepare).await;
        } else {
            tracing::error!(room = %ask.context.room_id, "answer_controller_unavailable");
            Attribution::report(Outcome::Failed);
        }
    }

    async fn draw(
        &self,
        processing: &Processing,
        context: &MessageContext,
        command: draw::Command,
    ) {
        if let Some(controller) = self.draw_controller() {
            controller.handle(processing, context, command).await;
        } else {
            self.replies
                .send_message(context, DRAW_UNAVAILABLE_KEY, DRAW_UNAVAILABLE_LOG)
                .await;
        }
    }

    async fn has_previous_draw(&self, context: &MessageContext) -> Result<bool, draw::StateError> {
        match self.draw_controller() {
            Some(controller) => controller.has_previous_state(context).await,
            None => Ok(false),
        }
    }

    async fn settle_command(
        &self,
        context: &MessageContext,
        kind: &'static str,
        outcome: JobOutcome,
    ) -> Outcome {
        self.finalize_command(context, kind, outcome).await
    }
}

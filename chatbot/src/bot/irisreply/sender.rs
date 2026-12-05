use iris_client::ReplyFile;
use tokio_util::bytes::Bytes;

use super::DeliveryOutcome;
use super::delivery::Delivery;
use super::failure::{DeliveryError, ReplyKind};
use super::identity::batch_client_request_id;
use super::policy::{PollPolicy, RetryPolicy};
use super::reply::{TextReply, image_options, reply_options};
use super::transport::{Payload, ReplyTransport};
use crate::bot::answer::deliverylatency::Tracker;
use crate::bot::types::{
    FileReplyCommand, ImageReplyCommand, OrderedImageReplySender, ReplySender,
};

#[derive(Clone, Debug)]
pub struct Sender<T> {
    transport: T,
    retry: RetryPolicy,
    text_poll: PollPolicy,
    image_poll: PollPolicy,
}

fn conflict_as_outcome(
    result: Result<DeliveryOutcome, DeliveryError>,
) -> Result<DeliveryOutcome, DeliveryError> {
    match result {
        Err(DeliveryError::Conflict(_)) => Ok(DeliveryOutcome::Conflict),
        other => other,
    }
}

impl<T> Sender<T> {
    pub const fn new(transport: T) -> Self {
        Self {
            transport,
            retry: RetryPolicy::DEFAULT,
            text_poll: PollPolicy::TEXT,
            image_poll: PollPolicy::IMAGE,
        }
    }

    #[must_use]
    pub const fn with_retry(mut self, retry: RetryPolicy) -> Self {
        self.retry = retry;
        self
    }

    #[must_use]
    pub const fn with_poll(mut self, text: PollPolicy, image: PollPolicy) -> Self {
        self.text_poll = text;
        self.image_poll = image;
        self
    }

    pub const fn transport(&self) -> &T {
        &self.transport
    }
}

impl<T: ReplyTransport> Sender<T> {
    pub async fn send_text(
        &self,
        reply: &TextReply,
        tracker: Option<&Tracker>,
    ) -> Result<DeliveryOutcome, DeliveryError> {
        let payload = if reply.rich_text() {
            Payload::RichText(reply.body())
        } else {
            Payload::Text(reply.body())
        };
        let delivery = Delivery {
            transport: &self.transport,
            room: reply.room_id(),
            payload,
            options: reply.options(),
            kind: ReplyKind::Message,
            poll: self.text_poll,
            tracker,
        };
        conflict_as_outcome(delivery.run(self.retry).await)
    }

    pub async fn send_file(
        &self,
        command: FileReplyCommand,
        tracker: Option<&Tracker>,
    ) -> Result<DeliveryOutcome, DeliveryError> {
        let options = reply_options(&command.thread_id, &command.client_request_id, None);
        let file = ReplyFile::new(command.file_name, command.content_type, command.data);
        let delivery = Delivery {
            transport: &self.transport,
            room: &command.room_id,
            payload: Payload::File(&file),
            options: &options,
            kind: ReplyKind::File,
            poll: self.text_poll,
            tracker,
        };
        conflict_as_outcome(delivery.run(self.retry).await)
    }

    pub async fn send_image(
        &self,
        command: &ImageReplyCommand,
        tracker: Option<&Tracker>,
    ) -> Result<(), DeliveryError> {
        let options = image_options(
            &command.thread_id,
            &command.client_request_id,
            &command.mime_type,
        );
        let delivery = Delivery {
            transport: &self.transport,
            room: &command.room_id,
            payload: Payload::Image(&command.image_data),
            options: &options,
            kind: ReplyKind::Image,
            poll: self.image_poll,
            tracker,
        };
        delivery.run(self.retry).await.map(drop)
    }

    pub async fn send_images(
        &self,
        commands: &[ImageReplyCommand],
        tracker: Option<&Tracker>,
    ) -> Result<(), DeliveryError> {
        let (first, rest) = match commands {
            [] => return Ok(()),
            [single] => return self.send_image(single, tracker).await,
            [first, rest @ ..] => (first, rest),
        };
        let same_target = |command: &ImageReplyCommand| {
            command.room_id == first.room_id && command.thread_id.trim() == first.thread_id.trim()
        };
        if !rest.iter().all(same_target) {
            return Err(DeliveryError::MixedImageBatch);
        }
        let images: Vec<Bytes> = commands
            .iter()
            .map(|command| command.image_data.clone())
            .collect();
        let options = image_options(&first.thread_id, &batch_client_request_id(commands), "");
        let delivery = Delivery {
            transport: &self.transport,
            room: &first.room_id,
            payload: Payload::Images(&images),
            options: &options,
            kind: ReplyKind::Image,
            poll: self.image_poll,
            tracker,
        };
        delivery.run(self.retry).await.map(drop)
    }
}

impl<T: ReplyTransport> ReplySender for Sender<T> {
    type Error = DeliveryError;

    async fn send_image_reply(&self, command: ImageReplyCommand) -> Result<(), DeliveryError> {
        self.send_image(&command, None).await
    }
}

impl<T: ReplyTransport> OrderedImageReplySender for Sender<T> {
    type Error = DeliveryError;

    async fn send_image_replies(
        &self,
        commands: Vec<ImageReplyCommand>,
    ) -> Result<(), DeliveryError> {
        self.send_images(&commands, None).await
    }
}

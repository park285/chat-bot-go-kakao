use std::future::Future;

use tokio_util::bytes::Bytes;

use super::MessageContext;

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct MentionTarget {
    pub user_id: i64,
    pub nickname: String,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct ReplyCommand {
    pub room_id: String,
    pub message: String,
    pub client_request_id: String,
    pub thread_id: String,
    pub mention: Option<MentionTarget>,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct MarkdownReplyCommand {
    pub room_id: String,
    pub markdown: String,
    pub client_request_id: String,
    pub thread_id: String,
    pub mention: Option<MentionTarget>,
    pub open_chat: bool,
    pub plaintext: bool,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct ImageReplyCommand {
    pub room_id: String,
    pub image_data: Bytes,
    pub mime_type: String,
    pub client_request_id: String,
    pub thread_id: String,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct FileReplyCommand {
    pub room_id: String,
    pub file_name: String,
    pub content_type: String,
    pub data: Vec<u8>,
    pub client_request_id: String,
    pub thread_id: String,
}

pub trait ReplySender: Sync {
    type Error;

    fn send_image_reply(
        &self,
        command: ImageReplyCommand,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send;
}

pub trait OrderedImageReplySender: Sync {
    type Error;

    fn send_image_replies(
        &self,
        commands: Vec<ImageReplyCommand>,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send;
}

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub enum ReplyMetric {
    UsageReply,
    AnswerReply,
    ReplyFailure,
}

pub trait ReplyObserver {
    fn observe_reply(&self, metric: ReplyMetric);
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct ReplyPolicy {
    pub request_phase: &'static str,
    pub failure_log: &'static str,
    pub on_success: Option<ReplyMetric>,
    pub on_failure: Option<ReplyMetric>,
}

impl ReplyPolicy {
    pub fn observe(&self, delivered: bool, observer: &impl ReplyObserver) {
        let metric = if delivered {
            self.on_success
        } else {
            self.on_failure
        };
        if let Some(metric) = metric {
            observer.observe_reply(metric);
        }
    }
}

pub trait PolicyReplier: Sync {
    fn send_reply_with_policy(
        &self,
        context: &MessageContext,
        message: &str,
        policy: ReplyPolicy,
    ) -> impl Future<Output = bool> + Send;
}

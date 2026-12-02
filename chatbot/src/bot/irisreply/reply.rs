use std::fmt;

use iris_client::{MentionUserId, ReplyMention, SendOptions};

use crate::bot::types::{MarkdownReplyCommand, MentionTarget, ReplyCommand};
use crate::platform::plaintext::render_plain_after_mention;

pub const MAX_MARKDOWN_BYTES: usize = 64 * 1024;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct MarkdownTooLarge {
    pub bytes: usize,
}

impl fmt::Display for MarkdownTooLarge {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(
            formatter,
            "markdown reply is {} bytes; the limit is {MAX_MARKDOWN_BYTES}",
            self.bytes
        )
    }
}

impl std::error::Error for MarkdownTooLarge {}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct TextReply {
    room_id: String,
    body: String,
    rich_text: bool,
    options: SendOptions,
}

impl TextReply {
    pub fn plain(command: &ReplyCommand) -> Self {
        Self {
            room_id: command.room_id.clone(),
            body: command.message.clone(),
            rich_text: false,
            options: reply_options(
                &command.thread_id,
                &command.client_request_id,
                command.mention.as_ref(),
            ),
        }
    }

    pub fn render_markdown(command: &MarkdownReplyCommand) -> Result<Self, MarkdownTooLarge> {
        let bytes = command.markdown.len();
        if command.plaintext && bytes > MAX_MARKDOWN_BYTES {
            return Err(MarkdownTooLarge { bytes });
        }
        let body = match (&command.mention, command.plaintext) {
            (Some(mention), true) => {
                render_plain_after_mention(&command.markdown, &mention.nickname)
            }
            (None, true) => kakaoformat::render(&command.markdown),
            (Some(mention), false) => literal_leading_mention(&command.markdown, &mention.nickname),
            (None, false) => command.markdown.clone(),
        };
        Ok(Self {
            room_id: command.room_id.clone(),
            body,
            rich_text: !command.plaintext,
            options: reply_options(
                &command.thread_id,
                &command.client_request_id,
                command.mention.as_ref(),
            ),
        })
    }

    pub fn room_id(&self) -> &str {
        &self.room_id
    }

    pub fn body(&self) -> &str {
        &self.body
    }

    pub const fn rich_text(&self) -> bool {
        self.rich_text
    }

    pub const fn options(&self) -> &SendOptions {
        &self.options
    }
}

fn non_empty(value: &str) -> Option<String> {
    Some(value.trim())
        .filter(|trimmed| !trimmed.is_empty())
        .map(str::to_owned)
}

pub(super) fn valid_reply_thread_id(value: &str) -> bool {
    !value.is_empty()
        && value.bytes().all(|byte| byte.is_ascii_digit())
        && value.parse::<i64>().is_ok()
}

pub(super) fn reply_options(
    thread_id: &str,
    client_request_id: &str,
    mention: Option<&MentionTarget>,
) -> SendOptions {
    SendOptions {
        client_request_id: non_empty(client_request_id),
        thread_id: Some(thread_id.trim())
            .filter(|thread| valid_reply_thread_id(thread))
            .map(str::to_owned),
        image_content_type: None,
        mentions: mention
            .map(|mention| ReplyMention {
                user_id: MentionUserId::Number(mention.user_id),
                nickname: mention.nickname.trim().to_owned(),
                ..ReplyMention::default()
            })
            .into_iter()
            .collect(),
    }
}

pub(super) fn image_options(
    thread_id: &str,
    client_request_id: &str,
    mime_type: &str,
) -> SendOptions {
    SendOptions {
        client_request_id: non_empty(client_request_id),
        thread_id: non_empty(thread_id),
        image_content_type: non_empty(mime_type),
        mentions: Vec::new(),
    }
}

pub(super) fn literal_leading_mention(markdown: &str, nickname: &str) -> String {
    let prefix = format!("@{}\n\n", nickname.trim());
    let Some(body) = markdown.strip_prefix(prefix.as_str()) else {
        return markdown.to_owned();
    };
    let mut literal = String::with_capacity(markdown.len() + prefix.len());
    for character in prefix.chars() {
        if character.is_ascii_punctuation() {
            literal.push('\\');
        }
        literal.push(character);
    }
    literal.push_str(body);
    literal
}

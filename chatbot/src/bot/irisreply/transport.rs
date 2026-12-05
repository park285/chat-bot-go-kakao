use std::fmt;
use std::future::Future;
use std::time::Duration;

use iris_client::{
    Client, HTTP_ERROR_CODE_CLIENT_REQUEST_ID_ALREADY_EXISTS,
    HTTP_ERROR_CODE_CLIENT_REQUEST_ID_FAILED, HTTP_ERROR_CODE_CLIENT_REQUEST_ID_OUTCOME_UNKNOWN,
    HTTP_ERROR_CODE_CLIENT_REQUEST_ID_PAYLOAD_MISMATCH, ReplyAcceptedResponse, ReplyFile,
    ReplyStatusSnapshot, SendOptions,
};
use tokio_util::bytes::Bytes;

#[derive(Clone, Copy, Debug)]
pub enum Payload<'a> {
    Text(&'a str),
    RichText(&'a str),
    Image(&'a [u8]),
    Images(&'a [&'a [u8]]),
    File(&'a ReplyFile),
}

impl Payload<'_> {
    pub const fn kind(&self) -> &'static str {
        match self {
            Self::Text(_) | Self::RichText(_) => "message",
            Self::Image(_) | Self::Images(_) => "image",
            Self::File(_) => "file",
        }
    }
}

pub trait ReplyTransport: Sync {
    fn send(
        &self,
        room: &str,
        payload: Payload<'_>,
        options: &SendOptions,
    ) -> impl Future<Output = Result<ReplyAcceptedResponse, TransportError>> + Send;

    fn reply_status(
        &self,
        request_id: &str,
    ) -> impl Future<Output = Result<ReplyStatusSnapshot, TransportError>> + Send;
}

impl ReplyTransport for Client {
    async fn send(
        &self,
        room: &str,
        payload: Payload<'_>,
        options: &SendOptions,
    ) -> Result<ReplyAcceptedResponse, TransportError> {
        match payload {
            Payload::Text(text) => self.send_message(room, text, options).await,
            Payload::RichText(markdown) => self.send_rich_text(room, markdown, options).await,
            Payload::Image(image) => self.send_image(room, image.to_vec(), options).await,
            Payload::Images(images) => {
                let images: Vec<Bytes> = images
                    .iter()
                    .map(|image| Bytes::copy_from_slice(image))
                    .collect();
                self.send_multiple_images(room, &images, options).await
            }
            Payload::File(file) => self.send_file(room, file, options).await,
        }
        .map_err(TransportError::from)
    }

    async fn reply_status(&self, request_id: &str) -> Result<ReplyStatusSnapshot, TransportError> {
        self.get_reply_status(request_id)
            .await
            .map_err(TransportError::from)
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub enum ConflictCode {
    PayloadMismatch,
    PreHandoffFailed,
    OutcomeUnknown,
    AlreadyExists,
}

impl ConflictCode {
    pub const ALL: [Self; 4] = [
        Self::PayloadMismatch,
        Self::PreHandoffFailed,
        Self::OutcomeUnknown,
        Self::AlreadyExists,
    ];

    pub const fn as_str(self) -> &'static str {
        match self {
            Self::PayloadMismatch => HTTP_ERROR_CODE_CLIENT_REQUEST_ID_PAYLOAD_MISMATCH,
            Self::PreHandoffFailed => HTTP_ERROR_CODE_CLIENT_REQUEST_ID_FAILED,
            Self::OutcomeUnknown => HTTP_ERROR_CODE_CLIENT_REQUEST_ID_OUTCOME_UNKNOWN,
            Self::AlreadyExists => HTTP_ERROR_CODE_CLIENT_REQUEST_ID_ALREADY_EXISTS,
        }
    }

    fn parse(code: &str) -> Option<Self> {
        Self::ALL.into_iter().find(|known| known.as_str() == code)
    }
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct FailureClass {
    pub retryable: bool,
    pub permanent: bool,
    pub conflict: Option<ConflictCode>,
    pub retry_after: Duration,
}

#[derive(Clone, Debug)]
pub struct TransportError {
    class: FailureClass,
    message: String,
}

impl TransportError {
    pub fn new(class: FailureClass, message: impl Into<String>) -> Self {
        Self {
            class,
            message: message.into(),
        }
    }

    pub const fn class(&self) -> FailureClass {
        self.class
    }

    pub const fn is_retryable(&self) -> bool {
        self.class.retryable
    }

    pub const fn is_permanent(&self) -> bool {
        self.class.permanent
    }

    pub const fn conflict(&self) -> Option<ConflictCode> {
        self.class.conflict
    }

    pub fn is_pre_handoff_conflict(&self) -> bool {
        self.class.conflict == Some(ConflictCode::PreHandoffFailed)
    }
}

impl From<iris_client::Error> for TransportError {
    fn from(error: iris_client::Error) -> Self {
        let class = FailureClass {
            retryable: error.is_retryable(),
            permanent: error.is_permanent(),
            conflict: error
                .client_request_id_conflict_code()
                .and_then(ConflictCode::parse),
            retry_after: error
                .http_error()
                .and_then(|http| http.retry_after)
                .unwrap_or_default(),
        };
        Self::new(class, error.to_string())
    }
}

impl fmt::Display for TransportError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(&self.message)
    }
}

impl std::error::Error for TransportError {}

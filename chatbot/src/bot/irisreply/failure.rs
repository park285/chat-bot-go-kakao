use std::fmt;

use super::transport::TransportError;

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub enum ReplyKind {
    Message,
    Image,
    File,
}

impl ReplyKind {
    pub const fn as_str(self) -> &'static str {
        match self {
            Self::Message => "message",
            Self::Image => "image",
            Self::File => "file",
        }
    }
}

#[derive(Clone, Debug)]
pub enum DeliveryError {
    MissingClientRequestId,
    MixedImageBatch,
    Admission(TransportError),
    Conflict(TransportError),
    NotAccepted {
        kind: ReplyKind,
        delivery: String,
        request_id: String,
    },
    Failed {
        kind: ReplyKind,
        state: String,
        detail: String,
    },
    RoomNotJoined(ReplyKind),
    OutcomeUnknown {
        kind: ReplyKind,
        state: String,
        detail: String,
    },
    MissingRequestId {
        kind: ReplyKind,
        delivery: String,
    },
    Status(TransportError),
    StatusIdentityMismatch,
    StatusTimeout(ReplyKind),
}

impl DeliveryError {
    pub const fn is_retryable(&self) -> bool {
        match self {
            Self::Admission(error) | Self::Status(error) => error.is_retryable(),
            Self::MissingRequestId { kind, .. } => matches!(kind, ReplyKind::Image),
            _ => false,
        }
    }

    pub const fn is_permanent(&self) -> bool {
        match self {
            Self::Admission(error) | Self::Status(error) | Self::Conflict(error) => {
                error.is_permanent()
            }
            Self::RoomNotJoined(_) | Self::MissingClientRequestId | Self::MixedImageBatch => true,
            _ => false,
        }
    }

    pub const fn retry_after(&self) -> std::time::Duration {
        match self {
            Self::Admission(error) | Self::Status(error) => error.class().retry_after,
            _ => std::time::Duration::ZERO,
        }
    }
}

fn write_settled(
    formatter: &mut fmt::Formatter<'_>,
    kind: ReplyKind,
    verdict: &str,
    (state, detail): (&str, &str),
) -> fmt::Result {
    write!(
        formatter,
        "iris {} delivery {verdict}: state={state} detail={detail}",
        kind.as_str()
    )
}

impl fmt::Display for DeliveryError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::MissingClientRequestId => formatter.write_str(
                "iris reply clientRequestId is required; canonical message identity is missing",
            ),
            Self::MixedImageBatch => {
                formatter.write_str("iris image batch must target a single room and thread")
            }
            Self::Admission(error) => write!(formatter, "send iris reply: {error}"),
            Self::Conflict(error) => {
                write!(formatter, "iris reply clientRequestId conflict: {error}")
            }
            Self::NotAccepted {
                kind,
                delivery,
                request_id,
            } => write!(
                formatter,
                "send iris {} reply not accepted: delivery={delivery} request_id={request_id}",
                kind.as_str()
            ),
            Self::Failed {
                kind,
                state,
                detail,
            } => write_settled(formatter, *kind, "failed", (state, detail)),
            Self::OutcomeUnknown {
                kind,
                state,
                detail,
            } => write_settled(formatter, *kind, "outcome_unknown", (state, detail)),
            Self::RoomNotJoined(kind) => write!(
                formatter,
                "iris {} delivery failed: bot account is not in the room",
                kind.as_str()
            ),
            Self::MissingRequestId { kind, delivery } => write!(
                formatter,
                "confirm iris {} delivery: missing request_id for {delivery} delivery",
                kind.as_str()
            ),
            Self::Status(error) => write!(formatter, "get iris reply status: {error}"),
            Self::StatusIdentityMismatch => formatter.write_str(
                "get iris reply status: response identity does not match requested reply",
            ),
            Self::StatusTimeout(kind) => write!(
                formatter,
                "wait for iris {} delivery: confirmation deadline exceeded",
                kind.as_str()
            ),
        }
    }
}

impl std::error::Error for DeliveryError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Admission(error) | Self::Conflict(error) | Self::Status(error) => Some(error),
            _ => None,
        }
    }
}

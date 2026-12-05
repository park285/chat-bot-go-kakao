mod iris;

use std::error::Error as StdError;
use std::fmt;
use std::future::Future;
use std::num::NonZeroUsize;

pub use iris::{IrisLookup, RoomDirectory};

use super::history::{HistoryEntry, Member, NicknameMatch};

pub type BoxError = Box<dyn StdError + Send + Sync>;

#[derive(Debug)]
pub enum LookupError {
    InvalidRoomId,
    InvalidUserId,
    ImageNotFound,
    SearchIncomplete,
    Iris(&'static str, BoxError),
}

impl LookupError {
    pub fn iris(action: &'static str) -> impl FnOnce(BoxError) -> Self {
        move |source| Self::Iris(action, source)
    }
}

impl fmt::Display for LookupError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::InvalidRoomId => formatter.write_str("room id is not a decimal chat id"),
            Self::InvalidUserId => formatter.write_str("target user id is not a decimal user id"),
            Self::ImageNotFound => formatter.write_str("profile image not found"),
            Self::SearchIncomplete => {
                formatter.write_str("nickname history search did not complete")
            }
            Self::Iris(action, source) => write!(formatter, "{action}: {source}"),
        }
    }
}

impl StdError for LookupError {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Iris(_, source) => Some(source.as_ref()),
            _ => None,
        }
    }
}

pub trait Lookup: Sync {
    fn profile_image(
        &self,
        room_id: &str,
        user_id: &str,
    ) -> impl Future<Output = Result<String, LookupError>> + Send;

    fn members(
        &self,
        room_id: &str,
    ) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send;

    fn members_by_user_id(
        &self,
        room_id: &str,
        user_ids: &[String],
    ) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send;

    fn nickname_history(
        &self,
        room_id: &str,
        user_id: &str,
        limit: NonZeroUsize,
    ) -> impl Future<Output = Result<Vec<HistoryEntry>, LookupError>> + Send;

    fn search_nickname_exact(
        &self,
        room_id: &str,
        nickname: &str,
    ) -> impl Future<Output = Result<Vec<NicknameMatch>, LookupError>> + Send;
}

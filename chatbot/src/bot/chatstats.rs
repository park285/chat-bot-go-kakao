mod analytics;
mod controller;
mod cursor;
mod display;
mod events;
mod failure;
mod render;
mod stats;
mod summary;
mod volume;

#[cfg(test)]
mod tests;

use crate::bot::irisreply::truncated_hash;
use crate::bot::types::MessageContext;

pub use analytics::{Analytics, EventPage};
pub use controller::{Controller, Runtime, Sources};
pub use cursor::{CursorError, CursorUpdate, CursorWrite, SummaryCursors};
pub use display::summary_text;
pub use events::{
    EVENT_PAGE_LIMIT, KstDay, MAX_TOTAL_EVENTS, MissingEventTime, PeriodCounters, Tally,
    is_chat_message, is_file_event,
};
pub use failure::{BoxError, Failure, StatsError, SummaryError};
pub use render::{BAR_WIDTH, ChatStatsReport, bar, grouped, history_timestamp, render_chat_stats};
pub use stats::NICKNAME_HISTORY_LIMIT;
pub use summary::{
    FINISH_RESERVE, JobLimits, MAX_LOOKBACK_SECONDS, MAX_MESSAGE_INPUT_BYTES,
    MAX_PROMPT_MESSAGES_BYTES, MAX_SPEAKER_INPUT_BYTES, MESSAGE_CHARS, MessageFilter,
    OMITTED_CONTENT, PAGE_LIMIT, PromptMessage, SPEAKER_CHARS, SelectedMessages, SourceMessage,
    Summarizer, is_useful_message, prompt_messages_json, recent_messages_request,
    render_summary_reply, select_messages,
};
pub use volume::{TOP_MEMBERS, member_stats_request, render_volume};

#[derive(Clone, Debug, Default, PartialEq, Eq, Hash)]
pub struct Scope {
    room: String,
    user: String,
    thread: String,
}

impl Scope {
    pub fn new(room_id: &str, user_id: &str, thread_id: &str) -> Self {
        Self {
            room: room_id.trim().to_owned(),
            user: user_id.trim().to_owned(),
            thread: thread_id.trim().to_owned(),
        }
    }

    pub fn from_meta(meta: &MessageContext) -> Self {
        let thread = if meta.thread_scope > 1 {
            meta.observed_thread_id.as_str()
        } else {
            ""
        };
        Self::new(&meta.room_id, &meta.user_id, thread)
    }

    pub fn room_id(&self) -> &str {
        &self.room
    }

    pub fn user_id(&self) -> &str {
        &self.user
    }

    pub fn thread_id(&self) -> &str {
        &self.thread
    }

    pub const fn is_addressable(&self) -> bool {
        !self.room.is_empty() && !self.user.is_empty()
    }

    pub fn cache_key(&self) -> String {
        let joined = format!("{}:{}:{}", self.room, self.user, self.thread);
        format!("chat-summary:{}", truncated_hash(&joined))
    }

    pub const fn prompt_thread(&self) -> &str {
        if self.thread.is_empty() {
            "root"
        } else {
            self.thread.as_str()
        }
    }
}

pub fn chat_id(raw: &str) -> Option<i64> {
    raw.trim().parse().ok()
}

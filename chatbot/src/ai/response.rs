use std::ops::{Add, AddAssign};

use crate::platform::analytics::Billing;

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Hash)]
pub struct TokenUsage {
    pub input: i64,
    pub output: i64,
    pub total: i64,
    pub cached_input: i64,
    pub cache_write: i64,
    pub reasoning_output: i64,
    pub tool_use_input: i64,
}

impl Add for TokenUsage {
    type Output = Self;

    fn add(self, other: Self) -> Self {
        Self {
            input: self.input.saturating_add(other.input),
            output: self.output.saturating_add(other.output),
            total: self.total.saturating_add(other.total),
            cached_input: self.cached_input.saturating_add(other.cached_input),
            cache_write: self.cache_write.saturating_add(other.cache_write),
            reasoning_output: self.reasoning_output.saturating_add(other.reasoning_output),
            tool_use_input: self.tool_use_input.saturating_add(other.tool_use_input),
        }
    }
}

impl AddAssign for TokenUsage {
    fn add_assign(&mut self, other: Self) {
        *self = *self + other;
    }
}

#[derive(Clone, Debug, Default, PartialEq, Eq, Hash)]
pub struct Citation {
    pub title: String,
    pub url: String,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct CompletionResult {
    pub text: String,
    pub usage: TokenUsage,
    pub usage_reported: bool,
    pub billing: Billing,
    pub additional_cost_unknown: bool,
    pub model: String,
    pub web_search_calls: i64,
    pub citations: Vec<Citation>,
    pub input_video_urls: Vec<String>,
    pub web_search_grounding_failed: bool,
}

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct ImageGenerationResult {
    pub usage: TokenUsage,
    pub usage_reported: bool,
    pub billing: Billing,
    pub text: String,
    pub image_data: Vec<u8>,
    pub mime_type: String,
    pub model: String,
}

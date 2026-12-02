pub mod llm;

mod context_window;
mod error;
mod message;
mod request;
mod response;
#[cfg(test)]
mod tests;

pub use context_window::{ContextWindow, ContextWindowResolver, ContextWindowSource};
pub use error::{Failure, StatusError, TransportError, provider_status, provider_transport};
pub use message::{Conversation, ConversationError, Message, Role, single_system_conversation};
pub use request::{
    CompletionRequest, ImageGenerationRequest, InlineImageError, InputImage,
    REASONING_EFFORT_LOWEST, ResponseFormat, Video, VideoClip, VideoProcessing, WebSearch,
};
pub use response::{Citation, CompletionResult, ImageGenerationResult, TokenUsage};

const GPT56_PREFIX: &str = "gpt-5.6";
const CLAUDE_PREFIX: &str = "claude-";
const REASONING_HINTS: [&str; 3] = ["thinking", "reasoning", "codex"];

pub fn is_gpt56_family(model: &str) -> bool {
    normalized_model(model).starts_with(GPT56_PREFIX)
}

pub fn is_claude_family(model: &str) -> bool {
    normalized_model(model).starts_with(CLAUDE_PREFIX)
}

pub fn model_uses_reasoning_budget(model: &str) -> bool {
    let normalized = normalized_model(model);
    !normalized.is_empty()
        && (normalized.starts_with(GPT56_PREFIX)
            || normalized.starts_with(CLAUDE_PREFIX)
            || REASONING_HINTS.iter().any(|hint| normalized.contains(hint)))
}

pub fn simple_lowercase(text: &str) -> String {
    text.chars()
        .map(|letter| match letter {
            '\u{130}' => 'i',
            letter => letter.to_lowercase().next().unwrap_or(letter),
        })
        .collect()
}

fn normalized_model(model: &str) -> String {
    simple_lowercase(model.trim())
}

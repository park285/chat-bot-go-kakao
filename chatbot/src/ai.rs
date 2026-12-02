pub mod llm;

const GPT56_PREFIX: &str = "gpt-5.6";
const CLAUDE_PREFIX: &str = "claude-";

pub fn is_gpt56_family(model: &str) -> bool {
    model.trim().to_lowercase().starts_with(GPT56_PREFIX)
}

pub fn is_claude_family(model: &str) -> bool {
    model.trim().to_lowercase().starts_with(CLAUDE_PREFIX)
}

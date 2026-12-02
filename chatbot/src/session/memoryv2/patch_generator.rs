use std::fmt;
use std::sync::Arc;
use std::time::Duration;

use serde_json::{Map, Value};
use tokio::time::Instant;

use super::codec::{MAX_PATCH_OUTPUT_BYTES, PatchDecodeError, decode_patch, encode};
use super::memtypes::{CanonicalState, ExistingIndex, Patch, Turn};
use crate::ai::{
    CompletionRequest, GenerationError, Generator, Message, REASONING_EFFORT_LOWEST,
    ResponseFormat, Role,
};
use crate::prompt::{GenerationProtection, ProtectionError, Template, TemplateError};

pub const PATCH_SYSTEM_PROMPT: &str =
    include_str!("../../../../internal/session/memoryv2/prompts/session_memory_patch_system.txt");
pub const PATCH_DEVELOPER_PROMPT: &str = include_str!(
    "../../../../internal/session/memoryv2/prompts/session_memory_patch_developer.txt"
);
pub const PATCH_USER_PROMPT: &str =
    include_str!("../../../../internal/session/memoryv2/prompts/session_memory_patch_user.txt");
pub const PATCH_SCHEMA_JSON: &str =
    include_str!("../../../../internal/session/memoryv2/prompts/session_memory_patch_schema.json");
pub const PATCH_RESPONSE_FORMAT: &str = "session_memory_patch";
pub const PATCH_OPERATION: &str = "context_memory";

#[derive(Debug)]
pub enum PatchGenerationError {
    Schema(serde_json::Error),
    Protection(ProtectionError),
    Encode(serde_json::Error),
    Prompt(TemplateError),
    Generation(GenerationError),
    Restricted,
    Decode(PatchDecodeError),
}

impl fmt::Display for PatchGenerationError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Schema(source) => write!(formatter, "decode patch schema: {source}"),
            Self::Protection(source) => {
                write!(formatter, "create patch generation protection: {source}")
            }
            Self::Encode(source) => write!(formatter, "build patch prompt data: {source}"),
            Self::Prompt(source) => write!(formatter, "render patch user prompt: {source}"),
            Self::Generation(source) => write!(formatter, "complete patch generation: {source}"),
            Self::Restricted => {
                formatter.write_str("validate patch generation output: protected instructions")
            }
            Self::Decode(source) => source.fmt(formatter),
        }
    }
}

impl std::error::Error for PatchGenerationError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Schema(source) | Self::Encode(source) => Some(source),
            Self::Protection(source) => Some(source),
            Self::Prompt(source) => Some(source),
            Self::Generation(source) => Some(source),
            Self::Decode(source) => Some(source),
            Self::Restricted => None,
        }
    }
}

#[derive(Clone, Copy)]
pub struct PatchInput<'a> {
    pub state: &'a CanonicalState,
    pub index: &'a ExistingIndex,
    pub turns: &'a [Turn],
}

pub struct PatchGenerator {
    generator: Arc<dyn Generator>,
    model: String,
    timeout: Duration,
    schema: Map<String, Value>,
    protection: GenerationProtection,
}

impl PatchGenerator {
    pub fn new(
        generator: Arc<dyn Generator>,
        model: String,
        timeout: Duration,
    ) -> Result<Self, PatchGenerationError> {
        let schema =
            serde_json::from_str(PATCH_SCHEMA_JSON).map_err(PatchGenerationError::Schema)?;
        let protection =
            GenerationProtection::from_instructions(&[PATCH_SYSTEM_PROMPT, PATCH_DEVELOPER_PROMPT])
                .map_err(PatchGenerationError::Protection)?;
        Ok(Self {
            generator,
            model,
            timeout,
            schema,
            protection,
        })
    }

    pub fn model(&self) -> &str {
        &self.model
    }

    pub fn request(
        &self,
        input: PatchInput<'_>,
    ) -> Result<CompletionRequest, PatchGenerationError> {
        let state = encode(input.state).map_err(PatchGenerationError::Encode)?;
        let index = encode(input.index).map_err(PatchGenerationError::Encode)?;
        let turns = encode(&input.turns).map_err(PatchGenerationError::Encode)?;
        let user = Template::parse(PATCH_USER_PROMPT)
            .and_then(|template| {
                template.render(&[
                    ("existing_memory_state_json", &state),
                    ("existing_index_json", &index),
                    ("turns_to_compact_json", &turns),
                ])
            })
            .map_err(PatchGenerationError::Prompt)?;
        Ok(CompletionRequest {
            model: self.model.clone(),
            messages: vec![
                Message::new(Role::System, PATCH_SYSTEM_PROMPT),
                Message::new(Role::Developer, PATCH_DEVELOPER_PROMPT),
                Message::new(Role::User, user),
            ],
            response_format: Some(ResponseFormat {
                name: PATCH_RESPONSE_FORMAT.to_owned(),
                schema: self.schema.clone(),
                strict: true,
            }),
            reasoning_effort: REASONING_EFFORT_LOWEST.to_owned(),
            ..CompletionRequest::default()
        })
    }

    pub fn deadline(&self, outer: Instant) -> Instant {
        outer.min(Instant::now() + self.timeout)
    }

    pub async fn complete(
        &self,
        request: &CompletionRequest,
        deadline: Instant,
    ) -> Result<String, PatchGenerationError> {
        self.generator
            .generate(request, self.deadline(deadline), Some(PATCH_OPERATION))
            .await
            .map(|result| result.text)
            .map_err(PatchGenerationError::Generation)
    }

    pub fn parse(&self, text: &str) -> Result<Patch, PatchGenerationError> {
        if text.len() > MAX_PATCH_OUTPUT_BYTES {
            return Err(PatchGenerationError::Decode(PatchDecodeError::TooLarge {
                bytes: text.len(),
            }));
        }
        self.protection
            .validate(text)
            .map_err(|_| PatchGenerationError::Restricted)?;
        decode_patch(text).map_err(PatchGenerationError::Decode)
    }
}

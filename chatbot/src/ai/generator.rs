use std::error::Error;
use std::fmt;
use std::future::Future;
use std::pin::Pin;

use tokio::time::Instant;

use super::{CompletionRequest, CompletionResult};

pub type Generation<'a> =
    Pin<Box<dyn Future<Output = Result<CompletionResult, GenerationError>> + Send + 'a>>;

pub trait Generator: Send + Sync {
    fn generate<'a>(
        &'a self,
        request: &'a CompletionRequest,
        deadline: Instant,
        operation: Option<&'a str>,
    ) -> Generation<'a>;
}

#[derive(Debug)]
pub struct GenerationError {
    pub result: Box<CompletionResult>,
    source: Box<dyn Error + Send + Sync>,
}

impl GenerationError {
    pub fn new(result: CompletionResult, source: impl Error + Send + Sync + 'static) -> Self {
        Self {
            result: Box::new(result),
            source: Box::new(source),
        }
    }
}

impl fmt::Display for GenerationError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        self.source.fmt(formatter)
    }
}

impl Error for GenerationError {
    fn source(&self) -> Option<&(dyn Error + 'static)> {
        Some(self.source.as_ref())
    }
}

use std::borrow::Cow;
use std::sync::LazyLock;

use regex::Regex;
use serde::Deserialize;
use serde::de::DeserializeOwned;

use crate::platform::jsonstrict;
use crate::platform::outputguard::Restricted;
use crate::prompt::GenerationProtection;

pub const CORRECTION_INSTRUCTION: &str = "이전 출력은 미래 행동 약속뿐이어서 사용할 수 없습니다. 제공된 컨텍스트만 사용해 지금 이 응답 안에서 완결된 답변을 작성하세요. 검색 도구를 호출하거나 나중에 확인하겠다고 약속하지 마세요.";

pub const MAX_PROMISE_CHARS: usize = 180;
pub const MAX_PROMISE_SCAN_BYTES: usize = 64 * 1024;

static PATTERNS: LazyLock<[Regex; 3]> = LazyLock::new(|| {
    [
        r"(?i)^[\t\n\f\r ]*(?:관련[\t\n\f\r ]*)?(?:출처를[\t\n\f\r ]*)?(?:먼저[\t\n\f\r ]*)?(?:찾아|검색|확인)(?:해|하여)?[\t\n\f\r ]*(?:볼게요|보겠습니다|하겠습니다|할게요|드리겠습니다)[.!…\t\n\f\r ]*$",
        r"(?i)^[\t\n\f\r ]*(?:제가[\t\n\f\r ]*)?(?:먼저[\t\n\f\r ]*)?(?:찾아|검색|확인)[\t\n\f\r ]*보도록[\t\n\f\r ]*하겠습니다[.!…\t\n\f\r ]*$",
        r"(?i)^[\t\n\f\r ]*(?:i(?:'|’)ll|i will|let me)[\t\n\f\r ]+(?:look it up|search|check|verify)(?:[\t\n\f\r ]+(?:first|for you))?[.!…\t\n\f\r ]*$",
    ]
    .map(|pattern| Regex::new(pattern).expect("promise pattern compiles"))
});

#[derive(Deserialize)]
struct Body {
    #[serde(default)]
    answer_body: Option<String>,
}

#[derive(Deserialize)]
struct Corrected {
    #[serde(default)]
    answer_body: Option<String>,
    #[serde(default)]
    artifact: Option<CorrectedArtifact>,
}

#[derive(Deserialize)]
struct CorrectedArtifact {
    #[serde(default)]
    content: Option<String>,
}

pub fn promise_only(raw: &str) -> bool {
    if raw.len() > MAX_PROMISE_SCAN_BYTES {
        return false;
    }
    let body = answer_body(raw);
    let text = body.trim();
    !text.is_empty()
        && text.chars().count() <= MAX_PROMISE_CHARS
        && !text.contains("\n\n")
        && PATTERNS.iter().any(|pattern| pattern.is_match(text))
}

fn answer_body(raw: &str) -> Cow<'_, str> {
    let trimmed = raw.trim();
    match envelope::<Body>(trimmed).and_then(|body| body.answer_body) {
        Some(body) if !body.trim().is_empty() => Cow::Owned(body),
        _ => Cow::Borrowed(trimmed),
    }
}

fn envelope<T: DeserializeOwned>(trimmed: &str) -> Option<T> {
    if !trimmed.starts_with('{') {
        return None;
    }
    jsonstrict::reject_duplicate_names(trimmed.as_bytes()).ok()?;
    serde_json::from_str(trimmed).ok()
}

pub fn validate_corrected(protection: &GenerationProtection, raw: &str) -> Result<(), Restricted> {
    let Some(corrected) = envelope::<Corrected>(raw.trim()) else {
        return protection.validate(raw);
    };
    let body = corrected.answer_body.unwrap_or_default();
    if body.trim().is_empty() {
        return protection.validate(raw);
    }
    protection.validate(&body)?;
    match corrected.artifact.and_then(|artifact| artifact.content) {
        Some(content) if !content.trim().is_empty() => protection.validate(&content),
        _ => Ok(()),
    }
}

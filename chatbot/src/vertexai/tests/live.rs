use std::path::Path;
use std::sync::Arc;
use std::time::Duration;

use crate::openaicompat::tests::live::smoke;
use crate::vertexai::{Client, Credentials, GeminiSettings, Tokens, VertexSettings};

const VIDEO_URL: &str = "https://www.youtube.com/watch?v=jNQXAC9IVRw";
const LONG_VIDEO_URL: &str = "https://www.youtube.com/watch?v=iG9CE55wbtY";
const LONG_VIDEO_LENGTH: Duration = Duration::from_secs(1203);
const COUNT_OVERHEAD_TOKENS: i64 = 1024;

fn options(label: &'static str, model: String) -> smoke::Options {
    smoke::Options {
        label,
        model,
        require_cache_read: false,
        count_overhead_tokens: COUNT_OVERHEAD_TOKENS,
        video: Some(VIDEO_URL),
        long_video: Some((LONG_VIDEO_URL, LONG_VIDEO_LENGTH)),
    }
}

#[tokio::test]
#[ignore = "billed Vertex AI call; set RUN_VERTEX_LIVE_SMOKE=true"]
async fn vertex_live_smoke() {
    if !smoke::enabled("RUN_VERTEX_LIVE_SMOKE") {
        eprintln!("set RUN_VERTEX_LIVE_SMOKE=true to run billed Vertex AI live smoke");
        return;
    }
    let model = smoke::required("CHAT_MODEL").expect("CHAT_MODEL is required");
    let project = std::env::var("GOOGLE_CLOUD_PROJECT").unwrap_or_default();
    let location = envutil::Env::from_process()
        .get("GOOGLE_CLOUD_LOCATION")
        .expect("GOOGLE_CLOUD_LOCATION")
        .unwrap_or_else(|| "global".to_owned());
    let thinking_level = std::env::var("VERTEX_THINKING_LEVEL").unwrap_or_default();
    let credentials = smoke::required("GOOGLE_APPLICATION_CREDENTIALS")
        .expect("GOOGLE_APPLICATION_CREDENTIALS names a credentials file");
    let account = Credentials::read(Path::new(&credentials)).expect("read vertex ai credentials");
    let settings = VertexSettings {
        base_url: "",
        project: &project,
        location: &location,
        model: &model,
        thinking_level: &thinking_level,
        service_tier: "",
    };
    let client = Client::vertex(
        settings,
        smoke::http(),
        smoke::policy(),
        Arc::new(Tokens::new(account)),
    )
    .expect("Vertex client");
    smoke::run(Arc::new(client), &options("VERTEX_LIVE", model)).await;
}

#[tokio::test]
#[ignore = "billed Gemini API call; set RUN_GEMINI_LIVE_SMOKE=true"]
async fn gemini_api_live_smoke() {
    if !smoke::enabled("RUN_GEMINI_LIVE_SMOKE") {
        eprintln!("set RUN_GEMINI_LIVE_SMOKE=true to run billed Gemini API live smoke");
        return;
    }
    let model = smoke::required("CHAT_MODEL").expect("CHAT_MODEL is required");
    let api_key =
        smoke::secret("GEMINI_API_KEY").expect("GEMINI_API_KEY or GEMINI_API_KEY_FILE is required");
    assert!(
        !api_key.is_empty(),
        "GEMINI_API_KEY or GEMINI_API_KEY_FILE is required"
    );
    let thinking_level = std::env::var("GEMINI_THINKING_LEVEL").unwrap_or_default();
    let settings = GeminiSettings {
        base_url: "",
        api_key: &api_key,
        model: &model,
        thinking_level: &thinking_level,
    };
    let client = Client::gemini(settings, smoke::http(), smoke::policy()).expect("Gemini client");
    smoke::run(Arc::new(client), &options("GEMINI_LIVE", model)).await;
}

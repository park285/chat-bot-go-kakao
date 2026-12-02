use std::path::PathBuf;
use std::time::Duration;

use iris_client::TransportKind;

use super::reader::Reader;
use super::workers::Draw;
use super::{Secret, at_least_one, failed, non_zero};
use crate::platform::gourl::Url;

pub const DEFAULT_IMAGE_GENERATION_MODEL: &str = super::DEFAULT_CHAT_MODEL;
pub const DEFAULT_IMAGE_EDIT_MODEL: &str = "gpt-image-2";
pub const DEFAULT_IMAGE_GENERATION_SIZE: &str = "1024x1536";
pub const DEFAULT_IMAGE_GENERATION_QUALITY: &str = "high";
pub const DEFAULT_IMAGE_GENERATION_MODERATION: &str = "low";
const IMAGE_MIN_PIXELS: u64 = 655_360;
const IMAGE_MAX_PIXELS: u64 = 8_294_400;
const IMAGE_MAX_SIDE: u64 = 3_840;
const IMAGE_MAX_RATIO: u64 = 3;

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct H3Server {
    pub addr: String,
    pub cert_file: PathBuf,
    pub key_file: PathBuf,
}

impl H3Server {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            addr: reader.string("CHATBOTGO_H3_ADDR", ":31001"),
            cert_file: reader.path("CHATBOTGO_H3_CERT_FILE", ""),
            key_file: reader.path("CHATBOTGO_H3_KEY_FILE", ""),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        failed(&[
            (
                !self.cert_file.as_os_str().is_empty(),
                "CHATBOTGO_H3_CERT_FILE is required",
            ),
            (
                !self.key_file.as_os_str().is_empty(),
                "CHATBOTGO_H3_KEY_FILE is required",
            ),
        ])
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct IrisClient {
    pub base_url: String,
    pub transport: TransportKind,
    pub h3_ca_file: Option<PathBuf>,
    pub h3_server_name: String,
    pub bot_token: Secret,
    pub timeout: Duration,
}

impl IrisClient {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        let base_url = reader.string("IRIS_BASE_URL", "");
        let raw_transport = reader.string("IRIS_TRANSPORT", TransportKind::H3.as_str());
        let transport = TransportKind::parse(&raw_transport).unwrap_or_else(|_| {
            reader.problem(format!("unsupported IRIS_TRANSPORT: {raw_transport}"));
            TransportKind::H3
        });
        let h3_ca_file = reader.string("IRIS_H3_CA_FILE", "");
        Self {
            base_url,
            transport,
            h3_ca_file: (!h3_ca_file.is_empty()).then(|| PathBuf::from(h3_ca_file)),
            h3_server_name: reader.string("IRIS_H3_SERVER_NAME", ""),
            bot_token: reader.secret("IRIS_BOT_TOKEN"),
            timeout: reader.seconds("IRIS_HTTP_TIMEOUT_SECONDS", Duration::from_secs(10)),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = failed(&[(!self.bot_token.is_empty(), "IRIS_BOT_TOKEN is required")]);
        if self.base_url.is_empty() {
            problems.push("IRIS_BASE_URL is required".to_owned());
        } else if iris_client::parse_base_endpoint(&self.base_url).is_err() {
            problems.push("IRIS_BASE_URL must be a valid URL with a host".to_owned());
        }
        problems
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Iris {
    pub webhook_token: Secret,
    pub client: IrisClient,
}

impl Iris {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            webhook_token: reader.secret("IRIS_WEBHOOK_TOKEN"),
            client: IrisClient::read(reader),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = failed(&[(
            !self.webhook_token.is_empty(),
            "IRIS_WEBHOOK_TOKEN is required",
        )]);
        problems.extend(self.client.problems());
        problems
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct ImageQuota {
    pub daily: u64,
    pub disabled: bool,
    pub exempt_room_ids: Vec<String>,
    pub exempt_user_ids: Vec<String>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Image {
    pub generation_model: String,
    pub edit_model: String,
    pub size: String,
    pub quality: String,
    pub moderation: String,
    pub grounding_timeout: Duration,
    pub grounding_header_timeout: Duration,
    pub quota: ImageQuota,
    pub vision_model: Option<String>,
    pub vision_timeout: Duration,
    pub vision_min_budget: Duration,
}

impl Image {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        let quota = ImageQuota {
            exempt_room_ids: reader.list("IMAGE_QUOTA_EXEMPT_ROOM_IDS"),
            exempt_user_ids: reader.list("IMAGE_QUOTA_EXEMPT_USER_IDS"),
            daily: reader.count("IMAGE_QUOTA_DAILY", 0),
            disabled: reader.flag("IMAGE_QUOTA_DISABLED", false),
        };
        let vision_model = reader.string("IMAGE_VISION_MODEL", "");
        Self {
            generation_model: reader
                .string("IMAGE_GENERATION_MODEL", DEFAULT_IMAGE_GENERATION_MODEL),
            edit_model: reader.string("IMAGE_EDIT_MODEL", DEFAULT_IMAGE_EDIT_MODEL),
            size: reader.string("IMAGE_GENERATION_SIZE", DEFAULT_IMAGE_GENERATION_SIZE),
            quality: reader.lowercase("IMAGE_GENERATION_QUALITY", DEFAULT_IMAGE_GENERATION_QUALITY),
            moderation: reader.string(
                "IMAGE_GENERATION_MODERATION",
                DEFAULT_IMAGE_GENERATION_MODERATION,
            ),
            grounding_timeout: reader.duration(
                "IMAGE_GENERATION_GROUNDING_TIMEOUT",
                Duration::from_mins(10),
            ),
            grounding_header_timeout: reader.duration(
                "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT",
                Duration::from_mins(10),
            ),
            quota,
            vision_model: (!vision_model.is_empty()).then_some(vision_model),
            vision_timeout: reader.duration("IMAGE_VISION_TIMEOUT", Duration::from_secs(90)),
            vision_min_budget: reader.duration("IMAGE_VISION_MIN_BUDGET", Duration::from_secs(30)),
        }
    }

    pub(super) fn problems(&self, draw: &Draw) -> Vec<String> {
        if !draw.enabled {
            return Vec::new();
        }
        let mut problems = failed(&[
            (
                valid_image_size(&self.size),
                "IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels",
            ),
            (
                matches!(self.quality.as_str(), "low" | "medium" | "high" | "auto"),
                "IMAGE_GENERATION_QUALITY must be low, medium, high, or auto",
            ),
            (
                matches!(self.moderation.as_str(), "low" | "auto"),
                "IMAGE_GENERATION_MODERATION must be low or auto",
            ),
        ]);
        problems.extend(non_zero(&[
            ("IMAGE_GENERATION_GROUNDING_TIMEOUT", self.grounding_timeout),
            (
                "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT",
                self.grounding_header_timeout,
            ),
        ]));
        problems.extend(failed(&[
            (
                self.grounding_header_timeout <= self.grounding_timeout,
                "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be <= IMAGE_GENERATION_GROUNDING_TIMEOUT",
            ),
            (
                self.grounding_timeout <= draw.pool.attempt_timeout,
                "IMAGE_GENERATION_GROUNDING_TIMEOUT must be <= draw.executor.attempt_timeout",
            ),
            (
                self.quota.daily > 0 || self.quota.disabled,
                "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled (set IMAGE_QUOTA_DISABLED=true to opt out for dev)",
            ),
        ]));
        problems
    }

    pub(super) fn timeout_problems(&self) -> Vec<String> {
        non_zero(&[
            ("IMAGE_VISION_TIMEOUT", self.vision_timeout),
            ("IMAGE_VISION_MIN_BUDGET", self.vision_min_budget),
        ])
    }
}

fn valid_image_size(size: &str) -> bool {
    if size == "auto" {
        return true;
    }
    let Some((width, height)) = size.split_once('x') else {
        return false;
    };
    let (Ok(width), Ok(height)) = (width.parse::<u64>(), height.parse::<u64>()) else {
        return false;
    };
    let (long, short) = (width.max(height), width.min(height));
    short > 0
        && width.is_multiple_of(16)
        && height.is_multiple_of(16)
        && long <= IMAGE_MAX_SIDE
        && long <= short * IMAGE_MAX_RATIO
        && (IMAGE_MIN_PIXELS..=IMAGE_MAX_PIXELS).contains(&(width * height))
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct AiUsage {
    pub retention_days: u64,
    pub question_status_lookup_timeout: Duration,
    pub write_timeout: Duration,
    pub prune_timeout: Duration,
}

impl AiUsage {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            retention_days: reader.count("AI_USAGE_RETENTION_DAYS", 30),
            question_status_lookup_timeout: reader
                .duration("QUESTION_STATUS_LOOKUP_TIMEOUT", Duration::from_secs(2)),
            write_timeout: reader.duration("AI_USAGE_WRITE_TIMEOUT", Duration::from_secs(2)),
            prune_timeout: reader.duration("AI_USAGE_PRUNE_TIMEOUT", Duration::from_secs(5)),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = failed(&[(
            self.retention_days >= 7,
            "AI_USAGE_RETENTION_DAYS must be >= 7 to cover the durable inbox retry/idempotency horizon",
        )]);
        problems.extend(non_zero(&[
            (
                "QUESTION_STATUS_LOOKUP_TIMEOUT",
                self.question_status_lookup_timeout,
            ),
            ("AI_USAGE_WRITE_TIMEOUT", self.write_timeout),
            ("AI_USAGE_PRUNE_TIMEOUT", self.prune_timeout),
        ]));
        problems
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct AnthropicSearch {
    pub base_url: String,
    pub api_key: Secret,
    pub model: String,
    pub max_uses: u64,
    pub grounding_timeout: Duration,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum WebSearch {
    Disabled,
    Native,
    AnthropicMessages(AnthropicSearch),
}

impl WebSearch {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        let mode = reader.lowercase("WEB_SEARCH_MODE", "native");
        let search = AnthropicSearch {
            base_url: reader.string("WEB_SEARCH_ANTHROPIC_BASE_URL", ""),
            api_key: reader.secret("WEB_SEARCH_ANTHROPIC_API_KEY"),
            model: reader.string("WEB_SEARCH_ANTHROPIC_MODEL", ""),
            max_uses: reader.count("WEB_SEARCH_ANTHROPIC_MAX_USES", 3),
            grounding_timeout: reader
                .duration("WEB_SEARCH_GROUNDING_TIMEOUT", Duration::from_secs(30)),
        };
        match mode.as_str() {
            "disabled" => Self::Disabled,
            "native" => Self::Native,
            "anthropic_messages" => Self::AnthropicMessages(search),
            _ => {
                reader.problem("WEB_SEARCH_MODE must be disabled, native, or anthropic_messages");
                Self::Disabled
            }
        }
    }

    pub const fn grounding_budget(&self) -> Duration {
        match self {
            Self::AnthropicMessages(search) => search.grounding_timeout,
            Self::Disabled | Self::Native => Duration::ZERO,
        }
    }

    pub(super) fn problems(&self, provider: super::ChatProvider) -> Vec<String> {
        match self {
            Self::Disabled => Vec::new(),
            Self::Native => failed(&[(
                !provider.rejects_native_web_search(),
                "CHAT_PROVIDER=deepseek requires WEB_SEARCH_MODE=disabled or anthropic_messages",
            )]),
            Self::AnthropicMessages(search) => search.problems(),
        }
    }
}

impl AnthropicSearch {
    fn problems(&self) -> Vec<String> {
        let mut problems = failed(&[
            (
                !self.base_url.is_empty(),
                "WEB_SEARCH_ANTHROPIC_BASE_URL is required when WEB_SEARCH_MODE=anthropic_messages",
            ),
            (
                self.base_url.is_empty() || valid_http_url(&self.base_url),
                "WEB_SEARCH_ANTHROPIC_BASE_URL must be a valid http(s) URL",
            ),
            (
                !self.api_key.is_empty(),
                "WEB_SEARCH_ANTHROPIC_API_KEY or WEB_SEARCH_ANTHROPIC_API_KEY_FILE is required when WEB_SEARCH_MODE=anthropic_messages",
            ),
            (
                !self.model.is_empty(),
                "WEB_SEARCH_ANTHROPIC_MODEL is required when WEB_SEARCH_MODE=anthropic_messages",
            ),
            (
                !self.grounding_timeout.is_zero(),
                "WEB_SEARCH_GROUNDING_TIMEOUT must be > 0 when WEB_SEARCH_MODE=anthropic_messages",
            ),
        ]);
        problems.extend(at_least_one(&[(
            "WEB_SEARCH_ANTHROPIC_MAX_USES",
            self.max_uses,
        )]));
        problems
    }
}

fn valid_http_url(raw: &str) -> bool {
    Url::parse_request_uri(raw).is_ok_and(|url| {
        matches!(url.scheme(), "http" | "https")
            && !url.hostname().is_empty()
            && (url.port().is_empty()
                || std::str::from_utf8(url.port()).is_ok_and(|port| port.parse::<u16>().is_ok()))
    })
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct TossInvest {
    pub client_id: Secret,
    pub client_secret: Secret,
}

impl TossInvest {
    pub(super) fn read(reader: &mut Reader<'_>) -> Option<Self> {
        let enabled = reader.flag("TOSSINVEST_ENABLED", false);
        let credentials = Self {
            client_id: reader.secret("TOSSINVEST_CLIENT_ID"),
            client_secret: reader.secret("TOSSINVEST_CLIENT_SECRET"),
        };
        enabled.then_some(credentials)
    }

    pub(super) fn problems(&self) -> Vec<String> {
        failed(&[
            (
                !self.client_id.is_empty(),
                "TOSSINVEST_CLIENT_ID or TOSSINVEST_CLIENT_ID_FILE is required when TOSSINVEST_ENABLED=true",
            ),
            (
                !self.client_secret.is_empty(),
                "TOSSINVEST_CLIENT_SECRET or TOSSINVEST_CLIENT_SECRET_FILE is required when TOSSINVEST_ENABLED=true",
            ),
        ])
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Session {
    pub ttl: Duration,
    pub max_count: u64,
    pub max_pinned: u64,
    pub max_list_size: u64,
    pub append_timeout: Duration,
}

impl Session {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            ttl: reader.duration("SESSION_TTL", Duration::from_hours(24)),
            max_count: reader.count("SESSION_MAX_COUNT", 50),
            max_pinned: reader.count("SESSION_MAX_PINNED", 10),
            max_list_size: reader.count("SESSION_MAX_LIST_SIZE", 20),
            append_timeout: reader.duration("SESSION_APPEND_TIMEOUT", Duration::from_secs(3)),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = failed(&[(
            self.ttl >= Duration::from_secs(1),
            "SESSION_TTL must be >= 1s",
        )]);
        problems.extend(non_zero(&[("SESSION_APPEND_TIMEOUT", self.append_timeout)]));
        problems.extend(at_least_one(&[
            ("SESSION_MAX_COUNT", self.max_count),
            ("SESSION_MAX_PINNED", self.max_pinned),
            ("SESSION_MAX_LIST_SIZE", self.max_list_size),
        ]));
        problems
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Hangang {
    pub comments_path: PathBuf,
    pub api_url: String,
    pub api_timeout: Duration,
}

impl Hangang {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            comments_path: reader.path("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml"),
            api_url: reader.string("HANGANG_API_URL", "https://api.hangang.life/"),
            api_timeout: reader.duration("HANGANG_API_TIMEOUT", Duration::from_secs(5)),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        non_zero(&[("HANGANG_API_TIMEOUT", self.api_timeout)])
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct MentionInbox {
    pub enabled: bool,
    pub disabled_room_ids: Vec<String>,
    pub disabled_user_ids: Vec<String>,
    pub recent_window: Duration,
    pub retention: Duration,
    pub prune_interval: Duration,
    pub prune_batch_size: u64,
}

impl MentionInbox {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        let enabled = reader.flag("MENTION_INBOX_ENABLED", true);
        let recent_window = reader
            .signed_duration("MENTION_INBOX_RECENT_WINDOW", Duration::from_mins(10))
            .unwrap_or(0);
        if enabled && recent_window < 0 {
            reader
                .problem("MENTION_INBOX_RECENT_WINDOW must be >= 0 when mention inbox is enabled");
        }
        Self {
            enabled,
            disabled_room_ids: id_list(reader, "MENTION_INBOX_DISABLED_ROOM_IDS"),
            disabled_user_ids: id_list(reader, "MENTION_INBOX_DISABLED_USER_IDS"),
            recent_window: u64::try_from(recent_window)
                .map_or(Duration::ZERO, Duration::from_nanos),
            retention: reader.duration("MENTION_INBOX_RETENTION", Duration::from_hours(720)),
            prune_interval: reader
                .duration("MENTION_INBOX_PRUNE_INTERVAL", Duration::from_hours(24)),
            prune_batch_size: reader.count("MENTION_INBOX_PRUNE_BATCH_SIZE", 500),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = id_problems(
            "MENTION_INBOX_DISABLED_ROOM_IDS",
            &self.disabled_room_ids,
            i64::MAX.unsigned_abs(),
        );
        problems.extend(id_problems(
            "MENTION_INBOX_DISABLED_USER_IDS",
            &self.disabled_user_ids,
            u64::MAX,
        ));
        problems.extend(non_zero(&[
            ("MENTION_INBOX_RETENTION", self.retention),
            ("MENTION_INBOX_PRUNE_INTERVAL", self.prune_interval),
        ]));
        problems.extend(failed(&[
            (
                (1..=10_000).contains(&self.prune_batch_size),
                "MENTION_INBOX_PRUNE_BATCH_SIZE must be between 1 and 10000",
            ),
            (
                !self.enabled || self.retention.is_zero() || self.retention >= self.recent_window,
                "MENTION_INBOX_RETENTION must be at least MENTION_INBOX_RECENT_WINDOW when mention inbox is enabled",
            ),
        ]));
        problems
    }
}

fn id_list(reader: &mut Reader<'_>, key: &str) -> Vec<String> {
    let raw = reader.secret(key);
    let raw = raw.expose().trim();
    if raw.is_empty() {
        return Vec::new();
    }
    raw.split(',').map(|part| part.trim().to_owned()).collect()
}

fn id_problems(key: &str, ids: &[String], maximum: u64) -> Vec<String> {
    let (mut blank_or_duplicate, mut non_canonical) = (false, false);
    let mut seen: Vec<&str> = Vec::new();
    for id in ids.iter().map(|id| id.trim()) {
        let canonical = id
            .parse::<u64>()
            .is_ok_and(|value| value != 0 && value <= maximum && value.to_string() == id);
        if id.is_empty() || (canonical && seen.contains(&id)) {
            blank_or_duplicate = true;
        } else if !canonical {
            non_canonical = true;
        } else {
            seen.push(id);
        }
    }
    let mut problems = Vec::new();
    if blank_or_duplicate {
        problems.push(format!("{key} must not contain blank or duplicate entries"));
    }
    if non_canonical {
        problems.push(format!("{key} must contain canonical positive decimal IDs"));
    }
    problems
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct StreamNotify {
    pub first_delay: Duration,
    pub second_delay: Duration,
}

impl StreamNotify {
    pub(super) fn read(reader: &mut Reader<'_>) -> Self {
        Self {
            first_delay: reader.duration("STREAM_NOTIFY_FIRST_DELAY", Duration::from_secs(10)),
            second_delay: reader.duration("STREAM_NOTIFY_SECOND_DELAY", Duration::from_secs(40)),
        }
    }

    pub(super) fn problems(&self) -> Vec<String> {
        let mut problems = non_zero(&[
            ("STREAM_NOTIFY_FIRST_DELAY", self.first_delay),
            ("STREAM_NOTIFY_SECOND_DELAY", self.second_delay),
        ]);
        problems.extend(failed(&[(
            self.first_delay.is_zero()
                || self.second_delay.is_zero()
                || self.second_delay > self.first_delay,
            "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY",
        )]));
        problems
    }
}

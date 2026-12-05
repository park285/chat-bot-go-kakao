use std::path::Path;
use std::sync::Arc;
use std::sync::atomic::{AtomicBool, Ordering};
use std::time::{Duration, Instant};

use tokio::task::JoinHandle;

use super::catalog::is_reserved;
use super::ratelimit::{Admission, RateLimiter};
use super::reply::{format_catalog, format_category, format_rate_limited, format_unknown};
use super::store::{SelectedImage, Settings, Store};
use super::{Error, Observer, PACK_PACKCON};

const NOT_READY: &str = "이모티콘 데이터가 아직 준비되지 않았습니다.";
const LOAD_FAILED: &str = "이모티콘을 불러오지 못했습니다. 잠시 후 다시 시도해주세요.";
const WARMUP_BUDGET: Duration = Duration::from_secs(30);

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Request {
    pub pack: &'static str,
    pub query: String,
    pub sub_arg: String,
    pub room: String,
    pub user: String,
    pub at: Instant,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct TextReply {
    pub text: String,
    pub failure_log: &'static str,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum Response {
    Image(SelectedImage),
    Text(TextReply),
}

fn text(text: impl Into<String>, failure_log: &'static str) -> Response {
    Response::Text(TextReply {
        text: text.into(),
        failure_log,
    })
}

pub struct Emoticons {
    store: Store,
    limiter: RateLimiter,
}

impl Emoticons {
    pub const fn new(store: Store, limiter: RateLimiter) -> Self {
        Self { store, limiter }
    }

    pub fn open(base_dir: &Path, settings: Settings, observer: Option<Arc<dyn Observer>>) -> Self {
        Self::new(
            Store::new(base_dir, settings, observer),
            RateLimiter::default(),
        )
    }

    pub const fn store(&self) -> &Store {
        &self.store
    }

    pub fn respond(&self, request: &Request) -> Response {
        if is_reserved(&request.query) {
            return self.catalog(request);
        }
        if !request.sub_arg.is_empty() && is_reserved(&request.sub_arg) {
            return self.category(request);
        }
        if request.sub_arg.is_empty() {
            self.image(request, &request.query)
        } else {
            self.image(request, &format!("{} {}", request.query, request.sub_arg))
        }
    }

    fn catalog(&self, request: &Request) -> Response {
        match self.store.catalog(request.pack) {
            Ok(summary) => text(
                format_catalog(&summary, self.limiter.limit()),
                "send_emoticon_catalog_failed",
            ),
            Err(error) => self.failure(request, "", &error),
        }
    }

    fn category(&self, request: &Request) -> Response {
        match self.store.category(request.pack, &request.query) {
            Ok(Some(category)) => text(format_category(&category), "send_emoticon_category_failed"),
            Ok(None) => self.unknown(request, &request.query),
            Err(error) => self.failure(request, &request.query, &error),
        }
    }

    fn image(&self, request: &Request, lookup: &str) -> Response {
        let selection = match self.store.prepare(request.pack, lookup) {
            Ok(selection) => selection,
            Err(error) => return self.failure(request, lookup, &error),
        };
        if let Admission::Limited { retry_after } =
            self.limiter.admit(&request.room, &request.user, request.at)
        {
            let message =
                format_rate_limited(selection.command(), self.limiter.limit(), retry_after);
            return text(message, "send_emoticon_rate_limit_failed");
        }
        match self.store.select(&selection, &request.room) {
            Ok(image) => Response::Image(image),
            Err(error) => self.failure(request, lookup, &error),
        }
    }

    fn failure(&self, request: &Request, query: &str, error: &Error) -> Response {
        match error {
            Error::NotFound => self.unknown(request, query),
            Error::PackNotFound(_) => {
                tracing::warn!(pack = request.pack, room = %request.room, error = error as &(dyn std::error::Error + 'static), "emoticon_pack_not_found");
                text(NOT_READY, "send_emoticon_not_ready_failed")
            }
            _ => {
                tracing::error!(pack = request.pack, room = %request.room, error = error as &(dyn std::error::Error + 'static), "select_emoticon_failed");
                text(LOAD_FAILED, "send_emoticon_load_error_failed")
            }
        }
    }

    fn unknown(&self, request: &Request, query: &str) -> Response {
        let summary = self.store.catalog(request.pack).ok();
        text(
            format_unknown(summary.as_ref(), query),
            "send_emoticon_unknown_failed",
        )
    }

    pub fn start_warmup(self: &Arc<Self>) -> Warmup {
        let stop = Arc::new(AtomicBool::new(false));
        let emoticons = Arc::clone(self);
        let flag = Arc::clone(&stop);
        let task = tokio::task::spawn_blocking(move || emoticons.warm(&flag));
        Warmup { stop, task }
    }

    fn warm(&self, stop: &AtomicBool) {
        let deadline = Instant::now() + WARMUP_BUDGET;
        match self.store.warm(PACK_PACKCON, stop, deadline) {
            Ok(0) => tracing::info!(pack = PACK_PACKCON, "emoticon_warmup_empty"),
            Ok(warmed) => {
                let stats = self.store.stats();
                tracing::info!(
                    pack = PACK_PACKCON,
                    warmed,
                    cache_entries = stats.entries,
                    cache_bytes = stats.bytes,
                    "emoticon_warmup_completed"
                );
            }
            Err(_) if stop.load(Ordering::Acquire) => {}
            Err(error) => {
                tracing::warn!(
                    pack = PACK_PACKCON,
                    error = &error as &(dyn std::error::Error + 'static),
                    "emoticon_warmup_failed"
                );
            }
        }
    }
}

pub struct Warmup {
    stop: Arc<AtomicBool>,
    task: JoinHandle<()>,
}

impl Warmup {
    pub fn is_finished(&self) -> bool {
        self.task.is_finished()
    }

    pub async fn stop(self, deadline: tokio::time::Instant) -> bool {
        self.stop.store(true, Ordering::Release);
        tokio::time::timeout_at(deadline, self.task).await.is_ok()
    }
}

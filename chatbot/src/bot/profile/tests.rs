mod bounds;
mod controller;
mod fallback;
mod golden;
mod privacy;
mod projection;
mod who;

use std::collections::{BTreeMap, HashMap};
use std::fmt;
use std::future::{Future, pending, ready};
use std::io;
use std::num::NonZeroUsize;
use std::sync::{Arc, Mutex, MutexGuard, PoisonError};

use iris_client::{MemberInfo, MemberListResponse, NicknameHistorySearchResponse, RoomEventRecord};
use tracing::field::{Field, Visit};
use tracing::span::{Attributes, Id, Record};
use tracing::subscriber::DefaultGuard;
use tracing::{Event, Metadata, Subscriber};

use super::{
    Controller, HistoryEntry, Lookup, LookupError, MediaDownloader, Member, NicknameMatch,
    RoomDirectory, Roster,
};
use crate::bot::types::{
    ImageDownloadResult, ImageReplyCommand, MessageContext, PolicyReplier, ReplyPolicy, ReplySender,
};
use crate::messages::Catalog;

const ROOM: &str = "100";
const TEMPLATES: &str = "bot:
  profile:
    usage: profile usage
    unavailable: profile unavailable
    not_found: profile not found
    lookup_failed: profile lookup failed
    download_failed: profile download failed
    image_send_failed: profile image send failed
  who:
    usage: who usage
    unavailable: who unavailable
    not_found: who not found
    lookup_failed: who lookup failed
  nicksearch:
    usage: nicksearch usage
    unavailable: nicksearch unavailable
    not_found: nicksearch not found
    lookup_failed: nicksearch lookup failed
";

fn guard<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

type Requests = Arc<Mutex<Vec<Vec<String>>>>;

#[derive(Default)]
struct Directory {
    members: Vec<MemberInfo>,
    records: Vec<RoomEventRecord>,
    search: NicknameHistorySearchResponse,
    requests: Requests,
}

impl Directory {
    fn record(&self, request: &[&str]) {
        let request = request.iter().map(|part| (*part).to_owned()).collect();
        guard(&self.requests).push(request);
    }

    fn members(&self) -> MemberListResponse {
        MemberListResponse {
            members: self.members.clone(),
            ..MemberListResponse::default()
        }
    }
}

impl RoomDirectory for Directory {
    type Error = io::Error;

    fn members(
        &self,
        chat_id: i64,
    ) -> impl Future<Output = Result<MemberListResponse, Self::Error>> + Send {
        self.record(&["members", &chat_id.to_string()]);
        ready(Ok(Self::members(self)))
    }

    fn members_refreshing_profile(
        &self,
        chat_id: i64,
        user_id: i64,
    ) -> impl Future<Output = Result<MemberListResponse, Self::Error>> + Send {
        self.record(&["refresh", &chat_id.to_string(), &user_id.to_string()]);
        ready(Ok(Self::members(self)))
    }

    fn latest_nickname_events(
        &self,
        chat_id: i64,
        user_id: i64,
        limit: i64,
    ) -> impl Future<Output = Result<Vec<RoomEventRecord>, Self::Error>> + Send {
        let (chat, user, limit) = (chat_id.to_string(), user_id.to_string(), limit.to_string());
        self.record(&["events", &chat, &user, "member_nickname_updated", &limit]);
        ready(Ok(self.records.clone()))
    }

    fn search_nickname_exact(
        &self,
        chat_id: i64,
        nickname: &str,
        limit: i64,
    ) -> impl Future<Output = Result<NicknameHistorySearchResponse, Self::Error>> + Send {
        self.record(&["search", &chat_id.to_string(), nickname, &limit.to_string()]);
        ready(Ok(self.search.clone()))
    }
}

#[derive(Default)]
struct Line {
    message: String,
    fields: BTreeMap<&'static str, String>,
}

impl Line {
    fn put(&mut self, name: &'static str, value: String) {
        if name == "message" {
            self.message = value;
        } else {
            self.fields.insert(name, value);
        }
    }
}

impl Visit for Line {
    fn record_str(&mut self, field: &Field, value: &str) {
        self.put(field.name(), value.to_owned());
    }

    fn record_debug(&mut self, field: &Field, value: &dyn fmt::Debug) {
        self.put(field.name(), format!("{value:?}"));
    }
}

#[derive(Clone, Default)]
struct Logs(Arc<Mutex<Vec<Line>>>);

impl Logs {
    fn capture() -> (Self, DefaultGuard) {
        let logs = Self::default();
        let capture = tracing::subscriber::set_default(logs.clone());
        (logs, capture)
    }

    fn messages(&self) -> Vec<String> {
        guard(&self.0)
            .iter()
            .map(|line| line.message.clone())
            .collect()
    }

    fn field(&self, message: &str, name: &str) -> String {
        guard(&self.0)
            .iter()
            .find(|line| line.message == message)
            .and_then(|line| line.fields.get(name).cloned())
            .unwrap_or_default()
    }

    fn assert_absent(&self, canaries: &[&str]) {
        let lines = guard(&self.0);
        let dump: Vec<String> = lines
            .iter()
            .map(|line| format!("{} {:?}", line.message, line.fields))
            .collect();
        for canary in canaries {
            let leaked: Vec<&String> = dump.iter().filter(|line| line.contains(canary)).collect();
            assert_eq!(leaked, Vec::<&String>::new(), "{canary} leaked into logs");
        }
    }
}

impl Subscriber for Logs {
    fn enabled(&self, _: &Metadata<'_>) -> bool {
        true
    }

    fn new_span(&self, _: &Attributes<'_>) -> Id {
        Id::from_u64(1)
    }

    fn record(&self, _: &Id, _: &Record<'_>) {}

    fn record_follows_from(&self, _: &Id, _: &Id) {}

    fn event(&self, event: &Event<'_>) {
        let mut line = Line::default();
        event.record(&mut line);
        guard(&self.0).push(line);
    }

    fn enter(&self, _: &Id) {}

    fn exit(&self, _: &Id) {}
}

#[derive(Clone, Copy)]
enum Media {
    Hang,
    Bytes(usize),
}

#[derive(Default)]
struct Sent {
    replies: Vec<String>,
    downloads: Vec<String>,
    images: usize,
}

struct Replies {
    media: Media,
    refuses: bool,
    sent: Mutex<Sent>,
}

impl Replies {
    fn replies(&self) -> Vec<String> {
        guard(&self.sent).replies.clone()
    }

    fn images(&self) -> usize {
        guard(&self.sent).images
    }

    fn downloads(&self) -> Vec<String> {
        guard(&self.sent).downloads.clone()
    }
}

impl PolicyReplier for Replies {
    fn send_reply_with_policy(
        &self,
        _: &MessageContext,
        message: &str,
        _: ReplyPolicy,
    ) -> impl Future<Output = bool> + Send {
        guard(&self.sent).replies.push(message.to_owned());
        ready(!self.refuses)
    }
}

impl ReplySender for Replies {
    type Error = io::Error;

    fn send_image_reply(
        &self,
        _: ImageReplyCommand,
    ) -> impl Future<Output = Result<(), Self::Error>> + Send {
        guard(&self.sent).images += 1;
        ready(Ok(()))
    }
}

impl MediaDownloader for Replies {
    type Error = io::Error;

    fn download_profile_media(
        &self,
        url: &str,
    ) -> impl Future<Output = Result<ImageDownloadResult, Self::Error>> + Send {
        guard(&self.sent).downloads.push(url.to_owned());
        let media = self.media;
        async move {
            match media {
                Media::Hang => pending().await,
                Media::Bytes(length) => Ok(ImageDownloadResult {
                    data: vec![0; length],
                    mime_type: "image/png".to_owned(),
                }),
            }
        }
    }
}

#[derive(Default)]
struct Canned {
    members: Vec<Member>,
    image_url: Option<String>,
}

fn unavailable(action: &'static str) -> LookupError {
    LookupError::Iris(action, "iris unavailable".into())
}

impl Lookup for Canned {
    fn profile_image(
        &self,
        _: &str,
        _: &str,
    ) -> impl Future<Output = Result<String, LookupError>> + Send {
        let url = self.image_url.clone();
        ready(url.ok_or_else(|| unavailable("get members with profile refresh")))
    }

    fn members(&self, _: &str) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        ready(Ok(self.members.clone()))
    }

    fn members_by_user_id(
        &self,
        _: &str,
        _: &[String],
    ) -> impl Future<Output = Result<Vec<Member>, LookupError>> + Send {
        ready(Ok(self.members.clone()))
    }

    fn nickname_history(
        &self,
        _: &str,
        _: &str,
        _: NonZeroUsize,
    ) -> impl Future<Output = Result<Vec<HistoryEntry>, LookupError>> + Send {
        ready(Err(unavailable("get latest bounded user nickname events")))
    }

    fn search_nickname_exact(
        &self,
        _: &str,
        _: &str,
    ) -> impl Future<Output = Result<Vec<NicknameMatch>, LookupError>> + Send {
        ready(Err(unavailable("search nickname history exact")))
    }
}

fn controller(media: Media, lookup: Canned) -> Controller<Replies, Canned> {
    let runtime = Replies {
        media,
        refuses: false,
        sent: Mutex::default(),
    };
    let roster = Roster::new(HashMap::new(), HashMap::new());
    let catalog = Catalog::from_yaml(TEMPLATES).expect("templates");
    Controller::new(runtime, Some(lookup), Arc::new(roster), Arc::new(catalog))
}

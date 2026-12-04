mod access;
mod ai;
mod duration;
mod reader;
mod runtime;
mod shared;
#[cfg(test)]
mod tests;
mod workers;

use std::fmt;
use std::path::PathBuf;
use std::time::Duration;

use envutil::Env;
use workercontract::LoadedProfile;

pub use self::access::{Access, Admin, AdminRole};
pub use self::ai::{Ai, Anthropic, Breaker, Chat, ChatProvider, Gemini, Vertex};
pub use self::duration::{parse as parse_duration, text as duration_text};
use self::reader::Reader;
pub use self::runtime::{
    AiUsage, AnthropicSearch, H3Server, Hangang, Image, ImageQuota, Iris, IrisClient, MentionInbox,
    Session, StreamNotify, TossInvest, WebSearch,
};
pub use self::shared::{
    Assets, Guard, GuardEscalation, HttpTimeouts, Listener, Log, LogLevel, Metrics, Ready, Valkey,
};
pub use self::workers::{Command, Draw, Inbox, Pool, SUMMARY, Workers, identity};

pub const DEFAULT_CHAT_MODEL: &str = "gpt-5.6-terra";
pub const DEFAULT_VERTEX_CHAT_MODEL: &str = "gemini-4-neon";
pub const DOTENV_ENABLE_KEY: &str = "CHATBOTGO_LOAD_DOTENV";
pub const DOTENV_PATH_KEY: &str = "CHATBOTGO_DOTENV_PATH";

#[derive(Clone, Default, PartialEq, Eq)]
pub struct Secret(String);

impl Secret {
    const fn new(value: String) -> Self {
        Self(value)
    }

    pub fn expose(&self) -> &str {
        &self.0
    }

    pub const fn is_empty(&self) -> bool {
        self.0.is_empty()
    }
}

impl fmt::Debug for Secret {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(if self.0.is_empty() {
            "Secret(empty)"
        } else {
            "Secret(redacted)"
        })
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum Error {
    Load(Vec<String>),
    Invalid(Vec<String>),
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Load(failures) => write!(formatter, "load bot config: {}", failures.join("; ")),
            Self::Invalid(problems) => write!(
                formatter,
                "validate loaded bot config: validate bot config: {}",
                problems.join("; ")
            ),
        }
    }
}

impl std::error::Error for Error {}

#[derive(Clone, Debug)]
pub struct Config {
    pub log: Log,
    pub metrics: Metrics,
    pub pprof: Option<Listener>,
    pub ready: Ready,
    pub admin: Admin,
    pub access: Access,
    pub valkey: Valkey,
    pub assets: Assets,
    pub guard: Guard,
    pub http: HttpTimeouts,
    pub h3: H3Server,
    pub iris: Iris,
    pub image: Image,
    pub ai_usage: AiUsage,
    pub chat: Chat,
    pub web_search: WebSearch,
    pub toss_invest: Option<TossInvest>,
    pub ai: Ai,
    pub session: Session,
    pub hangang: Hangang,
    pub mention_inbox: MentionInbox,
    pub stream: StreamNotify,
    pub state_db_path: PathBuf,
    pub workers: Workers,
}

impl Config {
    pub fn load(env: &Env, profile: &LoadedProfile) -> Result<Self, Error> {
        let workers = workers::load(profile).map_err(|failure| Error::Load(vec![failure]))?;
        let mut reader = Reader::new(env);
        let config = Self::read(&mut reader, workers);
        let mut problems = reader.finish().map_err(Error::Load)?;
        problems.extend(config.problems());
        if problems.is_empty() {
            Ok(config)
        } else {
            Err(Error::Invalid(problems))
        }
    }

    pub fn load_profile(env: &Env) -> Result<LoadedProfile, Error> {
        workercontract::load_profile_from(identity(), &|name| env.var_os(name))
            .map_err(|failure| Error::Load(vec![format!("load stack worker profile: {failure}")]))
    }

    fn read(reader: &mut Reader<'_>, workers: Workers) -> Self {
        let chat = Chat::read(reader);
        let ai = Ai::read(reader, chat.provider);
        Self {
            log: Log::read(reader),
            metrics: Metrics::read(reader),
            pprof: Listener::read(
                reader,
                "CHATBOTGO_PPROF_ADDR",
                "CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK",
            ),
            ready: Ready::read(reader),
            admin: Admin::read(reader),
            access: Access::read(reader),
            valkey: Valkey::read(reader),
            assets: Assets::read(reader),
            guard: Guard::read(reader),
            http: HttpTimeouts::read(reader),
            h3: H3Server::read(reader),
            iris: Iris::read(reader),
            image: Image::read(reader),
            ai_usage: AiUsage::read(reader),
            chat,
            web_search: WebSearch::read(reader),
            toss_invest: TossInvest::read(reader),
            ai,
            session: Session::read(reader),
            hangang: Hangang::read(reader),
            mention_inbox: MentionInbox::read(reader),
            stream: StreamNotify::read(reader),
            state_db_path: reader.path("STATE_DB_PATH", ""),
            workers,
        }
    }

    fn problems(&self) -> Vec<String> {
        let mut problems = self.ready.problems();
        problems.extend(self.http.problems());
        problems.extend(self.valkey.problems());
        problems.extend(self.guard.problems());
        problems.extend(self.admin.problems());
        problems.extend(self.state_db_problems());
        problems.extend(self.h3.problems());
        problems.extend(self.iris.problems());
        problems.extend(self.image.problems(&self.workers.draw));
        problems.extend(self.ai_usage.problems());
        problems.extend(self.chat.problems(&self.ai));
        problems.extend(
            self.chat
                .provider
                .model_family_problems(&self.ai, &self.image),
        );
        problems.extend(self.ai.problems(self.requires_openai_client()));
        problems.extend(self.image.timeout_problems());
        problems.extend(self.stream.problems());
        problems.extend(self.web_search.problems(self.chat.provider));
        problems.extend(self.toss_invest.iter().flat_map(TossInvest::problems));
        problems.extend(self.assets.problems());
        problems.extend(self.session.problems());
        problems.extend(self.hangang.problems());
        problems.extend(self.diagnostics_problems());
        problems.extend(self.command_budget_problems());
        problems.extend(self.mention_inbox.problems());
        problems
    }

    pub const fn requires_openai_client(&self) -> bool {
        matches!(self.chat.provider, ChatProvider::OpenAi) || self.workers.draw.enabled
    }

    fn state_db_problems(&self) -> Vec<String> {
        failed(&[(
            !self.state_db_path.as_os_str().is_empty(),
            "STATE_DB_PATH is required",
        )])
    }

    fn diagnostics_problems(&self) -> Vec<String> {
        let mut problems = self.metrics.problems();
        let Some(pprof) = &self.pprof else {
            return problems;
        };
        let token_bytes = self.admin.token.expose().trim().len();
        if token_bytes == 0 {
            problems.push(
                "ADMIN_TOKEN is required when CHATBOTGO_PPROF_ADDR is set (pprof must be admin-authenticated)"
                    .to_owned(),
            );
        } else if token_bytes < shared::MIN_TOKEN_BYTES {
            problems.push(
                "ADMIN_TOKEN must contain at least 32 bytes when CHATBOTGO_PPROF_ADDR is set"
                    .to_owned(),
            );
        }
        if !pprof.permitted() {
            problems.push("CHATBOTGO_PPROF_ADDR must bind to loopback (set CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK=true to override)".to_owned());
        }
        problems
    }

    fn command_budget_problems(&self) -> Vec<String> {
        let command = &self.workers.command;
        let ask = crate::platform::workerbudget::validate_ask_timeout(
            command.ask_timeout,
            self.ai.stream_timeout,
            command.cleanup_timeout,
            self.web_search.grounding_budget(),
        );
        let image = crate::platform::workerbudget::validate_image_timeout(
            command.image_timeout,
            self.image.vision_timeout,
        );
        [ask.err(), image.err()].into_iter().flatten().collect()
    }
}

fn failed(checks: &[(bool, &str)]) -> Vec<String> {
    checks
        .iter()
        .filter(|(ok, _)| !ok)
        .map(|(_, message)| (*message).to_owned())
        .collect()
}

fn non_zero(durations: &[(&str, Duration)]) -> Vec<String> {
    durations
        .iter()
        .filter(|(_, value)| value.is_zero())
        .map(|(key, _)| format!("{key} must be > 0"))
        .collect()
}

fn at_least_one(values: &[(&str, u64)]) -> Vec<String> {
    values
        .iter()
        .filter(|(_, value)| *value < 1)
        .map(|(key, _)| format!("{key} must be >= 1"))
        .collect()
}

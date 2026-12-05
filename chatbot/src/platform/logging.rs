mod archive;
mod backup;
mod file;
mod json;
mod layer;
mod maintenance;
mod perm;
mod record;
mod redact;
mod span;
mod stdout;
#[cfg(test)]
mod tests;
mod zone;

use std::env;
use std::io::{self, Write};
use std::path::{Component, Path, PathBuf};
use std::sync::atomic::{AtomicU64, Ordering};
use std::sync::{Arc, Mutex, MutexGuard, OnceLock, PoisonError};
use std::thread::JoinHandle;
use std::time::SystemTime;

use time::UtcOffset;
use tracing::Level;
use tracing::subscriber::SetGlobalDefaultError;
use tracing_subscriber::Registry;
use tracing_subscriber::layer::{Layered, SubscriberExt};

use crate::config::{Log, LogLevel};
use file::{FileLane, Settings};
use maintenance::{Plan, Trigger};
use record::{Fields, Header};
use stdout::{CLOSE_TIMEOUT, StdoutLane, Stopped};

pub use layer::JsonLayer;
pub use perm::PermError;
pub use redact::redact_diagnostic;
pub use zone::ZoneError;

const ARCHIVE_DIR: &str = "archive";
const COMPRESS_SUFFIX: &str = ".gz";
const DEFAULT_DIR: &str = "logs";
const DEFAULT_FILE: &str = "bot.log";
const MEGABYTE: u64 = 1024 * 1024;
const STARTUP: &str = "file_logging_enabled";
const LANE_FAILED: &str = "stdout lane write failed";

pub type Subscriber = Layered<JsonLayer, Registry>;

static INSTALLED: OnceLock<Arc<Counters>> = OnceLock::new();

#[derive(Debug, Default)]
struct Counters {
    stdout_dropped: AtomicU64,
    stdout_truncated: AtomicU64,
    file_write_failed: AtomicU64,
}

impl Counters {
    fn snapshot(&self) -> Stats {
        Stats {
            stdout_dropped: self.stdout_dropped.load(Ordering::Relaxed),
            stdout_truncated: self.stdout_truncated.load(Ordering::Relaxed),
            file_write_failed: self.file_write_failed.load(Ordering::Relaxed),
        }
    }
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct Stats {
    pub stdout_dropped: u64,
    pub stdout_truncated: u64,
    pub file_write_failed: u64,
}

pub fn stats() -> Stats {
    INSTALLED
        .get()
        .map_or_else(Stats::default, |counters| counters.snapshot())
}

#[derive(Clone, Copy)]
struct Stamp {
    clock: fn() -> SystemTime,
    offset: UtcOffset,
}

impl Stamp {
    fn text(&self) -> String {
        json::timestamp((self.clock)(), self.offset)
    }
}

fn summary_line(stamp: &Stamp, msg: &str, dropped: u64, truncated: u64) -> Vec<u8> {
    let time = stamp.text();
    let mut fields = Fields::default();
    fields.number("dropped", &dropped);
    fields.number("truncated", &truncated);
    let header = Header {
        time: &time,
        level: "WARN",
        source: None,
        msg,
    };
    header.line(&[&fields])
}

fn lock<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

#[derive(Debug)]
pub enum Error {
    InvalidConfig {
        max_size_mb: u64,
        max_backups: u64,
        max_age_days: u64,
    },
    Zone(ZoneError),
    Prepare {
        path: PathBuf,
        source: PermError,
    },
    Spawn(io::Error),
    Install(SetGlobalDefaultError),
}

impl std::fmt::Display for Error {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        match self {
            Self::InvalidConfig {
                max_size_mb,
                max_backups,
                max_age_days,
            } => write!(
                f,
                "invalid log config: size={max_size_mb} backups={max_backups} age_days={max_age_days}"
            ),
            Self::Zone(_) => f.write_str("resolve log time zone"),
            Self::Prepare { path, .. } => write!(f, "prepare log path {}", path.display()),
            Self::Spawn(_) => f.write_str("start log thread"),
            Self::Install(_) => f.write_str("install global log subscriber"),
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::InvalidConfig { .. } => None,
            Self::Zone(error) => Some(error),
            Self::Prepare { source, .. } => Some(source),
            Self::Spawn(error) => Some(error),
            Self::Install(error) => Some(error),
        }
    }
}

pub struct Builder {
    config: Log,
    stdout: Box<dyn Write + Send>,
    clock: fn() -> SystemTime,
    offset: Option<UtcOffset>,
}

impl Builder {
    pub fn new(config: &Log) -> Self {
        Self {
            config: config.clone(),
            stdout: Box::new(io::stdout()),
            clock: SystemTime::now,
            offset: None,
        }
    }

    #[must_use]
    pub fn stdout(mut self, target: impl Write + Send + 'static) -> Self {
        self.stdout = Box::new(target);
        self
    }

    #[must_use]
    pub fn clock(mut self, clock: fn() -> SystemTime) -> Self {
        self.clock = clock;
        self
    }

    #[must_use]
    pub const fn offset(mut self, offset: UtcOffset) -> Self {
        self.offset = Some(offset);
        self
    }

    pub fn install(self) -> Result<Guard, Error> {
        let (subscriber, guard) = self.build()?;
        let counters = Arc::clone(&guard.counters);
        tracing::subscriber::set_global_default(subscriber).map_err(Error::Install)?;
        INSTALLED.get_or_init(|| counters);
        Ok(guard)
    }

    pub fn build(self) -> Result<(Subscriber, Guard), Error> {
        let max_bytes = max_bytes(&self.config)?;
        let offset = match self.offset {
            Some(offset) => offset,
            None => zone::local_offset(env::var_os("TZ")).map_err(Error::Zone)?,
        };
        let stamp = Stamp {
            clock: self.clock,
            offset,
        };
        let paths = Paths::of(&self.config);
        paths.prepare()?;
        let max = max_level(self.config.level);
        let guard = Guard::start(self, &paths, max_bytes, stamp)?;
        let layer = JsonLayer {
            max,
            stamp,
            file: Arc::clone(&guard.file),
            stdout: Arc::clone(&guard.stdout),
        };
        paths.announce(&layer);
        guard.trigger.fire();
        Ok((Registry::default().with(layer), guard))
    }
}

fn max_bytes(config: &Log) -> Result<u64, Error> {
    let valid = config.max_size_mb > 0 && config.max_backups > 0 && config.max_age_days > 0;
    config
        .max_size_mb
        .checked_mul(MEGABYTE)
        .filter(|_| valid)
        .ok_or(Error::InvalidConfig {
            max_size_mb: config.max_size_mb,
            max_backups: config.max_backups,
            max_age_days: config.max_age_days,
        })
}

pub fn install(config: &Log) -> Result<Guard, Error> {
    Builder::new(config).install()
}

struct Paths {
    dir: PathBuf,
    file: PathBuf,
}

impl Paths {
    fn of(config: &Log) -> Self {
        let dir = config
            .dir
            .to_str()
            .map_or_else(|| config.dir.clone(), |text| PathBuf::from(text.trim()));
        let dir = if dir.as_os_str().is_empty() {
            PathBuf::from(DEFAULT_DIR)
        } else {
            dir
        };
        let name = if config.file.trim().is_empty() {
            DEFAULT_FILE
        } else {
            &config.file
        };
        let mut file = dir.clone().into_os_string();
        file.push("/");
        file.push(name);
        Self {
            file: clean(Path::new(&file)),
            dir: clean(&dir),
        }
    }

    fn prepare(&self) -> Result<(), Error> {
        for (path, check) in [
            (
                &self.dir,
                perm::ensure_dir as fn(&Path) -> Result<(), PermError>,
            ),
            (&self.file, perm::ensure_file),
        ] {
            check(path).map_err(|source| Error::Prepare {
                path: path.clone(),
                source,
            })?;
        }
        Ok(())
    }

    fn plan(&self, config: &Log, clock: fn() -> SystemTime) -> Plan {
        Plan {
            path: self.file.clone(),
            max_backups: config.max_backups,
            max_age_days: config.max_age_days,
            compress: config.compress,
            clock,
        }
    }

    fn announce(&self, layer: &JsonLayer) {
        let mut fields = Fields::default();
        fields.text("path", &self.file.to_string_lossy());
        fields.text(
            "archive_dir",
            &clean(&self.dir.join(ARCHIVE_DIR)).to_string_lossy(),
        );
        fields.number("async_stdout", &true);
        if !layer.emits(Level::INFO) {
            return;
        }
        let time = layer.stamp.text();
        let source = record::source_text(Some(file!()), Some(line!()));
        let header = Header {
            time: &time,
            level: record::level_text(Level::INFO),
            source: source.as_deref(),
            msg: STARTUP,
        };
        layer.emit(&header, &[&fields]);
    }
}

fn dir_of(path: &Path) -> &Path {
    path.parent()
        .filter(|dir| !dir.as_os_str().is_empty())
        .unwrap_or_else(|| Path::new("."))
}

fn clean(path: &Path) -> PathBuf {
    let mut parts: Vec<Component<'_>> = Vec::new();
    for component in path.components() {
        match component {
            Component::CurDir => {}
            Component::ParentDir => match parts.last() {
                Some(Component::Normal(_)) => {
                    parts.pop();
                }
                Some(Component::RootDir) => {}
                _ => parts.push(component),
            },
            other => parts.push(other),
        }
    }
    if parts.is_empty() {
        return PathBuf::from(".");
    }
    parts.iter().collect()
}

const fn max_level(level: LogLevel) -> Level {
    match level {
        LogLevel::Debug => Level::DEBUG,
        LogLevel::Info => Level::INFO,
        LogLevel::Warn => Level::WARN,
        LogLevel::Error => Level::ERROR,
    }
}

pub struct Guard {
    stdout: Arc<StdoutLane>,
    stopped: Stopped,
    file: Arc<FileLane>,
    trigger: Arc<Trigger>,
    maintenance: Option<JoinHandle<()>>,
    maintained: Stopped,
    counters: Arc<Counters>,
    stamp: Stamp,
}

impl Guard {
    fn start(builder: Builder, paths: &Paths, max_bytes: u64, stamp: Stamp) -> Result<Self, Error> {
        let counters = Arc::new(Counters::default());
        let worker =
            maintenance::spawn(paths.plan(&builder.config, builder.clock)).map_err(Error::Spawn)?;
        let file = Arc::new(FileLane::new(Settings {
            path: paths.file.clone(),
            max_bytes,
            trigger: Arc::clone(&worker.trigger),
            counters: Arc::clone(&counters),
            clock: builder.clock,
        }));
        let (stdout, stopped) = StdoutLane::start(builder.stdout, Arc::clone(&counters), stamp)
            .map_err(Error::Spawn)?;
        Ok(Self {
            stdout: Arc::new(stdout),
            stopped,
            file,
            trigger: worker.trigger,
            maintenance: Some(worker.handle),
            maintained: worker.stopped,
            counters,
            stamp,
        })
    }

    pub fn stats(&self) -> Stats {
        self.counters.snapshot()
    }

    pub fn path(&self) -> &Path {
        self.file.path()
    }
}

impl Drop for Guard {
    fn drop(&mut self) {
        self.stdout.close();
        self.stopped.wait(CLOSE_TIMEOUT);
        let stats = self.counters.snapshot();
        if stats.stdout_dropped != 0 || stats.stdout_truncated != 0 {
            let line = summary_line(
                &self.stamp,
                LANE_FAILED,
                stats.stdout_dropped,
                stats.stdout_truncated,
            );
            self.file.write(&line);
        }
        self.trigger.close();
        if !self.maintained.wait(CLOSE_TIMEOUT) {
            eprintln!(
                "log maintenance warning: path={} err=still running at shutdown",
                self.file.path().display()
            );
            return;
        }
        if let Some(handle) = self.maintenance.take() {
            handle.join().ok();
        }
    }
}

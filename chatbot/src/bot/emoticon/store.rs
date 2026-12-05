use std::collections::HashMap;
use std::fs;
use std::hash::{BuildHasher, RandomState};
use std::io;
use std::path::{Path, PathBuf};
use std::sync::atomic::{AtomicBool, AtomicU64, Ordering};
use std::sync::{Arc, Mutex, MutexGuard, OnceLock, PoisonError, RwLock};
use std::time::{Duration, Instant, SystemTime};

use super::cache::{Admit, Image, ImageCache, Key};
use super::catalog::{Catalog, CatalogSummary, CategorySummary, Scope, normalize_token};
use super::manifest::Manifest;
use super::root::{PackRoot, content_type, read_bounded};
use super::transcode;
use super::{
    CachePath, DEFAULT_BASE_DIR, DEFAULT_MAX_CACHE_BYTES, DEFAULT_MAX_CACHE_ENTRIES, Error,
    LoadOutcome, MAX_IMAGE_BYTES, MAX_MANIFEST_BYTES, Observer,
};

pub use super::cache::StatsSnapshot;

const MANIFEST_FILE: &str = "manifest.json";
const MAX_REMEMBERED_PICKS: usize = 512;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Settings {
    pub max_cache_bytes: usize,
    pub max_cache_entries: usize,
    pub stat_interval: Duration,
}

impl Default for Settings {
    fn default() -> Self {
        Self {
            max_cache_bytes: DEFAULT_MAX_CACHE_BYTES,
            max_cache_entries: DEFAULT_MAX_CACHE_ENTRIES,
            stat_interval: Duration::ZERO,
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
struct Stamp {
    modified: Option<SystemTime>,
    len: u64,
}

impl Stamp {
    fn of(metadata: &fs::Metadata) -> Self {
        Self {
            modified: metadata.modified().ok(),
            len: metadata.len(),
        }
    }
}

struct Pack {
    name: String,
    generation: u64,
    root: PathBuf,
    stamp: Stamp,
    checked_at: Mutex<Instant>,
    catalog: Catalog,
}

pub struct Selection {
    pack: Arc<Pack>,
    scope: String,
    candidates: Vec<usize>,
}

impl Selection {
    pub fn command(&self) -> &str {
        &self.pack.catalog.command
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct SelectedImage {
    pub pack: String,
    pub command: String,
    pub category: String,
    pub key: String,
    pub file: Arc<str>,
    pub content_type: &'static str,
    pub data: Arc<[u8]>,
}

type Loaded = Result<Fetched, Error>;
type Picks = HashMap<String, Arc<str>>;
type Flights = HashMap<Key, Flight>;
type Packs = HashMap<String, Arc<Pack>>;
type Flight = Arc<OnceLock<Loaded>>;
pub type Clock = Box<dyn Fn() -> Instant + Send + Sync>;
pub type Picker = fn(usize) -> usize;

pub struct Store {
    base_dir: PathBuf,
    stat_interval: Duration,
    observer: Option<Arc<dyn Observer>>,
    cache: Mutex<ImageCache>,
    packs: RwLock<Packs>,
    reload: Mutex<()>,
    generations: AtomicU64,
    picks: Mutex<Picks>,
    flights: Mutex<Flights>,
    clock: Clock,
    picker: Picker,
}

fn locked<T>(mutex: &Mutex<T>) -> MutexGuard<'_, T> {
    mutex.lock().unwrap_or_else(PoisonError::into_inner)
}

fn random_below(len: usize) -> usize {
    let bound = u64::try_from(len).unwrap_or(u64::MAX).max(1);
    usize::try_from(RandomState::new().hash_one(len) % bound).unwrap_or_default()
}

fn is_safe_pack_name(name: &str) -> bool {
    !name.is_empty()
        && name
            .bytes()
            .all(|byte| matches!(byte, b'a'..=b'z' | b'0'..=b'9' | b'-' | b'_'))
}

struct Fetch<'a> {
    pack: &'a Pack,
    key: Key,
    path: CachePath,
    admit: Admit,
    started: Instant,
}

impl<'a> Fetch<'a> {
    fn new(pack: &'a Pack, file: usize, path: CachePath, admit: Admit) -> Self {
        Self {
            pack,
            key: Key {
                generation: pack.generation,
                file,
            },
            path,
            admit,
            started: Instant::now(),
        }
    }
}

#[derive(Clone)]
struct Fetched {
    image: Image,
    stored: bool,
    cached: bool,
}

impl Store {
    pub fn new(base_dir: &Path, settings: Settings, observer: Option<Arc<dyn Observer>>) -> Self {
        let base_dir = if base_dir.as_os_str().is_empty() {
            PathBuf::from(DEFAULT_BASE_DIR)
        } else {
            base_dir.to_owned()
        };
        Self {
            base_dir,
            stat_interval: settings.stat_interval,
            cache: Mutex::new(ImageCache::new(
                settings.max_cache_bytes,
                settings.max_cache_entries,
                observer.clone(),
            )),
            observer,
            packs: RwLock::new(HashMap::new()),
            reload: Mutex::new(()),
            generations: AtomicU64::new(0),
            picks: Mutex::new(HashMap::new()),
            flights: Mutex::new(HashMap::new()),
            clock: Box::new(Instant::now),
            picker: random_below,
        }
    }

    #[cfg(test)]
    #[must_use]
    pub fn with_clock(mut self, clock: Clock) -> Self {
        self.clock = clock;
        self
    }

    #[cfg(test)]
    #[must_use]
    pub fn with_picker(mut self, picker: Picker) -> Self {
        self.picker = picker;
        self
    }

    pub fn base_dir(&self) -> &Path {
        &self.base_dir
    }

    pub fn stats(&self) -> StatsSnapshot {
        locked(&self.cache).snapshot()
    }

    pub fn prepare(&self, pack: &str, query: &str) -> Result<Selection, Error> {
        let pack = self.pack(pack)?;
        let token = normalize_token(query);
        let (scope, candidates) = pack.catalog.resolve(&token).ok_or(Error::NotFound)?;
        let scope = match scope {
            Scope::All => "*".to_owned(),
            Scope::Category(index) => format!("cat:{}", pack.catalog.categories[index].name),
            Scope::Key(token) => format!("key:{token}"),
        };
        let candidates = candidates.to_vec();
        Ok(Selection {
            pack,
            scope,
            candidates,
        })
    }

    pub fn select(&self, selection: &Selection, room: &str) -> Result<SelectedImage, Error> {
        let pack = &selection.pack;
        let chosen = match selection.candidates.as_slice() {
            [] => return Err(Error::NotFound),
            [only] => *only,
            _ => self.pick(selection, room),
        };
        let catalog = &pack.catalog;
        let item = &catalog.items[chosen];
        let fetched = self.image(&Fetch::new(
            pack,
            item.file,
            CachePath::Request,
            Admit::EvictingOlder,
        ))?;
        Ok(SelectedImage {
            pack: pack.name.clone(),
            command: catalog.command.clone(),
            category: catalog.categories[item.category].name.clone(),
            key: item.key.clone(),
            file: Arc::clone(&catalog.files[item.file]),
            content_type: fetched.image.content_type,
            data: fetched.image.data,
        })
    }

    pub fn catalog(&self, pack: &str) -> Result<CatalogSummary, Error> {
        let pack = self.pack(pack)?;
        Ok(pack.catalog.summary(&pack.name))
    }

    pub fn category(&self, pack: &str, query: &str) -> Result<Option<CategorySummary>, Error> {
        Ok(self.pack(pack)?.catalog.category(query).cloned())
    }

    pub fn warm(&self, pack: &str, stop: &AtomicBool, deadline: Instant) -> Result<usize, Error> {
        let pack = match self.pack(pack) {
            Ok(pack) => pack,
            Err(Error::PackNotFound(_)) => return Ok(0),
            Err(error) => return Err(error),
        };
        let mut warmed = 0;
        for file in 0..pack.catalog.files.len() {
            if stop.load(Ordering::Acquire) || Instant::now() >= deadline {
                return Err(Error::Interrupted);
            }
            if locked(&self.cache).is_full() {
                break;
            }
            let fetch = Fetch::new(&pack, file, CachePath::Prewarm, Admit::OnlyIfRoom);
            if self.image(&fetch)?.stored {
                warmed += 1;
            }
        }
        Ok(warmed)
    }

    fn pick(&self, selection: &Selection, room: &str) -> usize {
        let pack = &selection.pack;
        let catalog = &pack.catalog;
        let file_of = |item: usize| &catalog.files[catalog.items[item].file];
        let scope = format!("{}\0{room}\0{}", pack.name, selection.scope);
        let mut picks = locked(&self.picks);
        let last = picks.get(&scope).cloned();
        let candidates = &selection.candidates;
        let eligible = last.as_ref().map_or(0, |last| {
            candidates
                .iter()
                .filter(|item| file_of(**item) != last)
                .count()
        });
        let chosen = match last {
            Some(last) if eligible > 0 => candidates
                .iter()
                .copied()
                .filter(|item| *file_of(*item) != last)
                .nth((self.picker)(eligible))
                .unwrap_or(candidates[0]),
            _ => candidates[(self.picker)(candidates.len())],
        };
        if picks.len() >= MAX_REMEMBERED_PICKS {
            picks.clear();
        }
        picks.insert(scope, Arc::clone(file_of(chosen)));
        chosen
    }
}

impl Store {
    fn observe(&self, path: CachePath, outcome: LoadOutcome, started: Instant) {
        if let Some(observer) = &self.observer {
            observer.observe_emoticon_load(path, outcome, started.elapsed());
        }
    }

    fn image(&self, fetch: &Fetch<'_>) -> Loaded {
        let found = locked(&self.cache).lookup(fetch.key, fetch.path);
        if let Some(image) = found {
            self.observe(fetch.path, LoadOutcome::Hit, fetch.started);
            return Ok(Fetched {
                image,
                stored: true,
                cached: true,
            });
        }
        let flight = Arc::clone(locked(&self.flights).entry(fetch.key).or_default());
        let mut led = false;
        let result = flight
            .get_or_init(|| {
                led = true;
                self.load(fetch)
            })
            .clone();
        let mut flights = locked(&self.flights);
        if flights
            .get(&fetch.key)
            .is_some_and(|current| Arc::ptr_eq(current, &flight))
        {
            flights.remove(&fetch.key);
        }
        drop(flights);
        self.settle(fetch, result, led)
    }

    fn settle(&self, fetch: &Fetch<'_>, result: Loaded, led: bool) -> Loaded {
        let outcome = match &result {
            Err(_) => LoadOutcome::Error,
            Ok(fetched) if led && fetched.cached => LoadOutcome::Hit,
            Ok(_) if led => LoadOutcome::Loaded,
            Ok(_) => LoadOutcome::Coalesced,
        };
        self.observe(fetch.path, outcome, fetch.started);
        let mut fetched = result?;
        let retry = outcome == LoadOutcome::Coalesced && fetch.admit == Admit::EvictingOlder;
        if retry && !fetched.stored {
            fetched.stored = self.store_current(fetch, fetched.image.clone());
        }
        Ok(fetched)
    }

    fn load(&self, fetch: &Fetch<'_>) -> Loaded {
        let cached = locked(&self.cache).peek(fetch.key);
        if let Some(image) = cached {
            return Ok(Fetched {
                image,
                stored: true,
                cached: true,
            });
        }
        let relative = &fetch.pack.catalog.files[fetch.key.file];
        let data = read_image(&fetch.pack.root, relative)?;
        let (content_type, data) = transcode::smaller(content_type(relative, &data), data);
        let image = Image {
            content_type,
            data: data.into(),
        };
        let stored = self.store_current(fetch, image.clone());
        Ok(Fetched {
            image,
            stored,
            cached: false,
        })
    }

    fn store_current(&self, fetch: &Fetch<'_>, image: Image) -> bool {
        let packs = self.packs.read().unwrap_or_else(PoisonError::into_inner);
        let current = packs
            .get(&fetch.pack.name)
            .is_some_and(|current| current.generation == fetch.key.generation);
        current && locked(&self.cache).store(fetch.key, image, fetch.admit)
    }

    fn pack(&self, raw: &str) -> Result<Arc<Pack>, Error> {
        let name = raw.trim();
        if !is_safe_pack_name(name) {
            return Err(Error::PackNotFound(raw.to_owned()));
        }
        let now = (self.clock)();
        if let Some(pack) = self.fresh(name, now) {
            return Ok(pack);
        }
        let manifest = self.base_dir.join(name).join(MANIFEST_FILE);
        match fs::metadata(&manifest) {
            Ok(metadata) => {
                if let Some(pack) = self.cached(name, Stamp::of(&metadata)) {
                    *locked(&pack.checked_at) = now;
                    return Ok(pack);
                }
            }
            Err(error) if error.kind() == io::ErrorKind::NotFound => {}
            Err(error) => return Err(Error::io("stat emoticon manifest", &error)),
        }
        self.reload(name)
    }

    fn current(&self, name: &str) -> Option<Arc<Pack>> {
        let packs = self.packs.read().unwrap_or_else(PoisonError::into_inner);
        packs.get(name).cloned()
    }

    fn fresh(&self, name: &str, now: Instant) -> Option<Arc<Pack>> {
        if self.stat_interval.is_zero() {
            return None;
        }
        let pack = self.current(name)?;
        let checked = *locked(&pack.checked_at);
        now.checked_duration_since(checked)
            .is_some_and(|elapsed| elapsed < self.stat_interval)
            .then_some(pack)
    }

    fn cached(&self, name: &str, stamp: Stamp) -> Option<Arc<Pack>> {
        self.current(name).filter(|pack| pack.stamp == stamp)
    }

    fn reload(&self, name: &str) -> Result<Arc<Pack>, Error> {
        let _serial = locked(&self.reload);
        let dir = self.base_dir.join(name);
        let metadata = match fs::metadata(dir.join(MANIFEST_FILE)) {
            Ok(metadata) => metadata,
            Err(error) if error.kind() == io::ErrorKind::NotFound => {
                self.replace(name, None);
                return Err(Error::PackNotFound(name.to_owned()));
            }
            Err(error) => return Err(Error::io("stat emoticon manifest", &error)),
        };
        if let Some(pack) = self.cached(name, Stamp::of(&metadata)) {
            *locked(&pack.checked_at) = (self.clock)();
            return Ok(pack);
        }
        match self.compile(name, &dir) {
            Ok(pack) => {
                let pack = Arc::new(pack);
                self.replace(name, Some(Arc::clone(&pack)));
                Ok(pack)
            }
            Err(error) => {
                self.replace(name, None);
                Err(error)
            }
        }
    }

    fn replace(&self, name: &str, pack: Option<Arc<Pack>>) {
        let mut packs = self.packs.write().unwrap_or_else(PoisonError::into_inner);
        let previous = match pack {
            Some(pack) => packs.insert(name.to_owned(), pack),
            None => packs.remove(name),
        };
        if let Some(previous) = previous {
            locked(&self.cache).evict_generation(previous.generation);
        }
    }

    fn compile(&self, name: &str, dir: &Path) -> Result<Pack, Error> {
        let missing = |error: io::Error, context: &str| {
            if error.kind() == io::ErrorKind::NotFound {
                Error::PackNotFound(name.to_owned())
            } else {
                Error::io(context, &error)
            }
        };
        let root = PackRoot::open(dir).map_err(|error| missing(error, "open emoticon pack dir"))?;
        let (file, metadata) = root
            .open_file(MANIFEST_FILE)
            .map_err(|error| missing(error, "open emoticon manifest"))?;
        if metadata.len() > MAX_MANIFEST_BYTES {
            return Err(Error::InvalidManifest(format!(
                "manifest exceeds {MAX_MANIFEST_BYTES} bytes"
            )));
        }
        let raw = read_bounded(file, MAX_MANIFEST_BYTES)
            .map_err(|error| Error::io("read emoticon manifest", &error))?;
        let catalog = Catalog::compile(Manifest::decode(&raw)?, &root)?;
        Ok(Pack {
            name: name.to_owned(),
            generation: self.generations.fetch_add(1, Ordering::Relaxed) + 1,
            root: root.dir().to_owned(),
            stamp: Stamp::of(&metadata),
            checked_at: Mutex::new((self.clock)()),
            catalog,
        })
    }
}

fn read_image(root: &Path, relative: &str) -> Result<Vec<u8>, Error> {
    let root = PackRoot::open(root).map_err(|error| Error::io("open pack root", &error))?;
    let (file, metadata) = root
        .open_file(relative)
        .map_err(|error| Error::io("open image", &error))?;
    if !metadata.is_file() || metadata.len() == 0 || metadata.len() > MAX_IMAGE_BYTES {
        return Err(Error::InvalidManifest(format!(
            "invalid image file {relative:?}"
        )));
    }
    let data =
        read_bounded(file, MAX_IMAGE_BYTES).map_err(|error| Error::io("read image", &error))?;
    if data.is_empty() {
        return Err(Error::InvalidManifest(format!(
            "empty image file {relative:?}"
        )));
    }
    Ok(data)
}

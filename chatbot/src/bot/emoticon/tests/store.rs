use std::fs;
use std::io;
use std::path::Path;
use std::sync::atomic::AtomicBool;
use std::sync::{Arc, Mutex};
use std::time::{Duration, Instant, SystemTime};

use super::support::{
    JPEG, Pack, Recorder, jpeg, sample_manifest, sample_pack, sample_store, write_manifest,
};
use crate::bot::emoticon::root::PackRoot;
use crate::bot::emoticon::{Error, MAX_MANIFEST_BYTES, Settings, Store};

fn select(store: &Store, room: &str, query: &str) -> Result<String, Error> {
    let selection = store.prepare("packcon", query)?;
    store
        .select(&selection, room)
        .map(|image| image.file.to_string())
}

fn touch(base: &Path) {
    let manifest = base.join("packcon").join("manifest.json");
    let file = fs::File::options()
        .write(true)
        .open(manifest)
        .expect("open manifest");
    file.set_modified(SystemTime::now() + Duration::from_secs(2))
        .expect("touch manifest");
}

fn warm(store: &Store) -> Result<usize, Error> {
    store.warm(
        "packcon",
        &AtomicBool::new(false),
        Instant::now() + Duration::from_secs(30),
    )
}

#[test]
fn selection_avoids_repeating_the_previous_image_in_a_room() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let first = select(&store, "room", "썰스").expect("first");
    for _ in 0..20 {
        let next = select(&store, "room", "썰스").expect("next");
        assert_ne!(next, first);
        let back = select(&store, "room", "썰스").expect("back");
        assert_eq!(back, first);
    }
    assert_eq!(select(&store, "other", "썰스"), Ok(first));
    assert_eq!(
        select(&store, "room", "죽어"),
        Ok("images/004.jpg".to_owned())
    );
    assert_eq!(
        select(&store, "room", " VB "),
        Ok("images/003.jpg".to_owned())
    );
    let image = store
        .select(&store.prepare("packcon", "욕").expect("alias"), "room")
        .expect("alias image");
    assert_eq!(
        (image.category.as_str(), image.command.as_str()),
        ("욕설", "팩콘")
    );
}

#[test]
fn catalog_and_category_list_keys_with_counts() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let summary = store.catalog("packcon").expect("catalog");
    assert_eq!((summary.total_count, summary.key_count), (4, 3));
    let swearing = store
        .category("packcon", "욕")
        .expect("category")
        .expect("known category");
    let keys: Vec<_> = swearing
        .keys
        .iter()
        .map(|key| (key.key.as_str(), key.count))
        .collect();
    assert_eq!(keys, vec![("썰스", 2), ("vb", 1)]);
    assert_eq!(store.category("packcon", "없음").expect("lookup"), None);
}

#[test]
fn missing_packs_unknown_keys_and_escaping_paths_fail() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    assert_eq!(select(&store, "room", "없는키"), Err(Error::NotFound));
    for pack in ["", "../packcon", "Packcon", "missing"] {
        assert!(matches!(
            store.prepare(pack, ""),
            Err(Error::PackNotFound(_))
        ));
    }
    fs::write(directory.path().join("secret.jpg"), jpeg(9)).expect("outside file");
    let escaping = sample_manifest().replace("images/004.jpg", "../secret.jpg");
    write_manifest(directory.path(), &escaping);
    touch(directory.path());
    assert!(matches!(
        store.catalog("packcon"),
        Err(Error::InvalidManifest(_))
    ));
}

#[test]
fn symlinks_leaving_the_pack_are_rejected_when_read() {
    let directory = tempfile::tempdir().expect("tempdir");
    fs::write(directory.path().join("secret.jpg"), jpeg(9)).expect("outside file");
    let mut pack = sample_pack();
    pack.files.remove("images/004.jpg");
    pack.links.insert("images/004.jpg", "../../secret.jpg");
    pack.write(directory.path());
    let store = Store::new(directory.path(), Settings::default(), None);
    assert!(store.catalog("packcon").is_err());
}

#[test]
fn files_opened_outside_the_pack_are_rejected() {
    let directory = tempfile::tempdir().expect("tempdir");
    fs::create_dir(directory.path().join("pack")).expect("pack dir");
    fs::write(directory.path().join("secret.jpg"), jpeg(9)).expect("outside file");
    let root = PackRoot::open(&directory.path().join("pack")).expect("pack root");
    let outside = fs::File::open(directory.path().join("secret.jpg")).expect("outside file");
    let error = root.admit(outside).expect_err("outside file admitted");
    assert_eq!(error.kind(), io::ErrorKind::PermissionDenied);
}

fn entries(store: &Store) -> usize {
    store.stats().entries
}

#[test]
fn removed_images_keep_serving_from_the_cache() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let first = store
        .select(&store.prepare("packcon", "죽어").expect("prepare"), "room")
        .expect("first");
    fs::remove_file(directory.path().join("packcon/images/004.jpg")).expect("remove image");
    let cached = store
        .select(&store.prepare("packcon", "죽어").expect("prepare"), "room")
        .expect("cached");
    assert_eq!((entries(&store), cached.data), (1, first.data));
}

#[test]
fn manifest_changes_reload_the_catalog_and_drop_cached_images() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let before = (select(&store, "room", "죽어"), entries(&store));
    write_manifest(directory.path(), &sample_manifest().replace("죽어", "살아"));
    touch(directory.path());
    let after = (
        select(&store, "room", "죽어"),
        select(&store, "room", "살아"),
        entries(&store),
    );
    fs::remove_file(directory.path().join("packcon/manifest.json")).expect("remove manifest");
    let removed = matches!(store.catalog("packcon"), Err(Error::PackNotFound(_)));
    let image = Ok("images/004.jpg".to_owned());
    assert_eq!(before, (image.clone(), 1));
    assert_eq!(after, (Err(Error::NotFound), image, 1));
    assert_eq!((removed, entries(&store)), (true, 0));
}

#[test]
fn warming_fills_the_cache_within_its_budget_and_skips_missing_packs() {
    let empty = tempfile::tempdir().expect("tempdir");
    let missing = Store::new(empty.path(), Settings::default(), None);
    assert_eq!(warm(&missing), Ok(0));
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    assert_eq!(warm(&store), Ok(4));
    assert_eq!(store.stats().entries, 4);
    let tiny = Settings {
        max_cache_bytes: JPEG.len() + 3,
        ..Settings::default()
    };
    let tiny = Store::new(directory.path(), tiny, None);
    assert_eq!(warm(&tiny), Ok(1));
    assert!(tiny.stats().bytes <= JPEG.len() + 3);
}

#[test]
fn warming_skips_images_larger_than_the_cache() {
    let directory = tempfile::tempdir().expect("tempdir");
    let mut pack = sample_pack();
    pack.files.insert(
        "images/001.jpg".to_owned(),
        [JPEG.as_slice(), &[1; 500]].concat(),
    );
    pack.write(directory.path());
    let settings = Settings {
        max_cache_bytes: 128,
        ..Settings::default()
    };
    let store = Store::new(directory.path(), settings, None);
    assert_eq!(warm(&store), Ok(3));
    assert_eq!(store.stats().entries, 3);
}

#[test]
fn stopped_or_expired_warming_reports_interruption() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let stop = AtomicBool::new(true);
    let far = Instant::now() + Duration::from_secs(30);
    assert_eq!(store.warm("packcon", &stop, far), Err(Error::Interrupted));
    let running = AtomicBool::new(false);
    assert_eq!(
        store.warm("packcon", &running, Instant::now()),
        Err(Error::Interrupted)
    );
}

#[test]
fn observer_separates_request_and_prewarm_paths() {
    let directory = tempfile::tempdir().expect("tempdir");
    sample_pack().write(directory.path());
    let recorder = Arc::new(Recorder::default());
    let store = Store::new(
        directory.path(),
        Settings::default(),
        Some(recorder.clone()),
    );
    assert_eq!((warm(&store), warm(&store)), (Ok(4), Ok(4)));
    select(&store, "room", "죽어").expect("select");
    let seen = recorder.take();
    let lookups: Vec<_> = seen.lookups.into_iter().collect();
    let outcomes: Vec<_> = seen.outcomes.into_iter().collect();
    let pairs = |rows: &[(&str, usize)]| -> Vec<(String, usize)> {
        rows.iter()
            .map(|(key, count)| ((*key).to_owned(), *count))
            .collect()
    };
    assert_eq!(
        lookups,
        pairs(&[("prewarm:hit", 4), ("prewarm:miss", 4), ("request:hit", 1)])
    );
    assert_eq!(
        outcomes,
        pairs(&[
            ("prewarm:hit", 4),
            ("prewarm:loaded", 4),
            ("request:hit", 1)
        ])
    );
}

#[test]
fn stat_interval_defers_manifest_checks_until_it_elapses() {
    let directory = tempfile::tempdir().expect("tempdir");
    sample_pack().write(directory.path());
    let now = Arc::new(Mutex::new(Instant::now()));
    let clock = Arc::clone(&now);
    let settings = Settings {
        stat_interval: Duration::from_secs(2),
        ..Settings::default()
    };
    let store = Store::new(directory.path(), settings, None)
        .with_clock(Box::new(move || *clock.lock().expect("clock")));
    assert!(store.prepare("packcon", "죽어").is_ok());
    write_manifest(directory.path(), &sample_manifest().replace("죽어", "살아"));
    touch(directory.path());
    assert!(store.prepare("packcon", "죽어").is_ok());
    *now.lock().expect("clock") += Duration::from_secs(3);
    assert!(matches!(
        store.prepare("packcon", "죽어"),
        Err(Error::NotFound)
    ));
    assert!(store.prepare("packcon", "살아").is_ok());
}

#[test]
fn padded_pack_names_share_one_pack() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    let padded = store.prepare(" packcon ", "죽어").expect("padded");
    store.select(&padded, "room").expect("padded select");
    let plain = store.prepare("packcon", "죽어").expect("plain");
    store.select(&plain, "room").expect("plain select");
    let stats = store.stats();
    assert_eq!((stats.entries, stats.hits, stats.misses), (1, 1, 1));
}

#[test]
fn entry_limit_setting_caps_cached_images() {
    let directory = tempfile::tempdir().expect("tempdir");
    let settings = Settings {
        max_cache_entries: 2,
        ..Settings::default()
    };
    let store = sample_store(directory.path(), settings);
    assert_eq!(warm(&store), Ok(2));
    for query in ["죽어", "vb", "썰스"] {
        select(&store, "room", query).expect("select");
    }
    assert_eq!(store.stats().entries, 2);
}

fn select_repeatedly(store: &Store, room: &str) {
    for round in 0..200 {
        let _ = select(store, room, "");
        if round % 50 == 0 {
            let _ = store.catalog("packcon");
        }
    }
}

#[test]
fn concurrent_reloads_and_selections_never_resurrect_a_removed_pack() {
    let directory = tempfile::tempdir().expect("tempdir");
    let store = sample_store(directory.path(), Settings::default());
    std::thread::scope(|scope| {
        for worker in 0..8 {
            let store = &store;
            scope.spawn(move || select_repeatedly(store, &format!("room-{worker}")));
        }
        scope.spawn(|| {
            for _ in 0..20 {
                touch(directory.path());
                std::thread::yield_now();
            }
        });
    });
    fs::remove_file(directory.path().join("packcon/manifest.json")).expect("remove manifest");
    let gone = (
        matches!(store.catalog("packcon"), Err(Error::PackNotFound(_))),
        entries(&store),
        matches!(store.prepare("packcon", ""), Err(Error::PackNotFound(_))),
    );
    assert_eq!(gone, (true, 0, true));
}

#[test]
fn oversized_manifests_are_rejected_before_parsing() {
    let directory = tempfile::tempdir().expect("tempdir");
    sample_pack().write(directory.path());
    let padding = " ".repeat(usize::try_from(MAX_MANIFEST_BYTES).expect("limit fits"));
    write_manifest(directory.path(), &format!("{}{padding}", sample_manifest()));
    let store = Store::new(directory.path(), Settings::default(), None);
    assert!(matches!(
        store.catalog("packcon"),
        Err(Error::InvalidManifest(_))
    ));
}

#[test]
fn manifests_with_too_many_items_are_rejected() {
    let directory = tempfile::tempdir().expect("tempdir");
    let items: Vec<_> = (0..=4096)
        .map(|index| serde_json::json!({"key": format!("k{index}"), "category": "c", "file": "a.jpg"}))
        .collect();
    let manifest = serde_json::json!({"version": 1, "command": "팩콘", "categories": [{"name": "c"}], "items": items});
    Pack {
        manifest: Some(manifest.to_string().into_bytes()),
        files: std::iter::once(("a.jpg".to_owned(), jpeg(1))).collect(),
        links: std::collections::BTreeMap::new(),
    }
    .write(directory.path());
    let store = Store::new(directory.path(), Settings::default(), None);
    let Err(Error::InvalidManifest(reason)) = store.catalog("packcon") else {
        panic!("too many items must be rejected");
    };
    assert!(reason.contains("4096"), "{reason}");
}

#[test]
fn largest_accepted_manifest_compiles_and_answers_within_budget() {
    let directory = tempfile::tempdir().expect("tempdir");
    let categories: Vec<_> = (0..256)
        .map(|index| serde_json::json!({"name": format!("c{index}"), "aliases": [format!("a{index}")]}))
        .collect();
    let items: Vec<_> = (0..4096)
        .map(|index| {
            serde_json::json!({
                "key": format!("k{}", index % 1024),
                "category": format!("c{}", (index % 1024) % 256),
                "file": format!("images/{}.jpg", index % 512),
            })
        })
        .collect();
    let manifest = serde_json::json!({"version": 1, "command": "팩콘", "categories": categories, "items": items});
    let files = (0..512)
        .map(|index| (format!("images/{index}.jpg"), jpeg(1)))
        .collect();
    Pack {
        manifest: Some(manifest.to_string().into_bytes()),
        files,
        links: std::collections::BTreeMap::new(),
    }
    .write(directory.path());
    let store = Store::new(directory.path(), Settings::default(), None);
    let started = Instant::now();
    let summary = store.catalog("packcon").expect("largest manifest compiles");
    assert_eq!((summary.total_count, summary.key_count), (4096, 1024));
    let long_query = "가".repeat(100_000);
    assert_eq!(select(&store, "room", &long_query), Err(Error::NotFound));
    for round in 0..2000 {
        select(&store, "room", &format!("k{}", round % 1024)).expect("select");
    }
    assert!(
        started.elapsed() < Duration::from_secs(20),
        "{:?}",
        started.elapsed()
    );
}

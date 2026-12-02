use std::fs;

use super::{Catalog, LoadError};

const DOCUMENT: &str = r#"w:
  literal: |
    a
    b
  stripped: |-
    a
  folded: >
    a
    b
  escaped: "tab\there \u263A"
  single: 'it''s'
  'quoted key': v
  anchored: &anchor shared
  alias: *anchor
---
ignored: second document
"#;

fn catalog(yaml: &str) -> Catalog {
    Catalog::from_yaml(yaml).unwrap()
}

#[test]
fn get_substitutes_parameters_in_order() {
    let catalog = catalog("bot:\n  usage: \"Use {command} here {n} {command}\"\n");
    let got = catalog.get("bot.usage", &[("command", &"!ask"), ("n", &3)]);
    assert_eq!(got, "Use !ask here 3 !ask");
    let chained = catalog.get("bot.usage", &[("command", &"{n}"), ("n", &-1)]);
    assert_eq!(chained, "Use -1 here -1 -1");
    assert_eq!(
        catalog.get("bot.missing", &[("command", &"x")]),
        "bot.missing"
    );
    assert_eq!(catalog.get("bot", &[]), "bot");
}

#[test]
fn require_reports_the_first_missing_key() {
    let catalog = catalog("bot:\n  usage: ok\n  nested:\n    key: v\n");
    assert_eq!(catalog.require(&["bot.usage", "bot.nested.key"]), Ok(()));
    let error = catalog
        .require(&["bot.usage", "bot.nested", "bot.missing"])
        .unwrap_err();
    assert_eq!(
        error.to_string(),
        "missing message template key \"bot.nested\""
    );
    assert_eq!(Catalog::default().require(&[]), Ok(()));
}

#[test]
fn child_keys_are_sorted_and_only_for_tables() {
    let catalog = catalog("persona:\n  sosuke:\n    anchor: sosuke\n  miku:\n    anchor: miku\n");
    assert_eq!(catalog.child_keys("persona"), Some(vec!["miku", "sosuke"]));
    assert_eq!(catalog.child_keys("persona.sosuke.anchor"), None);
    assert_eq!(catalog.child_keys(" "), None);
    assert_eq!(catalog.lookup("persona.miku.anchor"), Some("miku"));
    assert_eq!(catalog.lookup("persona.miku"), None);
    assert_eq!(catalog.lookup(""), None);
}

#[test]
fn loads_catalogs_from_trimmed_paths() {
    let directory = tempfile::tempdir().unwrap();
    let path = directory.path().join("messages.yml");
    fs::write(&path, "bot:\n  usage: \"ok\"\n").unwrap();
    let catalog = Catalog::from_path(&format!("  {}  ", path.display())).unwrap();
    assert_eq!(catalog.lookup("bot.usage"), Some("ok"));
    assert_eq!(catalog.get("bot.missing", &[]), "bot.missing");
}

#[test]
fn yaml_errors_name_the_cleaned_path() {
    let directory = tempfile::tempdir().unwrap();
    let root = directory.path().display().to_string();
    fs::write(directory.path().join("broken.yml"), "bot: [").unwrap();
    let error = Catalog::from_path(&format!("{root}/./sub/../broken.yml")).unwrap_err();
    let prefix = format!(
        "load message templates from path {:?}: unmarshal yaml failed: ",
        format!("{root}/broken.yml")
    );
    assert!(error.to_string().starts_with(&prefix), "{error}");
}

#[test]
fn path_must_name_a_regular_file() {
    let directory = tempfile::tempdir().unwrap();
    let root = directory.path().display().to_string();
    assert!(matches!(
        Catalog::from_path(" . "),
        Err(LoadError::MissingPath)
    ));
    assert!(matches!(
        Catalog::from_path(""),
        Err(LoadError::MissingPath)
    ));
    let directory_error = Catalog::from_path(&root).unwrap_err();
    let want = format!("message template path {root:?} is not a regular file");
    assert_eq!(directory_error.to_string(), want);
    let absent = Catalog::from_path(&format!("{root}/absent.yml"));
    assert!(matches!(absent, Err(LoadError::Stat(_))));
}

#[test]
fn runtime_catalogs_load() {
    let root = concat!(env!("CARGO_MANIFEST_DIR"), "/../configs/");
    let cases = [
        ("messages.ko.yml", "bot.status.dashboard"),
        ("prompts.ko.yml", "image_generation.system"),
        ("personas.yml", "persona.default.anchor"),
    ];
    for (name, key) in cases {
        let catalog = Catalog::from_path(&format!("{root}{name}")).unwrap();
        assert!(
            catalog.lookup(key).is_some_and(|text| !text.is_empty()),
            "{name} {key}"
        );
    }
}

#[test]
fn block_scalars_quotes_anchors_and_documents_match_go_yaml() {
    let keys = [
        "w.literal",
        "w.stripped",
        "w.folded",
        "w.escaped",
        "w.single",
        "w.quoted key",
        "w.alias",
        "ignored",
    ];
    let want = [
        Some("a\nb\n"),
        Some("a"),
        Some("a b\n"),
        Some("tab\there \u{263a}"),
        Some("it's"),
        Some("v"),
        Some("shared"),
        None,
    ];
    for yaml in [
        DOCUMENT.to_owned(),
        format!("\u{feff}{}", DOCUMENT.replace('\n', "\r\n")),
    ] {
        let catalog = catalog(&yaml);
        assert_eq!(keys.map(|key| catalog.lookup(key)), want);
    }
}

#[test]
fn plain_scalars_resolve_like_go_yaml() {
    let catalog = catalog(concat!(
        "w:\n  text: hello\n  quoted: \"1\"\n  tagged: !!str 017\n  word: yes\n",
        "  number: 1_000\n  octal: 017\n  float: .5\n  boolean: True\n  date: 2024-01-02\n",
        "  nothing: ~\n  quoted_merge: \"<<\"\n  skipped: <<\n",
    ));
    for (key, want) in [
        ("text", "hello"),
        ("quoted", "1"),
        ("tagged", "017"),
        ("word", "yes"),
        ("quoted_merge", "<<"),
    ] {
        assert_eq!(catalog.lookup(&format!("w.{key}")), Some(want), "{key}");
    }
    for key in ["number", "octal", "float", "boolean", "date", "nothing"] {
        assert_eq!(catalog.lookup(&format!("w.{key}")), None, "{key}");
    }
    let keys = catalog.child_keys("w").unwrap();
    assert!(keys.contains(&"nothing") && !keys.contains(&"skipped"));
}

#[test]
fn tags_apply_across_lines_but_not_from_comments() {
    let catalog = catalog(
        "w:\n  k:\n    # note !!\n    hello\n  t: !!str\n    123\n  u: !!str # c\n    true\n",
    );
    let got = ["w.k", "w.t", "w.u"].map(|key| catalog.lookup(key));
    assert_eq!(got, [Some("hello"), Some("123"), Some("true")]);
}

#[test]
fn tag_like_text_in_earlier_scalars_does_not_tag_later_nodes() {
    let catalog = catalog(concat!(
        "base: &base\n  greet: hi\n",
        "quoted:\n  a: \"축하해요 !!\"\n  <<: *base\n",
        "plain:\n  a: hello !!wow\n  01: octal\n",
        "single:\n  a: '축하 !!'\n  ~: nil\n",
        "empty:\n  a: !!str\n  <<: {z: q}\n",
        "flow: {a: \"x !!\", <<: {m: n}}\n",
        "keys:\n  \"wow !!\": hello\n  yay !!: there\n  \"x #y\": !!str 5\n  \"k: !!\": v\n",
    ));
    let lookups = [
        "quoted.greet",
        "plain.1",
        "single.<nil>",
        "empty.z",
        "empty.a",
        "flow.m",
        "keys.wow !!",
        "keys.yay !!",
        "keys.x #y",
        "keys.k: !!",
    ]
    .map(|key| catalog.lookup(key));
    let want = [
        Some("hi"),
        Some("octal"),
        Some("nil"),
        Some("q"),
        Some(""),
        Some("n"),
        Some("hello"),
        Some("there"),
        Some("5"),
        Some("v"),
    ];
    assert_eq!(lookups, want);
    assert_eq!(catalog.child_keys("quoted"), Some(vec!["a", "greet"]));
}

#[test]
fn explicit_tags_beat_quoting_and_only_converting_tags_drop_text() {
    let catalog = catalog(concat!(
        "w:\n  time: !!timestamp \"2024-01-02\"\n",
        "  verbatim: !<tag:yaml.org,2002:timestamp> \"2024-01-02\"\n",
        "  str: !!str \"5\"\n  unknown: !!foo 007\n  quoted_unknown: !!foo \"x\"\n",
        "  uri: !<tag:example.com,2000:x> 007\n",
    ));
    let got = [
        "time",
        "verbatim",
        "str",
        "unknown",
        "quoted_unknown",
        "uri",
    ]
    .map(|key| catalog.lookup(&format!("w.{key}")));
    assert_eq!(
        got,
        [None, None, Some("5"), Some("007"), Some("x"), Some("007")]
    );
    let keys = Catalog::from_yaml(concat!(
        "foreign:\n  !!foo 5: x\n  <<: {01: o}\n",
        "string:\n  !!str 5: x\n  <<: {01: o}\n",
    ))
    .unwrap();
    assert_eq!(keys.child_keys("foreign"), Some(vec!["1", "5"]));
    assert_eq!(keys.child_keys("string"), Some(vec!["01", "5"]));
}

#[test]
fn non_string_keys_render_like_fmt_sprint() {
    let catalog = catalog(concat!(
        "w:\n  1: int\n  0x1F: hex\n  017: octal\n  1_000: underscored\n  1.50: float\n",
        "  1e6: exponent\n  0.00001: small\n  true: bool\n  ~: nil\n  2024-01-02: date\n",
        "  2024-01-02T03:04:05.5Z: utc\n  -.inf: negative\n  '007': quoted\n",
    ));
    let want = [
        "-Inf",
        "007",
        "1",
        "1.5",
        "1000",
        "15",
        "1e+06",
        "1e-05",
        "2024-01-02 00:00:00 +0000 UTC",
        "2024-01-02 03:04:05.5 +0000 UTC",
        "31",
        "<nil>",
        "true",
    ];
    assert_eq!(catalog.child_keys("w"), Some(want.to_vec()));
    assert_eq!(catalog.lookup("w.<nil>"), Some("nil"));
}

#[test]
fn merge_keys_follow_go_yaml_precedence() {
    let catalog = catalog(concat!(
        "base: &base\n  x: base-x\n  y: base-y\n",
        "other: &other\n  y: other-y\n  z: other-z\n",
        "explicit:\n  <<: *base\n  y: own\n",
        "ordered:\n  <<: [*other, *base]\n",
        "inline:\n  <<: {q: inline}\n  k: v\n",
    ));
    assert_eq!(catalog.lookup("explicit.x"), Some("base-x"));
    assert_eq!(catalog.lookup("explicit.y"), Some("own"));
    assert_eq!(catalog.lookup("ordered.y"), Some("other-y"));
    assert_eq!(catalog.lookup("ordered.x"), Some("base-x"));
    assert_eq!(catalog.child_keys("inline"), Some(vec!["k", "q"]));
}

#[test]
fn merged_keys_keep_raw_text_in_string_tables() {
    let catalog = catalog(concat!(
        "base: &base\n  01: octal\n  ~: dropped\n",
        "strings:\n  a: plain\n  <<: *base\n",
        "general:\n  5: five\n  <<: *base\n",
    ));
    assert_eq!(catalog.child_keys("strings"), Some(vec!["01", "a"]));
    assert_eq!(catalog.child_keys("general"), Some(vec!["1", "5", "<nil>"]));
}

#[test]
fn invalid_merges_and_duplicate_keys_fail() {
    for yaml in [
        "m:\n  <<: 5\n",
        "b: &b {x: 1}\nm:\n  <<: [*b, 5]\n",
        "m:\n  <<: ~\n",
        "a: 1\na: 2\n",
        "\"a\": 1\na: 2\n",
        "1: x\n\"1\": y\n",
        "b: &b {x: 1}\nm:\n  <<: *b\n  <<: *b\n",
        "bot: [",
    ] {
        assert!(Catalog::from_yaml(yaml).is_err(), "{yaml:?}");
    }
    assert_eq!(catalog("1: x\n01: y\n").lookup("1"), Some("y"));
}

#[test]
fn root_must_be_a_mapping() {
    for (yaml, kind) in [
        ("just text", "string"),
        ("- a\n- b\n", "[]interface {}"),
        ("42", "int"),
        ("true", "bool"),
    ] {
        let error = Catalog::from_yaml(yaml).unwrap_err();
        assert_eq!(
            error.to_string(),
            format!("unexpected yaml root type: {kind}")
        );
    }
    for yaml in ["", "~", "# comment\n", "<<\n"] {
        assert_eq!(catalog(yaml), Catalog::default(), "{yaml:?}");
    }
}

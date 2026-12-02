use std::borrow::Cow;
use std::collections::BTreeMap;

use super::{Encoding, ParseError, Url, unescape};

type QueryCase = (&'static str, &'static [(&'static [u8], &'static [u8])]);
type RequestCase = (&'static str, Result<&'static str, ParseError>);
type UnescapeCase = (&'static str, Encoding, Result<&'static [u8], ParseError>);
type Grouped = BTreeMap<Vec<u8>, Vec<Vec<u8>>>;

const ROUND_TRIPS: [(&str, &str); 53] = [
    ("http://www.google.com", "http://www.google.com"),
    ("http://www.google.com/", "http://www.google.com/"),
    (
        "http://www.google.com/file%20one%26two",
        "http://www.google.com/file%20one%26two",
    ),
    (
        "http://www.google.com/#file%20one%26two",
        "http://www.google.com/#file%20one%26two",
    ),
    (
        "ftp://webmaster@www.google.com/",
        "ftp://webmaster@www.google.com/",
    ),
    (
        "ftp://john%20doe@www.google.com/",
        "ftp://john%20doe@www.google.com/",
    ),
    ("http://www.google.com/?", "http://www.google.com/?"),
    (
        "http://www.google.com/?foo=bar?",
        "http://www.google.com/?foo=bar?",
    ),
    (
        "http://www.google.com/?q=go+language",
        "http://www.google.com/?q=go+language",
    ),
    (
        "http://www.google.com/a%20b?q=c+d",
        "http://www.google.com/a%20b?q=c+d",
    ),
    (
        "http:www.google.com/?q=go+language",
        "http:www.google.com/?q=go+language",
    ),
    (
        "mailto:/webmaster@golang.org",
        "mailto:/webmaster@golang.org",
    ),
    ("mailto:webmaster@golang.org", "mailto:webmaster@golang.org"),
    ("/foo?query=http://bad", "/foo?query=http://bad"),
    ("//foo", "//foo"),
    ("//user@foo/path?a=b", "//user@foo/path?a=b"),
    ("///threeslashes", "///threeslashes"),
    (
        "http://user:password@google.com",
        "http://user:password@google.com",
    ),
    (
        "http://j@ne:password@google.com",
        "http://j%40ne:password@google.com",
    ),
    (
        "http://www.google.com/?q=go+language#foo%26bar",
        "http://www.google.com/?q=go+language#foo%26bar",
    ),
    ("file:///home/adg/rabbits", "file:///home/adg/rabbits"),
    ("MaIlTo:webmaster@golang.org", "mailto:webmaster@golang.org"),
    ("a/b/c", "a/b/c"),
    (
        "http://%3Fam:password@google.com",
        "http://%3Fam:password@google.com",
    ),
    ("http://192.168.0.1:8080/", "http://192.168.0.1:8080/"),
    (
        "http://[fe80::1%25en0]:8080/",
        "http://[fe80::1%25en0]:8080/",
    ),
    (
        "http://[fe80::1%25%65%6e%301-._~]/",
        "http://[fe80::1%25en01-._~]/",
    ),
    (
        "http://rest.rsc.io/foo%2fbar/baz%2Fquux?alt=media",
        "http://rest.rsc.io/foo%2fbar/baz%2Fquux?alt=media",
    ),
    ("mysql://a,b,c/bar", "mysql://a,b,c/bar"),
    (
        "scheme://!$&'()*+,;=hello!:1/path",
        "scheme://!$&'()*+,;=hello!:1/path",
    ),
    (
        "http://host/!$&'()*+,;=:@[hello]",
        "http://host/!$&'()*+,;=:@[hello]",
    ),
    (
        "http://example.com/oid/[order_id]",
        "http://example.com/oid/[order_id]",
    ),
    (
        "http://[::ffff:192.168.0.1]:8080/foo",
        "http://[::ffff:192.168.0.1]:8080/foo",
    ),
    (
        ".//not.a.user@%66%6f%6f.com/just/a/path/also",
        ".//not.a.user@%66%6f%6f.com/just/a/path/also",
    ),
    ("*", "*"),
    ("%2A", "*"),
    (
        "https://EXAMPLE.com/%7Euser/ä?q=한국어#frag ment",
        "https://EXAMPLE.com/~user/%C3%A4?q=한국어#frag%20ment",
    ),
    ("https://x.test/a b", "https://x.test/a%20b"),
    ("https:/no-host", "https:/no-host"),
    ("https:////double", "https:////double"),
    ("this:that", "this:that"),
    ("./this:that", "./this:that"),
    ("https://:443/", "https://:443/"),
    ("https://user:@host/", "https://user:@host/"),
    (
        "https://dn.kakao.com/%E2%84%AA#t=%41'x!",
        "https://dn.kakao.com/%E2%84%AA#t=%41'x!",
    ),
    ("redis://a:1:2/", "redis://a:1:2/"),
    ("https://example.com:/", "https://example.com:/"),
    (
        "https://[2606:4700:4700::1111]/dns",
        "https://[2606:4700:4700::1111]/dns",
    ),
    ("https://[::1]:65536/", "https://[::1]:65536/"),
    ("https://xn--zz.kakao.com/", "https://xn--zz.kakao.com/"),
    ("https://user:a@b@x.test/", "https://user:a%40b@x.test/"),
    ("https://user:a:b@x.test/", "https://user:a%3Ab@x.test/"),
    ("https://user:a%3Fb@x.test/", "https://user:a%3Fb@x.test/"),
];

struct Components {
    raw: &'static str,
    scheme: &'static str,
    has_user: bool,
    host: &'static [u8],
    hostname: &'static [u8],
    port: &'static [u8],
    path: &'static [u8],
}

const COMPONENTS: [Components; 16] = [
    Components {
        raw: "http://[fe80::1%25en0]:8080/",
        scheme: "http",
        has_user: false,
        host: b"[fe80::1%en0]:8080",
        hostname: b"fe80::1%en0",
        port: b"8080",
        path: b"/",
    },
    Components {
        raw: "http://j@ne:password@google.com",
        scheme: "http",
        has_user: true,
        host: b"google.com",
        hostname: b"google.com",
        port: b"",
        path: b"",
    },
    Components {
        raw: "https://:443/",
        scheme: "https",
        has_user: false,
        host: b":443",
        hostname: b"",
        port: b"443",
        path: b"/",
    },
    Components {
        raw: "https://example.com:/",
        scheme: "https",
        has_user: false,
        host: b"example.com:",
        hostname: b"example.com",
        port: b"",
        path: b"/",
    },
    Components {
        raw: "mailto:/webmaster@golang.org",
        scheme: "mailto",
        has_user: false,
        host: b"",
        hostname: b"",
        port: b"",
        path: b"/webmaster@golang.org",
    },
    Components {
        raw: "mailto:webmaster@golang.org",
        scheme: "mailto",
        has_user: false,
        host: b"",
        hostname: b"",
        port: b"",
        path: b"",
    },
    Components {
        raw: "http://www.google.com/file%20one%26two",
        scheme: "http",
        has_user: false,
        host: b"www.google.com",
        hostname: b"www.google.com",
        port: b"",
        path: b"/file one&two",
    },
    Components {
        raw: "redis://a:1:2/",
        scheme: "redis",
        has_user: false,
        host: b"a:1:2",
        hostname: b"a:1",
        port: b"2",
        path: b"/",
    },
    Components {
        raw: "https://[::1]:65536/",
        scheme: "https",
        has_user: false,
        host: b"[::1]:65536",
        hostname: b"::1",
        port: b"65536",
        path: b"/",
    },
    Components {
        raw: "*",
        scheme: "",
        has_user: false,
        host: b"",
        hostname: b"",
        port: b"",
        path: b"*",
    },
    Components {
        raw: "%2A",
        scheme: "",
        has_user: false,
        host: b"",
        hostname: b"",
        port: b"",
        path: b"*",
    },
    Components {
        raw: "https://dn.kakao.com/%E2%84%AA#t=%41'x!",
        scheme: "https",
        has_user: false,
        host: b"dn.kakao.com",
        hostname: b"dn.kakao.com",
        port: b"",
        path: b"/\xe2\x84\xaa",
    },
    Components {
        raw: "http://[fe80::1%25%65%6e%301-._~]/",
        scheme: "http",
        has_user: false,
        host: b"[fe80::1%en01-._~]",
        hostname: b"fe80::1%en01-._~",
        port: b"",
        path: b"/",
    },
    Components {
        raw: ".//not.a.user@%66%6f%6f.com/just/a/path/also",
        scheme: "",
        has_user: false,
        host: b"",
        hostname: b"",
        port: b"",
        path: b".//not.a.user@foo.com/just/a/path/also",
    },
    Components {
        raw: "//user@foo/path?a=b",
        scheme: "",
        has_user: true,
        host: b"foo",
        hostname: b"foo",
        port: b"",
        path: b"/path",
    },
    Components {
        raw: "https://xn--zz.kakao.com/",
        scheme: "https",
        has_user: false,
        host: b"xn--zz.kakao.com",
        hostname: b"xn--zz.kakao.com",
        port: b"",
        path: b"/",
    },
];

const REJECTIONS: [(&str, ParseError); 22] = [
    (":foo", ParseError::MissingScheme),
    ("cache_object:foo/bar", ParseError::ColonInFirstSegment),
    ("http://x/\u{7f}", ParseError::ControlCharacter),
    ("http://x/\n", ParseError::ControlCharacter),
    ("http://[::1", ParseError::MissingClosingBracket),
    ("http://[::1]a/", ParseError::InvalidPort),
    ("http://a[::1]/", ParseError::InvalidIpLiteral),
    ("http://[1.2.3.4]/", ParseError::InvalidIpLiteral),
    ("http://[fe80::1%en0]/", ParseError::InvalidEscape),
    ("http://[fe80::1%25]/", ParseError::InvalidIpAddress),
    ("http://[fe80::1%25%0a]/", ParseError::InvalidEscape),
    ("http://[zz]/", ParseError::InvalidIpAddress),
    ("http://%41.com/", ParseError::InvalidEscape),
    ("http://a b.com/", ParseError::InvalidHostCharacter),
    ("http://us er@x/", ParseError::InvalidUserinfo),
    ("http://example.com:80:90/", ParseError::InvalidPort),
    ("http://example.com:http/", ParseError::InvalidPort),
    ("http://x/%2", ParseError::InvalidEscape),
    ("http://x/%zz", ParseError::InvalidEscape),
    ("http://x/#%zz", ParseError::InvalidEscape),
    ("http://u%zz@x/", ParseError::InvalidEscape),
    (
        "https://youtube.com:[80/watch",
        ParseError::InvalidIpLiteral,
    ),
];

const REQUEST_URIS: [RequestCase; 9] = [
    ("", Err(ParseError::EmptyRequestUri)),
    ("*", Ok("*")),
    ("foo.html", Err(ParseError::RelativeRequestUri)),
    ("//not.a.host/path", Ok("//not.a.host/path")),
    ("https://x.test/p#frag?q", Ok("https://x.test/p%23frag?q")),
    ("https://x.test#frag", Err(ParseError::InvalidHostCharacter)),
    ("/a?b#c", Ok("/a?b#c")),
    ("https://u@x.test/", Ok("https://u@x.test/")),
    ("mailto:x@y", Ok("mailto:x@y")),
];

const QUERIES: [QueryCase; 5] = [
    (
        "https://x/?a=1&b=2&a=3",
        &[(b"a", b"1"), (b"a", b"3"), (b"b", b"2")],
    ),
    ("https://x/?a;b=1&c=2", &[(b"c", b"2")]),
    ("https://x/?a=%zz&b=2&%zz=c", &[(b"b", b"2")]),
    (
        "https://x/?q=go+language&q=%2B&&=v&k",
        &[
            (b"", b"v"),
            (b"k", b""),
            (b"q", b"go language"),
            (b"q", b"+"),
        ],
    ),
    ("https://x/?v=%4A-uS", &[(b"v", b"J-uS")]),
];

const UNESCAPES: [UnescapeCase; 12] = [
    ("a%41+b", Encoding::QueryComponent, Ok(b"aA b")),
    ("a%41+b", Encoding::Path, Ok(b"aA+b")),
    ("%c3%a4%25", Encoding::Host, Ok(b"\xc3\xa4%")),
    ("%41", Encoding::Host, Err(ParseError::InvalidEscape)),
    ("a/b", Encoding::Host, Err(ParseError::InvalidHostCharacter)),
    ("%25en%20%41", Encoding::Zone, Ok(b"%en A")),
    ("%0a", Encoding::Zone, Err(ParseError::InvalidEscape)),
    ("%c3", Encoding::Zone, Err(ParseError::InvalidEscape)),
    ("%", Encoding::Fragment, Err(ParseError::InvalidEscape)),
    ("%2", Encoding::Fragment, Err(ParseError::InvalidEscape)),
    ("%zz", Encoding::Fragment, Err(ParseError::InvalidEscape)),
    ("a%g0", Encoding::Fragment, Err(ParseError::InvalidEscape)),
];

#[test]
fn parsed_urls_reserialize_like_go() {
    for (raw, want) in ROUND_TRIPS {
        assert_eq!(
            Url::parse(raw).map(|url| url.to_string()),
            Ok(want.to_owned()),
            "{raw}"
        );
    }
}

#[test]
fn components_match_go() {
    for want in COMPONENTS {
        let url = Url::parse(want.raw).expect(want.raw);
        assert_eq!(
            (
                url.scheme(),
                url.user().is_some(),
                url.host(),
                url.hostname(),
                url.port(),
                url.path()
            ),
            (
                want.scheme,
                want.has_user,
                want.host,
                want.hostname,
                want.port,
                want.path
            ),
            "{}",
            want.raw
        );
    }
}

#[test]
fn malformed_references_fail_with_the_go_error_class() {
    for (raw, want) in REJECTIONS {
        assert_eq!(
            Url::parse(raw).map(|url| url.to_string()),
            Err(want),
            "{raw:?}"
        );
    }
}

#[test]
fn request_uris_keep_fragments_and_reject_relative_paths() {
    for (raw, want) in REQUEST_URIS {
        assert_eq!(
            Url::parse_request_uri(raw).map(|url| url.to_string()),
            want.map(str::to_owned),
            "{raw:?}"
        );
    }
}

#[test]
fn query_pairs_group_like_go_values() {
    for (raw, want) in QUERIES {
        let mut got = Grouped::new();
        for (name, value) in Url::parse(raw).expect(raw).query_pairs() {
            got.entry(name.into_owned())
                .or_default()
                .push(value.into_owned());
        }
        let mut expected = Grouped::new();
        for (name, value) in want {
            expected
                .entry(name.to_vec())
                .or_default()
                .push(value.to_vec());
        }
        assert_eq!(got, expected, "{raw}");
    }
}

#[test]
fn oversized_queries_yield_no_pairs() {
    for (separators, want) in [(9_999, 1), (10_000, 0)] {
        let raw = format!("https://x/?v=1{}", "&".repeat(separators));
        let url = Url::parse(&raw).expect("parses");
        assert_eq!(url.query_pairs().count(), want, "{separators}");
    }
}

#[test]
fn unescaping_follows_the_encoding_rules() {
    for (text, encoding, want) in UNESCAPES {
        assert_eq!(
            unescape(text, encoding).map(Cow::into_owned),
            want.map(<[u8]>::to_vec),
            "{text} {encoding:?}"
        );
    }
}

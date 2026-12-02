use http::HeaderMap;
use http::header::{AUTHORIZATION, HeaderValue};

use super::super::auth::BearerToken;

fn admits(token: &str, authorization: Option<&str>) -> bool {
    let mut headers = HeaderMap::new();
    if let Some(value) = authorization {
        headers.insert(
            AUTHORIZATION,
            HeaderValue::from_str(value).expect("header value"),
        );
    }
    BearerToken::new(token).admits(&headers)
}

#[test]
fn unconfigured_token_fails_closed() {
    let long = format!("Bearer {}", "a".repeat(32));
    for token in ["", "   "] {
        for candidate in [
            None,
            Some(""),
            Some("Bearer "),
            Some("Bearer x"),
            Some(long.as_str()),
        ] {
            assert!(
                !admits(token, candidate),
                "{token:?} admitted {candidate:?}"
            );
        }
    }
}

#[test]
fn bearer_scheme_is_case_insensitive_and_candidate_is_exact() {
    for candidate in [
        "Bearer secret-token",
        "bearer secret-token",
        "BEARER secret-token",
    ] {
        assert!(admits("secret-token", Some(candidate)), "{candidate}");
    }
    for candidate in [
        "Bearer  secret-token",
        "Bearer secret-token ",
        "Basic secret-token",
        "Bearersecret-token",
        "Bearer secret-tokem",
        "secret-token",
    ] {
        assert!(!admits("secret-token", Some(candidate)), "{candidate}");
    }
}

#[test]
fn configured_token_is_compared_untrimmed() {
    assert!(admits(" padded ", Some("Bearer  padded ")));
    assert!(!admits(" padded ", Some("Bearer padded")));
}

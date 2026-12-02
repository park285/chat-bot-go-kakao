use base64ct::{Base64UrlUnpadded, Encoding};
use serde_json::Value;

use super::{ACCESS, ACCOUNT, OK_CHUNK, Setup, ask, events, token_reply, vertex};
use crate::claude::exchange::tests::support::{Reply, Stub, deadline};
use crate::platform::analytics::Outcome;
use crate::vertexai::{CredentialsError, RsaSigner, ServiceAccount};

async fn complete_twice(expires_in: u64) -> (Stub, Stub) {
    let token = Stub::start(vec![token_reply(expires_in)]).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let setup = Setup {
        base: &stub.url,
        token_url: &token.url,
        attempts: 1,
        hedge: None,
    };
    let (client, _) = vertex(&setup, "");
    for _ in 0..2 {
        client
            .complete(&ask("q"), deadline(), None)
            .await
            .expect("complete");
    }
    (token, stub)
}

#[tokio::test]
async fn tokens_are_cached_until_the_refresh_margin() {
    let (token, stub) = complete_twice(3599).await;
    assert_eq!(token.captured().len(), 1);
    let expected = format!("Bearer {ACCESS}");
    for request in stub.captured() {
        assert_eq!(request.header("authorization"), Some(expected.as_str()));
    }
}

#[tokio::test]
async fn short_lived_tokens_are_fetched_again() {
    let (token, _) = complete_twice(100).await;
    assert_eq!(token.captured().len(), 2);
}

#[tokio::test]
async fn token_endpoint_failures_are_retried_with_the_attempt() {
    let token = Stub::start(vec![Reply::json(503, "{}"), token_reply(3599)]).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let setup = Setup {
        base: &stub.url,
        token_url: &token.url,
        attempts: 2,
        hedge: None,
    };
    let (client, recorded) = vertex(&setup, "");
    client
        .complete(&ask("q"), deadline(), None)
        .await
        .expect("complete");
    assert_eq!(token.captured().len(), 2);
    assert_eq!(stub.captured().len(), 1);
    assert_eq!(recorded.outcomes(), [Outcome::Failed, Outcome::Succeeded]);
}

fn decoded(segment: &str) -> Value {
    serde_json::from_slice(&Base64UrlUnpadded::decode_vec(segment).expect("base64url"))
        .expect("json")
}

#[tokio::test]
async fn the_assertion_is_a_signed_service_account_jwt() {
    let (token, _) = complete_twice(3599).await;
    let request = token.captured().remove(0);
    assert_eq!(
        request.header("content-type"),
        Some("application/x-www-form-urlencoded")
    );
    let body = String::from_utf8(request.body).expect("form body");
    let assertion = body
        .strip_prefix("assertion=")
        .and_then(|rest| {
            rest.strip_suffix("&grant_type=urn%3Aietf%3Aparams%3Aoauth%3Agrant-type%3Ajwt-bearer")
        })
        .expect("form fields");
    let segments: Vec<&str> = assertion.split('.').collect();
    let [header, claims, signature] = segments[..] else {
        panic!("three segments: {assertion}");
    };
    assert_eq!(
        String::from_utf8(Base64UrlUnpadded::decode_vec(header).expect("header")).expect("utf-8"),
        r#"{"alg":"RS256","typ":"JWT","kid":"key-1"}"#
    );
    let claims = decoded(claims);
    assert_eq!(claims.as_object().map(serde_json::Map::len), Some(5));
    assert_eq!(claims["iss"], ACCOUNT);
    assert_eq!(
        claims["scope"],
        "https://www.googleapis.com/auth/cloud-platform"
    );
    assert_eq!(claims["aud"], format!("{}/token", token.url));
    assert_eq!(
        claims["exp"]
            .as_u64()
            .zip(claims["iat"].as_u64())
            .map(|(exp, iat)| exp - iat),
        Some(3600)
    );
    assert_eq!(signature, Base64UrlUnpadded::encode_string(b"signed"));
}

#[test]
fn credentials_must_name_a_service_account_with_a_usable_key() {
    let failure = |raw: &str| ServiceAccount::from_json(raw.as_bytes()).err();
    assert_eq!(failure("nope"), Some(CredentialsError::Json));
    assert_eq!(
        failure(r#"{"type":"authorized_user"}"#),
        Some(CredentialsError::Type)
    );
    assert_eq!(
        failure(r#"{"type":"service_account"}"#),
        Some(CredentialsError::Email)
    );
    assert_eq!(
        failure(
            r#"{"type":"service_account","client_email":"a@b.example","private_key":"-----BEGIN CERTIFICATE-----\nAAAA\n-----END CERTIFICATE-----\n"}"#
        ),
        Some(CredentialsError::PrivateKey)
    );
    assert!(RsaSigner::from_pem("not pem").is_err());
}

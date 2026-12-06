use std::error::Error;
use std::sync::Arc;
use std::time::Duration;

use aws_lc_rs::encoding::{AsDer, Pkcs8V1Der};
use aws_lc_rs::rsa::KeySize;
use aws_lc_rs::signature::{
    KeyPair as _, RSA_PKCS1_2048_8192_SHA256, RsaKeyPair, UnparsedPublicKey,
};
use base64ct::{Base64, Base64UrlUnpadded, Encoding};
use serde_json::Value;
use tokio::time::Instant;

use super::{
    ACCESS, ACCOUNT, OK_CHUNK, Setup, account, ask, events, token_reply, vertex,
    vertex_with_policy, vertex_with_tokens,
};
use crate::ai::exchange::tests::support::{Reply, Stub, deadline, impatient, policy};
use crate::ai::{provider_status, provider_transport};
use crate::platform::analytics::Outcome;
use crate::platform::errorchain::Chain;
use crate::vertexai::{
    CompleteFailure, Credentials, CredentialsError, ProviderError, RsaSigner, ServiceAccount,
    Signer, Tokens,
};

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
async fn expired_tokens_are_fetched_before_the_attempt() {
    let (token, _) = complete_twice(5).await;
    assert_eq!(token.captured().len(), 2);
}

async fn complete_thrice_with(token_replies: Vec<Reply>) -> (Stub, Stub) {
    let token = Stub::start(token_replies).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let setup = Setup {
        base: &stub.url,
        token_url: &token.url,
        attempts: 1,
        hedge: None,
    };
    let (client, _) = vertex_with_policy(&setup, "", impatient(1));
    for _ in 0..3 {
        client
            .complete(&ask("q"), deadline(), None)
            .await
            .expect("complete");
    }
    (token, stub)
}

#[tokio::test]
async fn stale_tokens_are_served_while_a_refresh_hangs() {
    let (token, stub) = complete_thrice_with(vec![token_reply(100), Reply::Hang]).await;
    assert_eq!(stub.captured().len(), 3);
    for _ in 0..200 {
        if token.captured().len() >= 2 {
            break;
        }
        tokio::time::sleep(Duration::from_millis(10)).await;
    }
    assert_eq!(token.captured().len(), 2);
}

#[tokio::test]
async fn a_failed_refresh_keeps_the_valid_token() {
    let (_, stub) = complete_thrice_with(vec![token_reply(100), Reply::json(503, "{}")]).await;
    let expected = format!("Bearer {ACCESS}");
    let sent: Vec<_> = stub
        .captured()
        .iter()
        .map(|request| request.header("authorization").map(str::to_owned))
        .collect();
    assert_eq!(sent, vec![Some(expected); 3]);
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

#[test]
fn rsa_signer_makes_rs256_signatures_the_public_key_verifies() {
    let key = RsaKeyPair::generate(KeySize::Rsa2048).expect("rsa key");
    let pkcs8: Pkcs8V1Der<'_> = key.as_der().expect("pkcs8");
    let label = "PRIVATE KEY";
    let pem = format!(
        "-----BEGIN {label}-----\n{}\n-----END {label}-----\n",
        Base64::encode_string(pkcs8.as_ref())
    );
    let signature = RsaSigner::from_pem(&pem)
        .expect("signer")
        .sign(b"header.claims")
        .expect("signature");
    assert_eq!(signature.len(), 256);
    UnparsedPublicKey::new(&RSA_PKCS1_2048_8192_SHA256, key.public_key().as_ref())
        .verify(b"header.claims", &signature)
        .expect("RS256 signature");
}

#[tokio::test]
async fn huge_token_lifetimes_are_capped_instead_of_overflowing() {
    let (token, _) = complete_twice(9_223_372_036_854_775_807).await;
    assert_eq!(token.captured().len(), 1);
}

#[tokio::test]
async fn concurrent_attempts_share_one_token_fetch() {
    let token = Stub::start(vec![token_reply(3599)]).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let setup = Setup {
        base: &stub.url,
        token_url: &token.url,
        attempts: 1,
        hedge: None,
    };
    let (client, _) = vertex(&setup, "");
    let request = ask("q");
    let results = <[_; 3]>::from(tokio::join!(
        client.complete(&request, deadline(), None),
        client.complete(&request, deadline(), None),
        client.complete(&request, deadline(), None),
    ));
    for result in results {
        assert_eq!(result.expect("complete").text, "ok");
    }
    assert_eq!(token.captured().len(), 1);
    assert_eq!(stub.captured().len(), 3);
}

#[tokio::test]
async fn a_hanging_token_fetch_times_out_on_its_own_and_leaves_the_cache_usable() {
    let token = Stub::start(vec![Reply::Hang, token_reply(3599)]).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let tokens = Tokens::new(account(&token.url)).with_fetch_timeout(Duration::from_millis(200));
    let (client, recorded) = vertex_with_tokens(&stub.url, "", policy(2, None), Arc::new(tokens));
    let started = Instant::now();
    for _ in 0..2 {
        client
            .complete(&ask("q"), deadline(), None)
            .await
            .expect("complete");
    }
    assert!(started.elapsed() < policy(2, None).header_timeout);
    assert_eq!(token.captured().len(), 2);
    assert_eq!(stub.captured().len(), 2);
    assert_eq!(
        recorded.outcomes(),
        [Outcome::Failed, Outcome::Succeeded, Outcome::Succeeded]
    );
}

#[tokio::test]
async fn token_endpoint_statuses_are_not_reported_as_model_statuses() {
    for (status, retried) in [(503, true), (401, false)] {
        let token = Stub::start(vec![Reply::json(status, "{}")]).await;
        let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
        let setup = Setup {
            base: &stub.url,
            token_url: &token.url,
            attempts: 1,
            hedge: None,
        };
        let (client, _) = vertex(&setup, "");
        let error = client
            .complete(&ask("q"), deadline(), None)
            .await
            .expect_err("token failure");
        let error: &(dyn Error + 'static) = &error;
        assert!(provider_status(error).is_none(), "{status}");
        assert_eq!(provider_transport(error).is_some(), retried, "{status}");
        assert!(stub.captured().is_empty());
    }
}

#[tokio::test]
async fn unusable_token_responses_fail_without_echoing_the_body() {
    let oversized = format!(r#"{{"access_token":"{}"}}"#, "a".repeat(70_000));
    for (reply, shown) in [
        (
            Reply::json(200, "not json"),
            "decode vertex ai access token",
        ),
        (
            Reply::json(200, r#"{"access_token":"","expires_in":3599}"#),
            "vertex ai access token is missing",
        ),
        (
            Reply::json(200, &oversized),
            "read vertex ai access token: response body exceeds limit",
        ),
        (
            Reply::json(
                401,
                r#"{"error":"invalid_grant","error_description":"private detail"}"#,
            ),
            "vertex ai token status 401",
        ),
    ] {
        let token = Stub::start(vec![reply]).await;
        let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
        let setup = Setup {
            base: &stub.url,
            token_url: &token.url,
            attempts: 1,
            hedge: None,
        };
        let (client, _) = vertex(&setup, "");
        let error = client
            .complete(&ask("q"), deadline(), None)
            .await
            .expect_err("token failure");
        assert!(
            matches!(
                error.failure,
                CompleteFailure::Stream(ProviderError::Token(_))
            ),
            "{error:?}"
        );
        assert_eq!(
            Chain(&error).to_string(),
            format!(
                "consume vertex ai stream: stream vertex ai content: vertex ai provider request failed: {shown}"
            )
        );
        assert_eq!(stub.captured().len(), 0);
    }
}

#[tokio::test]
async fn authorized_users_refresh_their_token_and_name_the_quota_project() {
    let token = Stub::start(vec![token_reply(3599)]).await;
    let stub = Stub::start(vec![events(&[OK_CHUNK])]).await;
    let raw = format!(
        r#"{{"type":"authorized_user","client_id":"id+1","client_secret":"s&2","refresh_token":"r=3","token_uri":"{}/token","quota_project_id":"quota-1"}}"#,
        token.url
    );
    let credentials = Credentials::from_json(raw.as_bytes()).expect("authorized user");
    let tokens = Arc::new(Tokens::new(credentials));
    let (client, _) = vertex_with_tokens(&stub.url, "", policy(1, None), tokens);
    client
        .complete(&ask("q"), deadline(), None)
        .await
        .expect("complete");
    let grants = token.captured();
    assert_eq!(grants.len(), 1);
    assert_eq!(
        String::from_utf8_lossy(&grants[0].body),
        "grant_type=refresh_token&client_id=id%2B1&client_secret=s%262&refresh_token=r%3D3"
    );
    let calls = stub.captured();
    let expected = format!("Bearer {ACCESS}");
    assert_eq!(calls[0].header("authorization"), Some(expected.as_str()));
    assert_eq!(calls[0].header("x-goog-user-project"), Some("quota-1"));
}

#[test]
fn authorized_users_need_a_client_and_a_refresh_token() {
    let failure = |raw: &str| Credentials::from_json(raw.as_bytes()).err();
    assert_eq!(
        failure(r#"{"type":"authorized_user","client_id":"a","client_secret":"b"}"#),
        Some(CredentialsError::RefreshToken)
    );
    assert_eq!(
        failure(r#"{"type":"external_account"}"#),
        Some(CredentialsError::Type)
    );
}

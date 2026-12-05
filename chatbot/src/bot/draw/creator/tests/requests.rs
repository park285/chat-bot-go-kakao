use std::collections::BTreeMap;

use serde::Deserialize;
use serde_json::{Value, json};

use crate::bot::draw::tests::support::{BRIEF, edit_reply, fixture, grounding_reply, image_reply};
use crate::bot::types::ImageDownloadResult;
use crate::openaicompat::tests::support::{Captured, deadline};

const CREATOR: &str = include_str!("../../testdata/creator.json");

#[derive(Deserialize)]
struct Golden {
    previous: Previous,
    generate_prompt: String,
}

#[derive(Deserialize)]
struct Previous {
    grounding: Value,
    generate: Value,
    edit: Value,
}

fn golden() -> Golden {
    serde_json::from_str(CREATOR).expect("creator golden")
}

fn multipart(captured: &Captured) -> Value {
    let content_type = captured.header("content-type").expect("content type");
    let boundary = content_type.split_once("boundary=").expect("boundary").1;
    let body = String::from_utf8_lossy(&captured.body).into_owned();
    let mut fields = BTreeMap::new();
    for part in body.split(&format!("--{boundary}")) {
        let Some((head, value)) = part.split_once("\r\n\r\n") else {
            continue;
        };
        let value = value.strip_suffix("\r\n").unwrap_or(value);
        let attribute = |name: &str| {
            head.split(&format!("{name}=\""))
                .nth(1)
                .and_then(|rest| rest.split('"').next())
                .map(str::to_owned)
        };
        let name = attribute("name").expect("part name");
        let field = match attribute("filename") {
            Some(filename) => {
                let kind = head
                    .lines()
                    .find_map(|line| line.strip_prefix("Content-Type: "))
                    .unwrap_or_default();
                json!({"filename": filename, "content_type": kind, "bytes": value})
            }
            None => json!([value]),
        };
        fields.insert(name, field);
    }
    json!(fields)
}

#[tokio::test]
async fn generation_requests_match_the_shared_contract() {
    let (server, creator) = fixture(1, vec![grounding_reply(1, BRIEF), image_reply()]).await;
    let grounded = creator
        .ground("  보라색 고양이  ", deadline())
        .await
        .expect("grounded");
    let image = creator
        .generate(&grounded, "  System rules.  ", deadline())
        .await
        .expect("image");
    assert_eq!(image.image.data, &b"hello"[..]);
    let golden = golden();
    let requests = server.requests();
    assert_eq!(requests.len(), 2);
    assert_eq!(requests[0].json(), golden.previous.grounding);
    let mut expected = golden.previous.generate;
    expected["input"][0]["content"][0]["text"] = Value::String(golden.generate_prompt);
    assert_eq!(requests[1].json(), expected);
}

#[tokio::test]
async fn edit_requests_match_the_shared_contract() {
    let (server, creator) = fixture(1, vec![edit_reply()]).await;
    let base = ImageDownloadResult {
        data: b"PNGDATA".to_vec().into(),
        mime_type: "image/png".to_owned(),
    };
    let image = creator
        .edit("  모자 추가  ", base, deadline())
        .await
        .expect("edited");
    assert_eq!(image.image.data, &b"hello"[..]);
    let requests = server.requests();
    assert_eq!(requests.len(), 1);
    assert!(requests[0].request_line().contains("/v1/images/edits"));
    assert_eq!(multipart(&requests[0]), golden().previous.edit);
}

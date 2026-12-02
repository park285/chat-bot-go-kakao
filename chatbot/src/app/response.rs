use std::fmt::Write as _;

use http::header::{CONTENT_TYPE, HeaderValue, LOCATION, WWW_AUTHENTICATE, X_CONTENT_TYPE_OPTIONS};
use http::{Method, Response, StatusCode};
use tokio_util::bytes::Bytes;

const JSON: &str = "application/json";
const PLAIN: &str = "text/plain; charset=utf-8";
const HTML: &str = "text/html; charset=utf-8";
pub(super) const PROMETHEUS: &str = "text/plain; version=0.0.4; charset=utf-8";

pub(super) fn typed(
    status: StatusCode,
    content_type: &'static str,
    body: Bytes,
) -> Response<Bytes> {
    let mut response = status_only(status);
    *response.body_mut() = body;
    response
        .headers_mut()
        .insert(CONTENT_TYPE, HeaderValue::from_static(content_type));
    response
}

pub(super) fn json(status: StatusCode, body: impl Into<Bytes>) -> Response<Bytes> {
    typed(status, JSON, body.into())
}

pub(super) fn status_only(status: StatusCode) -> Response<Bytes> {
    let mut response = Response::new(Bytes::new());
    *response.status_mut() = status;
    response
}

pub(super) fn plain_error(status: StatusCode, text: &str) -> Response<Bytes> {
    let mut response = typed(status, PLAIN, Bytes::from(format!("{text}\n")));
    response
        .headers_mut()
        .insert(X_CONTENT_TYPE_OPTIONS, HeaderValue::from_static("nosniff"));
    response
}

pub(super) fn not_found() -> Response<Bytes> {
    plain_error(StatusCode::NOT_FOUND, "404 page not found")
}

pub(super) fn redirect(method: &Method, location: &str) -> Response<Bytes> {
    let Ok(target) = HeaderValue::from_str(&hex_escape_non_ascii(location)) else {
        return plain_error(StatusCode::BAD_REQUEST, "400 Bad Request");
    };
    let status = StatusCode::TEMPORARY_REDIRECT;
    let mut response = if *method == Method::GET {
        let link = html_escape(location);
        typed(
            status,
            HTML,
            Bytes::from(format!("<a href=\"{link}\">Temporary Redirect</a>.\n\n")),
        )
    } else if *method == Method::HEAD {
        typed(status, HTML, Bytes::new())
    } else {
        status_only(status)
    };
    response.headers_mut().insert(LOCATION, target);
    response
}

fn hex_escape_non_ascii(text: &str) -> String {
    let mut escaped = String::with_capacity(text.len());
    for byte in text.bytes() {
        if byte.is_ascii() {
            escaped.push(char::from(byte));
        } else {
            let _ = write!(escaped, "%{byte:x}");
        }
    }
    escaped
}

fn html_escape(text: &str) -> String {
    let mut escaped = String::with_capacity(text.len());
    for character in text.chars() {
        match character {
            '&' => escaped.push_str("&amp;"),
            '<' => escaped.push_str("&lt;"),
            '>' => escaped.push_str("&gt;"),
            '"' => escaped.push_str("&#34;"),
            '\'' => escaped.push_str("&#39;"),
            _ => escaped.push(character),
        }
    }
    escaped
}

pub(super) fn unauthorized() -> Response<Bytes> {
    let mut response = plain_error(StatusCode::UNAUTHORIZED, "Unauthorized");
    response
        .headers_mut()
        .insert(WWW_AUTHENTICATE, HeaderValue::from_static("Bearer"));
    response
}

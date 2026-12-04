use bytes::Bytes;
use http::header::{ALLOW, CONTENT_TYPE, HeaderValue};
use http::{Method, Response, StatusCode};

pub const JSON: &str = "application/json";
pub const BODY_LIMIT: usize = 16 << 20;
const TEXT_PLAIN: &str = "text/plain; charset=utf-8";

pub fn fixed(
    method: &Method,
    path: &str,
    mime: &'static str,
    body: &'static str,
) -> Response<Bytes> {
    eprintln!("{method} {path}");
    respond(StatusCode::OK, mime, Bytes::from_static(body.as_bytes()))
}

pub fn respond(status: StatusCode, mime: &'static str, body: Bytes) -> Response<Bytes> {
    let mut response = Response::new(body);
    *response.status_mut() = status;
    response
        .headers_mut()
        .insert(CONTENT_TYPE, HeaderValue::from_static(mime));
    response
}

pub fn error(status: StatusCode, message: &str) -> Response<Bytes> {
    let mut response = respond(status, TEXT_PLAIN, Bytes::from(format!("{message}\n")));
    response.headers_mut().insert(
        http::header::X_CONTENT_TYPE_OPTIONS,
        HeaderValue::from_static("nosniff"),
    );
    response
}

pub fn unrouted(allowed: Option<&'static str>) -> Response<Bytes> {
    let Some(allowed) = allowed else {
        return error(StatusCode::NOT_FOUND, "404 page not found");
    };
    let mut response = Response::new(Bytes::new());
    response
        .headers_mut()
        .insert(ALLOW, HeaderValue::from_static(allowed));
    let rejected = error(StatusCode::METHOD_NOT_ALLOWED, "Method Not Allowed");
    let (parts, body) = rejected.into_parts();
    response.headers_mut().extend(parts.headers);
    *response.status_mut() = parts.status;
    *response.body_mut() = body;
    response
}

pub fn allowed(routes: &[(&'static str, &'static str)], path: &str) -> Option<&'static str> {
    routes
        .iter()
        .find(|(_, route)| *route == path)
        .map(|(method, _)| match *method {
            "GET" => "GET, HEAD",
            other => other,
        })
}

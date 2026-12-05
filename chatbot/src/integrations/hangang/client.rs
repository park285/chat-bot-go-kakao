use std::collections::HashMap;
use std::time::Duration;

use reqwest::StatusCode;
use serde::Deserialize;

use super::{ClientError, FetchError, MAX_RESPONSE_BYTES, Report, StationTemp};
use crate::platform::jsonstrict::{JsonObject, reject_duplicate_names};
use crate::platform::plaintext::fold_eq_ascii;
use crate::platform::tls::install_aws_lc_provider;

const HANGANG_USER_AGENT: &str = "Go-http-client/1.1";
const STATION_ORDER: [&str; 5] = ["선유", "노량진", "안양천", "중랑천", "탄천"];

#[derive(Default, Deserialize)]
struct ApiResponse {
    #[serde(rename = "STATUS", default)]
    status: Option<String>,
    #[serde(rename = "DATAs", default)]
    datas: Option<JsonObject<Datas>>,
}

#[derive(Deserialize)]
struct Datas {
    #[serde(rename = "DATA", default)]
    data: Option<JsonObject<Data>>,
}

#[derive(Deserialize)]
struct Data {
    #[serde(rename = "HANGANG", default)]
    hangang: Option<Stations>,
}

type Stations = HashMap<String, Option<JsonObject<RawStation>>>;

#[derive(Deserialize)]
struct RawStation {
    #[serde(rename = "TEMP", default)]
    temp: Option<f64>,
    #[serde(rename = "LAST_UPDATE", default)]
    last_update: Option<String>,
}

#[derive(Debug, Clone)]
pub struct Client {
    endpoint: String,
    http: reqwest::Client,
}

impl Client {
    pub fn new(endpoint: &str, timeout: Duration) -> Result<Self, ClientError> {
        if timeout.is_zero() {
            return Err(ClientError::Timeout);
        }
        install_aws_lc_provider().map_err(ClientError::Tls)?;
        let http = reqwest::Client::builder()
            .timeout(timeout)
            .user_agent(HANGANG_USER_AGENT)
            .build()
            .map_err(ClientError::Http)?;
        Ok(Self {
            endpoint: endpoint.trim().to_owned(),
            http,
        })
    }

    pub async fn fetch(&self) -> Result<Report, FetchError> {
        let body = self.fetch_body().await?;
        let response = decode(&body).map_err(FetchError::Decode)?;
        let status = response.status.unwrap_or_default();
        if !fold_eq_ascii(&status, "OK") {
            return Err(FetchError::ApiStatus(status));
        }
        let mut stations: Vec<StationTemp> = response
            .datas
            .and_then(|JsonObject(datas)| datas.data)
            .and_then(|JsonObject(data)| data.hangang)
            .unwrap_or_default()
            .into_iter()
            .map(station)
            .collect();
        if stations.is_empty() {
            return Err(FetchError::EmptyStations);
        }
        sort_stations(&mut stations);
        Ok(Report { stations })
    }

    async fn fetch_body(&self) -> Result<Vec<u8>, FetchError> {
        let request = self
            .http
            .get(&self.endpoint)
            .build()
            .map_err(FetchError::Build)?;
        let response = self
            .http
            .execute(request)
            .await
            .map_err(FetchError::Execute)?;
        let status = response.status();
        let body = read_limited(response).await?;
        if status != StatusCode::OK {
            return Err(FetchError::UnexpectedStatus(status));
        }
        Ok(body)
    }
}

async fn read_limited(mut response: reqwest::Response) -> Result<Vec<u8>, FetchError> {
    let mut body = Vec::new();
    while let Some(chunk) = response.chunk().await.map_err(FetchError::ReadBody)? {
        body.extend_from_slice(&chunk);
        if body.len() > MAX_RESPONSE_BYTES {
            return Err(FetchError::BodyTooLarge);
        }
    }
    Ok(body)
}

fn decode(body: &[u8]) -> Result<ApiResponse, serde_json::Error> {
    reject_duplicate_names(body)?;
    serde_json::from_slice::<Option<JsonObject<ApiResponse>>>(body)
        .map(|response| response.map_or_default(|JsonObject(response)| response))
}

fn station((name, raw): (String, Option<JsonObject<RawStation>>)) -> StationTemp {
    let (temp, last_update) = raw.map_or_default(|JsonObject(raw)| {
        (
            raw.temp.unwrap_or_default(),
            raw.last_update.unwrap_or_default(),
        )
    });
    StationTemp {
        name,
        temp,
        last_update,
    }
}

fn sort_stations(stations: &mut [StationTemp]) {
    let rank = |station: &StationTemp| {
        STATION_ORDER
            .iter()
            .position(|name| *name == station.name)
            .unwrap_or(STATION_ORDER.len())
    };
    stations.sort_by(|left, right| {
        rank(left)
            .cmp(&rank(right))
            .then_with(|| left.name.cmp(&right.name))
    });
}

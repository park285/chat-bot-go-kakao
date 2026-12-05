use serde_json::{Value, json};
use time::format_description::well_known::Rfc3339;
use time::{OffsetDateTime, UtcOffset};

use super::support::{CatalogStub, Listing};
use crate::bot::stock::decimal;
use crate::bot::stock::filter::{Filter, Product, bracketed, parse};
use crate::bot::stock::format::{
    format_amount, format_change, format_market_cap, format_price, format_return, format_signed,
};
use crate::bot::stock::indicators::{CandlePoint, period_returns, price_range};
use crate::bot::stock::market_state::{MarketState, SessionSlot, state_at};
use crate::bot::stock::normalize::{
    is_direct_symbol_query, normalize_name, search_key, symbol_variant_key,
};
use crate::bot::stock::render::{Weight, mini_chart_label, plot, price_range_label};
use crate::bot::stock::{
    MAX_AMBIGUOUS_CANDIDATES, QueryError, Renderer, ResolveError, Resolver, validate_query,
};
use crate::integrations::tossinvest::{Code, Currency, ListedStock, Market, SecurityType, Session};

const GOLDEN: &str = include_str!("../testdata/golden.jsonl");
const SESSION_LABELS: [MarketState; 4] = [
    MarketState::Pre,
    MarketState::Regular,
    MarketState::After,
    MarketState::Day,
];

fn text(value: &Value) -> &str {
    value.as_str().expect("golden value is text")
}

fn bits(value: &Value) -> f64 {
    f64::from_bits(u64::from_str_radix(text(value), 16).expect("golden float is hex bits"))
}

fn hex(value: f64) -> String {
    format!("{:016x}", value.to_bits())
}

fn listing(row: &Value) -> Listing {
    let market = Market::parse(text(&row["market"])).expect("golden market is known");
    let stocks = row["stocks"]
        .as_array()
        .expect("golden stocks")
        .iter()
        .map(|entry| {
            let kind = text(&entry[2]).to_owned();
            ListedStock {
                symbol: text(&entry[0]).to_owned(),
                name: text(&entry[1]).to_owned(),
                security_type: SecurityType::parse(&kind)
                    .map_or(Code::Unrecognized(kind), Code::Known),
                is_common_share: entry[3].as_bool().expect("golden common share flag"),
                isin_code: String::new(),
            }
        })
        .collect();
    (market, stocks)
}

fn filter_name(filter: Filter) -> String {
    match filter {
        Filter::Product(Product::Adr) => "adr".to_owned(),
        Filter::Product(Product::Dr) => "dr".to_owned(),
        Filter::Product(Product::Etf) => "etf".to_owned(),
        Filter::Product(Product::Etn) => "etn".to_owned(),
        Filter::Product(Product::Reit) => "reit".to_owned(),
        Filter::Product(Product::InfrastructureFund) => "인프라펀드".to_owned(),
        Filter::Product(Product::Warrant) => "워런트".to_owned(),
        Filter::Product(Product::ForeignStock) => "외국주식".to_owned(),
        Filter::Equity => "주식".to_owned(),
        Filter::Common => "보통주".to_owned(),
        Filter::Preferred => "우선주".to_owned(),
        Filter::Market(market) => market.as_str().to_lowercase(),
    }
}

fn filter_names(filters: &[Filter]) -> Vec<String> {
    filters.iter().copied().map(filter_name).collect()
}

const fn query_error(error: QueryError) -> &'static str {
    match error {
        QueryError::Empty => "empty",
        QueryError::TooLong => "too_long",
    }
}

fn resolved(result: Result<crate::bot::stock::Resolution, ResolveError>) -> String {
    match result {
        Ok(resolution) => resolution.symbol,
        Err(ResolveError::Ambiguous(ambiguous)) => {
            let listed: Vec<String> = ambiguous
                .candidates
                .iter()
                .map(|candidate| format!("{}:{}", candidate.market, candidate.symbol))
                .collect();
            format!("!ambiguous:{}:{}", ambiguous.total, listed.join(","))
        }
        Err(ResolveError::NotFound) => "!not_found".to_owned(),
        Err(ResolveError::Query(error)) => format!("!{}", query_error(error)),
        Err(other) => format!("!other:{other}"),
    }
}

fn capped(want: &Value) -> Value {
    let mut capped = want.clone();
    if let Some(listed) = want["resolve"]
        .as_str()
        .and_then(|resolve| resolve.strip_prefix("!ambiguous:"))
    {
        let candidates: Vec<&str> = listed.split(',').collect();
        let kept = &candidates[..candidates.len().min(MAX_AMBIGUOUS_CANDIDATES)];
        capped["resolve"] = Value::from(format!(
            "!ambiguous:{}:{}",
            candidates.len(),
            kept.join(",")
        ));
    }
    capped
}

async fn query(resolver: &Resolver<std::sync::Arc<CatalogStub>>, input: &Value) -> Value {
    let query = text(input);
    let parsed = parse(query);
    let grouped = bracketed(query);
    json!({
        "key": search_key(query),
        "name": normalize_name(query),
        "variant": symbol_variant_key(query),
        "direct": is_direct_symbol_query(query),
        "valid": validate_query(query).map_or_else(query_error, |()| "ok"),
        "parsed": [parsed.name, parsed.terms, filter_names(&parsed.filters)],
        "grouped": [grouped.name, filter_names(&grouped.filters)],
        "resolve": resolved(resolver.resolve(query).await),
    })
}

fn code_point(input: &Value) -> Value {
    let code =
        u32::try_from(input.as_u64().expect("golden code point")).expect("code point fits u32");
    let character = char::from_u32(code)
        .expect("golden code point is a scalar value")
        .to_string();
    let keys = (
        search_key(&character),
        normalize_name(&character),
        symbol_variant_key(&character),
    );
    if keys.0 == character && keys.1 == character && keys.2 == character {
        return Value::Null;
    }
    json!([keys.0, keys.1, keys.2])
}

fn floats(input: &Value) -> Value {
    let value = bits(input);
    let change = Some((value, value * 0.37));
    json!([
        format_amount(value, Currency::Krw),
        format_amount(value, Currency::Usd),
        format_signed(value, 0),
        format_signed(value, 2),
        format_return(Some(value)),
        format_change(change, Currency::Krw),
        format_change(change, Currency::Usd),
    ])
}

fn decimals(input: &Value) -> Value {
    let results: Vec<String> = [true, false]
        .into_iter()
        .map(|positive| {
            decimal::parse(text(input), positive)
                .map_or_else(|_| "!err".to_owned(), |parsed| hex(parsed.value))
        })
        .collect();
    json!(results)
}

fn market_cap(input: &Value) -> Value {
    let shares = decimal::parse(text(&input[0]), false);
    let price = decimal::parse(text(&input[1]), true);
    match (shares, price) {
        (Ok(shares), Ok(price)) if shares.value >= 0.0 => {
            let product = shares.exact.truncated_product(&price.exact);
            json!([
                format_market_cap(&product, Currency::Krw),
                format_market_cap(&product, Currency::Usd)
            ])
        }
        _ => json!(["!err"]),
    }
}

fn kst() -> UtcOffset {
    UtcOffset::from_hms(9, 0, 0).expect("KST offset is valid")
}

fn candle(start: i64, position: usize, values: &Value) -> CandlePoint {
    let offset = i64::try_from(position).expect("position fits i64") * 86_400;
    CandlePoint {
        time: OffsetDateTime::from_unix_timestamp(start + offset)
            .expect("golden time is valid")
            .to_offset(kst()),
        open: bits(&values[0]),
        high: bits(&values[1]),
        low: bits(&values[2]),
        close: bits(&values[3]),
        volume: 0.0,
    }
}

fn series(input: &Value) -> Value {
    let start = input["start"].as_i64().expect("golden series start");
    let candles: Vec<CandlePoint> = input["candles"]
        .as_array()
        .expect("golden candles")
        .iter()
        .enumerate()
        .map(|(position, values)| candle(start, position, values))
        .collect();
    let returns = period_returns(bits(&input["current"]), &candles);
    let (high, low) = price_range(&candles).expect("golden series is not empty");
    let window = &candles[candles.len().saturating_sub(63)..];
    let points: Vec<[i32; 2]> = plot(window)
        .iter()
        .map(|point| [point.x, point.y])
        .collect();
    json!({
        "returns": returns.values().map(|value| value.map(hex)),
        "range": [hex(high), hex(low)],
        "mini": mini_chart_label(&candles),
        "label": price_range_label(&candles),
        "points": points,
    })
}

fn time(value: &Value) -> Option<OffsetDateTime> {
    let parsed = OffsetDateTime::parse(text(value), &Rfc3339).expect("golden time is RFC 3339");
    (parsed.year() > 1).then_some(parsed)
}

fn slot(position: usize, session: &Value) -> SessionSlot {
    if session.is_null() {
        return (SESSION_LABELS[position % SESSION_LABELS.len()], None);
    }
    let state = MarketState::ALL
        .into_iter()
        .find(|state| state.label() == text(&session["state"]))
        .expect("golden session state is known");
    let window = Session {
        start: time(&session["start"]),
        auction_start: None,
        auction_end: None,
        end: time(&session["end"]),
    };
    (state, Some(window))
}

fn session_state(input: &Value) -> Value {
    let sessions: Vec<SessionSlot> = input["s"]
        .as_array()
        .expect("golden sessions")
        .iter()
        .enumerate()
        .map(|(position, session)| slot(position, session))
        .collect();
    let at = time(&input["at"]).expect("golden instant is set");
    json!(state_at(at, &sessions).map_or_else(
        |error| format!("!{error}"),
        |state| state.label().to_owned()
    ))
}

fn text_fit(renderer: &Renderer, input: &Value) -> Value {
    let value = text(&input["t"]);
    let weight = if input["b"].as_bool().expect("golden weight flag") {
        Weight::SemiBold
    } else {
        Weight::Regular
    };
    let style = (weight, input["s"].as_f64().expect("golden point size"));
    let available =
        i32::try_from(input["a"].as_i64().expect("golden width")).expect("width fits i32");
    json!([
        renderer.measure(value, style),
        renderer.ellipsize(value, style, available)
    ])
}

fn evaluate(kind: &str, input: &Value, renderer: &Renderer) -> Value {
    match kind {
        "cp" => code_point(input),
        "f" => floats(input),
        "p" => json!([
            format_price(text(input), Currency::Krw),
            format_price(text(input), Currency::Usd)
        ]),
        "d" => decimals(input),
        "c" => market_cap(input),
        "s" => series(input),
        "st" => session_state(input),
        "t" => text_fit(renderer, input),
        other => panic!("unknown golden kind {other}"),
    }
}

#[tokio::test]
async fn golden_rows_match_recorded_outputs() {
    let rows: Vec<Value> = GOLDEN
        .lines()
        .map(|line| serde_json::from_str(line).expect("golden row is JSON"))
        .collect();
    let listings = rows
        .iter()
        .filter(|row| row["k"] == "listed")
        .map(listing)
        .collect();
    let resolver =
        Resolver::new(CatalogStub::new(listings)).expect("embedded alias rulepack loads");
    let renderer = Renderer::new().expect("embedded fonts load");
    let mut failures = Vec::new();
    for row in rows.iter().filter(|row| row["k"] != "listed") {
        let kind = text(&row["k"]);
        let (actual, expected) = if kind == "q" {
            (query(&resolver, &row["in"]).await, capped(&row["want"]))
        } else {
            (evaluate(kind, &row["in"], &renderer), row["want"].clone())
        };
        if actual != expected {
            failures.push(format!("{kind} {} => {actual}", row["in"]));
        }
    }
    assert!(
        failures.is_empty(),
        "{} golden rows differ:\n{}",
        failures.len(),
        failures.join("\n")
    );
}

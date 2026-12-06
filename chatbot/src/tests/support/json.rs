use serde_json::{Number, Value};

pub fn canonical(body: &str) -> String {
    serde_json::from_str::<Value>(body).map_or_else(
        |_| body.to_owned(),
        |value| numbers_as_floats(value).to_string(),
    )
}

fn numbers_as_floats(value: Value) -> Value {
    match value {
        Value::Number(number) => {
            Value::Number(number.as_f64().and_then(Number::from_f64).unwrap_or(number))
        }
        Value::Array(items) => Value::Array(items.into_iter().map(numbers_as_floats).collect()),
        Value::Object(members) => Value::Object(
            members
                .into_iter()
                .map(|(key, item)| (key, numbers_as_floats(item)))
                .collect(),
        ),
        other => other,
    }
}

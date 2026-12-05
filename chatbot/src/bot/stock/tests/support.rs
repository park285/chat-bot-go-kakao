use std::sync::atomic::{AtomicUsize, Ordering};
use std::sync::{Arc, Mutex, PoisonError};

use crate::bot::stock::{CatalogSource, Resolver};
use crate::integrations::tossinvest::{self, Code, ListedStock, Market, SecurityType};

pub(super) type Listing = (Market, Vec<ListedStock>);

pub(super) struct CatalogStub {
    stocks: Vec<Listing>,
    failing: Mutex<Option<Market>>,
    calls: AtomicUsize,
}

impl CatalogStub {
    pub(super) fn new(stocks: Vec<Listing>) -> Arc<Self> {
        Arc::new(Self {
            stocks,
            failing: Mutex::new(None),
            calls: AtomicUsize::new(0),
        })
    }

    pub(super) fn calls(&self) -> usize {
        self.calls.load(Ordering::SeqCst)
    }

    pub(super) fn fail(&self, market: Option<Market>) {
        *self.failing.lock().unwrap_or_else(PoisonError::into_inner) = market;
    }
}

pub(super) fn catalog_failure() -> tossinvest::Error {
    tossinvest::Error::Validate {
        operation: "list_stocks",
        reason: "catalog fixture failure",
    }
}

impl CatalogSource for CatalogStub {
    fn list_stocks(
        &self,
        market: Market,
    ) -> impl Future<Output = Result<Vec<ListedStock>, tossinvest::Error>> + Send {
        self.calls.fetch_add(1, Ordering::SeqCst);
        let failing = *self.failing.lock().unwrap_or_else(PoisonError::into_inner) == Some(market);
        let stocks = self
            .stocks
            .iter()
            .find(|(known, _)| *known == market)
            .map_or_default(|(_, stocks)| stocks.clone());
        async move {
            tokio::task::yield_now().await;
            if failing {
                return Err(catalog_failure());
            }
            Ok(stocks)
        }
    }
}

pub(super) fn listed(symbol: &str, name: &str, kind: SecurityType, common: bool) -> ListedStock {
    ListedStock {
        symbol: symbol.to_owned(),
        name: name.to_owned(),
        security_type: Code::Known(kind),
        is_common_share: common,
        isin_code: String::new(),
    }
}

pub(super) fn common(symbol: &str, name: &str) -> ListedStock {
    listed(symbol, name, SecurityType::Stock, true)
}

pub(super) fn resolver(stub: &Arc<CatalogStub>) -> Resolver<Arc<CatalogStub>> {
    Resolver::new(Arc::clone(stub)).expect("embedded alias rulepack loads")
}

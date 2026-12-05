use crate::bot::chatstats::Analytics;
use crate::bot::irisreply::ReplyTransport;
use crate::bot::longtext::EventReader;
use crate::bot::media::ChunkFetcher;
use crate::bot::profile::RoomDirectory;

use super::commands::hangang::HangangReport;
use super::commands::help::CardGate;
use super::commands::stock::StockCards;
use super::queuefull::Windows;

pub trait Iris:
    ReplyTransport
    + Analytics
    + EventReader
    + RoomDirectory
    + ChunkFetcher
    + Clone
    + Send
    + Sync
    + 'static
{
}

impl<T> Iris for T where
    T: ReplyTransport
        + Analytics
        + EventReader
        + RoomDirectory
        + ChunkFetcher
        + Clone
        + Send
        + Sync
        + 'static
{
}

pub trait Ports: Send + Sync + 'static {
    type Iris: Iris;
    type Hangang: HangangReport + Send + Sync + 'static;
    type Stock: StockCards + Send + Sync + 'static;
    type Windows: Windows + Clone + Send + Sync + 'static;
    type Cards: CardGate + Send + Sync + 'static;
}

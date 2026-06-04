package profile

import (
	"context"
	"errors"
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

func TestNicknameHistoryReconcilerFillsMissingNicknameUpdates(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 4, 12, 0, 0, 0, time.UTC)
	store := &fakeNicknameUpdateStore{inserted: map[int64]bool{101: true}}
	reconciler := NicknameHistoryReconciler{
		RoomSource: fakeReconcileRoomSource{rooms: []string{"18219201472247343"}},
		Events: &fakeNicknameEventsClient{pages: map[int64]map[int64][]iris.RoomEventRecord{
			18219201472247343: {
				0: {
					reconcileNicknameRoomEvent(101, 18219201472247343, 123, "안영", testFullNickname, now.Add(-10*time.Minute).UnixMilli()),
				},
			},
		}},
		Store: store,
		Now:   func() time.Time { return now },
	}

	stats := reconciler.ReconcileOnce(t.Context())

	if stats.Inserted != 1 || len(store.records) != 1 {
		t.Fatalf("ReconcileOnce() inserted = %d, records = %#v; want one inserted record", stats.Inserted, store.records)
	}

	if store.records[0].SourceLogID != 101 || store.records[0].CurrentDisplayName != testFullNickname {
		t.Fatalf("saved record = %#v, want source 101 current nickname", store.records[0])
	}
}

func TestNicknameHistoryReconcilerSkipsWebhookRecentWindow(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 4, 12, 0, 0, 0, time.UTC)
	store := &fakeNicknameUpdateStore{inserted: map[int64]bool{101: true}}
	reconciler := NicknameHistoryReconciler{
		RoomSource: fakeReconcileRoomSource{rooms: []string{"18219201472247343"}},
		Events: &fakeNicknameEventsClient{pages: map[int64]map[int64][]iris.RoomEventRecord{
			18219201472247343: {
				0: {
					reconcileNicknameRoomEvent(101, 18219201472247343, 123, "안영", testFullNickname, now.Add(-1*time.Minute).UnixMilli()),
				},
			},
		}},
		Store: store,
		Now:   func() time.Time { return now },
	}

	stats := reconciler.ReconcileOnce(t.Context())

	if stats.Inserted != 0 || len(store.records) != 0 {
		t.Fatalf("ReconcileOnce() inserted = %d, records = %#v; want recent event skipped", stats.Inserted, store.records)
	}
}

func TestNicknameHistoryReconcilerAppliesWebhookValidation(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 4, 12, 0, 0, 0, time.UTC)
	store := &fakeNicknameUpdateStore{inserted: map[int64]bool{
		101: true,
		102: true,
		103: true,
		104: true,
		105: true,
	}}
	reconciler := NicknameHistoryReconciler{
		RoomSource: fakeReconcileRoomSource{rooms: []string{"18219201472247343"}},
		Events: &fakeNicknameEventsClient{pages: map[int64]map[int64][]iris.RoomEventRecord{
			18219201472247343: {
				0: {
					reconcileNicknameRoomEvent(101, 18219201472247343, 123, "same", "same", now.Add(-10*time.Minute).UnixMilli()),
					reconcileNicknameRoomEvent(102, 18219201472247343, 123, "old", "", now.Add(-10*time.Minute).UnixMilli()),
					reconcileNicknameRoomEvent(0, 18219201472247343, 123, "old", "new", now.Add(-10*time.Minute).UnixMilli()),
					reconcileNicknameRoomEvent(103, 18219201472247343, 0, "old", "new", now.Add(-10*time.Minute).UnixMilli()),
					{ID: 104, ChatID: 18219201472247343, EventType: "message", UserID: 123, Payload: "{}"},
				},
			},
		}},
		Store: store,
		Now:   func() time.Time { return now },
	}

	stats := reconciler.ReconcileOnce(t.Context())

	if stats.Inserted != 0 || len(store.records) != 0 {
		t.Fatalf("ReconcileOnce() inserted = %d, records = %#v; want invalid events skipped", stats.Inserted, store.records)
	}
}

func TestNicknameHistoryReconcilerIsolatesRoomFailures(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 4, 12, 0, 0, 0, time.UTC)
	store := &fakeNicknameUpdateStore{inserted: map[int64]bool{201: true}}
	reconciler := NicknameHistoryReconciler{
		RoomSource: fakeReconcileRoomSource{rooms: []string{"1", "2"}},
		Events: &fakeNicknameEventsClient{
			errByChatID: map[int64]error{1: errors.New("iris unavailable")},
			pages: map[int64]map[int64][]iris.RoomEventRecord{
				2: {
					0: {
						reconcileNicknameRoomEvent(201, 2, 456, "이전", "이후", now.Add(-10*time.Minute).UnixMilli()),
					},
				},
			},
		},
		Store: store,
		Now:   func() time.Time { return now },
	}

	stats := reconciler.ReconcileOnce(t.Context())

	if stats.RoomFailures != 1 || stats.Inserted != 1 {
		t.Fatalf("ReconcileOnce() stats = %#v, want one room failure and one insert", stats)
	}
}

func TestNicknameHistoryReconcilerIncludesExtraRooms(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 4, 12, 0, 0, 0, time.UTC)
	store := &fakeNicknameUpdateStore{inserted: map[int64]bool{301: true}}
	reconciler := NicknameHistoryReconciler{
		RoomSource: fakeReconcileRoomSource{rooms: []string{"1"}},
		ExtraRooms: []string{"2"},
		Events: &fakeNicknameEventsClient{pages: map[int64]map[int64][]iris.RoomEventRecord{
			2: {
				0: {
					reconcileNicknameRoomEvent(301, 2, 456, "이전", "이후", now.Add(-10*time.Minute).UnixMilli()),
				},
			},
		}},
		Store: store,
		Now:   func() time.Time { return now },
	}

	stats := reconciler.ReconcileOnce(t.Context())

	if stats.RoomsScanned != 2 || stats.Inserted != 1 {
		t.Fatalf("ReconcileOnce() stats = %#v, want two scanned rooms and one insert", stats)
	}
}

type fakeReconcileRoomSource struct {
	rooms []string
	err   error
}

func (s fakeReconcileRoomSource) ListReconcileRooms(context.Context) ([]string, error) {
	return append([]string(nil), s.rooms...), s.err
}

type fakeNicknameEventsClient struct {
	pages       map[int64]map[int64][]iris.RoomEventRecord
	errByChatID map[int64]error
}

func (c *fakeNicknameEventsClient) GetRoomEventsByType(_ context.Context, chatID int64, eventType string, _ int, after int64) ([]iris.RoomEventRecord, error) {
	if eventType != memberNicknameUpdatedEventType {
		return nil, nil
	}

	if err := c.errByChatID[chatID]; err != nil {
		return nil, err
	}

	return append([]iris.RoomEventRecord(nil), c.pages[chatID][after]...), nil
}

type fakeNicknameUpdateStore struct {
	inserted map[int64]bool
	records  []NicknameUpdateRecord
}

func (s *fakeNicknameUpdateStore) SaveNicknameUpdate(_ context.Context, event *NicknameUpdateRecord) (bool, error) {
	if event == nil {
		return false, nil
	}

	s.records = append(s.records, *event)

	return s.inserted[event.SourceLogID], nil
}

func reconcileNicknameRoomEvent(sourceLogID, chatID, userID int64, previousDisplayName, currentDisplayName string, createdAtMs int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:        sourceLogID,
		ChatID:    chatID,
		EventType: memberNicknameUpdatedEventType,
		UserID:    userID,
		Payload: `{"type":"member_nickname_updated","sourceLogId":` + strconv.FormatInt(sourceLogID, 10) +
			`,"chatId":` + strconv.FormatInt(chatID, 10) +
			`,"userId":` + strconv.FormatInt(userID, 10) +
			`,"previousDisplayName":"` + previousDisplayName +
			`","currentDisplayName":"` + currentDisplayName +
			`","createdAtMs":` + strconv.FormatInt(createdAtMs, 10) + `}`,
		CreatedAt: createdAtMs,
	}
}

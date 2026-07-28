package profile

import "testing"

func requireIrisProfileLookup(t *testing.T, client IrisRoomClient, opts ...IrisProfileLookupOption) LookupClient {
	t.Helper()

	lookup := NewIrisProfileLookup(client, opts...)
	if lookup == nil {
		t.Fatal("NewIrisProfileLookup() returned nil for a non-nil client")
	}

	return lookup
}

func requireConcreteIrisProfileLookup(t *testing.T, client IrisRoomClient, opts ...IrisProfileLookupOption) *irisProfileLookup {
	t.Helper()

	lookup := requireIrisProfileLookup(t, client, opts...)
	concrete, ok := lookup.(*irisProfileLookup)

	if !ok || concrete == nil {
		t.Fatalf("NewIrisProfileLookup() type = %T, want *irisProfileLookup", lookup)
	}

	return concrete
}

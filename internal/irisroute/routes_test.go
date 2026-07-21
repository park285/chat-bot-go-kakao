package irisroute

import "testing"

func TestClassify(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		route string
		want  Role
	}{
		{route: "", want: RolePrimary},
		{route: " chatbotgo ", want: RolePrimary},
		{route: "chatbotgo-observer", want: RoleObserver},
		{route: "hololive", want: RoleInvalid},
	} {
		if got := Classify(test.route); got != test.want {
			t.Fatalf("Classify(%q) = %d, want %d", test.route, got, test.want)
		}
	}
}

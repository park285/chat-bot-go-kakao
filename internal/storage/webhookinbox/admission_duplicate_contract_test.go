package webhookinbox

import (
	"context"
	"errors"
	"testing"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
)

type auditDuplicateStore struct{ Store }

func (auditDuplicateStore) AdmitResult(context.Context, *webhook.Message, []byte) (workercontract.AdmissionResult, error) {
	return workercontract.AdmissionDuplicate, nil
}

func TestAuditDuplicateReachesSDK(t *testing.T) {
	t.Parallel()

	runtime := &Runtime{store: auditDuplicateStore{}, wake: make(chan struct{}, 1)}
	err := runtime.AdmitMessage(t.Context(), &webhook.Message{}, []byte("{}"))

	if !errors.Is(err, webhook.ErrAlreadyAdmitted) {
		t.Fatalf("AdmitMessage duplicate error = %v, want webhook.ErrAlreadyAdmitted", err)
	}
}

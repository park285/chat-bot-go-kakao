package p90;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p90.r, reason: from toString */
/* JADX INFO: compiled from: PayPolicyTransactionEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lp90/r;", "", "", "policyTransactionId", "", "Lp90/q;", "policies", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPolicyTransactionId", "b", "Ljava/util/List;", "()Ljava/util/List;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayPolicyTransactionEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String policyTransactionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<PayPolicyEntity> policies;

    public PayPolicyTransactionEntity(String str, List<PayPolicyEntity> list) {
        Intrinsics.j(str, "policyTransactionId");
        Intrinsics.j(list, "policies");
        this.policyTransactionId = str;
        this.policies = list;
    }

    public final List<PayPolicyEntity> a() {
        return this.policies;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPolicyTransactionEntity)) {
            return false;
        }
        PayPolicyTransactionEntity payPolicyTransactionEntity = (PayPolicyTransactionEntity) other;
        return Intrinsics.e(this.policyTransactionId, payPolicyTransactionEntity.policyTransactionId) && Intrinsics.e(this.policies, payPolicyTransactionEntity.policies);
    }

    public int hashCode() {
        return (this.policyTransactionId.hashCode() * 31) + this.policies.hashCode();
    }

    public String toString() {
        return "PayPolicyTransactionEntity(policyTransactionId=" + this.policyTransactionId + ", policies=" + this.policies + ")";
    }
}

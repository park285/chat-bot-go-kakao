package p90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p90.q, reason: from toString */
/* JADX INFO: compiled from: PayPolicyTransactionEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"Lp90/q;", "", "Lp90/p;", "code", "", "target", "<init>", "(Lp90/p;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lp90/p;", "getCode", "()Lp90/p;", "b", "Ljava/lang/String;", "getTarget", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayPolicyEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final p code;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String target;

    public PayPolicyEntity(p pVar, String str) {
        Intrinsics.j(pVar, "code");
        this.code = pVar;
        this.target = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPolicyEntity)) {
            return false;
        }
        PayPolicyEntity payPolicyEntity = (PayPolicyEntity) other;
        return this.code == payPolicyEntity.code && Intrinsics.e(this.target, payPolicyEntity.target);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.target;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PayPolicyEntity(code=" + this.code + ", target=" + this.target + ")";
    }
}

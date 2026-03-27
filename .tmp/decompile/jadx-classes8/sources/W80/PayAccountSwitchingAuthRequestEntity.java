package W80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W80.c, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"LW80/c;", "", "", "authTransactionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingAuthRequestEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String authTransactionId;

    public PayAccountSwitchingAuthRequestEntity(String str) {
        Intrinsics.j(str, "authTransactionId");
        this.authTransactionId = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthTransactionId() {
        return this.authTransactionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PayAccountSwitchingAuthRequestEntity) && Intrinsics.e(this.authTransactionId, ((PayAccountSwitchingAuthRequestEntity) other).authTransactionId);
    }

    public int hashCode() {
        return this.authTransactionId.hashCode();
    }

    public String toString() {
        return "PayAccountSwitchingAuthRequestEntity(authTransactionId=" + this.authTransactionId + ")";
    }
}

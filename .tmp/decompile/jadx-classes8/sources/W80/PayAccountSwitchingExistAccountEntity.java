package W80;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W80.f, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"LW80/f;", "", "", "displayId", "lastAccessAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingExistAccountEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String displayId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String lastAccessAt;

    /* JADX WARN: Illegal instructions before constructor call */
    public PayAccountSwitchingExistAccountEntity() {
        String str = null;
        this(str, str, 3, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLastAccessAt() {
        return this.lastAccessAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountSwitchingExistAccountEntity)) {
            return false;
        }
        PayAccountSwitchingExistAccountEntity payAccountSwitchingExistAccountEntity = (PayAccountSwitchingExistAccountEntity) other;
        return Intrinsics.e(this.displayId, payAccountSwitchingExistAccountEntity.displayId) && Intrinsics.e(this.lastAccessAt, payAccountSwitchingExistAccountEntity.lastAccessAt);
    }

    public int hashCode() {
        return (this.displayId.hashCode() * 31) + this.lastAccessAt.hashCode();
    }

    public String toString() {
        return "PayAccountSwitchingExistAccountEntity(displayId=" + this.displayId + ", lastAccessAt=" + this.lastAccessAt + ")";
    }

    public PayAccountSwitchingExistAccountEntity(String str, String str2) {
        Intrinsics.j(str, "displayId");
        Intrinsics.j(str2, "lastAccessAt");
        this.displayId = str;
        this.lastAccessAt = str2;
    }

    public /* synthetic */ PayAccountSwitchingExistAccountEntity(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}

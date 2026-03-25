package O80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O80.a, reason: from toString */
/* JADX INFO: compiled from: SameCiEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LO80/a;", "", "", "authTransactionId", "", "completed", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SameCiAccountAuthRequestEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String authTransactionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean completed;

    public SameCiAccountAuthRequestEntity(String str, boolean z) {
        Intrinsics.j(str, "authTransactionId");
        this.authTransactionId = str;
        this.completed = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthTransactionId() {
        return this.authTransactionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SameCiAccountAuthRequestEntity)) {
            return false;
        }
        SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity = (SameCiAccountAuthRequestEntity) other;
        return Intrinsics.e(this.authTransactionId, sameCiAccountAuthRequestEntity.authTransactionId) && this.completed == sameCiAccountAuthRequestEntity.completed;
    }

    public int hashCode() {
        return (this.authTransactionId.hashCode() * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        return "SameCiAccountAuthRequestEntity(authTransactionId=" + this.authTransactionId + ", completed=" + this.completed + ")";
    }
}

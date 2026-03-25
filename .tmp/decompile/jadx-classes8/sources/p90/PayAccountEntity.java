package p90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p90.c, reason: from toString */
/* JADX INFO: compiled from: PayAccountEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lp90/c;", "", "", "payAccountId", "email", "lastAccessAt", "Lp90/d;", "payAccountStatusCode", "statusText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp90/d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getEmail", "c", "getLastAccessAt", "d", "Lp90/d;", "getPayAccountStatusCode", "()Lp90/d;", "e", "getStatusText", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String payAccountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String email;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String lastAccessAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final d payAccountStatusCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String statusText;

    public PayAccountEntity(String str, String str2, String str3, d dVar, String str4) {
        Intrinsics.j(str, "payAccountId");
        Intrinsics.j(str2, "email");
        Intrinsics.j(str3, "lastAccessAt");
        Intrinsics.j(dVar, "payAccountStatusCode");
        Intrinsics.j(str4, "statusText");
        this.payAccountId = str;
        this.email = str2;
        this.lastAccessAt = str3;
        this.payAccountStatusCode = dVar;
        this.statusText = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPayAccountId() {
        return this.payAccountId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountEntity)) {
            return false;
        }
        PayAccountEntity payAccountEntity = (PayAccountEntity) other;
        return Intrinsics.e(this.payAccountId, payAccountEntity.payAccountId) && Intrinsics.e(this.email, payAccountEntity.email) && Intrinsics.e(this.lastAccessAt, payAccountEntity.lastAccessAt) && this.payAccountStatusCode == payAccountEntity.payAccountStatusCode && Intrinsics.e(this.statusText, payAccountEntity.statusText);
    }

    public int hashCode() {
        return (((((((this.payAccountId.hashCode() * 31) + this.email.hashCode()) * 31) + this.lastAccessAt.hashCode()) * 31) + this.payAccountStatusCode.hashCode()) * 31) + this.statusText.hashCode();
    }

    public String toString() {
        return "PayAccountEntity(payAccountId=" + this.payAccountId + ", email=" + this.email + ", lastAccessAt=" + this.lastAccessAt + ", payAccountStatusCode=" + this.payAccountStatusCode + ", statusText=" + this.statusText + ")";
    }
}

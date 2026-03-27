package W80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W80.a, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"LW80/a;", "", "", "fromAccountId", "fromAccountProfileUrl", "toAccountId", "toAccountProfileUrl", "", "isKakaoForceDeactivated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "e", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AccountSwitchingDisplayIdEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String fromAccountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String fromAccountProfileUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String toAccountId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String toAccountProfileUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isKakaoForceDeactivated;

    public AccountSwitchingDisplayIdEntity(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.j(str, "fromAccountId");
        Intrinsics.j(str3, "toAccountId");
        this.fromAccountId = str;
        this.fromAccountProfileUrl = str2;
        this.toAccountId = str3;
        this.toAccountProfileUrl = str4;
        this.isKakaoForceDeactivated = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFromAccountId() {
        return this.fromAccountId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFromAccountProfileUrl() {
        return this.fromAccountProfileUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getToAccountId() {
        return this.toAccountId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getToAccountProfileUrl() {
        return this.toAccountProfileUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsKakaoForceDeactivated() {
        return this.isKakaoForceDeactivated;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountSwitchingDisplayIdEntity)) {
            return false;
        }
        AccountSwitchingDisplayIdEntity accountSwitchingDisplayIdEntity = (AccountSwitchingDisplayIdEntity) other;
        return Intrinsics.e(this.fromAccountId, accountSwitchingDisplayIdEntity.fromAccountId) && Intrinsics.e(this.fromAccountProfileUrl, accountSwitchingDisplayIdEntity.fromAccountProfileUrl) && Intrinsics.e(this.toAccountId, accountSwitchingDisplayIdEntity.toAccountId) && Intrinsics.e(this.toAccountProfileUrl, accountSwitchingDisplayIdEntity.toAccountProfileUrl) && this.isKakaoForceDeactivated == accountSwitchingDisplayIdEntity.isKakaoForceDeactivated;
    }

    public int hashCode() {
        int iHashCode = this.fromAccountId.hashCode() * 31;
        String str = this.fromAccountProfileUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.toAccountId.hashCode()) * 31;
        String str2 = this.toAccountProfileUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isKakaoForceDeactivated);
    }

    public String toString() {
        return "AccountSwitchingDisplayIdEntity(fromAccountId=" + this.fromAccountId + ", fromAccountProfileUrl=" + this.fromAccountProfileUrl + ", toAccountId=" + this.toAccountId + ", toAccountProfileUrl=" + this.toAccountProfileUrl + ", isKakaoForceDeactivated=" + this.isKakaoForceDeactivated + ")";
    }
}

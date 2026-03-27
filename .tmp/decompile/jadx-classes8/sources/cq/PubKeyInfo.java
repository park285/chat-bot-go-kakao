package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.p, reason: from toString */
/* JADX INFO: compiled from: PubKeyInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\f¨\u0006\u001c"}, d2 = {"Lcq/p;", "", "", "userId", "", "encryptKey", "signKey", "pubKeyToken", "chainSign", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "b", "Ljava/lang/String;", "c", "d", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PubKeyInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String encryptKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String signKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long pubKeyToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String chainSign;

    public PubKeyInfo(long j, String str, String str2, long j2, String str3) {
        Intrinsics.j(str, "encryptKey");
        Intrinsics.j(str2, "signKey");
        Intrinsics.j(str3, "chainSign");
        this.userId = j;
        this.encryptKey = str;
        this.signKey = str2;
        this.pubKeyToken = j2;
        this.chainSign = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChainSign() {
        return this.chainSign;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEncryptKey() {
        return this.encryptKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getPubKeyToken() {
        return this.pubKeyToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSignKey() {
        return this.signKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PubKeyInfo)) {
            return false;
        }
        PubKeyInfo pubKeyInfo = (PubKeyInfo) other;
        return this.userId == pubKeyInfo.userId && Intrinsics.e(this.encryptKey, pubKeyInfo.encryptKey) && Intrinsics.e(this.signKey, pubKeyInfo.signKey) && this.pubKeyToken == pubKeyInfo.pubKeyToken && Intrinsics.e(this.chainSign, pubKeyInfo.chainSign);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.userId) * 31) + this.encryptKey.hashCode()) * 31) + this.signKey.hashCode()) * 31) + Long.hashCode(this.pubKeyToken)) * 31) + this.chainSign.hashCode();
    }

    public String toString() {
        return "PubKeyInfo(userId=" + this.userId + ", encryptKey=" + this.encryptKey + ", signKey=" + this.signKey + ", pubKeyToken=" + this.pubKeyToken + ", chainSign=" + this.chainSign + ")";
    }
}

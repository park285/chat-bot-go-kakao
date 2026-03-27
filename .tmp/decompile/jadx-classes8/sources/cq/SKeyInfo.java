package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.q, reason: from toString */
/* JADX INFO: compiled from: SKeyInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcq/q;", "", "", "authorUserId", "", "secretKey", "authorSignature", "pubKeyToken", "authorPubKeyToken", "sKeyToken", "<init>", "(JLjava/lang/String;Ljava/lang/String;JJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Ljava/lang/String;", "f", "d", "e", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SKeyInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long authorUserId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String secretKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String authorSignature;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long pubKeyToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long authorPubKeyToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long sKeyToken;

    public SKeyInfo(long j, String str, String str2, long j2, long j3, long j4) {
        Intrinsics.j(str, "secretKey");
        Intrinsics.j(str2, "authorSignature");
        this.authorUserId = j;
        this.secretKey = str;
        this.authorSignature = str2;
        this.pubKeyToken = j2;
        this.authorPubKeyToken = j3;
        this.sKeyToken = j4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAuthorPubKeyToken() {
        return this.authorPubKeyToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuthorSignature() {
        return this.authorSignature;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getAuthorUserId() {
        return this.authorUserId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getPubKeyToken() {
        return this.pubKeyToken;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSKeyToken() {
        return this.sKeyToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SKeyInfo)) {
            return false;
        }
        SKeyInfo sKeyInfo = (SKeyInfo) other;
        return this.authorUserId == sKeyInfo.authorUserId && Intrinsics.e(this.secretKey, sKeyInfo.secretKey) && Intrinsics.e(this.authorSignature, sKeyInfo.authorSignature) && this.pubKeyToken == sKeyInfo.pubKeyToken && this.authorPubKeyToken == sKeyInfo.authorPubKeyToken && this.sKeyToken == sKeyInfo.sKeyToken;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.authorUserId) * 31) + this.secretKey.hashCode()) * 31) + this.authorSignature.hashCode()) * 31) + Long.hashCode(this.pubKeyToken)) * 31) + Long.hashCode(this.authorPubKeyToken)) * 31) + Long.hashCode(this.sKeyToken);
    }

    public String toString() {
        return "SKeyInfo(authorUserId=" + this.authorUserId + ", secretKey=" + this.secretKey + ", authorSignature=" + this.authorSignature + ", pubKeyToken=" + this.pubKeyToken + ", authorPubKeyToken=" + this.authorPubKeyToken + ", sKeyToken=" + this.sKeyToken + ")";
    }
}

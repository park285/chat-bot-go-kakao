package p90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p90.k, reason: from toString */
/* JADX INFO: compiled from: PayKakaoAuthTokenEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"Lp90/k;", "", "", "tokenType", "accessToken", "", "expiresIn", "refreshToken", "refreshTokenExpiresIn", "scope", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTokenType", "b", "c", "J", "()J", "d", "e", "f", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayKakaoAuthTokenEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tokenType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long expiresIn;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String refreshToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long refreshTokenExpiresIn;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String scope;

    public PayKakaoAuthTokenEntity(String str, String str2, long j, String str3, long j2, String str4) {
        Intrinsics.j(str, "tokenType");
        Intrinsics.j(str2, "accessToken");
        Intrinsics.j(str3, "refreshToken");
        Intrinsics.j(str4, "scope");
        this.tokenType = str;
        this.accessToken = str2;
        this.expiresIn = j;
        this.refreshToken = str3;
        this.refreshTokenExpiresIn = j2;
        this.scope = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getRefreshTokenExpiresIn() {
        return this.refreshTokenExpiresIn;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayKakaoAuthTokenEntity)) {
            return false;
        }
        PayKakaoAuthTokenEntity payKakaoAuthTokenEntity = (PayKakaoAuthTokenEntity) other;
        return Intrinsics.e(this.tokenType, payKakaoAuthTokenEntity.tokenType) && Intrinsics.e(this.accessToken, payKakaoAuthTokenEntity.accessToken) && this.expiresIn == payKakaoAuthTokenEntity.expiresIn && Intrinsics.e(this.refreshToken, payKakaoAuthTokenEntity.refreshToken) && this.refreshTokenExpiresIn == payKakaoAuthTokenEntity.refreshTokenExpiresIn && Intrinsics.e(this.scope, payKakaoAuthTokenEntity.scope);
    }

    public int hashCode() {
        return (((((((((this.tokenType.hashCode() * 31) + this.accessToken.hashCode()) * 31) + Long.hashCode(this.expiresIn)) * 31) + this.refreshToken.hashCode()) * 31) + Long.hashCode(this.refreshTokenExpiresIn)) * 31) + this.scope.hashCode();
    }

    public String toString() {
        return "PayKakaoAuthTokenEntity(tokenType=" + this.tokenType + ", accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresIn=" + this.refreshTokenExpiresIn + ", scope=" + this.scope + ")";
    }
}

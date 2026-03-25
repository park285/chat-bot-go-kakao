package com.kakaopay.account.sdk.login;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p90.s;

/* JADX INFO: compiled from: PayOAuthException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/kakaopay/account/sdk/login/PayOAuthToAuthPlatformException;", "Lcom/kakaopay/account/sdk/login/PayOAuthException;", "", "tokenTransactionId", "authTransactionId", "Lp90/s;", "registerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lp90/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "N", "Ljava/lang/String;", "T", "O", "P", "Lp90/s;", "S", "()Lp90/s;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayOAuthToAuthPlatformException extends PayOAuthException {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final String tokenTransactionId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final String authTransactionId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final s registerType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayOAuthToAuthPlatformException(String str, String str2, s sVar) {
        super(null);
        Intrinsics.j(str, "tokenTransactionId");
        Intrinsics.j(str2, "authTransactionId");
        Intrinsics.j(sVar, "registerType");
        this.tokenTransactionId = str;
        this.authTransactionId = str2;
        this.registerType = sVar;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getAuthTransactionId() {
        return this.authTransactionId;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final s getRegisterType() {
        return this.registerType;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final String getTokenTransactionId() {
        return this.tokenTransactionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayOAuthToAuthPlatformException)) {
            return false;
        }
        PayOAuthToAuthPlatformException payOAuthToAuthPlatformException = (PayOAuthToAuthPlatformException) other;
        return Intrinsics.e(this.tokenTransactionId, payOAuthToAuthPlatformException.tokenTransactionId) && Intrinsics.e(this.authTransactionId, payOAuthToAuthPlatformException.authTransactionId) && this.registerType == payOAuthToAuthPlatformException.registerType;
    }

    public int hashCode() {
        return (((this.tokenTransactionId.hashCode() * 31) + this.authTransactionId.hashCode()) * 31) + this.registerType.hashCode();
    }

    public String toString() {
        return "PayOAuthToAuthPlatformException(tokenTransactionId=" + this.tokenTransactionId + ", authTransactionId=" + this.authTransactionId + ", registerType=" + this.registerType + ")";
    }
}

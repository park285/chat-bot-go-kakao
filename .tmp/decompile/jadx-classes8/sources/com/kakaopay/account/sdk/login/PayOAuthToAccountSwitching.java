package com.kakaopay.account.sdk.login;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOAuthException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/kakaopay/account/sdk/login/PayOAuthToAccountSwitching;", "Lcom/kakaopay/account/sdk/login/PayOAuthException;", "", "tokenTransactionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "N", "Ljava/lang/String;", "P", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayOAuthToAccountSwitching extends PayOAuthException {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final String tokenTransactionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayOAuthToAccountSwitching(String str) {
        super(null);
        Intrinsics.j(str, "tokenTransactionId");
        this.tokenTransactionId = str;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getTokenTransactionId() {
        return this.tokenTransactionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PayOAuthToAccountSwitching) && Intrinsics.e(this.tokenTransactionId, ((PayOAuthToAccountSwitching) other).tokenTransactionId);
    }

    public int hashCode() {
        return this.tokenTransactionId.hashCode();
    }

    public String toString() {
        return "PayOAuthToAccountSwitching(tokenTransactionId=" + this.tokenTransactionId + ")";
    }
}

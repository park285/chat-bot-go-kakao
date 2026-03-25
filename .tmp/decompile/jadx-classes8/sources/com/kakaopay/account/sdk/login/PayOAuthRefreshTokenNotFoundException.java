package com.kakaopay.account.sdk.login;

import kotlin.Metadata;

/* JADX INFO: compiled from: PayOAuthException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/kakaopay/account/sdk/login/PayOAuthRefreshTokenNotFoundException;", "Lcom/kakaopay/account/sdk/login/PayOAuthException;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayOAuthRefreshTokenNotFoundException extends PayOAuthException {
    public static final PayOAuthRefreshTokenNotFoundException N = new PayOAuthRefreshTokenNotFoundException();

    private PayOAuthRefreshTokenNotFoundException() {
        super(null);
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof PayOAuthRefreshTokenNotFoundException);
    }

    public int hashCode() {
        return 507536445;
    }

    public String toString() {
        return "PayOAuthRefreshTokenNotFoundException";
    }
}

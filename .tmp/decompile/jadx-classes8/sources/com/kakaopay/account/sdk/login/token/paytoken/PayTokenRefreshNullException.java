package com.kakaopay.account.sdk.login.token.paytoken;

import kotlin.Metadata;

/* JADX INFO: compiled from: PayTokenException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakaopay/account/sdk/login/token/paytoken/PayTokenRefreshNullException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayTokenException;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayTokenRefreshNullException extends PayTokenException {
    public PayTokenRefreshNullException() {
        super("토큰 갱신을 실패했습니다.", null);
    }
}

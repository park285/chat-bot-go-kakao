package com.kakaopay.account.sdk.login.token.paytoken;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayTokenException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakaopay/account/sdk/login/token/paytoken/PayFailToSaveTokenException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayTokenException;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayFailToSaveTokenException extends PayTokenException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayFailToSaveTokenException(Throwable th) {
        super("토큰 저장에 실패했습니다. " + th, null);
        Intrinsics.j(th, "throwable");
    }
}

package com.kakaopay.account.sdk.login.token.paytoken;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PayTokenException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakaopay/account/sdk/login/token/paytoken/PayTokenException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "msg", "<init>", "(Ljava/lang/String;)V", "C", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayAccessTokenExpiredException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayFailToRemoveTokenException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayFailToRestoreTokenException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayFailToSaveTokenException;", "Lcom/kakaopay/account/sdk/login/token/paytoken/PayTokenRefreshNullException;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PayTokenException extends Exception {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String msg;

    public /* synthetic */ PayTokenException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public PayTokenException(String str) {
        super(str);
        this.msg = str;
    }
}

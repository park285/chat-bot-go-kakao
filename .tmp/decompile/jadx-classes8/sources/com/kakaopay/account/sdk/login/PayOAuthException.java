package com.kakaopay.account.sdk.login;

import com.kakaopay.shared.error.exception.PayException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PayOAuthException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\u0004\u0005\u0006\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/kakaopay/account/sdk/login/PayOAuthException;", "Lcom/kakaopay/shared/error/exception/PayException;", "<init>", "()V", "Lcom/kakaopay/account/sdk/login/PayOAuthAccessTokenNotFoundException;", "Lcom/kakaopay/account/sdk/login/PayOAuthAccountMoreException;", "Lcom/kakaopay/account/sdk/login/PayOAuthKakaoLoginTypeNotFoundException;", "Lcom/kakaopay/account/sdk/login/PayOAuthRefreshTokenNotFoundException;", "Lcom/kakaopay/account/sdk/login/PayOAuthToAccountSwitching;", "Lcom/kakaopay/account/sdk/login/PayOAuthToAuthPlatformException;", "Lcom/kakaopay/account/sdk/login/PayOAuthToPolicyException;", "Lcom/kakaopay/account/sdk/login/PayOAuthToSameCiException;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PayOAuthException extends PayException {
    public /* synthetic */ PayOAuthException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PayOAuthException() {
    }
}

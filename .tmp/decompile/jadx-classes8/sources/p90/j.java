package p90;

import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoAuthCodeException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "Lp90/i;", "a", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;)Lp90/i;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final i a(PayKakaoTokenAuthEntity payKakaoTokenAuthEntity) {
        Intrinsics.j(payKakaoTokenAuthEntity, "<this>");
        if (payKakaoTokenAuthEntity.getCode().length() > 0) {
            return null;
        }
        String error = payKakaoTokenAuthEntity.getError();
        switch (error.hashCode()) {
            case -847428820:
                if (error.equals("interaction_required")) {
                    return Intrinsics.e(payKakaoTokenAuthEntity.getErrorDescription(), "account has been restricted.") ? new g(payKakaoTokenAuthEntity) : new f(payKakaoTokenAuthEntity);
                }
                break;
            case -837157364:
                if (error.equals("invalid_scope")) {
                    return new h(payKakaoTokenAuthEntity);
                }
                break;
            case -444618026:
                if (error.equals("access_denied")) {
                    return iy0.s.I(payKakaoTokenAuthEntity.getErrorDescription(), "14", false, 2, (Object) null) ? new a(payKakaoTokenAuthEntity) : new b(payKakaoTokenAuthEntity);
                }
                break;
            case 105716260:
                if (error.equals("consent_required")) {
                    return new e(payKakaoTokenAuthEntity);
                }
                break;
        }
        return new l(payKakaoTokenAuthEntity);
    }
}

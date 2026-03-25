package p90;

import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoAuthCodeException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lp90/f;", "Lp90/i;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "response", "<init>", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(PayKakaoTokenAuthEntity payKakaoTokenAuthEntity) {
        super(payKakaoTokenAuthEntity, null);
        Intrinsics.j(payKakaoTokenAuthEntity, "response");
    }
}

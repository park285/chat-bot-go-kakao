package u90;

import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoAuthMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthResponse;", "", "scope", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "a", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthResponse;Ljava/lang/String;)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final PayKakaoTokenAuthEntity a(PayKakaoAuthResponse payKakaoAuthResponse, String str) {
        Intrinsics.j(payKakaoAuthResponse, "<this>");
        String code = payKakaoAuthResponse.getCode();
        if (code == null) {
            code = "";
        }
        String state = payKakaoAuthResponse.getState();
        if (state == null) {
            state = "";
        }
        String error = payKakaoAuthResponse.getError();
        if (error == null) {
            error = "";
        }
        String errorDescription = payKakaoAuthResponse.getErrorDescription();
        return new PayKakaoTokenAuthEntity(code, state, error, errorDescription == null ? "" : errorDescription, str);
    }
}

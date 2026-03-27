package h90;

import com.kakao.sdk.auth.model.OAuthToken;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/sdk/auth/model/OAuthToken;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(Lcom/kakao/sdk/auth/model/OAuthToken;)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final PayKakaoTokenEntity a(OAuthToken oAuthToken) {
        Date dateF;
        String strE;
        Date dateD;
        String strC;
        String str = (oAuthToken == null || (strC = oAuthToken.c()) == null) ? "" : strC;
        long time = 0;
        long time2 = (oAuthToken == null || (dateD = oAuthToken.d()) == null) ? 0L : dateD.getTime();
        String str2 = (oAuthToken == null || (strE = oAuthToken.e()) == null) ? "" : strE;
        if (oAuthToken != null && (dateF = oAuthToken.f()) != null) {
            time = dateF.getTime();
        }
        return new PayKakaoTokenEntity((String) null, str, str2, time, time2, (String) null, (List) null, false, 225, (DefaultConstructorMarker) null);
    }
}

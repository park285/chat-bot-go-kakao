package u90;

import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoTokenAuthResponse;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import p90.PayKakaoAuthTokenEntity;

/* JADX INFO: compiled from: PayKakaoTokenMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoTokenAuthResponse;", "", "scope", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "b", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoTokenAuthResponse;Ljava/lang/String;)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "Lp90/k;", "c", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;)Lp90/k;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(Lp90/k;)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    public static final PayKakaoTokenEntity a(PayKakaoAuthTokenEntity payKakaoAuthTokenEntity) {
        Intrinsics.j(payKakaoAuthTokenEntity, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String accessToken = payKakaoAuthTokenEntity.getAccessToken();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return new PayKakaoTokenEntity((String) null, accessToken, payKakaoAuthTokenEntity.getRefreshToken(), jCurrentTimeMillis + timeUnit.toMillis(payKakaoAuthTokenEntity.getRefreshTokenExpiresIn()), jCurrentTimeMillis + timeUnit.toMillis(payKakaoAuthTokenEntity.getExpiresIn()), (String) null, StringsKt__StringsKt.h1(payKakaoAuthTokenEntity.getScope(), new String[]{" "}, false, 0, 6, (Object) null), false, 33, (DefaultConstructorMarker) null);
    }

    public static final PayKakaoTokenAuthEntity b(PayKakaoTokenAuthResponse payKakaoTokenAuthResponse, String str) {
        Intrinsics.j(payKakaoTokenAuthResponse, "<this>");
        String code = payKakaoTokenAuthResponse.getCode();
        if (code == null) {
            code = "";
        }
        String state = payKakaoTokenAuthResponse.getState();
        if (state == null) {
            state = "";
        }
        String error = payKakaoTokenAuthResponse.getError();
        if (error == null) {
            error = "";
        }
        String errorDescription = payKakaoTokenAuthResponse.getErrorDescription();
        return new PayKakaoTokenAuthEntity(code, state, error, errorDescription == null ? "" : errorDescription, str);
    }

    public static final PayKakaoAuthTokenEntity c(PayKakaoAuthCodeTokenResponse payKakaoAuthCodeTokenResponse) {
        Intrinsics.j(payKakaoAuthCodeTokenResponse, "<this>");
        String tokenType = payKakaoAuthCodeTokenResponse.getTokenType();
        String accessToken = payKakaoAuthCodeTokenResponse.getAccessToken();
        long expiresIn = payKakaoAuthCodeTokenResponse.getExpiresIn();
        String refreshToken = payKakaoAuthCodeTokenResponse.getRefreshToken();
        if (refreshToken == null) {
            refreshToken = "";
        }
        Long refreshTokenExpiresIn = payKakaoAuthCodeTokenResponse.getRefreshTokenExpiresIn();
        long jLongValue = refreshTokenExpiresIn != null ? refreshTokenExpiresIn.longValue() : 0L;
        String scope = payKakaoAuthCodeTokenResponse.getScope();
        return new PayKakaoAuthTokenEntity(tokenType, accessToken, expiresIn, refreshToken, jLongValue, scope == null ? "" : scope);
    }
}

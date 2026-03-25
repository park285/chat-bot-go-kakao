package q90;

import ZB0.e;
import ZB0.f;
import ZB0.k;
import ZB0.o;
import ZB0.t;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayKakaoAuthRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JW\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0013\u001a\u00020\u000f2\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lq90/c;", "", "", "responseType", "clientId", "redirectUri", "prompt", "scope", "state", "Lretrofit2/d;", "Ljava/lang/Void;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/d;", "grantType", "code", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoAuthCodeTokenResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: PayKakaoAuthRemoteDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(c cVar, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshKakaoToken");
            }
            if ((i & 1) != 0) {
                str = "refresh_token";
            }
            return cVar.b(str, str2, str3, continuation);
        }
    }

    @k({"Content-Type: application/x-www-form-urlencoded;charset=UTF-8"})
    @o("oauth/token")
    @e
    Object a(@ZB0.c("grant_type") String str, @ZB0.c("client_id") String str2, @ZB0.c("redirect_uri") String str3, @ZB0.c("code") String str4, Continuation<? super PayKakaoAuthCodeTokenResponse> continuation);

    @k({"Content-Type: application/x-www-form-urlencoded;charset=UTF-8"})
    @o("oauth/token")
    @e
    Object b(@ZB0.c("grant_type") String str, @ZB0.c("client_id") String str2, @ZB0.c("refresh_token") String str3, Continuation<? super PayKakaoAuthCodeTokenResponse> continuation);

    @f("oauth/authorize")
    retrofit2.d<Void> c(@t("response_type") String responseType, @t("client_id") String clientId, @t("redirect_uri") String redirectUri, @t("prompt") String prompt, @t("scope") String scope, @t("state") String state);
}

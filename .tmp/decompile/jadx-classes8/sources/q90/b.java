package q90;

import ZB0.f;
import ZB0.i;
import ZB0.k;
import ZB0.o;
import ZB0.p;
import ZB0.t;
import com.kakaopay.account.sdk.login.data.net.request.PayAccountIdRequest;
import com.kakaopay.account.sdk.login.data.net.request.PayPutTokenTransactionRequest;
import com.kakaopay.account.sdk.login.data.net.request.PayTokenRefreshRequest;
import com.kakaopay.account.sdk.login.data.net.response.PayAccountIdResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayAuthTransactionResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse;
import com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayIndependenceRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0013\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u0013\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001d\u0010\u001bJA\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u001f\u001a\u00020\u001e2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b \u0010!J+\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b#\u0010$J&\u0010&\u001a\u00020%2\b\b\u0001\u0010\u0013\u001a\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b&\u0010\u001b¨\u0006'"}, d2 = {"Lq90/b;", "", "", "sceneType", "xVersion", "Lcom/kakaopay/account/sdk/login/data/net/request/PayTokenRefreshRequest;", "refreshToken", "Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/net/request/PayTokenRefreshRequest;)Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionResponse;", "i", "(Ljava/lang/String;)Lretrofit2/d;", "xPayAccountAccessTokenTransactionId", "Lcom/kakaopay/account/sdk/login/data/net/request/PayPutTokenTransactionRequest;", "putTokenTransactionRequest", "f", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/net/request/PayPutTokenTransactionRequest;Ljava/lang/String;)Lretrofit2/d;", "xTokenTransactionId", "loginType", "", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyTransactionResponse;", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountIdResponse;", "b", "Lcom/kakaopay/account/sdk/login/data/net/request/PayAccountIdRequest;", "payAccountIdRequest", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/net/request/PayAccountIdRequest;Ljava/lang/String;)Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInResponse;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAuthTransactionResponse;", "d", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    @k({"x-authorization: exclude"})
    @f("oauth/api/v3/token/transactions/pay-accounts")
    retrofit2.d<List<PayAccountResponse>> a(@i("x-token-transaction-id") String xTokenTransactionId, @t("login_type") String loginType, @i("x-token-transaction-scene") String sceneType);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/policies/sign-up/confirm")
    Object b(@i("x-token-transaction-id") String str, @i("x-token-transaction-scene") String str2, Continuation<? super PayAccountIdResponse> continuation);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/policies/sign-in/transactions")
    retrofit2.d<PayPolicyTransactionResponse> c(@i("x-token-transaction-id") String xPayAccountAccessTokenTransactionId, @i("x-version") String xVersion, @ZB0.a PayAccountIdRequest payAccountIdRequest, @i("x-token-transaction-scene") String sceneType);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/auth/transactions")
    Object d(@i("x-token-transaction-id") String str, @i("x-token-transaction-scene") String str2, Continuation<? super PayAuthTransactionResponse> continuation);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/policies/sign-in/confirm")
    retrofit2.d<PaySignInResponse> e(@i("x-token-transaction-id") String xTokenTransactionId, @i("x-token-transaction-scene") String sceneType);

    @p("oauth/api/v1/token/transactions")
    @k({"x-authorization: exclude"})
    retrofit2.d<PayTokenTransactionResponse> f(@i("x-token-transaction-id") String xPayAccountAccessTokenTransactionId, @ZB0.a PayPutTokenTransactionRequest putTokenTransactionRequest, @i("x-token-transaction-scene") String sceneType);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/token/oauth/refresh")
    retrofit2.d<PayTokenRefreshResponse> g(@i("x-token-transaction-scene") String sceneType, @i("x-version") String xVersion, @ZB0.a PayTokenRefreshRequest refreshToken);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/policies/sign-up/transactions")
    Object h(@i("x-token-transaction-id") String str, @i("x-token-transaction-scene") String str2, Continuation<? super PayPolicyTransactionResponse> continuation);

    @k({"x-authorization: exclude"})
    @o("oauth/api/v1/token/transactions")
    retrofit2.d<PayTokenTransactionResponse> i(@i("x-token-transaction-scene") String sceneType);
}

package q90;

import ZB0.f;
import ZB0.i;
import ZB0.k;
import com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayPolicyRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lq90/d;", "", "", "tokenTransactionId", "policyTransactionId", "Lretrofit2/d;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyTransactionResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {
    @k({"x-authorization: exclude"})
    @f("pay-account-web/api/policy/v1/request")
    retrofit2.d<PayPolicyTransactionResponse> a(@i("x-token-transaction-id") String tokenTransactionId, @i("x-policy-transaction-id") String policyTransactionId);
}

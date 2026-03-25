package u90;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayTokenEntity;
import com.kakaopay.account.sdk.login.data.net.response.PayPolicyResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse;
import com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p90.PayPolicyEntity;
import p90.PayPolicyTransactionEntity;
import p90.p;

/* JADX INFO: compiled from: PayIndependenceMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "b", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenRefreshResponse;)Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInResponse;", "a", "(Lcom/kakaopay/account/sdk/login/data/net/response/PaySignInResponse;)Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;", "Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "c", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenResponse;)Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyTransactionResponse;", "Lp90/r;", "e", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyTransactionResponse;)Lp90/r;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyResponse;", "Lp90/q;", "d", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyResponse;)Lp90/q;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final PayIndependenceTokenEntity a(PaySignInResponse paySignInResponse) {
        Intrinsics.j(paySignInResponse, "<this>");
        String payAccountId = paySignInResponse.getPayAccountId();
        PayTokenEntity payTokenEntityC = c(paySignInResponse.getAccessToken());
        PayTokenEntity payTokenEntityC2 = c(paySignInResponse.getRefreshToken());
        List<String> listD = paySignInResponse.d();
        if (listD == null) {
            listD = CollectionsKt.emptyList();
        }
        return new PayIndependenceTokenEntity(payAccountId, payTokenEntityC, payTokenEntityC2, false, false, (List) listD, 24, (DefaultConstructorMarker) null);
    }

    public static final PayIndependenceTokenEntity b(PayTokenRefreshResponse payTokenRefreshResponse) {
        Intrinsics.j(payTokenRefreshResponse, "<this>");
        String payAccountId = payTokenRefreshResponse.getPayAccountId();
        PayTokenEntity payTokenEntityC = c(payTokenRefreshResponse.getPayAccessToken());
        PayTokenEntity payTokenEntityC2 = c(payTokenRefreshResponse.getPayRefreshToken());
        List<String> listE = payTokenRefreshResponse.e();
        if (listE == null) {
            listE = CollectionsKt.emptyList();
        }
        return new PayIndependenceTokenEntity(payAccountId, payTokenEntityC, payTokenEntityC2, false, false, (List) listE, 24, (DefaultConstructorMarker) null);
    }

    public static final PayTokenEntity c(PayTokenResponse payTokenResponse) {
        Intrinsics.j(payTokenResponse, "<this>");
        return new PayTokenEntity(payTokenResponse.getToken(), payTokenResponse.getExpiresAt());
    }

    public static final PayPolicyEntity d(PayPolicyResponse payPolicyResponse) {
        return new PayPolicyEntity(p.valueOf(payPolicyResponse.getCode()), payPolicyResponse.getTarget());
    }

    public static final PayPolicyTransactionEntity e(PayPolicyTransactionResponse payPolicyTransactionResponse) {
        List listEmptyList;
        Intrinsics.j(payPolicyTransactionResponse, "<this>");
        String policyTransactionId = payPolicyTransactionResponse.getPolicyTransactionId();
        List<PayPolicyResponse> listB = payPolicyTransactionResponse.b();
        if (listB != null) {
            List<PayPolicyResponse> list = listB;
            listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(d((PayPolicyResponse) it.next()));
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new PayPolicyTransactionEntity(policyTransactionId, listEmptyList);
    }
}

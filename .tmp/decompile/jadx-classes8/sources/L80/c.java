package L80;

import ZB0.f;
import ZB0.o;
import com.kakaopay.account.sameci.data.request.SameCiAuthTransactionIdRequest;
import com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse;
import com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse;
import com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse;
import com.kakaopay.account.sameci.data.response.SameCiSignupLimitResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SameCiRemoteDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\t\u0010\u0004J\u0010\u0010\n\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u0004J\u001a\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"LL80/c;", "", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountCheckResponse;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "f", "g", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountAuthRequestResponse;", "h", "c", "Lcom/kakaopay/account/sameci/data/request/SameCiAuthTransactionIdRequest;", "request", "", "e", "(Lcom/kakaopay/account/sameci/data/request/SameCiAuthTransactionIdRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Lcom/kakaopay/account/sameci/data/response/SameCiSignupLimitResponse;", "a", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {
    @f("api/duplicated-account/v1/signup-limit")
    Object a(Continuation<? super SameCiSignupLimitResponse> continuation);

    @f("api/duplicated-account/v1/check")
    Object b(Continuation<? super SameCiAccountCheckResponse> continuation);

    @o("api/duplicated-account/v1/deactivation-auth/request")
    Object c(Continuation<? super SameCiAccountAuthRequestResponse> continuation);

    @ZB0.b("api/duplicated-account/v1/deactivate")
    Object d(Continuation<? super Unit> continuation);

    @o("api/duplicated-account/v1/auth/confirm")
    Object e(@ZB0.a SameCiAuthTransactionIdRequest sameCiAuthTransactionIdRequest, Continuation<? super Unit> continuation);

    @f("api/duplicated-account/v1/me")
    Object f(Continuation<? super SameCiAccountMeResponse> continuation);

    @f("api/duplicated-account/v1/secure-me")
    Object g(Continuation<? super SameCiAccountMeResponse> continuation);

    @o("api/duplicated-account/v1/auth/request")
    Object h(Continuation<? super SameCiAccountAuthRequestResponse> continuation);
}

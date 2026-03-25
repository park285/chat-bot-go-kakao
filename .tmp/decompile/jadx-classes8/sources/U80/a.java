package U80;

import ZB0.f;
import ZB0.o;
import com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAvailabilityResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingDisplayIdResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRequestResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingUnmaskExistIdResponse;
import com.kakaopay.account.sameci.switching.data.SwitchingAuthConfirmRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayAccountSwitchingDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\b\u0010\u0004J\u0010\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\n\u0010\u0004J\u0010\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\f\u0010\u0004J\u001a\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0013\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0014\u0010\u0004J\u001a\u0010\u0015\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0004¨\u0006\u0018"}, d2 = {"LU80/a;", "", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAvailabilityResponse;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountCheckResponse;", "d", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "f", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "b", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthRequestResponse;", "c", "Lcom/kakaopay/account/sameci/switching/data/SwitchingAuthConfirmRequest;", "request", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthConfirmResponse;", "h", "(Lcom/kakaopay/account/sameci/switching/data/SwitchingAuthConfirmRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingRequestResponse;", "e", "a", "i", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "g", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    @o("api/switch-account/v1/unmask/auth/request")
    Object a(Continuation<? super PayAccountSwitchingAuthRequestResponse> continuation);

    @f("api/switch-account/v1/can-switch")
    Object b(Continuation<? super PayAccountSwitchingCheckConditionResponse> continuation);

    @o("api/switch-account/v1/auth/request")
    Object c(Continuation<? super PayAccountSwitchingAuthRequestResponse> continuation);

    @f("api/duplicated-account/v1/check")
    Object d(Continuation<? super SameCiAccountCheckResponse> continuation);

    @o("api/switch-account/v1/switch")
    Object e(Continuation<? super PayAccountSwitchingRequestResponse> continuation);

    @f("api/switch-account/v1/display-id")
    Object f(Continuation<? super PayAccountSwitchingDisplayIdResponse> continuation);

    @f("api/switch-account/v1/unmask/display-id")
    Object g(Continuation<? super PayAccountSwitchingUnmaskExistIdResponse> continuation);

    @o("api/switch-account/v1/auth/confirm")
    Object h(@ZB0.a SwitchingAuthConfirmRequest switchingAuthConfirmRequest, Continuation<? super PayAccountSwitchingAuthConfirmResponse> continuation);

    @o("api/switch-account/v1/unmask/auth/confirm")
    Object i(@ZB0.a SwitchingAuthConfirmRequest switchingAuthConfirmRequest, Continuation<? super PayAccountSwitchingAuthConfirmResponse> continuation);

    @f("api/switch-account/v1/check")
    Object j(Continuation<? super PayAccountSwitchingAvailabilityResponse> continuation);
}

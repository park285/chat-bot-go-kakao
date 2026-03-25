package W80;

import O80.SameCiAccountCheckEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayAccountSwitchingRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\u0004J\u0010\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\n\u0010\u0004J\u0010\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0013\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0014\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0016H¦@¢\u0006\u0004\b\u0017\u0010\u0004¨\u0006\u0018"}, d2 = {"LW80/h;", "", "LW80/d;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LO80/b;", "d", "LW80/a;", "f", "LW80/e;", "b", "LW80/c;", "c", "", "authTransactionId", "LW80/b;", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LW80/i;", "e", "a", "h", "LW80/f;", "g", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h {
    Object a(Continuation<? super PayAccountSwitchingAuthRequestEntity> continuation);

    Object b(Continuation<? super PayAccountSwitchingCheckConditionEntity> continuation);

    Object c(Continuation<? super PayAccountSwitchingAuthRequestEntity> continuation);

    Object d(Continuation<? super SameCiAccountCheckEntity> continuation);

    Object e(Continuation<? super PayAccountSwitchingRequestEntity> continuation);

    Object f(Continuation<? super AccountSwitchingDisplayIdEntity> continuation);

    Object g(Continuation<? super PayAccountSwitchingExistAccountEntity> continuation);

    Object h(String str, Continuation<? super PayAccountSwitchingAuthConfirmEntity> continuation);

    Object i(String str, Continuation<? super PayAccountSwitchingAuthConfirmEntity> continuation);

    Object j(Continuation<? super PayAccountSwitchingAvailabilityEntity> continuation);
}

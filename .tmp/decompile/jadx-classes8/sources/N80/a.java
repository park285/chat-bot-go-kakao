package N80;

import O80.SameCiAccountAuthRequestEntity;
import O80.SameCiAccountCheckEntity;
import O80.SameCiSignupLimitEntity;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SameCiRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\u0004J\u0010\u0010\n\u001a\u00020\bH¦@¢\u0006\u0004\b\n\u0010\u0004J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH¦@¢\u0006\u0004\b\u0010\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"LN80/a;", "", "LO80/b;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "f", "h", "LO80/a;", "g", "b", "", "authTransactionId", "", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "LO80/c;", "a", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    Object a(Continuation<? super SameCiSignupLimitEntity> continuation);

    Object b(Continuation<? super SameCiAccountAuthRequestEntity> continuation);

    Object c(String str, Continuation<? super Unit> continuation);

    Object d(Continuation<? super Unit> continuation);

    Object e(Continuation<? super SameCiAccountCheckEntity> continuation);

    Object f(Continuation<? super SameCiAccountMeEntity> continuation);

    Object g(Continuation<? super SameCiAccountAuthRequestEntity> continuation);

    Object h(Continuation<? super SameCiAccountMeEntity> continuation);
}

package w90;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayTokenAuthorizationRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lw90/m;", "", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "b", "()Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payToken", "a", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m {
    Object a(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super Unit> continuation);

    PayIndependenceTokenEntity b();

    Object i(Continuation<? super Unit> continuation);
}

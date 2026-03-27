package w90;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p90.PayAccountEntity;

/* JADX INFO: compiled from: PayIndependenceRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0014\u0010\u0013J0\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0019\u0010\u0013J4\u0010\u001b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lw90/h;", "", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "refreshToken", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "h", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xTokenTransactionId", "Lp90/m;", "loginType", "thirdPartyToken", "g", "(Ljava/lang/String;Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "", "Lp90/c;", "i", "(Ljava/lang/String;Lp90/m;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h {
    Object a(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object b(String str, String str2, String str3, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object c(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object d(PaySceneType paySceneType, Continuation<? super String> continuation);

    Object e(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object f(String str, PaySceneType paySceneType, Continuation<? super PayIndependenceTokenEntity> continuation);

    Object g(String str, p90.m mVar, String str2, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object h(PaySceneType paySceneType, String str, String str2, Continuation<? super PayIndependenceTokenEntity> continuation);

    Object i(String str, p90.m mVar, PaySceneType paySceneType, Continuation<? super List<PayAccountEntity>> continuation);
}

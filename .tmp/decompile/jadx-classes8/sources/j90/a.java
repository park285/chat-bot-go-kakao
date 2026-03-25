package j90;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p90.PayAccountEntity;

/* JADX INFO: compiled from: PayOAuthRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0012\u0010\u000eJ\"\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0013\u0010\u000eJ\"\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0014\u0010\u000eJ2\u0010\u0017\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0017\u0010\u0011J0\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lj90/a;", "", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "refreshToken", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "h", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenTransactionId", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "c", "a", "loginType", "thirdPartyToken", "i", "", "Lp90/c;", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    Object a(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object b(String str, String str2, String str3, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object c(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object d(PaySceneType paySceneType, Continuation<? super String> continuation);

    Object e(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object f(String str, PaySceneType paySceneType, Continuation<? super PayIndependenceTokenEntity> continuation);

    Object h(PaySceneType paySceneType, String str, String str2, Continuation<? super PayIndependenceTokenEntity> continuation);

    Object i(String str, String str2, String str3, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object j(String str, String str2, PaySceneType paySceneType, Continuation<? super List<PayAccountEntity>> continuation);
}

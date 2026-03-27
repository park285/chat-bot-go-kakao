package ry0;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p90.PayAccountEntity;
import p90.PayPolicyTransactionEntity;
import p90.m;

/* JADX INFO: renamed from: z90.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayTokenManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u0015\u0010\rJ\"\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u0016\u0010\rJ2\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u001d\u0010\u0014J\"\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H¦@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H&¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\"H&¢\u0006\u0004\b&\u0010$J\u0010\u0010(\u001a\u00020'H¦@¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H&¢\u0006\u0004\b*\u0010+R\u0016\u0010/\u001a\u0004\u0018\u00010,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lz90/a;", "", "", "xVersion", "", "p", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xTokenTransactionId", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp90/m;", "payLoginType", "m", "(Ljava/lang/String;Lp90/m;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "a", "loginType", "thirdPartyToken", "g", "(Ljava/lang/String;Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenTransactionId", "Lp90/c;", "i", "policyTransactionId", "Lp90/r;", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "n", "()Z", "l", "k", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "()V", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "h", "()Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "payToken", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC3343a {
    Object a(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object b(String str, String str2, String str3, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object c(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object d(PaySceneType paySceneType, Continuation<? super String> continuation);

    Object e(String str, PaySceneType paySceneType, Continuation<? super String> continuation);

    Object f(String str, String str2, Continuation<? super PayPolicyTransactionEntity> continuation);

    Object g(String str, m mVar, String str2, PaySceneType paySceneType, Continuation<? super String> continuation);

    PayIndependenceTokenEntity h();

    Object i(String str, m mVar, PaySceneType paySceneType, Continuation<? super List<PayAccountEntity>> continuation);

    void j();

    boolean k();

    boolean l();

    Object m(String str, m mVar, PaySceneType paySceneType, Continuation<? super List<String>> continuation);

    boolean n();

    Object o(Continuation<? super Unit> continuation);

    Object p(String str, Continuation<? super List<String>> continuation);
}

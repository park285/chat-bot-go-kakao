package ry0;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: k90.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountPreferenceStorageV2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0011\u0010\rJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH¦@¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH&¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\nH&¢\u0006\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lk90/d;", "", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "token", "", "p", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "", "meHash", "d", "(Ljava/lang/String;)V", "b", "()Ljava/lang/String;", "type", "f", "e", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "n", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "key", "o", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()V", "m", "g", "a", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2882d {
    String a();

    String b();

    void d(String meHash);

    String e();

    void f(String type);

    void g();

    Object h(String str, String str2, Continuation<? super Unit> continuation);

    Object i(Continuation<? super PayIndependenceTokenEntity> continuation);

    Object j(Continuation<? super PayIndependenceTokenEntity> continuation);

    Object k(Continuation<? super PayKakaoTokenEntity> continuation);

    void l();

    String m();

    Object n(PayKakaoTokenEntity payKakaoTokenEntity, Continuation<? super Unit> continuation);

    Object o(String str, Continuation<? super String> continuation);

    Object p(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super Unit> continuation);
}

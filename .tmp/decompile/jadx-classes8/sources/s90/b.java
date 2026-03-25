package s90;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayAccountPreferenceStorage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\r\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\u0010\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0013\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0016\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0019\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Ls90/b;", "", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "payToken", "b", "d", "meHash", "getUuid", "m", "uuid", "e", "f", "loginType", "c", "k", "kakaoToken", "a", "l", "clientUserId", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    String a();

    String b();

    String c();

    void d(String str);

    String e();

    void f(String str);

    String getUuid();

    String h();

    Object i(Continuation<? super Unit> continuation);

    void j(String str);

    void k(String str);

    void l(String str);

    void m(String str);
}

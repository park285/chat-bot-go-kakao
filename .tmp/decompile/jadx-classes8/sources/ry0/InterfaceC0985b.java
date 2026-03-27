package ry0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: renamed from: Rq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Me.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H¦@¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0018R\u0014\u0010#\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018R\u0014\u0010%\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001b\u0082\u0001\u0001&¨\u0006'"}, d2 = {"LRq/b;", "", "", "d", "()V", "", "userId", "k", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(J)Z", "accountId", "e", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "country", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserId", "()J", "l", "c", "()Z", "isAccountAvailable", "m", "()Ljava/lang/String;", "Luy0/g;", "j", "()Luy0/g;", "countryAsFlow", "i", "isKoreanUser", "g", "isJapanUser", "a", "localeText", "LRq/c;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0985b {
    String a();

    Object b(String str, Continuation<? super Unit> continuation);

    boolean c();

    void d();

    Object e(long j, Continuation<? super Unit> continuation);

    Object f(Continuation<? super Unit> continuation);

    boolean g();

    long getUserId();

    boolean h(long userId);

    boolean i();

    g<String> j();

    Object k(long j, Continuation<? super Unit> continuation);

    long l();

    String m();
}

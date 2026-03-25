package ry0;

import Kp.o;
import ir.InterfaceC2829a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: dr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ@\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0015\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b2\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0002\"\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ldr/b;", "LKp/o;", "", "Lir/a;", "snapshots", "", "d", "([Lir/a;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageId", "", "actionId", "", "metaData", "", "timeStamp", "e", "(Ljava/lang/String;ILjava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "g", "b", "f", "(Ljava/lang/String;)V", "excludedPageIds", "", "h", "([Ljava/lang/String;)Ljava/util/List;", "i", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1926b extends o {
    Object a(Continuation<? super Boolean> continuation);

    Object b(Continuation<? super Unit> continuation);

    Object c(Continuation<? super Unit> continuation);

    void d(InterfaceC2829a... snapshots);

    Object e(String str, int i, Map<String, String> map, long j, Continuation<? super Unit> continuation);

    void f(String pageId);

    Object g(Continuation<? super Unit> continuation);

    List<String> h(String... excludedPageIds);

    void i();
}

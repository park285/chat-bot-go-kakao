package fr;

import java.util.List;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: S2EventLocalDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lfr/e;", "", "Lfr/a;", "dao", "<init>", "(Lfr/a;)V", "Ljava/util/Queue;", "Lfr/d;", "queue", "", "c", "(Ljava/util/Queue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "maxEventCount", "", "b", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfr/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2517a dao;

    public e(InterfaceC2517a interfaceC2517a) {
        Intrinsics.j(interfaceC2517a, "dao");
        this.dao = interfaceC2517a;
    }

    public final Object a(List<Long> list, Continuation<? super Unit> continuation) {
        if (list.isEmpty()) {
            return Unit.a;
        }
        Object objE = this.dao.e(list, continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }

    public final Object b(int i, Continuation<? super List<S2EventEntity>> continuation) {
        return this.dao.b(i, continuation);
    }

    public final Object c(Queue<S2EventEntity> queue, Continuation<? super Unit> continuation) {
        Object objA = this.dao.a(queue, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }
}

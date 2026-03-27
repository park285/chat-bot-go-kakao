package Pr;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UserSyncEventHub.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"LPr/e;", "", "<init>", "()V", "LPr/a;", "event", "", "a", "(LPr/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LPr/h;", "subscriber", "b", "(LPr/h;)V", "LPr/h;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public h<? super a> subscriber;

    public final Object a(a aVar, Continuation<? super Unit> continuation) {
        h<? super a> hVar = this.subscriber;
        if (hVar == null) {
            return Unit.a;
        }
        Object objA = hVar.a(aVar, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final void b(h<? super a> subscriber) {
        this.subscriber = subscriber;
    }
}

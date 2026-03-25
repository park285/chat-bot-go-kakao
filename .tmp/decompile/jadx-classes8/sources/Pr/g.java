package Pr;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserSyncEventPublisher.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LPr/g;", "LPr/f;", "LPr/a;", "LPr/e;", "eventHub", "<init>", "(LPr/e;)V", "event", "", "b", "(LPr/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "LPr/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g implements f<a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final e eventHub;

    public g(e eVar) {
        Intrinsics.j(eVar, "eventHub");
        this.eventHub = eVar;
    }

    @Override // Pr.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object a(a aVar, Continuation<? super Unit> continuation) {
        Object objA = this.eventHub.a(aVar, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }
}

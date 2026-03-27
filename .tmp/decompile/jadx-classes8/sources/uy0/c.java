package uy0;

import Es.a;
import android.content.Intent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC0671k;

/* JADX INFO: compiled from: DummyDrawerConnection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJD\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LAs/c;", "LEs/a;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "b", "(Landroid/content/Intent;)Z", "LFp/k;", "a", "(Landroid/content/Intent;)LFp/k;", "", "chatId", "", "", "faceFileIds", "origin", "bot", "bundled", "d", "(JLjava/util/List;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cloudObjectIds", "", "c", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements a {
    public static final c a = new c();

    @Override // Es.a
    public AbstractC0671k a(Intent intent) {
        Intrinsics.j(intent, "intent");
        return null;
    }

    @Override // Es.a
    public boolean b(Intent intent) {
        Intrinsics.j(intent, "intent");
        return false;
    }

    @Override // Es.a
    public Object c(long j, List<String> list, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Es.a
    public Object d(long j, List<String> list, boolean z, boolean z2, boolean z3, Continuation<? super List<Long>> continuation) {
        return CollectionsKt.emptyList();
    }
}

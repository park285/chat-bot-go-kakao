package ry0;

import Yt.CreateExpiringMediaItemParams;
import Yt.ExpiringMediaAlarmLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: renamed from: Zt.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ.\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"LZt/a;", "", "Luy0/g;", "", "LYt/d;", "c", "()Luy0/g;", "", "id", "g", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "LYt/a;", "paramsList", "", "maxLimit", "", "e", "(JLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "b", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1576a {
    Object b(boolean z, Continuation<? super Unit> continuation);

    g<List<ExpiringMediaAlarmLog>> c();

    Object d(Continuation<? super Unit> continuation);

    Object e(long j, List<CreateExpiringMediaItemParams> list, int i, Continuation<? super Unit> continuation);

    Object f(Continuation<? super Boolean> continuation);

    Object g(long j, Continuation<? super ExpiringMediaAlarmLog> continuation);
}

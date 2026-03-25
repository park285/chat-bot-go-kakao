package as;

import cs.ExpiringMediaAlarmLogChatLogMapperEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\rH'¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\nH§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0014H§@¢\u0006\u0004\b\u001f\u0010\u001b¨\u0006 "}, d2 = {"Las/O;", "", "Lcs/l;", "alarmLog", "", "f", "(Lcs/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcs/k;", "list", "", "e", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "Las/S;", "i", "()Luy0/g;", "alarmLogId", "d", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "read", "b", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maxRows", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface O {
    Object a(Continuation<? super Unit> continuation);

    Object b(boolean z, Continuation<? super Unit> continuation);

    Object c(int i, Continuation<? super Unit> continuation);

    Object d(long j, Continuation<? super S> continuation);

    Object e(List<ExpiringMediaAlarmLogChatLogMapperEntity> list, Continuation<? super Unit> continuation);

    Object f(cs.l lVar, Continuation<? super Long> continuation);

    uy0.g<Integer> g();

    Object h(Continuation<? super Boolean> continuation);

    uy0.g<List<S>> i();
}

package as;

import cs.CallLogEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0006J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH'¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Las/a;", "", "Lcs/a;", "callLogEntity", "", "b", "(Lcs/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/p0;", "", "g", "()Landroidx/paging/p0;", "", "chatRoomId", "d", "(J)Landroidx/paging/p0;", "", "f", "()Ljava/util/List;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "callLogId", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1624a {
    Object a(CallLogEntity callLogEntity, Continuation<? super Unit> continuation);

    Object b(CallLogEntity callLogEntity, Continuation<? super Unit> continuation);

    int c();

    androidx.paging.p0<Integer, CallLogEntity> d(long chatRoomId);

    Object e(long j, Continuation<? super Unit> continuation);

    List<CallLogEntity> f();

    androidx.paging.p0<Integer, CallLogEntity> g();

    Object h(Continuation<? super CallLogEntity> continuation);
}

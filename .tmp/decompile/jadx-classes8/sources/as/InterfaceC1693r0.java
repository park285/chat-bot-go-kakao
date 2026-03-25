package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecentSentFileDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\nJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H§@¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Las/r0;", "", "Lcs/D;", "entity", "", "g", "(Lcs/D;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "messageId", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatLogId", "e", "chatId", "h", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "", "f", "()Luy0/g;", "", "expireDay", "b", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1693r0 {
    Object a(Continuation<? super Unit> continuation);

    Object b(int i, Continuation<? super Unit> continuation);

    Object c(long j, Continuation<? super Unit> continuation);

    Object d(int i, Continuation<? super Unit> continuation);

    Object e(long j, Continuation<? super Unit> continuation);

    uy0.g<List<cs.D>> f();

    Object g(cs.D d, Continuation<? super Unit> continuation);

    Object h(long j, Continuation<? super Unit> continuation);
}

package as;

import cs.C1915b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogBookmarkDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\f2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\tH'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019H§@¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Las/e;", "", "Lcs/b;", "bookmark", "", "j", "(Lcs/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chatId", "", "f", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "h", "(J)Luy0/g;", "chatLogId", "k", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(J)V", "chatLogIds", "e", "(Ljava/util/List;)V", "c", "d", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookmarkId", "", "memo", "b", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "max", "i", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1632e {
    void a(long chatLogId);

    Object b(long j, String str, Continuation<? super Unit> continuation);

    void c(long chatLogId);

    void d(long chatId);

    void e(List<Long> chatLogIds);

    Object f(long j, Continuation<? super List<C1915b>> continuation);

    Object g(Continuation<? super Integer> continuation);

    uy0.g<List<C1915b>> h(long chatId);

    Object i(int i, int i2, Continuation<? super Integer> continuation);

    Object j(C1915b c1915b, Continuation<? super Unit> continuation);

    Object k(long j, long j2, Continuation<? super C1915b> continuation);
}

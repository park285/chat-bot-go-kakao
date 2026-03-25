package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatThreadDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H'¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH§@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0019H'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H'¢\u0006\u0004\b#\u0010 J'\u0010&\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H'¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Las/u;", "", "Lq00/a;", "chatThread", "", "m", "(Lq00/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatId", "", "listSize", "Luy0/g;", "", "f", "(JI)Luy0/g;", "i", "c", "(I)Luy0/g;", "threadId", "a", "(JJ)Luy0/g;", "d", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "threadIds", "g", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "Lz5/j;", "query", "k", "(Lz5/j;)I", "e", "()V", "l", "(J)V", "h", "", "enabled", "j", "(JJZ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1696u {
    uy0.g<q00.a> a(long chatId, long threadId);

    Object b(long j, long j2, Continuation<? super Unit> continuation);

    uy0.g<List<q00.a>> c(int listSize);

    Object d(long j, long j2, Continuation<? super q00.a> continuation);

    void e();

    uy0.g<List<q00.a>> f(long chatId, int listSize);

    Object g(long j, List<Long> list, Continuation<? super List<q00.a>> continuation);

    void h();

    uy0.g<List<q00.a>> i(long chatId, int listSize);

    void j(long chatId, long threadId, boolean enabled);

    int k(z5.j query);

    void l(long chatId);

    Object m(q00.a aVar, Continuation<? super Long> continuation);
}

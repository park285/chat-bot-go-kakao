package as;

import cs.C1919f;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogSearchDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0003H'¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H'¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rH'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H'¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H'¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H§@¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Las/o;", "", "", "", "ids", "", "c", "(Ljava/util/List;)V", "chatLogId", "a", "(J)V", "chatId", "e", "Lcs/f;", "list", "j", "entity", "h", "(Lcs/f;)V", "", "b", "()I", "f", "()J", "d", "()V", "Lz5/j;", "simpleQuery", "g", "(Lz5/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "keyword", "limit", "offset", "i", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1687o {
    void a(long chatLogId);

    int b();

    void c(List<Long> ids);

    void d();

    void e(long chatId);

    long f();

    Object g(z5.j jVar, Continuation<? super List<C1919f>> continuation);

    void h(C1919f entity);

    Object i(String str, int i, int i2, Continuation<? super List<C1919f>> continuation);

    void j(List<C1919f> list);
}

package ry0;

import cs.I;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: gs.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UrlLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H'¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0014\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0018\u0010\u0012J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0019\u0010\u001aJV\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0005H§@¢\u0006\u0004\b#\u0010$J7\u0010%\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H'¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lgs/p;", "", "", "", "ids", "", "c", "(Ljava/util/List;)I", "id", "a", "(J)I", "chatRoomId", "", "i", "(J)V", "Lcs/I;", "linkUrlEntity", "g", "(Lcs/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entity", "j", "entities", "b", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "date", "", "keyword", "", "isNext", "sortKey", "limit", "f", "(Ljava/util/List;JILjava/lang/String;ZJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/util/List;JILjava/lang/String;)J", "h", "(J)Ljava/lang/Long;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2555p {
    int a(long id);

    Object b(List<I> list, Continuation<? super Unit> continuation);

    int c(List<Long> ids);

    Object d(Continuation<? super List<Long>> continuation);

    long e(List<Long> ids, long userId, int date, String keyword);

    Object f(List<Long> list, long j, int i, String str, boolean z, long j2, int i2, Continuation<? super List<I>> continuation);

    Object g(I i, Continuation<? super Unit> continuation);

    Long h(long chatRoomId);

    void i(long chatRoomId);

    Object j(I i, Continuation<? super Unit> continuation);

    Object k(I i, Continuation<? super Unit> continuation);
}

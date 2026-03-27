package qs;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OpenLinkBaseRoomDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001c\u0010\u0006\u001a\u00020\u00052\u000b\u0010\u0004\u001a\u00078\u0000¢\u0006\u0002\b\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\t\u001a\u00020\b2\u000b\u0010\u0004\u001a\u00078\u0000¢\u0006\u0002\b\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\t\u0018\u00018\u0000¢\u0006\u0002\b\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00030\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lqs/a;", "T", "", "Lkotlin/jvm/JvmSuppressWildcards;", "t", "", "e", "(Ljava/lang/Object;)J", "", "d", "(Ljava/lang/Object;)I", "primaryKey", "b", "(J)I", "get", "(J)Ljava/lang/Object;", "", "getAll", "()Ljava/util/List;", "", "a", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a<T> {
    void a();

    int b(long primaryKey);

    int d(T t);

    long e(T t);

    T get(long primaryKey);

    List<T> getAll();
}

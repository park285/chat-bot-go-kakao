package Rr;

import Qr.BlockedUser;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: compiled from: BlockedUserRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\u0010H&¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00102\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LRr/a;", "", "", "userId", "", "i", "(J)Z", "d", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/a;", "f", "(J)LQr/a;", "j", "Luy0/g;", "e", "()Luy0/g;", "g", "c", "(J)Luy0/g;", "full", "isPlusFull", "addList", "deleteIds", "deletePlusIds", "b", "(ZZLjava/util/List;Ljava/util/List;Ljava/util/List;)Z", "", "a", "()Ljava/util/Map;", "allBlockUser", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    Map<Long, BlockedUser> a();

    boolean b(boolean full, boolean isPlusFull, List<BlockedUser> addList, List<Long> deleteIds, List<Long> deletePlusIds);

    g<BlockedUser> c(long userId);

    Object d(long j, Continuation<? super Boolean> continuation);

    g<List<Long>> e();

    @Deprecated
    BlockedUser f(long userId);

    g<List<BlockedUser>> g();

    Object h(Continuation<? super List<Long>> continuation);

    @Deprecated
    boolean i(long userId);

    Object j(long j, Continuation<? super BlockedUser> continuation);
}

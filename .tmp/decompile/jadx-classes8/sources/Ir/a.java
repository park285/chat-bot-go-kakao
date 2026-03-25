package Ir;

import Kr.BlockedUserEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BlockedUserDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u0003J\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u000fH'¢\u0006\u0004\b\u0013\u0010\u0011J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f2\u0006\u0010\u0016\u001a\u00020\u0005H'¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0012H'¢\u0006\u0004\b\u001c\u0010\u001dJI\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"LIr/a;", "", "<init>", "()V", "", "", "userIds", "", "a", "(Ljava/util/List;)V", "", "userType", "b", "(I)V", "c", "Luy0/g;", "d", "()Luy0/g;", "LKr/a;", "e", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "g", "(J)Luy0/g;", "h", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockUser", "i", "(LKr/a;)V", "", "full", "isPlusFull", "addList", "deleteIds", "deletePlusIds", "j", "(ZZLjava/util/List;Ljava/util/List;Ljava/util/List;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class a {
    public abstract void a(List<Long> userIds);

    public abstract void b(int userType);

    public abstract void c();

    public abstract uy0.g<List<Long>> d();

    public abstract uy0.g<List<BlockedUserEntity>> e();

    public abstract Object f(Continuation<? super List<Long>> continuation);

    public abstract uy0.g<BlockedUserEntity> g(long userId);

    public abstract Object h(long j, Continuation<? super BlockedUserEntity> continuation);

    public abstract void i(BlockedUserEntity blockUser);

    public boolean j(boolean full, boolean isPlusFull, List<BlockedUserEntity> addList, List<Long> deleteIds, List<Long> deletePlusIds) {
        Intrinsics.j(addList, "addList");
        Intrinsics.j(deleteIds, "deleteIds");
        Intrinsics.j(deletePlusIds, "deletePlusIds");
        if (full) {
            c();
        } else if (!deleteIds.isEmpty()) {
            a(deleteIds);
        }
        if (isPlusFull) {
            b(1);
        } else if (!deletePlusIds.isEmpty()) {
            a(deletePlusIds);
        }
        Iterator<T> it = addList.iterator();
        while (it.hasNext()) {
            i((BlockedUserEntity) it.next());
        }
        return true;
    }
}

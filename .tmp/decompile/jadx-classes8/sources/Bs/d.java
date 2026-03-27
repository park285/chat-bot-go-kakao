package Bs;

import cs.J;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ls.v;
import ry0.C2730t;

/* JADX INFO: compiled from: IWarehouseInfoManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00022\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b!\u0010\u0016J\u001f\u0010#\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010\u0016J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010\u0016J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010\u0016J\u0017\u0010(\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b(\u0010\u0016R$\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"LBs/d;", "", "", "", "chatIds", "", "n", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatId", "", "getChatFlag", "o", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "()V", "Lcs/J;", "a", "(J)Lcs/J;", "chatLogId", "b", "(JJ)V", "g", "(J)Z", "", "f", "(J)Ljava/util/List;", "Lhp/t;", "chatRoom", "Lls/v;", "meta", "linkId", "e", "(Lhp/t;Lls/v;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "userId", "d", "(JJ)Z", "j", "c", "l", "k", "h", "()Ljava/util/List;", "setInfoList", "(Ljava/util/List;)V", "infoList", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: IWarehouseInfoManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(d dVar, long j, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateInfo");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return dVar.o(j, z, continuation);
        }
    }

    J a(long chatId);

    void b(long chatId, long chatLogId);

    boolean c(long chatId);

    boolean d(long chatId, long userId);

    Object e(C2730t c2730t, v vVar, long j, Continuation<? super Unit> continuation);

    List<String> f(long chatId);

    boolean g(long chatId);

    List<J> h();

    void i();

    boolean j(long chatId);

    boolean k(long chatId);

    boolean l(long chatId);

    boolean m(long chatId);

    Object n(List<Long> list, Continuation<? super Unit> continuation);

    Object o(long j, boolean z, Continuation<? super Unit> continuation);
}

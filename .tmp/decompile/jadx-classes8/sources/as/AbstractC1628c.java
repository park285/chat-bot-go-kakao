package as;

import cs.ChatRoomEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0017\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH!¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fH§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H'¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u001aH'¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u001aH'¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\fH§@¢\u0006\u0004\b\u001e\u0010\u0017J\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u001aH'¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\fH§@¢\u0006\u0004\b \u0010\u0017J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH'¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020%H'¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b+\u0010\u0012J\u0019\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020%H'¢\u0006\u0004\b0\u00101J)\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020%H'¢\u0006\u0004\b4\u00105J!\u00107\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u00020\n2\u0006\u00103\u001a\u00020%H'¢\u0006\u0004\b7\u00108J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010&\u001a\u00020%H§@¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H'¢\u0006\u0004\b;\u0010\u0003¨\u0006<"}, d2 = {"Las/c;", "", "<init>", "()V", "Lcs/g;", "chat", "", "t", "(Lcs/g;)V", "b", "", "chatId", "", "a", "(J)I", "lessChatId", "", "m", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LKw0/v;", "c", "()LKw0/v;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()Ljava/util/List;", "Luy0/g;", "g", "()Luy0/g;", "k", "j", "s", "r", "limit", "offset", "e", "(II)Ljava/util/List;", "", "type", "i", "(Ljava/lang/String;)Lcs/g;", "h", "(J)Lcs/g;", "n", "o", "(J)Ljava/lang/Long;", "dbId", "meta", "v", "(JLjava/lang/String;)V", "type2", "userId", "q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcs/g;", "linkId", "p", "(JLjava/lang/String;)Lcs/g;", "l", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1628c {
    public static final int a = 0;

    public abstract int a(long chatId);

    public abstract void b();

    public abstract Kw0.v<List<ChatRoomEntity>> c();

    public abstract List<ChatRoomEntity> d();

    public abstract List<ChatRoomEntity> e(int limit, int offset);

    public abstract Object f(Continuation<? super Integer> continuation);

    public abstract uy0.g<List<ChatRoomEntity>> g();

    public abstract ChatRoomEntity h(long chatId);

    public abstract ChatRoomEntity i(String type);

    public abstract Object j(Continuation<? super Integer> continuation);

    public abstract uy0.g<List<ChatRoomEntity>> k();

    public abstract Object l(String str, Continuation<? super List<Long>> continuation);

    public abstract Object m(long j, Continuation<? super List<Long>> continuation);

    public abstract Object n(long j, Continuation<? super ChatRoomEntity> continuation);

    public abstract Long o(long chatId);

    public abstract ChatRoomEntity p(long linkId, String userId);

    public abstract ChatRoomEntity q(String type, String type2, String userId);

    public abstract Object r(Continuation<? super Integer> continuation);

    public abstract uy0.g<List<ChatRoomEntity>> s();

    public abstract void t(ChatRoomEntity chat);

    public abstract void u();

    public abstract void v(long dbId, String meta);
}

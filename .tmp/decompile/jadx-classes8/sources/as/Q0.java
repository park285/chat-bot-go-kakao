package as;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WarehouseInfoDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H'¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H'¢\u0006\u0004\b \u0010\u0015J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H'¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010%\u001a\u00020!H'¢\u0006\u0004\b&\u0010$J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020!H'¢\u0006\u0004\b(\u0010$J'\u0010+\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0007H'¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010-\u001a\u00020!H'¢\u0006\u0004\b.\u0010$JR\u00105\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010/\u001a\u00020!2\b\u00100\u001a\u0004\u0018\u00010!2\u0006\u00101\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00102\u001a\u00020!2\u0006\u00104\u001a\u0002032\u0006\u0010\u001f\u001a\u00020\u0007H§@¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Las/Q0;", "", "Lcs/J;", "info", "", "n", "(Lcs/J;)V", "", "chatId", "a", "(J)V", "Landroidx/lifecycle/H;", "", "getAll", "()Landroidx/lifecycle/H;", "d", "()Ljava/util/List;", "h", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatLogId", "g", "(JJ)V", "b", "", "accessiblePrevChat", "m", "(JZ)V", "Ldw/e;", "aiChatBotManagementRole", "j", "(JLdw/e;)V", "createAt", "f", "", "warehouseBackupStatus", "i", "(JLjava/lang/String;)V", "permission", "e", "staffIds", "o", "pinCode", "expiredAt", "c", "(JLjava/lang/String;J)V", "restrictions", "k", "name", "description", "hostId", "status", "", "revision", "l", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Q0 {
    void a(long chatId);

    void b(long chatId, long chatLogId);

    void c(long chatId, String pinCode, long expiredAt);

    List<cs.J> d();

    void e(long chatId, String permission);

    void f(long chatId, long createAt);

    void g(long chatId, long chatLogId);

    androidx.lifecycle.H<List<cs.J>> getAll();

    Object h(long j, Continuation<? super cs.J> continuation);

    void i(long chatId, String warehouseBackupStatus);

    void j(long chatId, dw.e aiChatBotManagementRole);

    void k(long chatId, String restrictions);

    Object l(long j, String str, String str2, String str3, boolean z, String str4, int i, long j2, Continuation<? super Unit> continuation);

    void m(long chatId, boolean accessiblePrevChat);

    void n(cs.J info);

    void o(long chatId, String staffIds);
}

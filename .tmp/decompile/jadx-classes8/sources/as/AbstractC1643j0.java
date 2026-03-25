package as;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: as.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenChatBotCommandDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0010\u001a\u00020\u000eH'¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000eH'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Las/j0;", "", "<init>", "()V", "Lcs/y;", "openChatBotCommandEntity", "", "g", "(Lcs/y;)V", "h", "", "commandId", "a", "(Ljava/lang/String;)V", "", "chatRoomId", "linkId", "b", "(JJ)V", "c", "(J)V", "", "e", "(J)Ljava/util/List;", "commandName", "f", "(Ljava/lang/String;J)Ljava/util/List;", "d", "(Ljava/lang/String;)Lcs/y;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1643j0 {
    public static final int a = 0;

    public abstract void a(String commandId);

    public abstract void b(long chatRoomId, long linkId);

    public abstract void c(long chatRoomId);

    public abstract cs.y d(String commandId);

    public abstract List<cs.y> e(long linkId);

    public abstract List<cs.y> f(String commandName, long linkId);

    public abstract void g(cs.y openChatBotCommandEntity);

    public abstract void h(cs.y openChatBotCommandEntity);
}

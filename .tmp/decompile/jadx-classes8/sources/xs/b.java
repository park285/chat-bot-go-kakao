package xs;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import lM.c;
import ry0.C2730t;

/* JADX INFO: compiled from: IWarehouseLostChatLogManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J<\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lxs/b;", "", "Lhp/t;", "chatRoom", "", "startId", "endId", "LlM/c;", "chatLogList", "", "markVFiled", "", "c", "(Lhp/t;JJLlM/c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatRoomId", "lastLogId", "d", "(JLhp/t;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IWarehouseLostChatLogManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(b bVar, C2730t c2730t, long j, long j2, c cVar, boolean z, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return bVar.c(c2730t, j, j2, cVar, (i & 16) != 0 ? false : z, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAndAddLostChatLogs");
        }
    }

    Object c(C2730t c2730t, long j, long j2, c cVar, boolean z, Continuation<? super Unit> continuation);

    Object d(long j, C2730t c2730t, long j2, Continuation<? super Unit> continuation);
}

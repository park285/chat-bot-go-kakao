package Es;

import android.content.Intent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ry0.AbstractC0671k;

/* JADX INFO: compiled from: IDrawerConnectionManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\fH¦@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LEs/a;", "", "Landroid/content/Intent;", "intent", "", "b", "(Landroid/content/Intent;)Z", "LFp/k;", "a", "(Landroid/content/Intent;)LFp/k;", "", "chatId", "", "", "faceFileIds", "origin", "bot", "bundled", "d", "(JLjava/util/List;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cloudObjectIds", "", "c", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: Es.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IDrawerConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0021a {
        public static /* synthetic */ Object a(a aVar, long j, List list, boolean z, boolean z2, boolean z3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transferFaceFiles");
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            return aVar.d(j, list, z, z2, z3, continuation);
        }
    }

    AbstractC0671k a(Intent intent);

    boolean b(Intent intent);

    Object c(long j, List<String> list, Continuation<? super Unit> continuation);

    Object d(long j, List<String> list, boolean z, boolean z2, boolean z3, Continuation<? super List<Long>> continuation);
}

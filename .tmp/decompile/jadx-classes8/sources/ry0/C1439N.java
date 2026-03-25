package ry0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: renamed from: Yr.N, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDatabaseExecutor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "Ljava/util/concurrent/Future;", "b", "(Ljava/util/concurrent/Future;)Ljava/lang/Object;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1439N {
    public static final <T> T b(Future<T> future) throws Throwable {
        try {
            return future.get();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }
}

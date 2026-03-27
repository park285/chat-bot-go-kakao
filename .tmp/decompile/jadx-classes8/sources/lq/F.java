package lq;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.time.Duration;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001a\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Llq/F;", "R", "", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface F<R> {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(F f, long j, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute-VtjQ1oo");
            }
            if ((i & 1) != 0) {
                j = Duration.D.c();
            }
            return f.a(j, continuation);
        }
    }

    Object a(long j, Continuation<? super R> continuation);
}

package eq;

import eq.AbstractC1996l2;
import kotlin.Metadata;

/* JADX INFO: compiled from: TrailerResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Leq/G2;", "", "Leq/l2;", "getStatus", "()Leq/l2;", "status", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface G2 {

    /* JADX INFO: compiled from: TrailerResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static boolean a(G2 g2) {
            return g2.getStatus() instanceof AbstractC1996l2.Error;
        }
    }

    AbstractC1996l2 getStatus();
}

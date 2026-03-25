package L80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: PaySameCiInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LL80/a;", "Lokhttp3/Interceptor;", "", "tokenTransactionId", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "a", "Ljava/lang/String;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String tokenTransactionId;

    public a(String str) {
        Intrinsics.j(str, "tokenTransactionId");
        this.tokenTransactionId = str;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.j(chain, "chain");
        Request.a aVarNewBuilder = chain.request().newBuilder();
        aVarNewBuilder.g("x-token-transaction-id", this.tokenTransactionId);
        return chain.proceed(aVarNewBuilder.b());
    }
}

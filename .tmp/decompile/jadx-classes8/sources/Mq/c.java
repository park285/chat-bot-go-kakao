package Mq;

import com.kakao.talk.core.net.okhttp.exception.HttpServerException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.m;

/* JADX INFO: compiled from: DefaultResponseErrorInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LMq/c;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements Interceptor {
    public Response intercept(Interceptor.Chain chain) throws HttpServerException {
        String strO;
        Intrinsics.j(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        if (responseProceed.isSuccessful()) {
            return responseProceed;
        }
        m mVarBody = responseProceed.body();
        int iCode = responseProceed.code();
        if (mVarBody == null || (strO = mVarBody.o()) == null) {
            strO = "";
        }
        throw new HttpServerException(iCode, strO);
    }
}

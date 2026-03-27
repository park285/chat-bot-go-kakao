package Mq;

import android.os.Build;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: DefaultRequestInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LMq/b;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "a", "()Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements Interceptor {
    public final String a() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "KT/%s An/%s %s", Arrays.copyOf(new Object[]{"26.2.1", Build.VERSION.RELEASE, Locale.getDefault().getLanguage()}, 3));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().g("Accept-Language", r50.h.a.a()).g("User-Agent", a()).b());
    }
}

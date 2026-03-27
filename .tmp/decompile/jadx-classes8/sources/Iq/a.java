package Iq;

import Mq.g;
import android.content.Context;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import r50.h;
import uz0.f;
import uz0.l;

/* JADX INFO: compiled from: Client.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "a", "(Landroid/content/Context;)Lokhttp3/OkHttpClient;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: Iq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "okhttp3/OkHttpClient$Builder$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension
    public static final class C0049a implements Interceptor {
        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.j(chain, "chain");
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(Locale.US, "%s/%s/%s", Arrays.copyOf(new Object[]{"android", "26.2.1", h.a.a()}, 3));
            Intrinsics.i(str, "format(...)");
            return chain.proceed(chain.request().newBuilder().a("User-Agent", str).b());
        }
    }

    public static final OkHttpClient a(Context context) {
        Intrinsics.j(context, "context");
        X509TrustManager x509TrustManagerB = Pq.b.b(context, null, 0, null, 7, null);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.sslSocketFactory(Pq.a.a(x509TrustManagerB), x509TrustManagerB);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(60L, timeUnit);
        builder.readTimeout(60L, timeUnit);
        builder.writeTimeout(60L, timeUnit);
        builder.connectionPool(new f(0, 5L, TimeUnit.MINUTES));
        builder.protocols(i.listOf(l.HTTP_1_1));
        g.a.a(builder);
        builder.addInterceptor(new C0049a());
        return builder.build();
    }
}

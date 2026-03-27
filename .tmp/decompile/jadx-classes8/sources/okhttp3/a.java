package okhttp3;

import Jz0.a;
import Lq.b;
import Mq.c;
import Mq.e;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import uz0.f;
import uz0.h;
import uz0.j;
import vz0.d;

/* JADX INFO: compiled from: DefaultOkHttpClientFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012Jk\u0010\u0016\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u0018*\u00020\u00152\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u0018*\u00020\u00152\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u0018*\u00020\u00152\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$¨\u0006&"}, d2 = {"LJq/a;", "LJq/b;", "<init>", "()V", "Luz0/a;", "authenticator", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "Luz0/h;", "cookieJar", "Lokhttp3/Interceptor;", "errorInterceptor", "responseInterceptor", "", "customInterceptor", "customNetworkInterceptor", "Lokhttp3/OkHttpClient;", "a", "(Luz0/a;Ljavax/net/ssl/X509TrustManager;Luz0/h;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Ljava/util/List;Ljava/util/List;)Lokhttp3/OkHttpClient;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Lokhttp3/OkHttpClient$Builder;", "f", "(Luz0/a;Ljavax/net/ssl/X509TrustManager;Ljavax/net/ssl/SSLSocketFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Luz0/h;Ljava/util/List;Ljava/util/List;)Lokhttp3/OkHttpClient$Builder;", "", "g", "(Lokhttp3/OkHttpClient$Builder;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)V", "interceptor", "b", "(Lokhttp3/OkHttpClient$Builder;Ljava/util/List;)V", "LJz0/a$a;", "level", "c", "(Lokhttp3/OkHttpClient$Builder;LJz0/a$a;)V", "e", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "executorService", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements b {
    public static final int c = 8;
    public static final long d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ThreadPoolExecutor executorService = new ThreadPoolExecutor(0, 16, 60, TimeUnit.SECONDS, new SynchronousQueue(), d.O("TalkClientFactory Dispatcher", false));

    static {
        Duration.Companion companion = Duration.D;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        d = Duration.T(DurationKt.s(5, durationUnit), durationUnit);
    }

    public static /* synthetic */ void d(a aVar, OkHttpClient.Builder builder, a.a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar2 = a.a.BODY;
        }
        aVar.c(builder, aVar2);
    }

    @Override // okhttp3.b
    public OkHttpClient a(uz0.a authenticator, X509TrustManager x509TrustManager, h cookieJar, Interceptor errorInterceptor, Interceptor responseInterceptor, List<? extends Interceptor> customInterceptor, List<? extends Interceptor> customNetworkInterceptor) throws NoSuchAlgorithmException, KeyManagementException {
        SSLSocketFactory socketFactory = null;
        if (x509TrustManager != null) {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new X509TrustManager[]{x509TrustManager}, null);
            socketFactory = sSLContext.getSocketFactory();
        }
        return f(authenticator, x509TrustManager, socketFactory, errorInterceptor, responseInterceptor, cookieJar, customInterceptor, customNetworkInterceptor).build();
    }

    public final void b(OkHttpClient.Builder builder, List<? extends Interceptor> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                builder.addInterceptor((Interceptor) it.next());
            }
        }
    }

    public final void e(OkHttpClient.Builder builder, List<? extends Interceptor> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                builder.addNetworkInterceptor((Interceptor) it.next());
            }
        }
    }

    public final OkHttpClient.Builder f(uz0.a authenticator, X509TrustManager x509TrustManager, SSLSocketFactory sslSocketFactory, Interceptor errorInterceptor, Interceptor responseInterceptor, h cookieJar, List<? extends Interceptor> customInterceptor, List<? extends Interceptor> customNetworkInterceptor) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.dispatcher(new j(this.executorService));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(20L, timeUnit);
        builder.readTimeout(20L, timeUnit);
        builder.connectionPool(new f(10, d, TimeUnit.MINUTES));
        if (authenticator == null) {
            authenticator = uz0.a.b;
        }
        builder.authenticator(authenticator);
        if (cookieJar == null) {
            cookieJar = new b(false);
        }
        builder.cookieJar(cookieJar);
        builder.addInterceptor(new Mq.b());
        if (errorInterceptor == null) {
            errorInterceptor = new c();
        }
        builder.addInterceptor(errorInterceptor);
        if (responseInterceptor == null) {
            responseInterceptor = new e();
        }
        builder.addInterceptor(responseInterceptor);
        b(builder, customInterceptor);
        d(this, builder, null, 1, null);
        builder.addInterceptor(new Mq.a());
        e(builder, customNetworkInterceptor);
        g(builder, sslSocketFactory, x509TrustManager);
        return builder;
    }

    public final void g(OkHttpClient.Builder builder, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
        if (sSLSocketFactory == null || x509TrustManager == null) {
            return;
        }
        builder.sslSocketFactory(sSLSocketFactory, x509TrustManager);
    }

    public final void c(OkHttpClient.Builder builder, a.a aVar) {
    }
}

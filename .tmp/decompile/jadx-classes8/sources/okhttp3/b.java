package okhttp3;

import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import uz0.a;
import uz0.h;

/* JADX INFO: compiled from: OkHttpClientFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jo\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LJq/b;", "", "Luz0/a;", "authenticator", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "Luz0/h;", "cookieJar", "Lokhttp3/Interceptor;", "errorInterceptor", "responseInterceptor", "", "customInterceptor", "customNetworkInterceptor", "Lokhttp3/OkHttpClient;", "a", "(Luz0/a;Ljavax/net/ssl/X509TrustManager;Luz0/h;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Ljava/util/List;Ljava/util/List;)Lokhttp3/OkHttpClient;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {
    OkHttpClient a(a authenticator, X509TrustManager x509TrustManager, h cookieJar, Interceptor errorInterceptor, Interceptor responseInterceptor, List<? extends Interceptor> customInterceptor, List<? extends Interceptor> customNetworkInterceptor);
}

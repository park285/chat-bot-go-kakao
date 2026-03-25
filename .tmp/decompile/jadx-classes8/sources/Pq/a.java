package Pq;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SSLSocketFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljavax/net/ssl/TrustManager;", "trustManager", "Ljavax/net/ssl/SSLSocketFactory;", "a", "(Ljavax/net/ssl/TrustManager;)Ljavax/net/ssl/SSLSocketFactory;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final SSLSocketFactory a(TrustManager trustManager) throws NoSuchAlgorithmException, KeyManagementException {
        Intrinsics.j(trustManager, "trustManager");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{trustManager}, null);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        Intrinsics.i(socketFactory, "getSocketFactory(...)");
        return socketFactory;
    }
}

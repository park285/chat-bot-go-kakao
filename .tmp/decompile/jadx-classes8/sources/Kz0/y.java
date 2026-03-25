package Kz0;

import Kp.k;
import com.kakao.talk.core.loco.c;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1298d;

/* JADX INFO: compiled from: TrustManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "id", "Ljava/security/KeyStore;", "a", "(I)Ljava/security/KeyStore;", "keyStore", "Ljavax/net/ssl/X509TrustManager;", "c", "(Ljava/security/KeyStore;)Ljavax/net/ssl/X509TrustManager;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y {
    public static final KeyStore a(int i) {
        InputStream inputStreamOpenRawResource = c.c(C1298d.b).getResources().openRawResource(i);
        try {
            KeyStore keyStore = KeyStore.getInstance("BKS");
            char[] charArray = "am_i_safe_now_kakaoteam".toCharArray();
            Intrinsics.i(charArray, "toCharArray(...)");
            keyStore.load(inputStreamOpenRawResource, charArray);
            CloseableKt.a(inputStreamOpenRawResource, (Throwable) null);
            Intrinsics.i(keyStore, "use(...)");
            return keyStore;
        } finally {
        }
    }

    public static /* synthetic */ KeyStore b(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = k.a;
        }
        return a(i);
    }

    public static final X509TrustManager c(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        Intrinsics.j(keyStore, "keyStore");
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.i(trustManagers, "getTrustManagers(...)");
        Object objX0 = ArraysKt___ArraysKt.x0(trustManagers);
        Intrinsics.h(objX0, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (X509TrustManager) objX0;
    }

    public static /* synthetic */ X509TrustManager d(KeyStore keyStore, int i, Object obj) {
        if ((i & 1) != 0) {
            keyStore = b(0, 1, null);
        }
        return c(keyStore);
    }
}

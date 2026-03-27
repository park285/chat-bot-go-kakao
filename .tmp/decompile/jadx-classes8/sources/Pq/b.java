package Pq;

import Kp.k;
import android.content.Context;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/Context;", "", "keyStoreType", "", "resource", "", "password", "Ljavax/net/ssl/X509TrustManager;", "a", "(Landroid/content/Context;Ljava/lang/String;I[C)Ljavax/net/ssl/X509TrustManager;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final X509TrustManager a(Context context, String str, int i, char[] cArr) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(str, "keyStoreType");
        Intrinsics.j(cArr, "password");
        try {
            KeyStore keyStore = KeyStore.getInstance(str);
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            try {
                keyStore.load(inputStreamOpenRawResource, cArr);
                Unit unit = Unit.a;
                CloseableKt.a(inputStreamOpenRawResource, (Throwable) null);
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                Intrinsics.g(trustManagers);
                if (ArraysKt___ArraysKt.z0(trustManagers) instanceof X509TrustManager) {
                    Object objX0 = ArraysKt___ArraysKt.x0(trustManagers);
                    Intrinsics.h(objX0, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                    return (X509TrustManager) objX0;
                }
                String string = Arrays.toString(trustManagers);
                Intrinsics.i(string, "toString(...)");
                throw new IllegalStateException(("Unexpected default trust managers: " + string).toString());
            } finally {
            }
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    public static /* synthetic */ X509TrustManager b(Context context, String str, int i, char[] cArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "BKS";
        }
        if ((i2 & 2) != 0) {
            i = k.a;
        }
        if ((i2 & 4) != 0) {
            cArr = "am_i_safe_now_kakaoteam".toCharArray();
            Intrinsics.i(cArr, "toCharArray(...)");
        }
        return a(context, str, i, cArr);
    }
}

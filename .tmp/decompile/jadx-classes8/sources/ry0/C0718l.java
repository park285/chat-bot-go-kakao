package ry0;

import Kp.o;
import Pq.b;
import android.content.Context;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: Gq.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Net.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"LGq/l;", "LKp/o;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LGq/l$a;", "l", "()LGq/l$a;", "b", "Landroid/content/Context;", "c", "Lkotlin/Lazy;", "k", "okHttpClient", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0718l implements o {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy okHttpClient;

    /* JADX INFO: renamed from: Gq.l$a */
    /* JADX INFO: compiled from: Net.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\u00020\n2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"LGq/l$a;", "", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "<init>", "(Ljavax/net/ssl/X509TrustManager;)V", "Lkotlin/Function1;", "Lokhttp3/OkHttpClient$Builder;", "Lkotlin/ExtensionFunctionType;", "customBuilder", "Lokhttp3/OkHttpClient;", "a", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/OkHttpClient;", "Ljavax/net/ssl/X509TrustManager;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final X509TrustManager x509TrustManager;

        public a(X509TrustManager x509TrustManager) {
            Intrinsics.j(x509TrustManager, "x509TrustManager");
            this.x509TrustManager = x509TrustManager;
        }

        public final OkHttpClient a(Function1<? super OkHttpClient.Builder, OkHttpClient.Builder> customBuilder) {
            Intrinsics.j(customBuilder, "customBuilder");
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.sslSocketFactory(Pq.a.a(this.x509TrustManager), this.x509TrustManager);
            customBuilder.invoke(builder);
            return builder.build();
        }
    }

    public C0718l(Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
        this.okHttpClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: Gq.k
            public final Object invoke() {
                return C0718l.m(this.C);
            }
        });
    }

    public static final a m(C0718l c0718l) {
        return new a(b.b(c0718l.context, null, 0, null, 7, null));
    }

    public final a k() {
        return (a) this.okHttpClient.getValue();
    }

    public final a l() {
        return k();
    }
}

package ry0;

import Kp.d;
import android.content.Context;
import io.sentry.I;
import io.sentry.I2;
import io.sentry.e;
import io.sentry.f3;
import io.sentry.protocol.G;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Zq.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SentryInitializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LZq/m;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Ljava/lang/String;", "Lio/sentry/e;", "breadcrumb", "", "h", "(Lio/sentry/e;)Z", "Lio/sentry/f3;", "options", "dsn", "", "c", "(Landroid/content/Context;Lio/sentry/f3;Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1573m {
    public static final C1573m a = new C1573m();

    public static /* synthetic */ void d(C1573m c1573m, Context context, f3 f3Var, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        c1573m.c(context, f3Var, str);
    }

    public static final e e(e eVar, I i) {
        Intrinsics.j(eVar, "breadcrumb");
        Intrinsics.j(i, "<unused var>");
        if (a.h(eVar)) {
            return eVar;
        }
        return null;
    }

    public static final I2 f(I2 i2, I i) {
        List listTakeLast;
        Intrinsics.j(i2, "event");
        Intrinsics.j(i, "<unused var>");
        List listB = i2.B();
        if (listB != null && (listTakeLast = CollectionsKt.takeLast(listB, 20)) != null) {
            i2.S(listTakeLast);
        }
        G gQ = i2.Q();
        if (gQ != null) {
            gQ.n((String) null);
        }
        return i2;
    }

    public final void c(Context context, f3 options, String dsn) {
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        if (dsn == null) {
            dsn = g(context);
        }
        options.setDsn(dsn);
        options.setSendDefaultPii(false);
        options.setEnableDeduplication(false);
        options.setAttachServerName(false);
        options.setBeforeBreadcrumb(new f3.a() { // from class: Zq.k
            public final e a(e eVar, I i) {
                return C1573m.e(eVar, i);
            }
        });
        options.setBeforeSend(new f3.c() { // from class: Zq.l
            public final I2 a(I2 i2, I i) {
                return C1573m.f(i2, i);
            }
        });
    }

    public final String g(Context context) {
        Intrinsics.j(context, "context");
        return d.INSTANCE.a() == d.Real ? "https://0df80e56500946ef895a5352b6180981@aem-kakao-collector.onkakao.net/11919" : "https://e3bc70a93a484f95af63d56c4217e1a4@aem-kakao-collector.onkakao.net/11920";
    }

    public final boolean h(e breadcrumb) {
        Intrinsics.j(breadcrumb, "breadcrumb");
        return (Intrinsics.e(breadcrumb.h(), "ui.lifecycle") || Intrinsics.e(breadcrumb.h(), "ui.swipe")) ? false : true;
    }
}

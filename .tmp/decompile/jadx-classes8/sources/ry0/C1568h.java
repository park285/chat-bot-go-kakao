package ry0;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r50.a;
import ry0.C1560c;

/* JADX INFO: renamed from: Zq.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"LZq/h;", "LZq/c$c;", "LZq/c$a;", "customData", "<init>", "(LZq/c$a;)V", "Landroid/content/Context;", "context", "", "userId", "", "b", "(Landroid/content/Context;J)V", "", "throwable", "", "from", "d", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "screen", "category", "state", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "g", "(J)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Lr50/a;", "Lr50/a;", "trails", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "f", "()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "crashlytics", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1568h extends C1560c.AbstractC0200c {
    public static final int e = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AtomicBoolean initialized;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final a<String> trails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1568h(C1560c.CustomData customData) {
        super(customData);
        Intrinsics.j(customData, "customData");
        this.initialized = new AtomicBoolean(false);
        this.trails = new a<>(20);
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void b(Context context, long userId) {
        Intrinsics.j(context, "context");
        if (!this.initialized.getAndSet(true)) {
            f().sendUnsentReports();
        }
        g(userId);
    }

    @Override // ry0.C1560c.AbstractC0200c
    @SuppressLint({"SimpleDateFormat"})
    public void c(String screen, String category, String state) {
        Intrinsics.j(screen, "screen");
        Intrinsics.j(category, "category");
        Intrinsics.j(state, "state");
        this.trails.add(screen + "(" + new SimpleDateFormat("HH:mm:ss.SSS").format(new Date()) + ")");
        f().setCustomKey("ui", this.trails.toString());
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void d(Throwable throwable, String from) {
        Intrinsics.j(throwable, "throwable");
        f().recordException(throwable);
    }

    public final FirebaseCrashlytics f() {
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        Intrinsics.i(firebaseCrashlytics, "getInstance(...)");
        return firebaseCrashlytics;
    }

    public final void g(long userId) {
        FirebaseCrashlytics firebaseCrashlyticsF = f();
        firebaseCrashlyticsF.setUserId(String.valueOf(userId));
        for (Map.Entry<String, String> entry : a().entrySet()) {
            firebaseCrashlyticsF.setCustomKey(entry.getKey(), entry.getValue());
        }
    }
}

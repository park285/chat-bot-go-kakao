package qA;

import android.annotation.SuppressLint;
import com.google.firebase.messaging.FirebaseMessaging;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.net.retrofit.service.SettingsService;
import com.kakao.talk.net.retrofit.service.settings.SettingsResponse;
import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.C0984a;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: FCMTokenManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"LqA/h;", "LRq/a;", "<init>", "()V", "", "W", "", "token", "U", "(Ljava/lang/String;)V", "R", "Q", "Y", "Z", "N", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "g", "Ljava/util/concurrent/ScheduledExecutorService;", "fcmTokenExecutor", "P", "()Ljava/lang/String;", "lastRegisteredToken", "h", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends C0984a {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;
    public static ScheduledFuture<?> j;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile h k;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ScheduledExecutorService fcmTokenExecutor;

    /* JADX INFO: renamed from: qA.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FCMTokenManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LqA/h$a;", "", "<init>", "()V", "LqA/h;", "a", "()LqA/h;", "", "PREFERENCES_NAME", "Ljava/lang/String;", "Ljava/util/concurrent/ScheduledFuture;", "delayedFcmTokenLogFuture", "Ljava/util/concurrent/ScheduledFuture;", "", "logDelayTime", "I", "instance", "LqA/h;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final h a() {
            h hVar;
            h hVar2 = h.k;
            if (hVar2 != null) {
                return hVar2;
            }
            synchronized (this) {
                hVar = h.k;
                if (hVar == null) {
                    hVar = new h(null);
                    h.k = hVar;
                }
            }
            return hVar;
        }

        public Companion() {
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final Thread O(Runnable runnable) {
        return new Thread(runnable, "fcmTokenExecutor");
    }

    public static final void S(h hVar) {
        try {
            hVar.Y("");
            FirebaseMessaging.q().n().d(new r9.e() { // from class: qA.f
                public final void onComplete(r9.j jVar) {
                    h.T(jVar);
                }
            });
            hVar.Z();
        } catch (Exception e) {
            if (HU.f.a.s2()) {
                InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
            }
        }
    }

    public static final void T(r9.j jVar) {
        Intrinsics.j(jVar, "task");
        jVar.r();
    }

    public static final void V(String str, h hVar) {
        if (HU.h.a.G()) {
            try {
                if (SettingsResponse.Companion.a((SettingsResponse) ((SettingsService) EP.a.a(SettingsService.class)).o(PP.d.C.g(str)).execute().a())) {
                    hVar.Y(str);
                }
            } catch (IOException unused) {
            }
        }
    }

    public static final void X(h hVar, r9.j jVar) {
        Intrinsics.j(jVar, "task");
        if (jVar.r()) {
            String str = (String) jVar.n();
            if (Intrinsics.e(str, hVar.P())) {
                return;
            }
            Intrinsics.g(str);
            hVar.U(str);
            return;
        }
        Exception excM = jVar.m();
        if (excM != null && HU.f.a.s2()) {
            InterfaceC1569i.a.a(C1560c.a.j(), excM, null, 2, null);
        }
        jVar.m();
    }

    public static final void a0() {
        InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Google Play Service did not give the fcm token for 10 sec."), null, 2, null);
    }

    public final void N() {
        ScheduledFuture<?> scheduledFuture = j;
        if (scheduledFuture != null && !scheduledFuture.isCancelled() && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        j = null;
    }

    public final String P() {
        return y("last_registered_token", "");
    }

    public final void R() {
        this.fcmTokenExecutor.submit(new Runnable() { // from class: qA.e
            @Override // java.lang.Runnable
            public final void run() {
                h.S(this.C);
            }
        });
    }

    public final void U(final String token) {
        Intrinsics.j(token, "token");
        if (StringsKt__StringsKt.z0(token)) {
            return;
        }
        N();
        this.fcmTokenExecutor.submit(new Runnable() { // from class: qA.d
            @Override // java.lang.Runnable
            public final void run() {
                h.V(token, this);
            }
        });
    }

    public final void W() {
        FirebaseMessaging.q().t().d(new r9.e() { // from class: qA.c
            public final void onComplete(r9.j jVar) {
                h.X(this.a, jVar);
            }
        });
    }

    public final void Y(String token) {
        m("last_registered_token", token);
    }

    public final void Z() {
        if (HU.f.a.s2()) {
            N();
            j = this.fcmTokenExecutor.schedule(new Runnable() { // from class: qA.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.a0();
                }
            }, 10L, TimeUnit.SECONDS);
        }
    }

    public h() {
        super("KakaoTalk.fcm");
        this.fcmTokenExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: qA.b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return h.O(runnable);
            }
        });
    }

    @SuppressLint({"ApplySharedPref"})
    public final void Q() {
    }
}

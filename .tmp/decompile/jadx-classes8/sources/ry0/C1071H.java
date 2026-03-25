package ry0;

import com.kakao.talk.core.util.ThrowableExecutors;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Ur.H, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ThumbnailUpdateNotificationCenter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\u0015\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003R,\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"LUr/H;", "", "<init>", "()V", "", "thumbnailPath", "", "m", "(Ljava/lang/String;)V", "Ljava/lang/ref/WeakReference;", "LUr/H$b;", "wrListener", "i", "(Ljava/lang/String;Ljava/lang/ref/WeakReference;)V", "k", "Ljava/util/HashMap;", "", "a", "Ljava/util/HashMap;", "listenerMap", "Ljava/util/concurrent/ExecutorService;", "b", "Lkotlin/Lazy;", "h", "()Ljava/util/concurrent/ExecutorService;", "executor", "", "c", "I", "getCleanupCounter", "()I", "setCleanupCounter", "(I)V", "cleanupCounter", "d", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1071H {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;
    public static volatile C1071H f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<String, Set<WeakReference<b>>> listenerMap = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy executor = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ur.E
        public final Object invoke() {
            return C1071H.g();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int cleanupCounter;

    /* JADX INFO: renamed from: Ur.H$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThumbnailUpdateNotificationCenter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LUr/H$a;", "", "<init>", "()V", "LUr/H;", "a", "()LUr/H;", "", "CLEANUP_INTERVAL", "I", "instance", "LUr/H;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final C1071H a() {
            C1071H c1071h;
            C1071H c1071h2 = C1071H.f;
            if (c1071h2 != null) {
                return c1071h2;
            }
            synchronized (this) {
                c1071h = C1071H.f;
                if (c1071h == null) {
                    c1071h = new C1071H();
                    C1071H.f = c1071h;
                }
            }
            return c1071h;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Ur.H$b */
    /* JADX INFO: compiled from: ThumbnailUpdateNotificationCenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LUr/H$b;", "", "", "thumbnailPath", "", "a", "(Ljava/lang/String;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        boolean a(String thumbnailPath);
    }

    public static final ExecutorService g() {
        return ThrowableExecutors.d(1, new ThreadFactoryC1087l("thumbnail-update-noti", null, false, 6, null));
    }

    public static final void j(C1071H c1071h, String str, WeakReference weakReference) {
        synchronized (c1071h.listenerMap) {
            try {
                Set<WeakReference<b>> linkedHashSet = c1071h.listenerMap.get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                    c1071h.listenerMap.put(str, linkedHashSet);
                }
                linkedHashSet.add(weakReference);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void l(C1071H c1071h) {
        synchronized (c1071h.listenerMap) {
            try {
                Set<String> setKeySet = c1071h.listenerMap.keySet();
                Intrinsics.i(setKeySet, "<get-keys>(...)");
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    Set<WeakReference<b>> set = c1071h.listenerMap.get(it.next());
                    if (set != null) {
                        Iterator<WeakReference<b>> it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (it2.next().get() == null) {
                                it2.remove();
                            }
                        }
                        if (set.size() == 0) {
                            it.remove();
                        }
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void n(C1071H c1071h, String str) {
        synchronized (c1071h.listenerMap) {
            try {
                Set<WeakReference<b>> set = c1071h.listenerMap.get(str);
                if (set == null) {
                    return;
                }
                Iterator<WeakReference<b>> it = set.iterator();
                while (it.hasNext()) {
                    b bVar = it.next().get();
                    if (bVar == null) {
                        it.remove();
                    } else if (!bVar.a(str)) {
                        it.remove();
                    }
                }
                if (set.size() == 0) {
                    c1071h.listenerMap.remove(str);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ExecutorService h() {
        return (ExecutorService) this.executor.getValue();
    }

    public final void i(final String thumbnailPath, final WeakReference<b> wrListener) {
        Intrinsics.j(thumbnailPath, "thumbnailPath");
        Intrinsics.j(wrListener, "wrListener");
        h().execute(new Runnable() { // from class: Ur.D
            @Override // java.lang.Runnable
            public final void run() {
                C1071H.j(this.C, thumbnailPath, wrListener);
            }
        });
        int i = this.cleanupCounter + 1;
        this.cleanupCounter = i;
        if (i > 100) {
            k();
            this.cleanupCounter = 0;
        }
    }

    public final void k() {
        h().execute(new Runnable() { // from class: Ur.G
            @Override // java.lang.Runnable
            public final void run() {
                C1071H.l(this.C);
            }
        });
    }

    public final void m(final String thumbnailPath) {
        Intrinsics.j(thumbnailPath, "thumbnailPath");
        h().execute(new Runnable() { // from class: Ur.F
            @Override // java.lang.Runnable
            public final void run() {
                C1071H.n(this.C, thumbnailPath);
            }
        });
    }
}

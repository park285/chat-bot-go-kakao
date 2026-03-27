package Xq;

import Xq.y2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidAuto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001c"}, d2 = {"LXq/f;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/a;", "", "b", "Lkotlin/Lazy;", "k", "()LZ40/a;", "showNotificationOnAndroidAuto", "c", "i", "showLastMessageOnAndroidAuto", "d", "h", "markAsReadOnVoiceRead", "e", "j", "showMyFloatingButtonOnAndroidAuto", "f", "g", "denyNotificationOnAndroidAutoWhenScreenLock", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1336f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy showNotificationOnAndroidAuto;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy showLastMessageOnAndroidAuto;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy markAsReadOnVoiceRead;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy showMyFloatingButtonOnAndroidAuto;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy denyNotificationOnAndroidAutoWhenScreenLock;

    public C1336f(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
        this.showNotificationOnAndroidAuto = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.a
            public final Object invoke() {
                return C1336f.o(this.C);
            }
        });
        this.showLastMessageOnAndroidAuto = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.b
            public final Object invoke() {
                return C1336f.m(this.C);
            }
        });
        this.markAsReadOnVoiceRead = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.c
            public final Object invoke() {
                return C1336f.l(this.C);
            }
        });
        this.showMyFloatingButtonOnAndroidAuto = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.d
            public final Object invoke() {
                return C1336f.n(this.C);
            }
        });
        this.denyNotificationOnAndroidAutoWhenScreenLock = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.e
            public final Object invoke() {
                return C1336f.f(this.C);
            }
        });
    }

    public static final Z40.a f(C1336f c1336f) {
        return Z40.d.a(c1336f.dataStore, y2.a.a.e(), false);
    }

    public static final Z40.a l(C1336f c1336f) {
        return Z40.d.a(c1336f.dataStore, y2.a.a.f(), true);
    }

    public static final Z40.a m(C1336f c1336f) {
        return Z40.d.a(c1336f.dataStore, y2.a.a.h(), true);
    }

    public static final Z40.a n(C1336f c1336f) {
        return Z40.d.a(c1336f.dataStore, y2.a.a.g(), true);
    }

    public static final Z40.a o(C1336f c1336f) {
        return Z40.d.a(c1336f.dataStore, y2.a.a.i(), true);
    }

    public final Z40.a<Boolean> g() {
        return (Z40.a) this.denyNotificationOnAndroidAutoWhenScreenLock.getValue();
    }

    public final Z40.a<Boolean> h() {
        return (Z40.a) this.markAsReadOnVoiceRead.getValue();
    }

    public final Z40.a<Boolean> i() {
        return (Z40.a) this.showLastMessageOnAndroidAuto.getValue();
    }

    public final Z40.a<Boolean> j() {
        return (Z40.a) this.showMyFloatingButtonOnAndroidAuto.getValue();
    }

    public final Z40.a<Boolean> k() {
        return (Z40.a) this.showNotificationOnAndroidAuto.getValue();
    }
}

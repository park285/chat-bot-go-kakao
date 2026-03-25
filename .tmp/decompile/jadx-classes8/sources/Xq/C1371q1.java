package Xq;

import Xq.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Loco.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0017R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\t8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0017R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b&\u0010\u0012R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0017R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\u0017R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u0017R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\t8F¢\u0006\u0006\u001a\u0004\b-\u0010\u0017R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0017¨\u00061"}, d2 = {"LXq/q1;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "", "type", "LZ40/a;", "", "p", "(I)LZ40/a;", "a", "Lc3/h;", "LZ40/b;", "", "m", "()LZ40/b;", "vssHostV4", "n", "vssHostV6", "o", "()LZ40/a;", "vssPort", "d", "invalidMediaRevision", "c", "invalidMediaMoreSettingsRevision", "k", "revisionNumber", "j", "revisionInfo", "", "l", "useSub", "i", "pendingAlimTalks", "b", "fcmDelayCreateAt", "fcmDelay", "g", "lastTokenId", "e", "lastBlindToken", "h", "mcmRevision", "f", "lastSecretChatRoomCreatedAt", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1371q1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    public C1371q1(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.a<Integer> a() {
        return Z40.d.h(this.dataStore, y2.a.a.P0(), 0);
    }

    public final Z40.b<String> b() {
        return Z40.c.a(this.dataStore, y2.a.a.Q0());
    }

    public final Z40.a<Integer> c() {
        return Z40.d.h(this.dataStore, y2.a.a.Q1(), 0);
    }

    public final Z40.a<Integer> d() {
        return Z40.d.h(this.dataStore, y2.a.a.R1(), 0);
    }

    public final Z40.a<Integer> e() {
        return Z40.d.h(this.dataStore, y2.a.a.r2(), 0);
    }

    public final Z40.a<Long> f() {
        return Z40.d.j(this.dataStore, y2.a.a.o2(), -1L);
    }

    public final Z40.a<Long> g() {
        return Z40.d.j(this.dataStore, y2.a.a.h2(), 0L);
    }

    public final Z40.a<Integer> h() {
        return Z40.d.h(this.dataStore, y2.a.a.K2(), 0);
    }

    public final Z40.a<String> i() {
        return Z40.d.l(this.dataStore, y2.a.a.l3(), "");
    }

    public final Z40.b<String> j() {
        return Z40.c.a(this.dataStore, y2.a.a.c4());
    }

    public final Z40.a<Integer> k() {
        return Z40.d.h(this.dataStore, y2.a.a.d4(), 0);
    }

    public final Z40.a<Boolean> l() {
        return Z40.d.a(this.dataStore, y2.a.a.k5(), false);
    }

    public final Z40.b<String> m() {
        return Z40.c.a(this.dataStore, y2.a.a.w5());
    }

    public final Z40.b<String> n() {
        return Z40.c.a(this.dataStore, y2.a.a.x5());
    }

    public final Z40.a<Integer> o() {
        return Z40.d.h(this.dataStore, y2.a.a.y5(), 0);
    }

    public final Z40.a<Long> p(int type) {
        return Z40.d.j(this.dataStore, y2.a.a.p6(type), 0L);
    }
}

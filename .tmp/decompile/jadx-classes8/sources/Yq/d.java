package Yq;

import Yq.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyProfile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LYq/d;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/b;", "", "d", "()LZ40/b;", "nickName", "f", "profileImageUrl", "c", "fullProfileImageUrl", "e", "originalProfileImageUrl", "h", "statusMessage", "decorationJson", "b", "fullAnimatedProfileImageUrl", "LZ40/a;", "g", "()LZ40/a;", "profileInfo", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public c3.h<h3.f> dataStore;

    public d(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.b<String> a() {
        return Z40.c.a(this.dataStore, j.a.a.o());
    }

    public final Z40.b<String> b() {
        return Z40.c.a(this.dataStore, j.a.a.v());
    }

    public final Z40.b<String> c() {
        return Z40.c.a(this.dataStore, j.a.a.w());
    }

    public final Z40.b<String> d() {
        return Z40.c.a(this.dataStore, j.a.a.P());
    }

    public final Z40.b<String> e() {
        return Z40.c.a(this.dataStore, j.a.a.U());
    }

    public final Z40.b<String> f() {
        return Z40.c.a(this.dataStore, j.a.a.d0());
    }

    public final Z40.a<String> g() {
        return Z40.d.l(this.dataStore, j.a.a.c0(), "");
    }

    public final Z40.b<String> h() {
        return Z40.c.a(this.dataStore, j.a.a.q0());
    }
}

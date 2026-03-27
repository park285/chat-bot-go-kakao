package ry0;

import Yv0.c;
import mx0.a;

/* JADX INFO: renamed from: J80.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C0779r implements c<C0771q> {
    public final a<N80.a> a;
    public final a<Boolean> b;
    public final a<Boolean> c;

    public C0779r(a<N80.a> aVar, a<Boolean> aVar2, a<Boolean> aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }

    public static C0779r a(a<N80.a> aVar, a<Boolean> aVar2, a<Boolean> aVar3) {
        return new C0779r(aVar, aVar2, aVar3);
    }

    public static C0771q c(N80.a aVar, boolean z, boolean z2) {
        return new C0771q(aVar, z, z2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0771q get() {
        return c((N80.a) this.a.get(), ((Boolean) this.b.get()).booleanValue(), ((Boolean) this.c.get()).booleanValue());
    }
}

package ry0;

import Yv0.c;
import mx0.a;
import ry0.C3127g;
import ry0.InterfaceC1576a;

/* JADX INFO: renamed from: gu.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaMenuViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2570e implements c<C2566d> {
    public final a<InterfaceC1576a> a;
    public final a<C3127g> b;

    public C2570e(a<InterfaceC1576a> aVar, a<C3127g> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static C2570e a(a<InterfaceC1576a> aVar, a<C3127g> aVar2) {
        return new C2570e(aVar, aVar2);
    }

    public static C2566d c(InterfaceC1576a interfaceC1576a, C3127g c3127g) {
        return new C2566d(interfaceC1576a, c3127g);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2566d get() {
        return c((InterfaceC1576a) this.a.get(), (C3127g) this.b.get());
    }
}

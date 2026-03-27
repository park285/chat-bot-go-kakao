package ry0;

import Yv0.c;
import mx0.a;
import ry0.C3127g;
import ry0.InterfaceC1576a;

/* JADX INFO: renamed from: gu.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2564b implements c<C2561a> {
    public final a<InterfaceC1576a> a;
    public final a<C3127g> b;

    public C2564b(a<InterfaceC1576a> aVar, a<C3127g> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static C2564b a(a<InterfaceC1576a> aVar, a<C3127g> aVar2) {
        return new C2564b(aVar, aVar2);
    }

    public static C2561a c(InterfaceC1576a interfaceC1576a, C3127g c3127g) {
        return new C2561a(interfaceC1576a, c3127g);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2561a get() {
        return c((InterfaceC1576a) this.a.get(), (C3127g) this.b.get());
    }
}

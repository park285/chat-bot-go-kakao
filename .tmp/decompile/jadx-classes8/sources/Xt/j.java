package Xt;

import ry0.C3127g;
import ry0.InterfaceC1576a;

/* JADX INFO: compiled from: ExpiringMediaRepositoryModule_ProvideExpiringMediaAlarmLogRepositoryFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class j implements Yv0.c<InterfaceC1576a> {
    public final h a;
    public final mx0.a<Wt.a> b;
    public final mx0.a<C3127g> c;

    public j(h hVar, mx0.a<Wt.a> aVar, mx0.a<C3127g> aVar2) {
        this.a = hVar;
        this.b = aVar;
        this.c = aVar2;
    }

    public static j a(h hVar, mx0.a<Wt.a> aVar, mx0.a<C3127g> aVar2) {
        return new j(hVar, aVar, aVar2);
    }

    public static InterfaceC1576a c(h hVar, Wt.a aVar, C3127g c3127g) {
        return (InterfaceC1576a) Yv0.f.f(hVar.b(aVar, c3127g));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1576a get() {
        return c(this.a, (Wt.a) this.b.get(), (C3127g) this.c.get());
    }
}

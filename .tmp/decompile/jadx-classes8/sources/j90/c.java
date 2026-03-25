package j90;

import q90.d;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayOAuthRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<b> {
    public final mx0.a<q90.b> a;
    public final mx0.a<d> b;
    public final mx0.a<InterfaceC2882d> c;

    public c(mx0.a<q90.b> aVar, mx0.a<d> aVar2, mx0.a<InterfaceC2882d> aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }

    public static c a(mx0.a<q90.b> aVar, mx0.a<d> aVar2, mx0.a<InterfaceC2882d> aVar3) {
        return new c(aVar, aVar2, aVar3);
    }

    public static b c(q90.b bVar, d dVar, InterfaceC2882d interfaceC2882d) {
        return new b(bVar, dVar, interfaceC2882d);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((q90.b) this.a.get(), (d) this.b.get(), (InterfaceC2882d) this.c.get());
    }
}

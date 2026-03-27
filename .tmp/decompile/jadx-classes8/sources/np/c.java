package np;

import kp.InterfaceC2893a;
import lp.C2895a;

/* JADX INFO: compiled from: ShopperRepository_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<b> {
    public final mx0.a<InterfaceC2893a> a;
    public final mx0.a<C2895a> b;

    public c(mx0.a<InterfaceC2893a> aVar, mx0.a<C2895a> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static c a(mx0.a<InterfaceC2893a> aVar, mx0.a<C2895a> aVar2) {
        return new c(aVar, aVar2);
    }

    public static b c(InterfaceC2893a interfaceC2893a, C2895a c2895a) {
        return new b(interfaceC2893a, c2895a);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((InterfaceC2893a) this.a.get(), (C2895a) this.b.get());
    }
}

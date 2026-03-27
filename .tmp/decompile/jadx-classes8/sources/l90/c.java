package l90;

import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayUserProviderImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<b> {
    public final mx0.a<InterfaceC2882d> a;
    public final mx0.a<w90.a> b;

    public c(mx0.a<InterfaceC2882d> aVar, mx0.a<w90.a> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static c a(mx0.a<InterfaceC2882d> aVar, mx0.a<w90.a> aVar2) {
        return new c(aVar, aVar2);
    }

    public static b c(InterfaceC2882d interfaceC2882d, w90.a aVar) {
        return new b(interfaceC2882d, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((InterfaceC2882d) this.a.get(), (w90.a) this.b.get());
    }
}

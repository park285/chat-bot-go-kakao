package m90;

import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayUuidProviderImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<b> {
    public final mx0.a<InterfaceC2882d> a;

    public c(mx0.a<InterfaceC2882d> aVar) {
        this.a = aVar;
    }

    public static c a(mx0.a<InterfaceC2882d> aVar) {
        return new c(aVar);
    }

    public static b c(InterfaceC2882d interfaceC2882d) {
        return new b(interfaceC2882d);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((InterfaceC2882d) this.a.get());
    }
}

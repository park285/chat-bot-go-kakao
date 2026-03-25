package s90;

import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayAccountPreferenceStorageImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements Yv0.c<c> {
    public final mx0.a<InterfaceC2882d> a;

    public d(mx0.a<InterfaceC2882d> aVar) {
        this.a = aVar;
    }

    public static d a(mx0.a<InterfaceC2882d> aVar) {
        return new d(aVar);
    }

    public static c c(InterfaceC2882d interfaceC2882d) {
        return new c(interfaceC2882d);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((InterfaceC2882d) this.a.get());
    }
}

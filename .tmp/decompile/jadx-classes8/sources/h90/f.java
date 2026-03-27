package h90;

import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayKakaoOAuthSDKClient_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<e> {
    public final mx0.a<InterfaceC2882d> a;

    public f(mx0.a<InterfaceC2882d> aVar) {
        this.a = aVar;
    }

    public static f a(mx0.a<InterfaceC2882d> aVar) {
        return new f(aVar);
    }

    public static e c(InterfaceC2882d interfaceC2882d) {
        return new e(interfaceC2882d);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((InterfaceC2882d) this.a.get());
    }
}

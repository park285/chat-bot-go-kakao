package h90;

import ry0.InterfaceC2882d;
import w90.k;

/* JADX INFO: compiled from: PayKakaoOAuthRestClient_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<com.kakaopay.account.sdk.client.kakao.a> {
    public final mx0.a<w90.b> a;
    public final mx0.a<w90.f> b;
    public final mx0.a<k> c;
    public final mx0.a<w90.d> d;
    public final mx0.a<InterfaceC2882d> e;

    public c(mx0.a<w90.b> aVar, mx0.a<w90.f> aVar2, mx0.a<k> aVar3, mx0.a<w90.d> aVar4, mx0.a<InterfaceC2882d> aVar5) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
        this.e = aVar5;
    }

    public static c a(mx0.a<w90.b> aVar, mx0.a<w90.f> aVar2, mx0.a<k> aVar3, mx0.a<w90.d> aVar4, mx0.a<InterfaceC2882d> aVar5) {
        return new c(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static com.kakaopay.account.sdk.client.kakao.a c(w90.b bVar, w90.f fVar, k kVar, w90.d dVar, InterfaceC2882d interfaceC2882d) {
        return new com.kakaopay.account.sdk.client.kakao.a(bVar, fVar, kVar, dVar, interfaceC2882d);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.kakaopay.account.sdk.client.kakao.a get() {
        return c((w90.b) this.a.get(), (w90.f) this.b.get(), (k) this.c.get(), (w90.d) this.d.get(), (InterfaceC2882d) this.e.get());
    }
}

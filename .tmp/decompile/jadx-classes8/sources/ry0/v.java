package ry0;

import Yv0.c;
import mx0.a;
import ry0.C3013e;
import ry0.K;

/* JADX INFO: compiled from: CommerceShopperTabViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class v implements c<u> {
    public final a<C3013e> a;
    public final a<K> b;

    public v(a<C3013e> aVar, a<K> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static v a(a<C3013e> aVar, a<K> aVar2) {
        return new v(aVar, aVar2);
    }

    public static u c(C3013e c3013e, K k) {
        return new u(c3013e, k);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((C3013e) this.a.get(), (K) this.b.get());
    }
}

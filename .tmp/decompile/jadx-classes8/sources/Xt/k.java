package Xt;

import ry0.C3127g;

/* JADX INFO: compiled from: ExpiringMediaRepositoryModule_ProvideFeatureConfigRepositoryFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class k implements Yv0.c<C3127g> {
    public final h a;

    public k(h hVar) {
        this.a = hVar;
    }

    public static k a(h hVar) {
        return new k(hVar);
    }

    public static C3127g c(h hVar) {
        return (C3127g) Yv0.f.f(hVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3127g get() {
        return c(this.a);
    }
}

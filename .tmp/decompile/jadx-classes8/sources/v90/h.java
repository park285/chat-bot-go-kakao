package v90;

import ry0.M;

/* JADX INFO: compiled from: PayOAuthProviderModule_ProvideCoroutineScopeFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class h implements Yv0.c<M> {
    public final g a;

    public h(g gVar) {
        this.a = gVar;
    }

    public static h a(g gVar) {
        return new h(gVar);
    }

    public static M c(g gVar) {
        return (M) Yv0.f.f(gVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c(this.a);
    }
}

package Rp;

import ry0.K;
import ry0.M;

/* JADX INFO: compiled from: TalkCoroutineModule_ProvideTalkIOCoroutineScopeFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements Yv0.c<M> {
    public final d a;
    public final mx0.a<K> b;

    public g(d dVar, mx0.a<K> aVar) {
        this.a = dVar;
        this.b = aVar;
    }

    public static g a(d dVar, mx0.a<K> aVar) {
        return new g(dVar, aVar);
    }

    public static M c(d dVar, K k) {
        return (M) Yv0.f.f(dVar.c(k));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c(this.a, (K) this.b.get());
    }
}

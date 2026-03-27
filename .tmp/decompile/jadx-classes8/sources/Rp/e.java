package Rp;

import ry0.K;

/* JADX INFO: compiled from: TalkCoroutineModule_ProvideDefaultDispatcherFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<K> {
    public final d a;

    public e(d dVar) {
        this.a = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static K c(d dVar) {
        return (K) Yv0.f.f(dVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public K get() {
        return c(this.a);
    }
}

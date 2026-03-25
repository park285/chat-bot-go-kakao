package Rp;

import ry0.K;

/* JADX INFO: compiled from: TalkCoroutineModule_ProvideIODispatcherFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<K> {
    public final d a;

    public f(d dVar) {
        this.a = dVar;
    }

    public static f a(d dVar) {
        return new f(dVar);
    }

    public static K c(d dVar) {
        return (K) Yv0.f.f(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public K get() {
        return c(this.a);
    }
}

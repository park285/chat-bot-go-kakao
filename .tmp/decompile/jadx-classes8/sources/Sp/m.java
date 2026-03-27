package Sp;

/* JADX INFO: compiled from: UserSyncEventModule_ProvideUserEventPublisherFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class m implements Yv0.c<Pr.f<Pr.a>> {
    public final l a;
    public final mx0.a<Pr.e> b;

    public m(l lVar, mx0.a<Pr.e> aVar) {
        this.a = lVar;
        this.b = aVar;
    }

    public static m a(l lVar, mx0.a<Pr.e> aVar) {
        return new m(lVar, aVar);
    }

    public static Pr.f<Pr.a> c(l lVar, Pr.e eVar) {
        return (Pr.f) Yv0.f.f(lVar.a(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Pr.f<Pr.a> get() {
        return c(this.a, (Pr.e) this.b.get());
    }
}

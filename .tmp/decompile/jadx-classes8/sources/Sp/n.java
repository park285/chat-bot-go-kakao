package Sp;

/* JADX INFO: compiled from: UserSyncEventModule_ProvideUserSyncEventHubFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class n implements Yv0.c<Pr.e> {
    public final l a;

    public n(l lVar) {
        this.a = lVar;
    }

    public static n a(l lVar) {
        return new n(lVar);
    }

    public static Pr.e c(l lVar) {
        return (Pr.e) Yv0.f.f(lVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Pr.e get() {
        return c(this.a);
    }
}

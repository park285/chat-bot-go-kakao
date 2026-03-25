package L80;

/* JADX INFO: compiled from: SameCiRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<d> {
    public final mx0.a<c> a;

    public e(mx0.a<c> aVar) {
        this.a = aVar;
    }

    public static e a(mx0.a<c> aVar) {
        return new e(aVar);
    }

    public static d c(c cVar) {
        return new d(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((c) this.a.get());
    }
}

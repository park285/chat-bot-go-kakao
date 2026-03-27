package M80;

/* JADX INFO: compiled from: SameCiDataModule_ProvideSameCiInterceptorFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class h implements Yv0.c<L80.a> {
    public final f a;
    public final mx0.a<String> b;

    public h(f fVar, mx0.a<String> aVar) {
        this.a = fVar;
        this.b = aVar;
    }

    public static h a(f fVar, mx0.a<String> aVar) {
        return new h(fVar, aVar);
    }

    public static L80.a c(f fVar, String str) {
        return (L80.a) Yv0.f.f(fVar.d(str));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public L80.a get() {
        return c(this.a, (String) this.b.get());
    }
}

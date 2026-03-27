package M80;

/* JADX INFO: compiled from: SameCiDataModule_ProvideSameCiDataSourceFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements Yv0.c<L80.c> {
    public final f a;
    public final mx0.a<String> b;
    public final mx0.a<L80.a> c;

    public g(f fVar, mx0.a<String> aVar, mx0.a<L80.a> aVar2) {
        this.a = fVar;
        this.b = aVar;
        this.c = aVar2;
    }

    public static g a(f fVar, mx0.a<String> aVar, mx0.a<L80.a> aVar2) {
        return new g(fVar, aVar, aVar2);
    }

    public static L80.c c(f fVar, String str, L80.a aVar) {
        return (L80.c) Yv0.f.f(fVar.b(str, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public L80.c get() {
        return c(this.a, (String) this.b.get(), (L80.a) this.c.get());
    }
}

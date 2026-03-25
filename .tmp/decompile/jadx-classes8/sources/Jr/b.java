package Jr;

/* JADX INFO: compiled from: BlockedUserLocalDataSource_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements Yv0.c<a> {
    public final mx0.a<Ir.a> a;

    public b(mx0.a<Ir.a> aVar) {
        this.a = aVar;
    }

    public static b a(mx0.a<Ir.a> aVar) {
        return new b(aVar);
    }

    public static a c(Ir.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Ir.a) this.a.get());
    }
}

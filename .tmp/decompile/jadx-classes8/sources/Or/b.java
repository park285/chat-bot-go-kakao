package Or;

/* JADX INFO: compiled from: BlockedUserRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements Yv0.c<a> {
    public final mx0.a<Jr.a> a;

    public b(mx0.a<Jr.a> aVar) {
        this.a = aVar;
    }

    public static b a(mx0.a<Jr.a> aVar) {
        return new b(aVar);
    }

    public static a c(Jr.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Jr.a) this.a.get());
    }
}

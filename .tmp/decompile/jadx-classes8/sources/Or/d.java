package Or;

/* JADX INFO: compiled from: FeedHiddenUserRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements Yv0.c<c> {
    public final mx0.a<Jr.c> a;

    public d(mx0.a<Jr.c> aVar) {
        this.a = aVar;
    }

    public static d a(mx0.a<Jr.c> aVar) {
        return new d(aVar);
    }

    public static c c(Jr.c cVar) {
        return new c(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Jr.c) this.a.get());
    }
}

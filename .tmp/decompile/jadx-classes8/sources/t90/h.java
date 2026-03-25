package t90;

/* JADX INFO: compiled from: PayTokenAuthorizationRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class h implements Yv0.c<g> {
    public final mx0.a<s90.b> a;

    public h(mx0.a<s90.b> aVar) {
        this.a = aVar;
    }

    public static h a(mx0.a<s90.b> aVar) {
        return new h(aVar);
    }

    public static g c(s90.b bVar) {
        return new g(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((s90.b) this.a.get());
    }
}

package v90;

/* JADX INFO: compiled from: PayKeyModule_ProvidePayKakaoSdkRedirectUriFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<String> {
    public final d a;
    public final mx0.a<String> b;

    public f(d dVar, mx0.a<String> aVar) {
        this.a = dVar;
        this.b = aVar;
    }

    public static f a(d dVar, mx0.a<String> aVar) {
        return new f(dVar, aVar);
    }

    public static String c(d dVar, String str) {
        return (String) Yv0.f.f(dVar.b(str));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.a, (String) this.b.get());
    }
}

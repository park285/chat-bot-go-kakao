package v90;

/* JADX INFO: compiled from: PayKeyModule_ProvidePayKakaoKeyFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<String> {
    public final d a;

    public e(d dVar) {
        this.a = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static String c(d dVar) {
        return (String) Yv0.f.f(dVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.a);
    }
}

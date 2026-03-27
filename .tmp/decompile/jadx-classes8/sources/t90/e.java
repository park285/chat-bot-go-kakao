package t90;

/* JADX INFO: compiled from: PayKakaoAuthRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<d> {
    public final mx0.a<q90.c> a;
    public final mx0.a<String> b;
    public final mx0.a<String> c;

    public e(mx0.a<q90.c> aVar, mx0.a<String> aVar2, mx0.a<String> aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }

    public static e a(mx0.a<q90.c> aVar, mx0.a<String> aVar2, mx0.a<String> aVar3) {
        return new e(aVar, aVar2, aVar3);
    }

    public static d c(q90.c cVar, String str, String str2) {
        return new d(cVar, str, str2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((q90.c) this.a.get(), (String) this.b.get(), (String) this.c.get());
    }
}

package w90;

/* JADX INFO: compiled from: PayGetKakaoScopesUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<d> {
    public final mx0.a<i> a;

    public e(mx0.a<i> aVar) {
        this.a = aVar;
    }

    public static e a(mx0.a<i> aVar) {
        return new e(aVar);
    }

    public static d c(i iVar) {
        return new d(iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((i) this.a.get());
    }
}

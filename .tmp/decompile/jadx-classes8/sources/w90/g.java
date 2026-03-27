package w90;

/* JADX INFO: compiled from: PayGetKakaoTokenUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements Yv0.c<f> {
    public final mx0.a<i> a;

    public g(mx0.a<i> aVar) {
        this.a = aVar;
    }

    public static g a(mx0.a<i> aVar) {
        return new g(aVar);
    }

    public static f c(i iVar) {
        return new f(iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((i) this.a.get());
    }
}

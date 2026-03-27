package w90;

/* JADX INFO: compiled from: PayGetKakaoAuthCodeUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<b> {
    public final mx0.a<i> a;

    public c(mx0.a<i> aVar) {
        this.a = aVar;
    }

    public static c a(mx0.a<i> aVar) {
        return new c(aVar);
    }

    public static b c(i iVar) {
        return new b(iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((i) this.a.get());
    }
}

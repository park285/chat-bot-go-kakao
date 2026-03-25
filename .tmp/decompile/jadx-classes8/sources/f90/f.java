package f90;

/* JADX INFO: compiled from: PayOauthClientProvideModule_ProvideKakaoOAuthClientFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<h90.a> {
    public final e a;
    public final mx0.a<com.kakaopay.account.sdk.client.kakao.a> b;
    public final mx0.a<h90.e> c;

    public f(e eVar, mx0.a<com.kakaopay.account.sdk.client.kakao.a> aVar, mx0.a<h90.e> aVar2) {
        this.a = eVar;
        this.b = aVar;
        this.c = aVar2;
    }

    public static f a(e eVar, mx0.a<com.kakaopay.account.sdk.client.kakao.a> aVar, mx0.a<h90.e> aVar2) {
        return new f(eVar, aVar, aVar2);
    }

    public static h90.a c(e eVar, mx0.a<com.kakaopay.account.sdk.client.kakao.a> aVar, mx0.a<h90.e> aVar2) {
        return (h90.a) Yv0.f.f(eVar.a(aVar, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h90.a get() {
        return c(this.a, this.b, this.c);
    }
}

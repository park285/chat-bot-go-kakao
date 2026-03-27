package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideUserProfileDaoFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements Yv0.c<Sr.b> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public g(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static g a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new g(aVar, aVar2);
    }

    public static Sr.b c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Sr.b) Yv0.f.f(aVar.f(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Sr.b get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

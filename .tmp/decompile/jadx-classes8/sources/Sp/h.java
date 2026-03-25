package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideUserTransactionRunnerFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class h implements Yv0.c<Hr.b> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public h(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static h a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new h(aVar, aVar2);
    }

    public static Hr.b c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Hr.b) Yv0.f.f(aVar.g(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Hr.b get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

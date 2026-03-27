package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideBlockedUserDaoFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements Yv0.c<Ir.a> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public b(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static b a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new b(aVar, aVar2);
    }

    public static Ir.a c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Ir.a) Yv0.f.f(aVar.a(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Ir.a get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

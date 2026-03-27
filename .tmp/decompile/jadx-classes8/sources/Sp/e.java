package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideUserContactDaoFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Yv0.c<Ir.h> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public e(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static e a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new e(aVar, aVar2);
    }

    public static Ir.h c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Ir.h) Yv0.f.f(aVar.d(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Ir.h get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

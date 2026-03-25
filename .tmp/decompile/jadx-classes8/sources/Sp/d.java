package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideFeedHiddenUserDaoFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements Yv0.c<Ir.c> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public d(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static d a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new d(aVar, aVar2);
    }

    public static Ir.c c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Ir.c) Yv0.f.f(aVar.c(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Ir.c get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

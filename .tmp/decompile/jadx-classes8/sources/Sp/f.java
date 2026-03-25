package Sp;

import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideUserDaoFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<Ir.j> {
    public final a a;
    public final mx0.a<CryptoUserDatabase> b;

    public f(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static f a(a aVar, mx0.a<CryptoUserDatabase> aVar2) {
        return new f(aVar, aVar2);
    }

    public static Ir.j c(a aVar, CryptoUserDatabase cryptoUserDatabase) {
        return (Ir.j) Yv0.f.f(aVar.e(cryptoUserDatabase));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Ir.j get() {
        return c(this.a, (CryptoUserDatabase) this.b.get());
    }
}

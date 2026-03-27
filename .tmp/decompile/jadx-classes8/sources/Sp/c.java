package Sp;

import android.content.Context;
import com.kakao.talk.core.user.data.local.CryptoUserDatabase;

/* JADX INFO: compiled from: UserDatabaseModule_ProvideCryptoUserDatabaseFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements Yv0.c<CryptoUserDatabase> {
    public final a a;
    public final mx0.a<Context> b;

    public c(a aVar, mx0.a<Context> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static c a(a aVar, mx0.a<Context> aVar2) {
        return new c(aVar, aVar2);
    }

    public static CryptoUserDatabase c(a aVar, Context context) {
        return (CryptoUserDatabase) Yv0.f.f(aVar.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CryptoUserDatabase get() {
        return c(this.a, (Context) this.b.get());
    }
}

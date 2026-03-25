package Sp;

import android.content.Context;
import com.kakao.talk.core.user.data.local.CryptoUserDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserDatabaseModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LSp/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;", "b", "(Landroid/content/Context;)Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;", "cryptoUserDatabase", "LIr/j;", "e", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LIr/j;", "LIr/a;", "a", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LIr/a;", "LSr/b;", "f", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LSr/b;", "LIr/h;", "d", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LIr/h;", "LIr/c;", "c", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LIr/c;", "LHr/b;", "g", "(Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;)LHr/b;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public final Ir.a a(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase.N();
    }

    public final CryptoUserDatabase b(Context context) {
        Intrinsics.j(context, "context");
        return CryptoUserDatabase.INSTANCE.a(context);
    }

    public final Ir.c c(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase.O();
    }

    public final Ir.h d(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase.Q();
    }

    public final Ir.j e(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase.R();
    }

    public final Sr.b f(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase.S();
    }

    public final Hr.b g(CryptoUserDatabase cryptoUserDatabase) {
        Intrinsics.j(cryptoUserDatabase, "cryptoUserDatabase");
        return cryptoUserDatabase;
    }
}

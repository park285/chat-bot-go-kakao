package M80;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SameCiDataModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LM80/f;", "", "<init>", "()V", "", "tokenTransactionId", "LL80/a;", "d", "(Ljava/lang/String;)LL80/a;", "sameCiInterceptor", "LL80/c;", "b", "(Ljava/lang/String;LL80/a;)LL80/c;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {
    public static final List c(String str, L80.a aVar, List list) {
        Intrinsics.j(list, "interceptors");
        if (str.length() <= 0) {
            return list;
        }
        List mutableList = CollectionsKt.toMutableList(list);
        mutableList.add(0, aVar);
        return mutableList;
    }

    public final L80.c b(final String tokenTransactionId, final L80.a sameCiInterceptor) {
        Intrinsics.j(tokenTransactionId, "tokenTransactionId");
        Intrinsics.j(sameCiInterceptor, "sameCiInterceptor");
        Object objCreate = Kt0.b.f(Kt0.b.a, new Function1() { // from class: M80.e
            public final Object invoke(Object obj) {
                return f.c(tokenTransactionId, sameCiInterceptor, (List) obj);
            }
        }, (Function1) null, "https://" + El0.d.a.e() + "pay-api-gw.kakaopay.com/pay-account-web/", 2, (Object) null).create(L80.c.class);
        Intrinsics.i(objCreate, "create(...)");
        return (L80.c) objCreate;
    }

    public final L80.a d(String tokenTransactionId) {
        Intrinsics.j(tokenTransactionId, "tokenTransactionId");
        return new L80.a(tokenTransactionId);
    }
}

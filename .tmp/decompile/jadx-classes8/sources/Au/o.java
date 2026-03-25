package Au;

import Wu.L0;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LAu/n;", "", "a", "(LAu/n;)Z", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o {
    public static final boolean a(n nVar) {
        Intrinsics.j(nVar, "<this>");
        return CollectionsKt.listOf(new L0[]{L0.DATE_VIEW, L0.INFO_VIEW, L0.UNDEFINED}).contains(nVar.W());
    }
}

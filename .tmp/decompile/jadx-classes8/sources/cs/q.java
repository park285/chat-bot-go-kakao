package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FriendEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcs/p;", "", "a", "(Lcs/p;)Z", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q {
    public static final boolean a(p pVar) {
        Intrinsics.j(pVar, "<this>");
        Lp.d dVarA = Lp.d.INSTANCE.a(pVar.getUserType());
        return dVarA == Lp.d.PLUS_FRIEND || dVarA == Lp.d.NOT_ADDIBLE_PLUS_FRIEND;
    }
}

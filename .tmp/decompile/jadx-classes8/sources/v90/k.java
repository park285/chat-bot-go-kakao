package v90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayIndependenceModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv90/k;", "", "<init>", "()V", "Lq90/b;", "b", "()Lq90/b;", "Lq90/d;", "a", "()Lq90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {
    public final q90.d a() {
        Object objCreate = Kt0.b.a.c().baseUrl("https://" + El0.d.a.e() + "pay-api-gw.kakaopay.com/").build().create(q90.d.class);
        Intrinsics.i(objCreate, "create(...)");
        return (q90.d) objCreate;
    }

    public final q90.b b() {
        Object objCreate = Kt0.b.a.c().baseUrl("https://" + El0.d.a.e() + "pay-api-gw.kakaopay.com/").build().create(q90.b.class);
        Intrinsics.i(objCreate, "create(...)");
        return (q90.b) objCreate;
    }
}

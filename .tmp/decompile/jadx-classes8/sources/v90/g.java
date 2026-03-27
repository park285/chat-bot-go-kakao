package v90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.A0;
import ry0.M;
import ry0.N;
import ry0.V0;
import ry0.d0;

/* JADX INFO: compiled from: PayOAuthModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lv90/g;", "", "<init>", "()V", "Lq90/a;", "c", "()Lq90/a;", "Lq90/c;", "b", "()Lq90/c;", "Lry0/M;", "a", "()Lry0/M;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {
    public final M a() {
        return N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null)));
    }

    public final q90.c b() {
        Object objCreate = Kt0.b.a.c().baseUrl("https://" + El0.d.a.e() + "kauth.kakao.com").build().create(q90.c.class);
        Intrinsics.i(objCreate, "create(...)");
        return (q90.c) objCreate;
    }

    public final q90.a c() {
        return (q90.a) Kt0.b.a.b(q90.a.class);
    }
}

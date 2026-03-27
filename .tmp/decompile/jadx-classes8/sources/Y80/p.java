package Y80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import su0.h;

/* JADX INFO: compiled from: PayAccountSwitchingTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LY80/p;", "", "<init>", "()V", "", "pageName", "Lsu0/i;", "a", "(Ljava/lang/String;)Lsu0/i;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {
    public static final p a = new p();

    public final su0.i a(String pageName) {
        Intrinsics.j(pageName, "pageName");
        return new su0.k(su0.e.a.a(), new h.b(pageName, "account").c());
    }
}

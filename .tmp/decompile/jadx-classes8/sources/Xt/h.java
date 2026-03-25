package Xt;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1577b;
import ry0.C3122b;
import ry0.C3127g;
import ry0.InterfaceC1576a;

/* JADX INFO: compiled from: ExpiringMediaRepositoryModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LXt/h;", "", "<init>", "()V", "LWt/a;", "dataSource", "LrA/g;", "configRepository", "LZt/a;", "b", "(LWt/a;LrA/g;)LZt/a;", "a", "()LWt/a;", "c", "()LrA/g;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {
    public final Wt.a a() {
        return new Wt.a();
    }

    public final InterfaceC1576a b(Wt.a dataSource, C3127g configRepository) {
        Intrinsics.j(dataSource, "dataSource");
        Intrinsics.j(configRepository, "configRepository");
        return new C1577b(dataSource, configRepository);
    }

    public final C3127g c() {
        C3122b c3122b = null;
        return new C3127g(c3122b, 1, c3122b);
    }
}

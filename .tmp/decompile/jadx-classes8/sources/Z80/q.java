package Z80;

import Z80.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import su0.b;
import su0.h;

/* JADX INFO: compiled from: SameCiTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LZ80/q;", "Lsu0/i;", "LZ80/r;", "", "pageName", "<init>", "(Ljava/lang/String;)V", "Lsu0/b;", "logInfo", "", "track", "(Lsu0/b;)V", "Lsu0/b$d;", "getPage", "()Lsu0/b$d;", "setPage", "(Lsu0/b$d;)V", "page", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class q implements su0.i, r {
    public final /* synthetic */ su0.k C;

    public q(String str) {
        Intrinsics.j(str, "pageName");
        this.C = new su0.k(su0.e.a.a(), new h.b(str, "account").c());
    }

    public void b() {
        r.a.a(this);
    }

    public void c() {
        r.a.b(this);
    }

    public b.d getPage() {
        return this.C.getPage();
    }

    public void setPage(b.d dVar) {
        this.C.setPage(dVar);
    }

    public void track(su0.b logInfo) {
        Intrinsics.j(logInfo, "logInfo");
        this.C.track(logInfo);
    }
}

package Y80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: PayAccountSwitchingGuideTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LY80/h;", "LY80/g;", "Lsu0/i;", "<init>", "()V", "", "a", "b", "c", "", "check", "d", "(Z)V", "Lsu0/b;", "logInfo", "track", "(Lsu0/b;)V", "Lsu0/b$d;", "getPage", "()Lsu0/b$d;", "setPage", "(Lsu0/b$d;)V", "page", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h implements g, su0.i {
    public final /* synthetic */ su0.i C = p.a.a("account_switch_caution");

    @Override // Y80.g
    public void a() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("계정전환_주의사항");
        bVar.v(fVarA.e());
        track(bVar);
    }

    @Override // Y80.g
    public void b() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("계정_전환하기");
        track(bVar);
    }

    @Override // Y80.g
    public void c() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("뒤로가기");
        track(bVar);
    }

    @Override // Y80.g
    public void d(boolean check) {
        String str = "확인했어요_" + (check ? "체크" : "언체크");
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r(str);
        track(bVar);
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

package Y80;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: PayAccountSwitchingIntroTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LY80/j;", "LY80/i;", "Lsu0/i;", "<init>", "()V", "", "a", "c", "f", "e", "b", "g", "h", "d", "Lsu0/b;", "logInfo", "track", "(Lsu0/b;)V", "Lsu0/b$d;", "getPage", "()Lsu0/b$d;", "setPage", "(Lsu0/b$d;)V", "page", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j implements i, su0.i {
    public final /* synthetic */ su0.i C = p.a.a("account_switch_intro");

    @Override // Y80.i
    public void a() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("계정전환_진입");
        bVar.v(fVarA.e());
        track(bVar);
    }

    @Override // Y80.i
    public void b() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("닫기");
        track(bVar);
    }

    @Override // Y80.i
    public void c() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("도움말");
        track(bVar);
    }

    @Override // Y80.i
    public void d() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("앱삭제안내_바텀_취소");
        track(bVar);
    }

    @Override // Y80.i
    public void e() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("다른_계정으로_로그인하기");
        track(bVar);
    }

    @Override // Y80.i
    public void f() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("로그인한_계정으로_이용하기");
        track(bVar);
    }

    @Override // Y80.i
    public void g() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("앱삭제안내_바텀");
        track(bVar);
    }

    public b.d getPage() {
        return this.C.getPage();
    }

    @Override // Y80.i
    public void h() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("앱삭제안내_바텀_계속하기");
        track(bVar);
    }

    public void setPage(b.d dVar) {
        this.C.setPage(dVar);
    }

    public void track(su0.b logInfo) {
        Intrinsics.j(logInfo, "logInfo");
        this.C.track(logInfo);
    }
}

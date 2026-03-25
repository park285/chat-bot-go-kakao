package Z80;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: SameCiDeRegistrationInfoTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"LZ80/h;", "LZ80/q;", "LZ80/g;", "<init>", "()V", "", "a", "k", "l", "f", "n", "i", "g", "d", "m", "c", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h extends q implements g {
    public h() {
        super("registered_account_deactivate");
    }

    @Override // Z80.g
    public void a() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("기가입계정_탈퇴_안내");
        bVar.v(fVarA.e());
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.q, Z80.r
    public void c() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("뒤로가기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void d() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("재가입_불가능_안내_확인");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void f() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("가려진_정보_보기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void g() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("재가입_불가능_안내");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void i() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("재가입_가능");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void k() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("도움말");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void l() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("계속하기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void m() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("재가입_불가능_안내_취소");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.g
    public void n() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("마스킹_해제됨");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }
}

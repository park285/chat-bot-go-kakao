package Z80;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: SameCiRegisterPossibleTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"LZ80/p;", "LZ80/q;", "<init>", "()V", "", "a", "p", "r", "k", "b", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class p extends q {
    public p() {
        super("same_ci_can_deactivate");
    }

    public final void a() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("이미가입된계정_탈퇴_가능");
        bVar.v(fVarA.e());
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.q, Z80.r
    public void b() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("닫기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    public final void k() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("도움말");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    public final void p() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("로그인된_카카오계정으로_사용하기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    public final void r() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("가입했던_카카오계정으로_사용하기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }
}

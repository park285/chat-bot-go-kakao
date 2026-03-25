package Z80;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;
import su0.h;

/* JADX INFO: compiled from: SameCiDeRegisterLoadingTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"LZ80/e;", "LZ80/q;", "LZ80/d;", "<init>", "()V", "", "o", "h", "e", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e extends q implements d {
    public e() {
        super("registered_account_deactivate_loading");
    }

    @Override // Z80.d
    public void e() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("확인");
        bVar.s(new h.b("registered_account_deactivate_complete", "account").c());
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.d
    public void h() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("기가입계정_탈퇴_완료");
        bVar.v(fVarA.e());
        bVar.s(new h.b("registered_account_deactivate_complete", "account").c());
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    @Override // Z80.d
    public void o() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("기가입계정_탈퇴_처리중");
        bVar.v(fVarA.e());
        bVar.s(new h.b("registered_account_deactivate_loading", "account").c());
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }
}

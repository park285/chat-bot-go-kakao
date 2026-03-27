package Z80;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"LZ80/a;", "LZ80/q;", "<init>", "()V", "", "a", "p", "r", "c", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends q {
    public a() {
        super("registered_account_list");
    }

    public final void a() {
        su0.f fVarA = su0.f.e.a();
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("기가입계정_목록");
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

    public final void p() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("복사");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }

    public final void r() {
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("로그인하러_가기");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        track(bVar);
    }
}

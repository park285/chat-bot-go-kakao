package ry0;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;
import su0.e;
import su0.f;
import su0.h;
import su0.i;
import su0.j;
import su0.k;

/* JADX INFO: renamed from: n90.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayOAuthTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0003J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ln90/h;", "Lsu0/i;", "<init>", "()V", "", "kickoutReason", "", "kickoutClientApp", "kickoutMomentHot", "kickoutRequestUrl", "kickoutSceneType", "kickoutForeground", "", "c", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)V", "a", "sceneType", "e", "(Ljava/lang/String;)V", "loginType", "b", "d", "Lsu0/b;", "logInfo", "track", "(Lsu0/b;)V", "Lsu0/b$d;", "getPage", "()Lsu0/b$d;", "setPage", "(Lsu0/b$d;)V", "page", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2999h implements i {
    public final /* synthetic */ k C = new k(e.a.a(), new h.b("account_kick_out", "account").c());

    public final void a(String kickoutReason, boolean kickoutClientApp, boolean kickoutMomentHot, String kickoutRequestUrl, String kickoutSceneType, boolean kickoutForeground) {
        Intrinsics.j(kickoutReason, "kickoutReason");
        Intrinsics.j(kickoutRequestUrl, "kickoutRequestUrl");
        Intrinsics.j(kickoutSceneType, "kickoutSceneType");
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("계정_킥아웃");
        bVar.s(new h.b("account_kick_out", "account").c());
        bVar.o(w.n(new Pair[]{TuplesKt.a("kickOutReason", kickoutReason), TuplesKt.a("kickOutClient", kickoutClientApp ? "앱" : "웹"), TuplesKt.a("kickOutMoment", kickoutMomentHot ? "이용중" : "콜드스타트"), TuplesKt.a("kickOutRequestURL", kickoutRequestUrl), TuplesKt.a("kickoutSceneType", kickoutSceneType), TuplesKt.a("kickoutForeground", kickoutForeground ? "포그라운드" : "백그라운드")}));
        track(bVar);
    }

    public final void b(String loginType) {
        Intrinsics.j(loginType, "loginType");
        setPage(new h.b("account_mutex", "account").c());
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("로그인_타임아웃_" + loginType);
        track(bVar);
    }

    public final void c(String kickoutReason, boolean kickoutClientApp, boolean kickoutMomentHot, String kickoutRequestUrl, String kickoutSceneType, boolean kickoutForeground) {
        Intrinsics.j(kickoutReason, "kickoutReason");
        Intrinsics.j(kickoutRequestUrl, "kickoutRequestUrl");
        Intrinsics.j(kickoutSceneType, "kickoutSceneType");
        f fVarA = f.e.a();
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("계정_킥아웃_얼럿_노출");
        bVar.v(fVarA.e());
        bVar.s(new h.b("account_kick_out", "account").c());
        bVar.o(w.n(new Pair[]{TuplesKt.a("kickOutReason", kickoutReason), TuplesKt.a("kickOutClient", kickoutClientApp ? "앱" : "웹"), TuplesKt.a("kickOutMoment", kickoutMomentHot ? "이용중" : "콜드스타트"), TuplesKt.a("kickOutRequestURL", kickoutRequestUrl), TuplesKt.a("kickoutSceneType", kickoutSceneType), TuplesKt.a("kickoutForeground", kickoutForeground ? "포그라운드" : "백그라운드")}));
        track(bVar);
    }

    public final void d() {
        f fVarA = f.e.a();
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.PAGE_VIEW);
        bVar.r("계정_로그인_화면");
        bVar.v(fVarA.e());
        bVar.s(new h.b("account_mutex", "account").c());
        track(bVar);
    }

    public final void e(String sceneType) {
        Intrinsics.j(sceneType, "sceneType");
        setPage(new h.b("account_mutex", "account").c());
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("갱신_중_타임아웃_" + sceneType);
        track(bVar);
    }

    public b.d getPage() {
        return this.C.getPage();
    }

    public void setPage(b.d dVar) {
        this.C.setPage(dVar);
    }

    public void track(b logInfo) {
        Intrinsics.j(logInfo, "logInfo");
        this.C.track(logInfo);
    }
}

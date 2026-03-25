package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;
import su0.e;
import su0.h;
import su0.i;
import su0.j;
import su0.k;

/* JADX INFO: renamed from: n90.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayOAuthIssueTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ln90/c;", "Lsu0/i;", "<init>", "()V", "", "identifyId", "", "a", "(Ljava/lang/String;)V", "Lsu0/b;", "logInfo", "track", "(Lsu0/b;)V", "Lsu0/b$d;", "getPage", "()Lsu0/b$d;", "setPage", "(Lsu0/b$d;)V", "page", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2992c implements i {
    public static final C2992c D = new C2992c();
    public static final int E = 8;
    public final /* synthetic */ k C = new k(e.a.a(), new h.b("account_issue_tracker", "account").c());

    public final void a(String identifyId) {
        Intrinsics.j(identifyId, "identifyId");
        b bVar = new b();
        bVar.s(j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("계정_모니터링_인증_토큰_헤더_빈값_" + identifyId);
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

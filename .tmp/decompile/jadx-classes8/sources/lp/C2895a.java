package lp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import ry0.C0634p;
import uy0.C;
import uy0.T;
import uy0.g;

/* JADX INFO: renamed from: lp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopperDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u0011\u0010\u000bJ\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006 "}, d2 = {"Llp/a;", "", "<init>", "()V", "", "config", "", "h", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "c", "()Luy0/g;", "", "a", "uid", "f", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "g", "updateTime", "e", "(J)V", "d", "()J", "LEp/p;", "LEp/p;", "prefs", "Luy0/C;", "Luy0/C;", "configFlow", "bannerConsumedFlow", "bannerLastShownFlow", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2895a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0634p prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C<String> configFlow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C<Long> bannerConsumedFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final C<Long> bannerLastShownFlow;

    public C2895a() {
        C0634p c0634p = new C0634p();
        this.prefs = c0634p;
        String strF = c0634p.f();
        this.configFlow = T.a(strF == null ? "" : strF);
        this.bannerConsumedFlow = T.a(Long.valueOf(c0634p.a()));
        this.bannerLastShownFlow = T.a(Long.valueOf(c0634p.b()));
    }

    public final g<Long> a() {
        return this.bannerConsumedFlow;
    }

    public final g<Long> b() {
        return this.bannerLastShownFlow;
    }

    public final g<String> c() {
        return this.configFlow;
    }

    public final long d() {
        return this.prefs.c();
    }

    public final void e(long updateTime) {
        this.prefs.i(updateTime);
    }

    public final Object f(long j, Continuation<? super Unit> continuation) {
        this.prefs.g(j);
        Object objEmit = this.bannerConsumedFlow.emit(Boxing.e(j), continuation);
        return objEmit == rx0.a.f() ? objEmit : Unit.a;
    }

    public final Object g(long j, Continuation<? super Unit> continuation) {
        this.prefs.h(j);
        Object objEmit = this.bannerLastShownFlow.emit(Boxing.e(j), continuation);
        return objEmit == rx0.a.f() ? objEmit : Unit.a;
    }

    public final Object h(String str, Continuation<? super Unit> continuation) {
        this.prefs.l(str);
        Object objEmit = this.configFlow.emit(str, continuation);
        return objEmit == rx0.a.f() ? objEmit : Unit.a;
    }
}

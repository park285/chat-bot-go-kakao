package Xq;

import Xq.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Flag.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b \u0010\u0010R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0010R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\r8F¢\u0006\u0006\u001a\u0004\b,\u0010\u0010R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\r8F¢\u0006\u0006\u001a\u0004\b.\u0010\u0010R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b0\u0010\u0010R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00170\r8F¢\u0006\u0006\u001a\u0004\b2\u0010\u0010¨\u00064"}, d2 = {"LXq/n1;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/b;", "", "()LZ40/b;", "available", "LZ40/a;", "", "b", "()LZ40/a;", "available2", "", "c", "featureFlags", "d", "featureFlagsVersionString", "", "m", "postExpirationPopupNotShow", "l", "needToShowReadPhoneNumbersInfoDialog", "f", "guideVideoAutoPlayNotAlways", "q", "isProfileFeedVideoAutoPlayGuideShown", "j", "needToShowCustomThemeInfoDialog", "o", "shouldShowAccessibilityScriptInjection", "r", "isShowPlusFriendAdDisabledDialog", "p", "isCheckedIgnoringBatteryOptimization", "e", "guideContactsPermissionLastDeferTimeInMillis", "k", "needToShowMarketingAgreement", "i", "marketingAgreementUrl", "g", "marketingAgreementDeferredDays", "h", "marketingAgreementLastShownAt", "n", "shouldCheckMarketingAgreementInterval", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1362n1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    public C1362n1(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.b<Integer> a() {
        return Z40.d.i(this.dataStore, y2.a.a.s());
    }

    public final Z40.a<Long> b() {
        return Z40.d.j(this.dataStore, y2.a.a.t(), 0L);
    }

    public final Z40.b<String> c() {
        return Z40.c.a(this.dataStore, y2.a.a.T0());
    }

    public final Z40.a<String> d() {
        return Z40.d.l(this.dataStore, y2.a.a.U0(), "0.0.0");
    }

    public final Z40.a<Long> e() {
        return Z40.d.j(this.dataStore, y2.a.a.W(), 0L);
    }

    public final Z40.a<Boolean> f() {
        return Z40.d.a(this.dataStore, y2.a.a.x1(), false);
    }

    public final Z40.a<Integer> g() {
        return Z40.d.h(this.dataStore, y2.a.a.E2(), 7);
    }

    public final Z40.a<Long> h() {
        return Z40.d.j(this.dataStore, y2.a.a.F2(), 0L);
    }

    public final Z40.a<String> i() {
        return Z40.d.l(this.dataStore, y2.a.a.G2(), "");
    }

    public final Z40.a<Boolean> j() {
        return Z40.d.a(this.dataStore, y2.a.a.h3(), true);
    }

    public final Z40.a<Boolean> k() {
        return Z40.d.a(this.dataStore, y2.a.a.i3(), false);
    }

    public final Z40.a<Boolean> l() {
        return Z40.d.a(this.dataStore, y2.a.a.j3(), false);
    }

    public final Z40.a<Boolean> m() {
        return Z40.d.a(this.dataStore, y2.a.a.K3(), false);
    }

    public final Z40.a<Boolean> n() {
        return Z40.d.a(this.dataStore, y2.a.a.E4(), false);
    }

    public final Z40.a<Boolean> o() {
        return Z40.d.a(this.dataStore, y2.a.a.F4(), true);
    }

    public final Z40.a<Boolean> p() {
        return Z40.d.a(this.dataStore, y2.a.a.h0(), false);
    }

    public final Z40.a<Boolean> q() {
        return Z40.d.a(this.dataStore, y2.a.a.c6(), false);
    }

    public final Z40.a<Boolean> r() {
        return Z40.d.a(this.dataStore, y2.a.a.L4(), true);
    }
}

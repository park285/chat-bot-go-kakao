package Xq;

import Xq.y2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Friend.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b/\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b \u0010\u000eR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u000eR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b$\u0010\u000eR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b&\u0010\u000eR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b.\u0010\u000eR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b0\u0010\u000eR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b2\u0010\u000eR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\n0*8F¢\u0006\u0006\u001a\u0004\b4\u0010,R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\n0*8F¢\u0006\u0006\u001a\u0004\b6\u0010,R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b8\u0010\u000eR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000eR\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b=\u0010\u000eR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b?\u0010\u000eR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00190\t8F¢\u0006\u0006\u001a\u0004\bA\u0010\u000eR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bC\u0010\u000eR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020:0*8F¢\u0006\u0006\u001a\u0004\bE\u0010,R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020:0*8F¢\u0006\u0006\u001a\u0004\bG\u0010,R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bI\u0010\u000eR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bK\u0010\u000eR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bM\u0010\u000eR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020:0*8F¢\u0006\u0006\u001a\u0004\bO\u0010,R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bQ\u0010\u000eR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bS\u0010\u000eR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bU\u0010\u000eR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bW\u0010\u000eR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bY\u0010\u000eR\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b[\u0010\u000eR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b]\u0010\u000eR\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\b_\u0010\u000eR\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\ba\u0010\u000eR\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020:0\t8F¢\u0006\u0006\u001a\u0004\bc\u0010\u000eR\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\be\u0010\u000eR\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00140\t8F¢\u0006\u0006\u001a\u0004\bg\u0010\u000e¨\u0006i"}, d2 = {"LXq/p1;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/a;", "", "b", "Lkotlin/Lazy;", "n", "()LZ40/a;", "friendListCollapsed", "s", "hiddenFriendListCollapsed", "c", "blockedFriendListCollapsed", "", "K", "isAutoApplyFriendEnabled", "L", "isAutoApplyRecommendFriendEnabled", "", "I", "useContactName", "j", "failFlagForUseContactName", "M", "isFriendsBirthdayEnabled", "J", "isAddibleAsFriendByContact", "g", "eventDecoration", "h", "eventDecorationHideDate", "i", "eventDecorationTracked", "Q", "isShowingEventDecorationAtFirst", "LZ40/b;", "u", "()LZ40/b;", "kakaoAlertIds", "S", "isUpdatedFriendsEnabled", "O", "isMemorialFriendsEnabled", "A", "memorialFriendManageEnabled", "r", "friendsBirthday", "H", "shopUrlForBirthday", "v", "lastBirthdayDate", "", "z", "lastFriendsAddedAt", "P", "isShowHiddenFriendPopup", "R", "isSyncedFavoriteFriends", "d", "contactNameSync", "q", "friendUpdateToken", "p", "friendUpdateInterval", "e", "contactsFullUploadPollingInterval", "w", "lastContactsFullUploadTimestamp", "y", "lastFriendUpdateTimestamp", "x", "lastFriendRecommendListUpdateTimestamp", "C", "recommendedFriendUpdateInterval", "F", "recommendedFriendsUpdatedAt", "E", "recommendedFriendsIds", "D", "recommendedFriendsClearIds", "B", "readNoticeId", "k", "favoriteIds", "t", "issueDayBanner", "G", "seenUpdatedFriendAdId", "f", "doNotShowAgainDialogRecommendFriendDelete", "m", "friendBannerIntervalTurnOnAddByNumber", "l", "friendBannerIgnoredTsTurnOnAddByNumber", "o", "friendTabGlobalAdEnabled", "N", "isFriendsRecoveryNeeded", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1368p1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy friendListCollapsed;

    public C1368p1(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
        this.friendListCollapsed = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.o1
            public final Object invoke() {
                return C1368p1.b(this.C);
            }
        });
    }

    public static final Z40.a b(C1368p1 c1368p1) {
        return Z40.d.l(c1368p1.dataStore, y2.a.a.c1(), "");
    }

    public final Z40.a<Boolean> A() {
        return Z40.d.a(this.dataStore, y2.a.a.P2(), false);
    }

    public final Z40.a<Long> B() {
        return Z40.d.j(this.dataStore, y2.a.a.U3(), -1L);
    }

    public final Z40.b<Long> C() {
        return Z40.d.k(this.dataStore, y2.a.a.m1());
    }

    public final Z40.a<String> D() {
        return Z40.d.l(this.dataStore, y2.a.a.Y3(), "");
    }

    public final Z40.a<String> E() {
        return Z40.d.l(this.dataStore, y2.a.a.Z3(), "");
    }

    public final Z40.a<Long> F() {
        return Z40.d.j(this.dataStore, y2.a.a.a4(), 0L);
    }

    public final Z40.a<String> G() {
        return Z40.d.l(this.dataStore, y2.a.a.h4(), "");
    }

    public final Z40.b<String> H() {
        return Z40.c.a(this.dataStore, y2.a.a.f2());
    }

    public final Z40.a<Integer> I() {
        return Z40.d.h(this.dataStore, y2.a.a.i5(), 0);
    }

    public final Z40.a<Boolean> J() {
        return Z40.d.a(this.dataStore, y2.a.a.a(), true);
    }

    public final Z40.a<Boolean> K() {
        return Z40.d.a(this.dataStore, y2.a.a.Z0(), true);
    }

    public final Z40.a<Boolean> L() {
        return Z40.d.a(this.dataStore, y2.a.a.d1(), true);
    }

    public final Z40.a<Boolean> M() {
        return Z40.d.a(this.dataStore, y2.a.a.y(), true);
    }

    public final Z40.a<Boolean> N() {
        return Z40.d.a(this.dataStore, y2.a.a.e1(), false);
    }

    public final Z40.a<Boolean> O() {
        return Z40.d.a(this.dataStore, y2.a.a.Q5(), true);
    }

    public final Z40.a<Boolean> P() {
        return Z40.d.a(this.dataStore, y2.a.a.A1(), true);
    }

    public final Z40.a<Boolean> Q() {
        return Z40.d.a(this.dataStore, y2.a.a.h6(), false);
    }

    public final Z40.a<Boolean> R() {
        return Z40.d.a(this.dataStore, y2.a.a.V4(), false);
    }

    public final Z40.a<Boolean> S() {
        return Z40.d.a(this.dataStore, y2.a.a.S5(), true);
    }

    public final Z40.a<String> c() {
        return Z40.d.l(this.dataStore, y2.a.a.z(), "");
    }

    public final Z40.a<Integer> d() {
        return Z40.d.h(this.dataStore, y2.a.a.U(), 0);
    }

    public final Z40.b<Long> e() {
        return Z40.d.k(this.dataStore, y2.a.a.V());
    }

    public final Z40.a<Boolean> f() {
        return Z40.d.a(this.dataStore, y2.a.a.l0(), false);
    }

    public final Z40.a<String> g() {
        return Z40.d.l(this.dataStore, y2.a.a.F0(), "");
    }

    public final Z40.a<String> h() {
        return Z40.d.l(this.dataStore, y2.a.a.G0(), "");
    }

    public final Z40.a<Boolean> i() {
        return Z40.d.a(this.dataStore, y2.a.a.H0(), false);
    }

    public final Z40.a<Integer> j() {
        return Z40.d.h(this.dataStore, y2.a.a.L0(), -1);
    }

    public final Z40.a<String> k() {
        return Z40.d.l(this.dataStore, y2.a.a.M0(), "");
    }

    public final Z40.a<Long> l() {
        return Z40.d.j(this.dataStore, y2.a.a.b1(), 0L);
    }

    public final Z40.a<Long> m() {
        return Z40.d.j(this.dataStore, y2.a.a.a1(), 60L);
    }

    public final Z40.a<String> n() {
        return (Z40.a) this.friendListCollapsed.getValue();
    }

    public final Z40.a<Boolean> o() {
        return Z40.d.a(this.dataStore, y2.a.a.f1(), false);
    }

    public final Z40.b<Long> p() {
        return Z40.d.k(this.dataStore, y2.a.a.l1());
    }

    public final Z40.a<Long> q() {
        return Z40.d.j(this.dataStore, y2.a.a.k1(), 0L);
    }

    public final Z40.b<String> r() {
        return Z40.c.a(this.dataStore, y2.a.a.x());
    }

    public final Z40.a<String> s() {
        return Z40.d.l(this.dataStore, y2.a.a.z1(), "");
    }

    public final Z40.a<String> t() {
        return Z40.d.l(this.dataStore, y2.a.a.S1(), "");
    }

    public final Z40.b<String> u() {
        return Z40.d.m(this.dataStore, y2.a.a.s2());
    }

    public final Z40.a<String> v() {
        return Z40.d.l(this.dataStore, y2.a.a.g2(), "");
    }

    public final Z40.a<Long> w() {
        return Z40.d.j(this.dataStore, y2.a.a.j2(), 0L);
    }

    public final Z40.a<Long> x() {
        return Z40.d.j(this.dataStore, y2.a.a.l2(), 0L);
    }

    public final Z40.a<Long> y() {
        return Z40.d.j(this.dataStore, y2.a.a.m2(), 0L);
    }

    public final Z40.a<Long> z() {
        return Z40.d.j(this.dataStore, y2.a.a.k2(), 0L);
    }
}

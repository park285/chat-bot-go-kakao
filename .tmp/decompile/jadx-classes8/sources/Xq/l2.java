package Xq;

import Xq.y2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Setting.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\bN\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0015R!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u0015R!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u0015R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u0015R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b&\u0010\u0013\u001a\u0004\b(\u0010\u0015R!\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u0015R!\u00100\u001a\b\u0012\u0004\u0012\u00020-0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010\u000eR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b1\u0010\u000eR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000eR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b5\u0010\u0015R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b;\u0010\u0015R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b=\u0010\u0015R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b?\u0010\u0015R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bA\u0010\u0015R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bC\u0010\u0015R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bE\u0010\u0015R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bG\u0010\u0015R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bI\u0010\u0015R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b.\u0010\u0015R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bL\u0010\u0015R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bN\u0010\u0015R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00108F¢\u0006\u0006\u001a\u0004\bP\u0010\u0015R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bR\u0010\u0015R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bT\u0010\u0015R\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bV\u0010\u0015R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bX\u0010\u0015R\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0015R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0015R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020-0\u00108F¢\u0006\u0006\u001a\u0004\b^\u0010\u0015R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b`\u0010\u0015R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bb\u0010\u0015R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bd\u0010\u000eR\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bf\u0010\u0015R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bh\u0010\u0015R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bj\u0010\u0015R\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bl\u0010\u0015R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bn\u0010\u0015R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\bp\u0010\u000eR\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020-0\u00108F¢\u0006\u0006\u001a\u0004\br\u0010\u0015R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00108F¢\u0006\u0006\u001a\u0004\bt\u0010\u0015R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bv\u0010\u0015R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\bx\u0010\u0015R\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020-0\u00108F¢\u0006\u0006\u001a\u0004\b*\u0010\u0015¨\u0006{"}, d2 = {"LXq/l2;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/b;", "", "b", "LZ40/b;", "w", "()LZ40/b;", "screenMode", "LZ40/a;", "", "c", "LZ40/a;", "e0", "()LZ40/a;", "isSnowFallEnabled", "d", "Lkotlin/Lazy;", "N", "isSearchKeywordHistoryAvailable", "e", "c0", "isSharpSearchTagAvailable", "", "f", "p", "locoExceptionSendToCrashReporter", "g", "m", "includeLocoMediaMonitorLog", "h", "i", "anrSendToCrashReporter", "H", "isEmoticonSoundInChatroomEnabled", "j", "f0", "isSplitEnabled", "", "k", "q", "passCode", "l", "imageQuality", "D", "videoQuality", "R", "isShakeHomeEnabled", "P", "isShakeHomeCodeScan", "V", "isShakeHomePayment", "S", "isShakeHomeGiftBox", "U", "isShakeHomePayMoneyQr", "W", "isShakeHomeReservation", "Z", "isShakeHomeWireTransfer", "X", "isShakeHomeStudentCard", "Q", "isShakeHomeEdoc", "T", "isShakeHomeMobileId", "Y", "isShakeHomeWallet", "hasShakeHomeNewBadge", "y", "shakeHomeLastUpdatedVersion", "a0", "isShakeTutorialShown", "x", "settingsNewBadgeAvailable", "A", "themeInfoRevision", "z", "themeBadgeRevision", "B", "themeNewBadge", "K", "isLocationAgreed", "I", "isFingerPrintLockEnabled", "J", "isLaboratoryEnable", "n", "laboratoryCheckedFeaturesMap", "M", "isPayClipboardAvailable", "F", "isAddressSuggestHistoryAvailable", "C", "videoAutoPlayOption", "b0", "isSharpLongTapSearch", "G", "isEmoticonKeywordPreviewEnabled", "u", "plusDemoEnabled", "v", "pushWhenSubDeviceLogin", "h0", "isUUIDSearchEnabled", "o", "lockScreenType", "r", "passcodeFailSet", "s", "passcodeFailTimestamp", "L", "isPatternLockMark", "t", "playVideoWithBuiltInPlayer", "ddayWidgetConfigMap", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Z40.b<Integer> screenMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Z40.a<Boolean> isSnowFallEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy isSearchKeywordHistoryAvailable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy isSharpSearchTagAvailable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy locoExceptionSendToCrashReporter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy includeLocoMediaMonitorLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Lazy anrSendToCrashReporter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Z40.a<Boolean> isEmoticonSoundInChatroomEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy isSplitEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy passCode;

    public l2(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
        y2.a aVar = y2.a.a;
        this.screenMode = Z40.d.i(hVar, aVar.f4());
        this.isSnowFallEnabled = Z40.d.a(hVar, aVar.O4(), true);
        this.isSearchKeywordHistoryAvailable = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.e2
            public final Object invoke() {
                return l2.O(this.C);
            }
        });
        this.isSharpSearchTagAvailable = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.f2
            public final Object invoke() {
                return l2.d0(this.C);
            }
        });
        this.locoExceptionSendToCrashReporter = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.g2
            public final Object invoke() {
                return l2.i0(this.C);
            }
        });
        this.includeLocoMediaMonitorLog = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.h2
            public final Object invoke() {
                return l2.E(this.C);
            }
        });
        this.anrSendToCrashReporter = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.i2
            public final Object invoke() {
                return l2.h(this.C);
            }
        });
        this.isEmoticonSoundInChatroomEnabled = Z40.d.a(hVar, aVar.u0(), true);
        this.isSplitEnabled = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.j2
            public final Object invoke() {
                return l2.g0(this.C);
            }
        });
        this.passCode = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xq.k2
            public final Object invoke() {
                return l2.j0(this.C);
            }
        });
    }

    public static final Z40.a E(l2 l2Var) {
        return Z40.d.a(l2Var.dataStore, y2.a.a.D1(), false);
    }

    public static final Z40.a O(l2 l2Var) {
        return Z40.d.a(l2Var.dataStore, y2.a.a.g4(), true);
    }

    public static final Z40.a d0(l2 l2Var) {
        return Z40.d.a(l2Var.dataStore, y2.a.a.C4(), true);
    }

    public static final Z40.a g0(l2 l2Var) {
        return Z40.d.a(l2Var.dataStore, y2.a.a.R5(), true);
    }

    public static final Z40.a h(l2 l2Var) {
        return Z40.d.j(l2Var.dataStore, y2.a.a.k(), 0L);
    }

    public static final Z40.a i0(l2 l2Var) {
        return Z40.d.j(l2Var.dataStore, y2.a.a.D2(), 0L);
    }

    public static final Z40.b j0(l2 l2Var) {
        return Z40.c.a(l2Var.dataStore, y2.a.a.q0());
    }

    public final Z40.a<Integer> A() {
        return Z40.d.h(this.dataStore, y2.a.a.b5(), 0);
    }

    public final Z40.a<Boolean> B() {
        return Z40.d.a(this.dataStore, y2.a.a.c5(), false);
    }

    public final Z40.b<Integer> C() {
        return Z40.d.i(this.dataStore, y2.a.a.J3());
    }

    public final Z40.b<Integer> D() {
        return Z40.d.i(this.dataStore, y2.a.a.t5());
    }

    public final Z40.a<Boolean> F() {
        return Z40.d.a(this.dataStore, y2.a.a.b(), true);
    }

    public final Z40.a<Boolean> G() {
        return Z40.d.a(this.dataStore, y2.a.a.t0(), true);
    }

    public final Z40.a<Boolean> H() {
        return this.isEmoticonSoundInChatroomEnabled;
    }

    public final Z40.a<Boolean> I() {
        return Z40.d.a(this.dataStore, y2.a.a.W0(), false);
    }

    public final Z40.a<Boolean> J() {
        return Z40.d.a(this.dataStore, y2.a.a.Y5(), false);
    }

    public final Z40.a<Boolean> K() {
        return Z40.d.a(this.dataStore, y2.a.a.B2(), false);
    }

    public final Z40.a<Boolean> L() {
        return Z40.d.a(this.dataStore, y2.a.a.B3(), true);
    }

    public final Z40.a<Boolean> M() {
        return Z40.d.a(this.dataStore, y2.a.a.C3(), false);
    }

    public final Z40.a<Boolean> N() {
        return (Z40.a) this.isSearchKeywordHistoryAvailable.getValue();
    }

    public final Z40.a<Boolean> P() {
        return Z40.d.a(this.dataStore, y2.a.a.l4(), false);
    }

    public final Z40.a<Boolean> Q() {
        return Z40.d.a(this.dataStore, y2.a.a.m4(), false);
    }

    public final Z40.a<Boolean> R() {
        return Z40.d.a(this.dataStore, y2.a.a.n4(), false);
    }

    public final Z40.a<Boolean> S() {
        return Z40.d.a(this.dataStore, y2.a.a.o4(), false);
    }

    public final Z40.a<Boolean> T() {
        return Z40.d.a(this.dataStore, y2.a.a.q4(), false);
    }

    public final Z40.a<Boolean> U() {
        return Z40.d.a(this.dataStore, y2.a.a.s4(), false);
    }

    public final Z40.a<Boolean> V() {
        return Z40.d.a(this.dataStore, y2.a.a.t4(), false);
    }

    public final Z40.a<Boolean> W() {
        return Z40.d.a(this.dataStore, y2.a.a.v4(), false);
    }

    public final Z40.a<Boolean> X() {
        return Z40.d.a(this.dataStore, y2.a.a.x4(), false);
    }

    public final Z40.a<Boolean> Y() {
        return Z40.d.a(this.dataStore, y2.a.a.y4(), false);
    }

    public final Z40.a<Boolean> Z() {
        return Z40.d.a(this.dataStore, y2.a.a.z4(), false);
    }

    public final Z40.a<Boolean> a0() {
        return Z40.d.a(this.dataStore, y2.a.a.w4(), false);
    }

    public final Z40.a<Boolean> b0() {
        return Z40.d.a(this.dataStore, y2.a.a.D4(), true);
    }

    public final Z40.a<Boolean> c0() {
        return (Z40.a) this.isSharpSearchTagAvailable.getValue();
    }

    public final Z40.a<Boolean> e0() {
        return this.isSnowFallEnabled;
    }

    public final Z40.a<Boolean> f0() {
        return (Z40.a) this.isSplitEnabled.getValue();
    }

    public final Z40.a<Boolean> h0() {
        return Z40.d.a(this.dataStore, y2.a.a.D0(), true);
    }

    public final Z40.a<Long> i() {
        return (Z40.a) this.anrSendToCrashReporter.getValue();
    }

    public final Z40.a<String> j() {
        return Z40.d.l(this.dataStore, y2.a.a.f0(), "{}");
    }

    public final Z40.a<Boolean> k() {
        return Z40.d.a(this.dataStore, y2.a.a.r4(), true);
    }

    public final Z40.b<Integer> l() {
        return Z40.d.i(this.dataStore, y2.a.a.C1());
    }

    public final Z40.a<Boolean> m() {
        return (Z40.a) this.includeLocoMediaMonitorLog.getValue();
    }

    public final Z40.a<String> n() {
        return Z40.d.l(this.dataStore, y2.a.a.e2(), "");
    }

    public final Z40.b<Integer> o() {
        return Z40.d.i(this.dataStore, y2.a.a.C2());
    }

    public final Z40.a<Long> p() {
        return (Z40.a) this.locoExceptionSendToCrashReporter.getValue();
    }

    public final Z40.b<String> q() {
        return (Z40.b) this.passCode.getValue();
    }

    public final Z40.a<String> r() {
        return Z40.d.l(this.dataStore, y2.a.a.z3(), "");
    }

    public final Z40.a<Long> s() {
        return Z40.d.j(this.dataStore, y2.a.a.A3(), 0L);
    }

    public final Z40.a<Boolean> t() {
        return Z40.d.a(this.dataStore, y2.a.a.F3(), true);
    }

    public final Z40.a<Boolean> u() {
        return Z40.d.a(this.dataStore, y2.a.a.H3(), true);
    }

    public final Z40.a<Boolean> v() {
        return Z40.d.a(this.dataStore, y2.a.a.T4(), true);
    }

    public final Z40.b<Integer> w() {
        return this.screenMode;
    }

    public final Z40.a<Long> x() {
        return Z40.d.j(this.dataStore, y2.a.a.j4(), 0L);
    }

    public final Z40.a<Integer> y() {
        return Z40.d.h(this.dataStore, y2.a.a.p4(), 0);
    }

    public final Z40.a<Integer> z() {
        return Z40.d.h(this.dataStore, y2.a.a.a5(), 0);
    }
}

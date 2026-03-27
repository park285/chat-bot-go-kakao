package ry0;

import R1.i;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0761g;
import ry0.C1234e;

/* JADX INFO: renamed from: X80.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C1234e {
    public static final C1234e a = new C1234e();
    public static Function2<l, Integer, Unit> b = j1.c.c(388546633, false, a.C);
    public static Function2<l, Integer, Unit> c = j1.c.c(1784361028, false, b.C);
    public static Function2<l, Integer, Unit> d = j1.c.c(2055439981, false, c.C);
    public static Function2<l, Integer, Unit> e = j1.c.c(860498110, false, d.C);

    /* JADX INFO: renamed from: X80.e$a */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public static final a C = new a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(388546633, i, -1, "com.kakaopay.account.sameci.switching.presentation.ComposableSingletons$PayAccountSwitchingLoadingScreenKt.lambda-1.<anonymous> (PayAccountSwitchingLoadingScreen.kt:81)");
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.e$b */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public static final b C = new b();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1784361028, i, -1, "com.kakaopay.account.sameci.switching.presentation.ComposableSingletons$PayAccountSwitchingLoadingScreenKt.lambda-2.<anonymous> (PayAccountSwitchingLoadingScreen.kt:144)");
            }
            h1.c(i.a(C0761g.B, lVar, 0), lVar, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.e$c */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function2<l, Integer, Unit> {
        public static final c C = new c();

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c() {
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(2055439981, i, -1, "com.kakaopay.account.sameci.switching.presentation.ComposableSingletons$PayAccountSwitchingLoadingScreenKt.lambda-3.<anonymous> (PayAccountSwitchingLoadingScreen.kt:177)");
            }
            SwitchingLoadingUiState switchingLoadingUiState = new SwitchingLoadingUiState(true, C0761g.E, C0761g.A, C0761g.z);
            d.a aVar = androidx.compose.ui.d.z0;
            lVar.s(-595529452);
            Object objN = lVar.N();
            if (objN == l.a.a()) {
                objN = new Function0() { // from class: X80.f
                    public final Object invoke() {
                        return C1234e.c.c();
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            C1216X0.d(aVar, switchingLoadingUiState, null, null, (Function0) objN, lVar, 24582, 12);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.e$d */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Function2<l, Integer, Unit> {
        public static final d C = new d();

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c() {
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(860498110, i, -1, "com.kakaopay.account.sameci.switching.presentation.ComposableSingletons$PayAccountSwitchingLoadingScreenKt.lambda-4.<anonymous> (PayAccountSwitchingLoadingScreen.kt:195)");
            }
            SwitchingLoadingUiState switchingLoadingUiState = new SwitchingLoadingUiState(false, C0761g.E, C0761g.A, C0761g.z);
            d.a aVar = androidx.compose.ui.d.z0;
            lVar.s(912043765);
            Object objN = lVar.N();
            if (objN == l.a.a()) {
                objN = new Function0() { // from class: X80.g
                    public final Object invoke() {
                        return C1234e.d.c();
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            C1216X0.d(aVar, switchingLoadingUiState, null, null, (Function0) objN, lVar, 24582, 12);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public final Function2<l, Integer, Unit> a() {
        return b;
    }

    public final Function2<l, Integer, Unit> b() {
        return c;
    }
}

package ry0;

import G0.A;
import G0.x;
import K1.v;
import M1.g;
import N1.X;
import R1.e;
import R1.i;
import a1.G;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.J0;
import androidx.compose.foundation.layout.L0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.m;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.widget.SquircleBitmapDrawable;
import com.kakao.talk.widget.compose.viewinterop.ProfileKt;
import es.Wd;
import eu.ExpiringMediaAlarmItemUiState;
import eu.Info;
import eu.Preview;
import eu.Profile;
import eu.Summary;
import j1.c;
import j2.h;
import j2.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import ry0.C1747F;
import ry0.C2561a;
import ry0.EnumC1925a;
import ry0.InterfaceC1740B0;
import ry0.InterfaceC1746E0;
import v1.C2966n0;
import v1.C2986z;
import v1.I;

/* JADX INFO: renamed from: bu.F, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0093\u0001\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u001d²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lgu/a;", "viewModel", "Lkotlin/Function0;", "", "onClickNavigationIcon", "Lkotlin/Function1;", "Leu/d;", "onLoadMoreClick", "Lbu/E0;", "topAppbarEvent", "Lbu/B0;", "infoEvent", "Leu/a;", "onDeleteAllMediaInChatRoomForDebug", "onChangeExpiringMediaAlarmConfigForDebug", "f", "(Lgu/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "k", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "Leu/g;", "expiringMediaProfile", "Leu/f;", "infoUiState", "", "alarms", "Lj2/h;", "headerHeight", "", "shouldScrollToBottom", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1747F {

    /* JADX INFO: renamed from: bu.F$a */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ u1<Profile> D;
        public final /* synthetic */ Function1<InterfaceC1746E0, Unit> E;

        /* JADX INFO: renamed from: bu.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0216a implements Function3<v0, l, Integer, Unit> {
            public final /* synthetic */ Function1<InterfaceC1746E0, Unit> C;

            /* JADX WARN: Multi-variable type inference failed */
            public C0216a(Function1<? super InterfaceC1746E0, Unit> function1) {
                this.C = function1;
            }

            public final void a(v0 v0Var, l lVar, int i) {
                Intrinsics.j(v0Var, "$this$TdAppBar");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(846191539, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreen.<anonymous>.<anonymous> (ExpiringMediaAlarmLogScreen.kt:89)");
                }
                C1747F.k(this.C, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((v0) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, u1<Profile> u1Var, Function1<? super InterfaceC1746E0, Unit> function1) {
            this.C = function0;
            this.D = u1Var;
            this.E = function1;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1550166769, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreen.<anonymous> (ExpiringMediaAlarmLogScreen.kt:87)");
            }
            String name = C1747F.h(this.D).getName();
            long jH = I.b.h();
            d.a aVar = d.z0;
            G0 g0E = N0.e(G0.a, lVar, 6);
            L0.a aVar2 = L0.a;
            C2986z.p(J0.d(aVar, I0.i(g0E, L0.l(aVar2.g(), aVar2.f()))), name, null, false, null, null, null, null, null, 0, 0L, null, this.C, null, c.e(846191539, true, new C0216a(this.E), lVar, 54), false, I.k(jH), lVar, 0, 1794048, 12284);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.F$b */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ C2561a C;
        public final /* synthetic */ u1<Info> D;
        public final /* synthetic */ u1<Profile> E;
        public final /* synthetic */ Function1<ExpiringMediaAlarmItemUiState, Unit> F;
        public final /* synthetic */ Function1<ExpiringMediaAlarmItemUiState, Unit> G;
        public final /* synthetic */ Function1<Preview, Unit> H;
        public final /* synthetic */ long I;
        public final /* synthetic */ Context J;
        public final /* synthetic */ Function1<InterfaceC1740B0, Unit> K;

        /* JADX INFO: renamed from: bu.F$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreenKt$ExpiringMediaAlarmLogScreen$3$1$1$1", f = "ExpiringMediaAlarmLogScreen.kt", l = {117}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ A D;
            public final /* synthetic */ u1<Boolean> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(A a, u1<Boolean> u1Var, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = a;
                this.E = u1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    if (b.A(this.E)) {
                        A a = this.D;
                        int iG = a.y().g() - 1;
                        this.C = 1;
                        if (A.M(a, iG, 0, this, 2, (Object) null) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: bu.F$b$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreenKt$ExpiringMediaAlarmLogScreen$3$1$2$1", f = "ExpiringMediaAlarmLogScreen.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C1748b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ u1<Info> D;
            public final /* synthetic */ p0<h> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1748b(u1<Info> u1Var, p0<h> p0Var, Continuation<? super C1748b> continuation) {
                super(2, continuation);
                this.D = u1Var;
                this.E = p0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1748b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (!C1747F.i(this.D).getIsVisible()) {
                    b.B(this.E, h.g(0));
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: bu.F$b$c */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class c implements Function3<G0.c, l, Integer, Unit> {
            public final /* synthetic */ u1<Info> C;

            public c(u1<Info> u1Var) {
                this.C = u1Var;
            }

            public final void a(G0.c cVar, l lVar, int i) {
                Intrinsics.j(cVar, "$this$item");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(59128847, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaAlarmLogScreen.kt:133)");
                }
                lVar.s(535610349);
                if (C1747F.i(this.C).getIsVisible()) {
                    A0.a(y0.i(androidx.compose.ui.d.z0, h.g(3)), lVar, 6);
                }
                lVar.p();
                C1765Y.j(i.a(2132019490, lVar, 6), 0, lVar, 0, 2);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((G0.c) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: bu.F$b$d */
        /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class d implements Function3<s, l, Integer, Unit> {
            public final /* synthetic */ ExpiringMediaAlarmItemUiState C;
            public final /* synthetic */ Function1<ExpiringMediaAlarmItemUiState, Unit> D;
            public final /* synthetic */ Function1<Preview, Unit> E;

            /* JADX INFO: renamed from: bu.F$b$d$a */
            /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a implements Function0<Unit> {
                public final /* synthetic */ Function1<ExpiringMediaAlarmItemUiState, Unit> C;
                public final /* synthetic */ ExpiringMediaAlarmItemUiState D;

                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super ExpiringMediaAlarmItemUiState, Unit> function1, ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState) {
                    this.C = function1;
                    this.D = expiringMediaAlarmItemUiState;
                }

                public final void a() {
                    EnumC1925a.C072.action(4).h();
                    this.C.invoke(this.D);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: bu.F$b$d$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0217b implements Function0<Unit> {
                public final /* synthetic */ Function1<ExpiringMediaAlarmItemUiState, Unit> C;
                public final /* synthetic */ ExpiringMediaAlarmItemUiState D;

                /* JADX WARN: Multi-variable type inference failed */
                public C0217b(Function1<? super ExpiringMediaAlarmItemUiState, Unit> function1, ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState) {
                    this.C = function1;
                    this.D = expiringMediaAlarmItemUiState;
                }

                public final void a() {
                    this.C.invoke(this.D);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    a();
                    return Unit.a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public d(ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState, Function1<? super ExpiringMediaAlarmItemUiState, Unit> function1, Function1<? super Preview, Unit> function12) {
                this.C = expiringMediaAlarmItemUiState;
                this.D = function1;
                this.E = function12;
            }

            public final void a(s sVar, l lVar, int i) {
                Intrinsics.j(sVar, "$this$ExpiringMediaProfileInfoContainer");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(1131489246, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaAlarmLogScreen.kt:144)");
                }
                List<Preview> listC = this.C.c();
                Summary summary = this.C.getSummary();
                boolean zF = this.C.f();
                lVar.s(-845019533);
                boolean zR = lVar.r(this.D) | lVar.P(this.C);
                Function1<ExpiringMediaAlarmItemUiState, Unit> function1 = this.D;
                ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState = this.C;
                Object objN = lVar.N();
                if (zR || objN == l.a.a()) {
                    objN = new a(function1, expiringMediaAlarmItemUiState);
                    lVar.H(objN);
                }
                Function0 function0 = (Function0) objN;
                lVar.p();
                lVar.s(-845012338);
                boolean zR2 = lVar.r(this.D) | lVar.P(this.C);
                Function1<ExpiringMediaAlarmItemUiState, Unit> function12 = this.D;
                ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState2 = this.C;
                Object objN2 = lVar.N();
                if (zR2 || objN2 == l.a.a()) {
                    objN2 = new C0217b(function12, expiringMediaAlarmItemUiState2);
                    lVar.H(objN2);
                }
                lVar.p();
                cu.g.g(listC, summary, zF, function0, (Function0) objN2, this.E, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((s) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: bu.F$b$e */
        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        public static final class e extends Lambda implements Function1 {
            public static final e C = new e();

            public e() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m16invoke((ExpiringMediaAlarmItemUiState) obj);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m16invoke(ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState) {
                return null;
            }
        }

        /* JADX INFO: renamed from: bu.F$b$f */
        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        public static final class f extends Lambda implements Function1<Integer, Object> {
            public final /* synthetic */ Function1 C;
            public final /* synthetic */ List D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Function1 function1, List list) {
                super(1);
                this.C = function1;
                this.D = list;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return this.C.invoke(this.D.get(i));
            }
        }

        /* JADX INFO: renamed from: bu.F$b$g */
        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "LG0/c;", "", "it", "", "invoke", "(LG0/c;ILandroidx/compose/runtime/l;I)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension
        public static final class g extends Lambda implements Function4<G0.c, Integer, l, Integer, Unit> {
            public final /* synthetic */ List C;
            public final /* synthetic */ Function1 D;
            public final /* synthetic */ u1 E;
            public final /* synthetic */ Function1 F;
            public final /* synthetic */ Function1 G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(List list, Function1 function1, u1 u1Var, Function1 function12, Function1 function13) {
                super(4);
                this.C = list;
                this.D = function1;
                this.E = u1Var;
                this.F = function12;
                this.G = function13;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((G0.c) obj, ((Number) obj2).intValue(), (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }

            public final void invoke(G0.c cVar, int i, l lVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (lVar.r(cVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= lVar.w(i) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState = (ExpiringMediaAlarmItemUiState) this.C.get(i);
                lVar.s(-575633433);
                C1765Y.q(expiringMediaAlarmItemUiState, C1747F.h(this.E), this.D, j1.c.e(1131489246, true, new d(expiringMediaAlarmItemUiState, this.F, this.G), lVar, 54), lVar, 3072);
                lVar.p();
                if (o.L()) {
                    o.T();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C2561a c2561a, u1<Info> u1Var, u1<Profile> u1Var2, Function1<? super ExpiringMediaAlarmItemUiState, Unit> function1, Function1<? super ExpiringMediaAlarmItemUiState, Unit> function12, Function1<? super Preview, Unit> function13, long j, Context context, Function1<? super InterfaceC1740B0, Unit> function14) {
            this.C = c2561a;
            this.D = u1Var;
            this.E = u1Var2;
            this.F = function1;
            this.G = function12;
            this.H = function13;
            this.I = j;
            this.J = context;
            this.K = function14;
        }

        public static final boolean A(u1<Boolean> u1Var) {
            return ((Boolean) u1Var.getValue()).booleanValue();
        }

        public static final void B(p0<h> p0Var, float f2) {
            p0Var.setValue(h.d(f2));
        }

        private static final List<ExpiringMediaAlarmItemUiState> p(u1<? extends List<ExpiringMediaAlarmItemUiState>> u1Var) {
            return (List) u1Var.getValue();
        }

        public static final float q(p0<h> p0Var) {
            return ((h) p0Var.getValue()).l();
        }

        public static final Unit r(u1 u1Var, u1 u1Var2, Function1 function1, u1 u1Var3, Function1 function12, Function1 function13, x xVar) {
            Intrinsics.j(xVar, "$this$LazyColumn");
            x.h(xVar, (Object) null, (Object) null, j1.c.c(59128847, true, new c(u1Var)), 3, (Object) null);
            List<ExpiringMediaAlarmItemUiState> listP = p(u1Var2);
            xVar.e(listP.size(), (Function1) null, new f(e.C, listP), j1.c.c(-632812321, true, new g(listP, function1, u1Var3, function12, function13)));
            C1767a c1767a = C1767a.a;
            x.h(xVar, (Object) null, (Object) null, c1767a.a(), 3, (Object) null);
            x.h(xVar, (Object) null, (Object) null, c1767a.b(), 3, (Object) null);
            return Unit.a;
        }

        public static final Unit s(j2.d dVar, p0 p0Var, v vVar) {
            Intrinsics.j(vVar, "coords");
            B(p0Var, dVar.x(r.f(vVar.a())));
            return Unit.a;
        }

        public static final BannerLayout t(Context context, final Function1 function1, Context context2) {
            Intrinsics.j(context2, "it");
            Wd wdC = Wd.c(LayoutInflater.from(context));
            wdC.g.setText(context.getString(2132019496));
            wdC.c.setText(context.getString(2132019495));
            wdC.b.setText(context.getString(2132018064));
            wdC.f.setText(context.getString(2132025627));
            wdC.b.setOnClickListener(new View.OnClickListener() { // from class: bu.L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1747F.b.u(function1, view);
                }
            });
            wdC.f.setOnClickListener(new View.OnClickListener() { // from class: bu.M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1747F.b.w(function1, view);
                }
            });
            wdC.getRoot().setVisibility(0);
            return wdC.getRoot();
        }

        public static final void u(Function1 function1, View view) {
            function1.invoke(InterfaceC1740B0.b.a);
        }

        public static final void w(Function1 function1, View view) {
            function1.invoke(InterfaceC1740B0.a.a);
        }

        public static final Unit y(SquircleBitmapDrawable squircleBitmapDrawable, BannerLayout bannerLayout) {
            Intrinsics.j(bannerLayout, "it");
            Wd.a(bannerLayout).d.loadImmediately(squircleBitmapDrawable);
            return Unit.a;
        }

        public static final boolean z(A a, u1 u1Var) {
            return !p(u1Var).isEmpty() && a.y().g() > 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            o((k0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }

        public final void o(k0 k0Var, l lVar, int i) {
            int i2;
            Object obj;
            Function1<InterfaceC1740B0, Unit> function1;
            androidx.compose.foundation.layout.l lVar2;
            p0 p0Var;
            Context context;
            androidx.compose.ui.d dVar;
            u1<Info> u1Var;
            j2.d dVar2;
            Object obj2;
            Intrinsics.j(k0Var, "paddingValues");
            if ((i & 6) == 0) {
                i2 = i | (lVar.r(k0Var) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1038137700, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmLogScreen.<anonymous> (ExpiringMediaAlarmLogScreen.kt:99)");
            }
            final u1 u1VarC = J3.a.c(this.C.e2(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
            l lVar3 = lVar;
            lVar3.s(1239009680);
            Object objN = lVar3.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = j1.j(h.d(h.g(0)), (i1) null, 2, (Object) null);
                lVar3.H(objN);
            }
            p0 p0Var2 = (p0) objN;
            lVar3.p();
            j2.d dVar3 = (j2.d) lVar3.F(X.e());
            androidx.compose.ui.d dVar4 = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarH = i0.h(y0.f(dVar4, 0.0f, 1, (Object) null), k0Var);
            c.a aVar2 = o1.c.a;
            c.b bVarG = aVar2.g();
            final u1<Info> u1Var2 = this.D;
            final u1<Profile> u1Var3 = this.E;
            final Function1<ExpiringMediaAlarmItemUiState, Unit> function12 = this.F;
            final Function1<ExpiringMediaAlarmItemUiState, Unit> function13 = this.G;
            final Function1<Preview, Unit> function14 = this.H;
            long j = this.I;
            Context context2 = this.J;
            Function1<InterfaceC1740B0, Unit> function15 = this.K;
            K1.I iA = q.a(androidx.compose.foundation.layout.f.a.h(), bVarG, lVar3, 48);
            int iA2 = j.a(lVar3, 0);
            androidx.compose.runtime.x xVarF = lVar3.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar3, dVarH);
            g.a aVar3 = M1.g.c0;
            Function0 function0A = aVar3.a();
            if (lVar3.B() == null) {
                j.c();
            }
            lVar3.k();
            if (lVar3.z()) {
                lVar3.T(function0A);
            } else {
                lVar3.g();
            }
            l lVarA = z1.a(lVar3);
            z1.c(lVarA, iA, aVar3.c());
            z1.c(lVarA, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                lVarA.H(Integer.valueOf(iA2));
                lVarA.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA, dVarE, aVar3.d());
            t tVar = t.a;
            final A aC = G0.B.c(0, 0, lVar3, 0, 3);
            lVar3.s(670739277);
            Object objN2 = lVar3.N();
            if (objN2 == aVar.a()) {
                objN2 = j1.e(new Function0() { // from class: bu.G
                    public final Object invoke() {
                        return Boolean.valueOf(C1747F.b.z(aC, u1VarC));
                    }
                });
                lVar3.H(objN2);
            }
            u1 u1Var4 = (u1) objN2;
            lVar3.p();
            Boolean boolValueOf = Boolean.valueOf(A(u1Var4));
            lVar3.s(670745928);
            boolean zR = lVar3.r(aC);
            Object objN3 = lVar3.N();
            if (zR || objN3 == aVar.a()) {
                objN3 = new M(aC, u1Var4, null);
                lVar3.H(objN3);
            }
            lVar3.p();
            O.g(boolValueOf, (Function2) objN3, lVar3, 0);
            Boolean boolValueOf2 = Boolean.valueOf(C1747F.i(u1Var2).getIsVisible());
            lVar3.s(670751461);
            boolean zR2 = lVar3.r(u1Var2);
            Object objN4 = lVar3.N();
            if (zR2 || objN4 == aVar.a()) {
                obj = null;
                objN4 = new C1748b(u1Var2, p0Var2, null);
                lVar3.H(objN4);
            } else {
                obj = null;
            }
            lVar3.p();
            O.g(boolValueOf2, (Function2) objN4, lVar3, 0);
            androidx.compose.ui.d dVarF = y0.f(dVar4, 0.0f, 1, obj);
            K1.I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA3 = j.a(lVar3, 0);
            androidx.compose.runtime.x xVarF2 = lVar3.f();
            androidx.compose.ui.d dVarE2 = androidx.compose.ui.c.e(lVar3, dVarF);
            Function0 function0A2 = aVar3.a();
            if (lVar3.B() == null) {
                j.c();
            }
            lVar3.k();
            if (lVar3.z()) {
                lVar3.T(function0A2);
            } else {
                lVar3.g();
            }
            l lVarA2 = z1.a(lVar3);
            z1.c(lVarA2, iH, aVar3.c());
            z1.c(lVarA2, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA3))) {
                lVarA2.H(Integer.valueOf(iA3));
                lVarA2.d(Integer.valueOf(iA3), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar3.d());
            androidx.compose.foundation.layout.l lVar4 = m.a;
            lVar3.s(-962107317);
            if (p(u1VarC).isEmpty()) {
                function1 = function15;
                lVar2 = lVar4;
                p0Var = p0Var2;
                context = context2;
                dVar = dVar4;
                u1Var = u1Var2;
                dVar2 = dVar3;
                obj2 = null;
            } else {
                androidx.compose.ui.d dVarF2 = y0.f(dVar4, 0.0f, 1, (Object) null);
                k0 k0VarE = i0.e(0.0f, q(p0Var2), 0.0f, 0.0f, 13, (Object) null);
                lVar3.s(-962098508);
                boolean zR3 = lVar3.r(u1Var2) | lVar3.r(u1VarC) | lVar3.r(u1Var3) | lVar3.r(function12) | lVar3.r(function13) | lVar3.r(function14);
                Object objN5 = lVar3.N();
                if (zR3 || objN5 == aVar.a()) {
                    Function1 function16 = new Function1() { // from class: bu.H
                        public final Object invoke(Object obj3) {
                            return C1747F.b.r(u1Var2, u1VarC, function12, u1Var3, function13, function14, (x) obj3);
                        }
                    };
                    lVar3.H(function16);
                    objN5 = function16;
                }
                lVar3.p();
                function1 = function15;
                lVar2 = lVar4;
                p0Var = p0Var2;
                context = context2;
                dVar = dVar4;
                u1Var = u1Var2;
                dVar2 = dVar3;
                obj2 = null;
                G0.b.a(dVarF2, aC, k0VarE, false, (f.m) null, (c.b) null, (D0.o) null, false, (Function1) objN5, lVar, 6, 248);
                lVar3 = lVar;
                C2966n0.g(j, lVar3, 0, 0);
            }
            lVar3.p();
            lVar3.s(-962031606);
            if (C1747F.i(u1Var).getIsVisible()) {
                final SquircleBitmapDrawable xmlDrawableForProfile = ProfileKt.getXmlDrawableForProfile(2131231953, lVar3, 6);
                androidx.compose.ui.d dVarI = lVar2.i(y0.h(dVar, 0.0f, 1, obj2), aVar2.m());
                lVar3.s(-962021807);
                final j2.d dVar5 = dVar2;
                boolean zR4 = lVar3.r(dVar5);
                Object objN6 = lVar3.N();
                if (zR4 || objN6 == aVar.a()) {
                    final p0 p0Var3 = p0Var;
                    objN6 = new Function1() { // from class: bu.I
                        public final Object invoke(Object obj3) {
                            return C1747F.b.s(dVar5, p0Var3, (v) obj3);
                        }
                    };
                    lVar3.H(objN6);
                }
                lVar3.p();
                androidx.compose.ui.d dVarK = i0.k(androidx.compose.ui.layout.c.a(dVarI, (Function1) objN6), h.g(8), 0.0f, 2, obj2);
                lVar3.s(-962013808);
                final Context context3 = context;
                final Function1<InterfaceC1740B0, Unit> function17 = function1;
                boolean zP = lVar3.P(context3) | lVar3.r(function17);
                Object objN7 = lVar3.N();
                if (zP || objN7 == aVar.a()) {
                    objN7 = new Function1() { // from class: bu.J
                        public final Object invoke(Object obj3) {
                            return C1747F.b.t(context3, function17, (Context) obj3);
                        }
                    };
                    lVar3.H(objN7);
                }
                Function1 function18 = (Function1) objN7;
                lVar3.p();
                lVar3.s(-961982636);
                boolean zP2 = lVar3.P(xmlDrawableForProfile);
                Object objN8 = lVar3.N();
                if (zP2 || objN8 == aVar.a()) {
                    objN8 = new Function1() { // from class: bu.K
                        public final Object invoke(Object obj3) {
                            return C1747F.b.y(xmlDrawableForProfile, (BannerLayout) obj3);
                        }
                    };
                    lVar3.H(objN8);
                }
                lVar3.p();
                n2.f.a(function18, dVarK, (Function1) objN8, lVar3, 0, 0);
            }
            lVar.p();
            lVar.i();
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final ry0.C2561a r31, final kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super eu.ExpiringMediaAlarmItemUiState, kotlin.Unit> r33, final kotlin.jvm.functions.Function1<? super ry0.InterfaceC1746E0, kotlin.Unit> r34, final kotlin.jvm.functions.Function1<? super ry0.InterfaceC1740B0, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super eu.Preview, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super eu.ExpiringMediaAlarmItemUiState, kotlin.Unit> r37, androidx.compose.runtime.l r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1747F.f(gu.a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit g(ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState) {
        Intrinsics.j(expiringMediaAlarmItemUiState, "it");
        return Unit.a;
    }

    public static final Profile h(u1<Profile> u1Var) {
        return (Profile) u1Var.getValue();
    }

    public static final Info i(u1<Info> u1Var) {
        return (Info) u1Var.getValue();
    }

    public static final Unit j(C2561a c2561a, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, int i2, l lVar, int i3) {
        f(c2561a, function0, function1, function12, function13, function14, function15, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void k(final Function1<? super InterfaceC1746E0, Unit> function1, l lVar, final int i) {
        int i2;
        l lVarA = lVar.A(-2141868996);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(-2141868996, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.TopAppbar (ExpiringMediaAlarmLogScreen.kt:207)");
            }
            d.a aVar = d.z0;
            d dVarD = y0.d(aVar, 0.0f, 1, (Object) null);
            K1.I iB = t0.b(f.a.o(h.g(6)), o1.c.a.i(), lVarA, 54);
            int iA = j.a(lVarA, 0);
            androidx.compose.runtime.x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarD);
            g.a aVar2 = g.c0;
            Function0 function0A = aVar2.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iB, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            w0 w0Var = w0.a;
            float f = 10;
            float f2 = 4;
            d dVarJ = i0.j(aVar, h.g(f2), h.g(f));
            lVarA.s(271863805);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objN = lVarA.N();
            if (z || objN == l.a.a()) {
                objN = new Function0() { // from class: bu.C
                    public final Object invoke() {
                        return C1747F.m(function1);
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            d dVarD2 = androidx.compose.foundation.b.d(dVarJ, false, (String) null, (T1.i) null, (Function0) objN, 7, (Object) null);
            z1.b bVarC = e.c(2131232829, lVarA, 6);
            a1.e eVar = a1.e.a;
            int i4 = a1.e.b;
            G.b(bVarC, i.a(2132025857, lVarA, 6) + i.a(2132025485, lVarA, 6), dVarD2, eVar.c(lVarA, i4).y(), lVarA, 0, 0);
            d dVarJ2 = i0.j(aVar, h.g(f2), h.g(f));
            lVarA.s(271878011);
            boolean z2 = i3 == 4;
            Object objN2 = lVarA.N();
            if (z2 || objN2 == l.a.a()) {
                objN2 = new Function0() { // from class: bu.D
                    public final Object invoke() {
                        return C1747F.n(function1);
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            d dVarD3 = androidx.compose.foundation.b.d(dVarJ2, false, (String) null, (T1.i) null, (Function0) objN2, 7, (Object) null);
            G.b(e.c(2131232080, lVarA, 6), i.a(2132018974, lVarA, 6) + i.a(2132025485, lVarA, 6), dVarD3, eVar.c(lVarA, i4).y(), lVarA, 0, 0);
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.E
                public final Object invoke(Object obj, Object obj2) {
                    return C1747F.l(function1, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l(Function1 function1, int i, l lVar, int i2) {
        k(function1, lVar, androidx.compose.runtime.G0.a(i | 1));
        return Unit.a;
    }

    public static final Unit m(Function1 function1) {
        function1.invoke(InterfaceC1746E0.a.a);
        return Unit.a;
    }

    public static final Unit n(Function1 function1) {
        function1.invoke(InterfaceC1746E0.b.a);
        return Unit.a;
    }
}

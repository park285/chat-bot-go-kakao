package ry0;

import F0.n;
import H0.o;
import I0.C;
import I0.D;
import I0.m;
import I0.v;
import K1.I;
import L00.Y0;
import M1.g;
import V1.B;
import V1.V;
import a1.A0;
import a1.B0;
import a1.C0;
import a1.E0;
import a1.u;
import a1.z0;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import eu.h;
import eu.i;
import g2.q;
import g2.s;
import iq.EnumC2825b;
import j2.r;
import j2.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import o1.c;
import ry0.C1804s0;
import ry0.C1927c;
import ry0.C2576k;
import ry0.EnumC1925a;
import ry0.O;
import v1.C2942b0;
import v1.K;
import v1.t0;
import x1.g;

/* JADX INFO: renamed from: bu.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001am\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\"\u0010#\u001a/\u0010'\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0003¢\u0006\u0004\b'\u0010(\u001a?\u0010*\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020)2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0003¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020,2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100\u001a/\u00105\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u0001032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¢\u0006\u0004\b5\u00106¨\u00068²\u0006\u0010\u00107\u001a\u0004\u0018\u0001038\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "Lgu/k;", "viewModel", "Leu/i$b;", "uiState", "", "F", "(Landroidx/compose/ui/d;Lgu/k;Leu/i$b;Landroidx/compose/runtime/l;II)V", "Lkotlin/Function1;", "Leu/h;", "onItemClick", "I", "(Landroidx/compose/ui/d;Leu/i$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "onMoveToChatLogClick", "x", "(Landroidx/compose/ui/d;Leu/i$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "Lbu/u0;", "tabType", "D", "(Landroidx/compose/ui/d;Leu/i$b;Lbu/u0;Landroidx/compose/runtime/l;II)V", "Lkotlin/Function0;", "onSaveAllClick", "onSubscriptionClick", "t", "(Landroidx/compose/ui/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "items", "Lj2/h;", "minWidth", "Landroidx/compose/foundation/layout/f$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/f$e;", "horizontalArrangement", "z", "(Landroidx/compose/ui/d;Ljava/util/List;FLandroidx/compose/foundation/layout/f$m;Landroidx/compose/foundation/layout/f$e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "Leu/h$b;", "item", "onClick", "T", "(Landroidx/compose/ui/d;Leu/h$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Leu/h$a;", "L", "(Landroidx/compose/ui/d;Leu/h$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Leu/i;", "", "selectedTabIndex", "Y", "(Leu/i;I)V", "Landroid/view/View;", "anchorView", "LK1/v;", "coordinates", "Z", "(Landroid/view/View;LK1/v;Lkotlin/jvm/functions/Function0;)V", "moreIconLayoutCoordinates", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1804s0 {

    /* JADX INFO: renamed from: bu.s0$a */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function0<Unit> {
        public final /* synthetic */ Function1<eu.h, Unit> C;
        public final /* synthetic */ eu.h D;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super eu.h, Unit> function1, eu.h hVar) {
            this.C = function1;
            this.D = hVar;
        }

        public final void a() {
            this.C.invoke(this.D);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$b */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function0<Unit> {
        public final /* synthetic */ Function1<eu.h, Unit> C;
        public final /* synthetic */ eu.h D;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super eu.h, Unit> function1, eu.h hVar) {
            this.C = function1;
            this.D = hVar;
        }

        public final void a() {
            this.C.invoke(this.D);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$c */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function0<Unit> {
        public final /* synthetic */ Function1<eu.h, Unit> C;
        public final /* synthetic */ eu.h D;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super eu.h, Unit> function1, eu.h hVar) {
            this.C = function1;
            this.D = hVar;
        }

        public final void a() {
            this.C.invoke(this.D);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$d */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function1 {
        public static final d C = new d();

        public d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m17invoke((eu.h) obj);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final Void m17invoke(eu.h hVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: bu.s0$e */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e extends Lambda implements Function1<Integer, Object> {
        public final /* synthetic */ Function1 C;
        public final /* synthetic */ List D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1 function1, List list) {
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

    /* JADX INFO: renamed from: bu.s0$f */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "LH0/o;", "", "it", "", "a", "(LH0/o;ILandroidx/compose/runtime/l;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension
    public static final class f extends Lambda implements Function4<o, Integer, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ Function1 D;
        public final /* synthetic */ Function1 E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, Function1 function1, Function1 function12) {
            super(4);
            this.C = list;
            this.D = function1;
            this.E = function12;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(o oVar, int i, androidx.compose.runtime.l lVar, int i2) throws NoWhenBranchMatchedException {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (lVar.r(oVar) ? 4 : 2) | i2;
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
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(699646206, i3, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
            }
            eu.h hVar = (eu.h) this.C.get(i);
            lVar.s(1554193333);
            if (hVar instanceof h.Thumbnail) {
                lVar.s(1435610330);
                h.Thumbnail thumbnail = (h.Thumbnail) hVar;
                lVar.s(1435611414);
                boolean zR = lVar.r(this.D) | lVar.P(hVar);
                Object objN = lVar.N();
                if (zR || objN == androidx.compose.runtime.l.a.a()) {
                    objN = new a(this.D, hVar);
                    lVar.H(objN);
                }
                lVar.p();
                C1804s0.T(null, thumbnail, (Function0) objN, lVar, 0, 1);
                lVar.p();
            } else {
                if (!(hVar instanceof h.File)) {
                    lVar.s(1435608590);
                    lVar.p();
                    throw new NoWhenBranchMatchedException();
                }
                lVar.s(1435613753);
                h.File file = (h.File) hVar;
                lVar.s(1435615862);
                boolean zR2 = lVar.r(this.D) | lVar.P(hVar);
                Object objN2 = lVar.N();
                if (zR2 || objN2 == androidx.compose.runtime.l.a.a()) {
                    objN2 = new b(this.D, hVar);
                    lVar.H(objN2);
                }
                Function0 function0 = (Function0) objN2;
                lVar.p();
                lVar.s(1435617919);
                boolean zR3 = lVar.r(this.E) | lVar.P(hVar);
                Object objN3 = lVar.N();
                if (zR3 || objN3 == androidx.compose.runtime.l.a.a()) {
                    objN3 = new c(this.E, hVar);
                    lVar.H(objN3);
                }
                lVar.p();
                C1804s0.L(null, file, function0, (Function0) objN3, lVar, 0, 1);
                lVar.p();
            }
            lVar.p();
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((o) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$g, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreenKt$ExpiringMediaScreen$1$1", f = "ExpiringMediaScreen.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ i.Success D;
        public final /* synthetic */ C E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(i.Success success, C c, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = success;
            this.E = c;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C1804s0.Y(this.D, this.E.v());
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: bu.s0$h */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h implements Function3<List<? extends A0>, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ C C;

        public h(C c) {
            this.C = c;
        }

        public final void a(List<A0> list, androidx.compose.runtime.l lVar, int i) {
            Intrinsics.j(list, "tabPositionList");
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(643044933, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreen.<anonymous>.<anonymous> (ExpiringMediaScreen.kt:123)");
            }
            if (this.C.v() < list.size()) {
                B0 b0 = B0.a;
                b0.a(b0.d(androidx.compose.ui.d.z0, list.get(this.C.v())), j2.h.g(2), a1.e.a.c(lVar, a1.e.b).y(), lVar, (B0.c << 9) | 48, 0);
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((List) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$i */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i implements Function2<androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ C C;
        public final /* synthetic */ ry0.M D;

        /* JADX INFO: renamed from: bu.s0$i$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreenKt$ExpiringMediaScreen$2$2$1$1$1$1", f = "ExpiringMediaScreen.kt", l = {143}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C D;
            public final /* synthetic */ int E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(C c, int i, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = c;
                this.E = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    C c = this.D;
                    int i2 = this.E;
                    this.C = 1;
                    if (C.n(c, i2, 0.0f, (y0.i) null, this, 6, (Object) null) == objF) {
                        return objF;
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

        /* JADX INFO: renamed from: bu.s0$i$b */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Function2<androidx.compose.runtime.l, Integer, Unit> {
            public final /* synthetic */ EnumC1809u0 C;
            public final /* synthetic */ boolean D;

            public b(EnumC1809u0 enumC1809u0, boolean z) {
                this.C = enumC1809u0;
                this.D = z;
            }

            public final void a(androidx.compose.runtime.l lVar, int i) {
                long jT;
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (androidx.compose.runtime.o.L()) {
                    androidx.compose.runtime.o.U(259691061, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaScreen.kt:146)");
                }
                String strA = R1.i.a(this.C.getTitleResId(), lVar, 0);
                long jH = w.h(14);
                if (this.D) {
                    lVar.s(-705652670);
                    jT = a1.e.a.c(lVar, a1.e.b).y();
                    lVar.p();
                } else {
                    lVar.s(-705544542);
                    jT = a1.e.a.c(lVar, a1.e.b).t();
                    lVar.p();
                }
                E0.b(strA, (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, new V(jT, jH, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (g) null, 0, 0, 0L, (q) null, (B) null, (g2.h) null, 0, 0, (s) null, 16777212, (DefaultConstructorMarker) null), lVar, 0, 0, 65534);
                if (androidx.compose.runtime.o.L()) {
                    androidx.compose.runtime.o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public i(C c, ry0.M m) {
            this.C = c;
            this.D = m;
        }

        public static final Unit c(ry0.M m, C c, int i) {
            ry0.i.d(m, (CoroutineContext) null, (O) null, new M(c, i, null), 3, (Object) null);
            return Unit.a;
        }

        public final void b(androidx.compose.runtime.l lVar, int i) {
            androidx.compose.runtime.l lVar2 = lVar;
            if ((i & 3) == 2 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(2125079621, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreen.<anonymous>.<anonymous> (ExpiringMediaScreen.kt:134)");
            }
            EnumEntries<EnumC1809u0> entries = EnumC1809u0.getEntries();
            final C c = this.C;
            final ry0.M m = this.D;
            final int i2 = 0;
            for (Object obj : entries) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                EnumC1809u0 enumC1809u0 = (EnumC1809u0) obj;
                boolean z = c.v() == i2;
                androidx.compose.ui.d dVarI = y0.i(androidx.compose.ui.d.z0, j2.h.g(44));
                lVar2.s(-2076959084);
                boolean zP = lVar2.P(m) | lVar2.r(c) | lVar2.w(i2);
                Object objN = lVar2.N();
                if (zP || objN == androidx.compose.runtime.l.a.a()) {
                    objN = new Function0() { // from class: bu.t0
                        public final Object invoke() {
                            return C1804s0.i.c(m, c, i2);
                        }
                    };
                    lVar2.H(objN);
                }
                lVar2.p();
                z0.b(z, (Function0) objN, dVarI, false, j1.c.e(259691061, true, new b(enumC1809u0, z), lVar2, 54), (Function2) null, 0L, 0L, (n) null, lVar2, 24960, 488);
                lVar2 = lVar;
                i2 = i3;
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$j */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class j implements Function4<v, Integer, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ i.Success C;
        public final /* synthetic */ C2576k D;

        /* JADX INFO: renamed from: bu.s0$j$a */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<eu.h, Unit> {
            public a(Object obj) {
                super(1, obj, C2576k.class, "onItemClick", "onItemClick(Lcom/kakao/talk/drawer/expiring/ui/state/ExpiringMediaUiItem;)V", 0);
            }

            public final void a(eu.h hVar) {
                Intrinsics.j(hVar, "p0");
                ((C2576k) ((CallableReference) this).receiver).n2(hVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((eu.h) obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: bu.s0$j$b */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<eu.h, Unit> {
            public b(Object obj) {
                super(1, obj, C2576k.class, "onItemClick", "onItemClick(Lcom/kakao/talk/drawer/expiring/ui/state/ExpiringMediaUiItem;)V", 0);
            }

            public final void a(eu.h hVar) {
                Intrinsics.j(hVar, "p0");
                ((C2576k) ((CallableReference) this).receiver).n2(hVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((eu.h) obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: bu.s0$j$c */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<eu.h, Unit> {
            public c(Object obj) {
                super(1, obj, C2576k.class, "onMoveToChatLogClick", "onMoveToChatLogClick(Lcom/kakao/talk/drawer/expiring/ui/state/ExpiringMediaUiItem;)V", 0);
            }

            public final void a(eu.h hVar) {
                Intrinsics.j(hVar, "p0");
                ((C2576k) ((CallableReference) this).receiver).o2(hVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((eu.h) obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: bu.s0$j$d */
        /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[EnumC1809u0.values().length];
                try {
                    iArr[EnumC1809u0.THUMBNAIL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1809u0.FILE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public j(i.Success success, C2576k c2576k) {
            this.C = success;
            this.D = c2576k;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(v vVar, int i, androidx.compose.runtime.l lVar, int i2) throws NoWhenBranchMatchedException {
            Intrinsics.j(vVar, "$this$HorizontalPager");
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(-1435803525, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreen.<anonymous>.<anonymous> (ExpiringMediaScreen.kt:174)");
            }
            int i3 = d.a[((EnumC1809u0) EnumC1809u0.getEntries().get(i)).ordinal()];
            if (i3 == 1) {
                lVar.s(1660707502);
                i.Success success = this.C;
                C2576k c2576k = this.D;
                lVar.s(1660709361);
                boolean zP = lVar.P(c2576k);
                Object objN = lVar.N();
                if (zP || objN == androidx.compose.runtime.l.a.a()) {
                    objN = new a(c2576k);
                    lVar.H(objN);
                }
                lVar.p();
                C1804s0.I(null, success, (KFunction) objN, lVar, 0, 1);
                lVar.p();
            } else {
                if (i3 != 2) {
                    lVar.s(1660705166);
                    lVar.p();
                    throw new NoWhenBranchMatchedException();
                }
                lVar.s(1660711631);
                i.Success success2 = this.C;
                C2576k c2576k2 = this.D;
                lVar.s(1660714513);
                boolean zP2 = lVar.P(c2576k2);
                Object objN2 = lVar.N();
                if (zP2 || objN2 == androidx.compose.runtime.l.a.a()) {
                    objN2 = new b(c2576k2);
                    lVar.H(objN2);
                }
                lVar.p();
                Function1 function1 = (KFunction) objN2;
                C2576k c2576k3 = this.D;
                lVar.s(1660716666);
                boolean zP3 = lVar.P(c2576k3);
                Object objN3 = lVar.N();
                if (zP3 || objN3 == androidx.compose.runtime.l.a.a()) {
                    objN3 = new c(c2576k3);
                    lVar.H(objN3);
                }
                lVar.p();
                C1804s0.x(null, success2, function1, (KFunction) objN3, lVar, 0, 1);
                lVar.p();
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((v) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.s0$k */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        public k(Object obj) {
            super(0, obj, C2576k.class, "onSaveAllClick", "onSaveAllClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m18invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m18invoke() {
            ((C2576k) ((CallableReference) this).receiver).p2();
        }
    }

    /* JADX INFO: renamed from: bu.s0$l */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function0<Unit> {
        public l(Object obj) {
            super(0, obj, C2576k.class, "onSubscriptionClick", "onSubscriptionClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m19invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m19invoke() {
            ((C2576k) ((CallableReference) this).receiver).q2();
        }
    }

    /* JADX INFO: renamed from: bu.s0$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C1805m {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1809u0.values().length];
            try {
                iArr[EnumC1809u0.THUMBNAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1809u0.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final Unit A(eu.h hVar) {
        Intrinsics.j(hVar, "it");
        return Unit.a;
    }

    public static final Unit B(List list, Function1 function1, Function1 function12, H0.C c2) {
        Intrinsics.j(c2, "$this$LazyVerticalGrid");
        c2.d(list.size(), (Function1) null, (Function2) null, new e(d.C, list), j1.c.c(699646206, true, new f(list, function1, function12)));
        return Unit.a;
    }

    public static final Unit C(androidx.compose.ui.d dVar, List list, float f2, f.m mVar, f.e eVar, Function1 function1, Function1 function12, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        z(dVar, list, f2, mVar, eVar, function1, function12, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void D(androidx.compose.ui.d dVar, final i.Success success, final EnumC1809u0 enumC1809u0, androidx.compose.runtime.l lVar, final int i2, final int i3) throws NoWhenBranchMatchedException {
        androidx.compose.ui.d dVar2;
        int i4;
        String str;
        androidx.compose.runtime.l lVar2;
        final androidx.compose.ui.d dVar3;
        Intrinsics.j(success, "uiState");
        Intrinsics.j(enumC1809u0, "tabType");
        androidx.compose.runtime.l lVarA = lVar.A(1255212569);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            dVar2 = dVar;
        } else if ((i2 & 6) == 0) {
            dVar2 = dVar;
            i4 = (lVarA.r(dVar2) ? 4 : 2) | i2;
        } else {
            dVar2 = dVar;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= lVarA.P(success) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= lVarA.r(enumC1809u0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i4 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            androidx.compose.ui.d dVar4 = i5 != 0 ? androidx.compose.ui.d.z0 : dVar2;
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(1255212569, i4, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaPageSummary (ExpiringMediaScreen.kt:250)");
            }
            androidx.compose.ui.d dVarJ = i0.j(y0.h(dVar4, 0.0f, 1, (Object) null), j2.h.g(16), j2.h.g(15));
            I iB = androidx.compose.foundation.layout.t0.b(androidx.compose.foundation.layout.f.a.g(), o1.c.a.l(), lVarA, 0);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarJ);
            g.a aVar = M1.g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iB, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            w0 w0Var = w0.a;
            int i6 = C1805m.a[enumC1809u0.ordinal()];
            if (i6 == 1) {
                lVarA.s(-170818383);
                str = R1.i.b(2132019474, new Object[]{Integer.valueOf(success.getThumbnailTotalCount())}, lVarA, 6) + " / " + Y0.d(success.getThumbnailTotalSize());
                lVarA.p();
            } else {
                if (i6 != 2) {
                    lVarA.s(-559701153);
                    lVarA.p();
                    throw new NoWhenBranchMatchedException();
                }
                lVarA.s(-170545893);
                str = R1.i.b(2132019474, new Object[]{Integer.valueOf(success.getFileTotalCount())}, lVarA, 6) + " / " + Y0.d(success.getFileTotalSize());
                lVarA.p();
            }
            lVar2 = lVarA;
            E0.b(str, (androidx.compose.ui.d) null, a1.e.a.c(lVarA, a1.e.b).v(), V40.a.a(Float.valueOf(com.kakao.talk.activity.setting.e.Companion.a()), lVarA, 0), (z) null, E.D.f(), (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, (V) null, lVar2, 196608, 0, 131026);
            lVar2.i();
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
            dVar3 = dVar4;
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.b0
                public final Object invoke(Object obj, Object obj2) {
                    return C1804s0.E(dVar3, success, enumC1809u0, i2, i3, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit E(androidx.compose.ui.d dVar, i.Success success, EnumC1809u0 enumC1809u0, int i2, int i3, androidx.compose.runtime.l lVar, int i4) throws NoWhenBranchMatchedException {
        D(dVar, success, enumC1809u0, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final void F(androidx.compose.ui.d dVar, C2576k c2576k, i.Success success, androidx.compose.runtime.l lVar, final int i2, final int i3) {
        androidx.compose.ui.d dVar2;
        int i4;
        final androidx.compose.ui.d dVar3;
        final C2576k c2576k2 = c2576k;
        final i.Success success2 = success;
        Intrinsics.j(c2576k2, "viewModel");
        Intrinsics.j(success2, "uiState");
        androidx.compose.runtime.l lVarA = lVar.A(-1390055789);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            dVar2 = dVar;
        } else if ((i2 & 6) == 0) {
            dVar2 = dVar;
            i4 = (lVarA.r(dVar2) ? 4 : 2) | i2;
        } else {
            dVar2 = dVar;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= lVarA.P(c2576k2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= lVarA.P(success2) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        int i6 = i4;
        if ((i6 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            dVar3 = dVar2;
        } else {
            androidx.compose.ui.d dVar4 = i5 != 0 ? androidx.compose.ui.d.z0 : dVar2;
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(-1390055789, i6, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaScreen (ExpiringMediaScreen.kt:92)");
            }
            Object objN = lVarA.N();
            l.a aVar = androidx.compose.runtime.l.a;
            if (objN == aVar.a()) {
                androidx.compose.runtime.A a2 = new androidx.compose.runtime.A(androidx.compose.runtime.O.k(EmptyCoroutineContext.C, lVarA));
                lVarA.H(a2);
                objN = a2;
            }
            ry0.M mA = ((androidx.compose.runtime.A) objN).a();
            lVarA.s(2126482768);
            Object objN2 = lVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = Integer.valueOf((success2.getThumbnailTotalSize() != 0 || success2.getFileTotalSize() == 0) ? EnumC1809u0.THUMBNAIL.ordinal() : EnumC1809u0.FILE.ordinal());
                lVarA.H(objN2);
            }
            int iIntValue = ((Number) objN2).intValue();
            lVarA.p();
            lVarA.s(2126492478);
            Object objN3 = lVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: bu.Z
                    public final Object invoke() {
                        return Integer.valueOf(C1804s0.G());
                    }
                };
                lVarA.H(objN3);
            }
            lVarA.p();
            C cK = D.k(iIntValue, 0.0f, (Function0) objN3, lVarA, 390, 2);
            Integer numValueOf = Integer.valueOf(cK.v());
            lVarA.s(2126496126);
            boolean zP = lVarA.P(success2) | lVarA.r(cK);
            Object objN4 = lVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new M(success2, cK, null);
                lVarA.H(objN4);
            }
            lVarA.p();
            androidx.compose.runtime.O.f(numValueOf, success2, (Function2) objN4, lVarA, (i6 >> 3) & 112);
            androidx.compose.ui.d dVarF = y0.f(dVar4, 0.0f, 1, (Object) null);
            I iA = androidx.compose.foundation.layout.q.a(androidx.compose.foundation.layout.f.a.h(), o1.c.a.k(), lVarA, 0);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarF);
            g.a aVar2 = M1.g.c0;
            Function0 function0A = aVar2.a();
            if (lVarA.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iA, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            t tVar = t.a;
            d.a aVar3 = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarK = i0.k(y0.h(aVar3, 0.0f, 1, (Object) null), j2.h.g(16), 0.0f, 2, (Object) null);
            a1.e eVar = a1.e.a;
            int i7 = a1.e.b;
            androidx.compose.ui.d dVar5 = dVar4;
            C0.a(cK.v(), dVarK, eVar.c(lVarA, i7).C(), 0L, j1.c.e(643044933, true, new h(cK), lVarA, 54), C1771c.a.a(), j1.c.e(2125079621, true, new i(cK, mA), lVarA, 54), lVarA, 1794096, 8);
            u.b(y0.h(aVar3, 0.0f, 1, (Object) null), j2.h.g((float) 0.5d), eVar.c(lVarA, i7).m(), lVarA, 54, 0);
            c2576k2 = c2576k;
            success2 = success;
            m.a(cK, androidx.compose.foundation.layout.s.c(tVar, y0.h(aVar3, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (k0) null, (I0.g) null, 0, 0.0f, (c.c) null, (D0.E) null, false, false, (Function1) null, (F1.a) null, (E0.k) null, j1.c.e(-1435803525, true, new j(success2, c2576k2), lVarA, 54), lVarA, 0, 3072, 8188);
            lVarA = lVarA;
            lVarA.s(1459437653);
            boolean zP2 = lVarA.P(c2576k2);
            Object objN5 = lVarA.N();
            if (zP2 || objN5 == aVar.a()) {
                objN5 = new k(c2576k2);
                lVarA.H(objN5);
            }
            lVarA.p();
            Function0 function0 = (KFunction) objN5;
            lVarA.s(1459439610);
            boolean zP3 = lVarA.P(c2576k2);
            Object objN6 = lVarA.N();
            if (zP3 || objN6 == aVar.a()) {
                objN6 = new l(c2576k2);
                lVarA.H(objN6);
            }
            lVarA.p();
            t(null, function0, (KFunction) objN6, lVarA, 0, 1);
            lVarA.i();
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
            dVar3 = dVar5;
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.j0
                public final Object invoke(Object obj, Object obj2) {
                    return C1804s0.H(dVar3, c2576k2, success2, i2, i3, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int G() {
        return EnumC1809u0.getEntries().size();
    }

    public static final Unit H(androidx.compose.ui.d dVar, C2576k c2576k, i.Success success, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        F(dVar, c2576k, success, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(androidx.compose.ui.d r25, final eu.i.Success r26, kotlin.jvm.functions.Function1<? super eu.h, kotlin.Unit> r27, androidx.compose.runtime.l r28, final int r29, final int r30) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1804s0.I(androidx.compose.ui.d, eu.i$b, kotlin.jvm.functions.Function1, androidx.compose.runtime.l, int, int):void");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit J(androidx.compose.ui.d dVar, i.Success success, Function1 function1, int i2, int i3, androidx.compose.runtime.l lVar, int i4) throws NoWhenBranchMatchedException {
        I(dVar, success, function1, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final Unit K(eu.h hVar) {
        Intrinsics.j(hVar, "it");
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void L(androidx.compose.ui.d r53, final eu.h.File r54, final kotlin.jvm.functions.Function0<kotlin.Unit> r55, kotlin.jvm.functions.Function0<kotlin.Unit> r56, androidx.compose.runtime.l r57, final int r58, final int r59) {
        /*
            Method dump skipped, instruction units count: 2019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1804s0.L(androidx.compose.ui.d, eu.h$a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit M() {
        return Unit.a;
    }

    public static final Unit N(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final K1.v O(p0<K1.v> p0Var) {
        return (K1.v) p0Var.getValue();
    }

    public static final void P(p0<K1.v> p0Var, K1.v vVar) {
        p0Var.setValue(vVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Q(h.File file, View view, Function0 function0, p0 p0Var) throws NoWhenBranchMatchedException {
        if (!file.getIsDeleted()) {
            Z(view, O(p0Var), function0);
        }
        return Unit.a;
    }

    public static final Unit R(p0 p0Var, K1.v vVar) {
        Intrinsics.j(vVar, "it");
        P(p0Var, vVar);
        return Unit.a;
    }

    public static final Unit S(androidx.compose.ui.d dVar, h.File file, Function0 function0, Function0 function02, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        L(dVar, file, function0, function02, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final void T(androidx.compose.ui.d dVar, final h.Thumbnail thumbnail, final Function0<Unit> function0, androidx.compose.runtime.l lVar, final int i2, final int i3) {
        androidx.compose.ui.d dVar2;
        int i4;
        h.Thumbnail thumbnail2;
        Function0<Unit> function02;
        final androidx.compose.ui.d dVar3;
        androidx.compose.runtime.l lVar2;
        androidx.compose.runtime.l lVarA = lVar.A(911013422);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            dVar2 = dVar;
        } else if ((i2 & 6) == 0) {
            dVar2 = dVar;
            i4 = (lVarA.r(dVar2) ? 4 : 2) | i2;
        } else {
            dVar2 = dVar;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
            thumbnail2 = thumbnail;
        } else {
            thumbnail2 = thumbnail;
            if ((i2 & 48) == 0) {
                i4 |= lVarA.P(thumbnail2) ? 32 : 16;
            }
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i2 & 384) == 0) {
                i4 |= lVarA.P(function02) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
            }
        }
        if ((i4 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            dVar3 = dVar2;
            lVar2 = lVarA;
        } else {
            dVar3 = i5 != 0 ? androidx.compose.ui.d.z0 : dVar2;
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(911013422, i4, -1, "com.kakao.talk.drawer.expiring.ui.compose.ThumbnailCell (ExpiringMediaScreen.kt:344)");
            }
            androidx.compose.ui.d dVarB = androidx.compose.foundation.layout.g.b(dVar3, 1.0f, false, 2, (Object) null);
            c.a aVar = o1.c.a;
            I iH = androidx.compose.foundation.layout.j.h(aVar.o(), false);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarB);
            g.a aVar2 = M1.g.c0;
            Function0 function0A = aVar2.a();
            if (lVarA.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iH, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            androidx.compose.foundation.layout.m mVar = androidx.compose.foundation.layout.m.a;
            d.a aVar3 = androidx.compose.ui.d.z0;
            C1738A0.f(o1.l.a(aVar3, -1.0f), thumbnail2.getThumbnailUri(), thumbnail2.getIsExpired(), thumbnail2.getHasThumbnailFile(), function02, null, lVarA, (i4 << 6) & 57344, 32);
            lVarA.s(1658698462);
            if (!thumbnail2.getIsVideo() || thumbnail2.getIsExpired()) {
                lVar2 = lVarA;
            } else {
                float f2 = 2;
                androidx.compose.ui.d dVarJ = i0.j(androidx.compose.foundation.a.c(z0.h.f(i0.i(mVar.i(aVar3, aVar.c()), j2.h.g(7)), j2.h.g((float) 0.5d), K.b(691221299), L0.g.c(j2.h.g(f2))), K.b(1295201075), L0.g.c(j2.h.g(f2))), j2.h.g(4), j2.h.g(1));
                I iH2 = androidx.compose.foundation.layout.j.h(aVar.o(), false);
                int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
                x xVarF2 = lVarA.f();
                androidx.compose.ui.d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarJ);
                Function0 function0A2 = aVar2.a();
                if (lVarA.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A2);
                } else {
                    lVarA.g();
                }
                androidx.compose.runtime.l lVarA3 = z1.a(lVarA);
                z1.c(lVarA3, iH2, aVar2.c());
                z1.c(lVarA3, xVarF2, aVar2.e());
                Function2 function2B2 = aVar2.b();
                if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA2))) {
                    lVarA3.H(Integer.valueOf(iA2));
                    lVarA3.d(Integer.valueOf(iA2), function2B2);
                }
                z1.c(lVarA3, dVarE2, aVar2.d());
                lVar2 = lVarA;
                E0.b(Y0.h(thumbnail2.getVideoDuration()), (androidx.compose.ui.d) null, a1.e.a.f(lVarA, a1.e.b).C(), V40.a.a(12, lVarA, 6), (z) null, E.D.c(), (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, (V) null, lVar2, 196608, 0, 131026);
                lVar2.i();
            }
            lVar2.p();
            lVar2.i();
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.c0
                public final Object invoke(Object obj, Object obj2) {
                    return C1804s0.U(dVar3, thumbnail, function0, i2, i3, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit U(androidx.compose.ui.d dVar, h.Thumbnail thumbnail, Function0 function0, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        T(dVar, thumbnail, function0, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final void Y(eu.i iVar, int i2) {
        i.Success success = iVar instanceof i.Success ? (i.Success) iVar : null;
        if (success != null) {
            if (i2 == EnumC1809u0.THUMBNAIL.ordinal()) {
                C1927c c1927cAction = EnumC1925a.C073.action(0);
                Pair pairA = TuplesKt.a("pc", String.valueOf(success.getThumbnailTotalCount()));
                Pair pairA2 = TuplesKt.a("ps", String.valueOf(success.getThumbnailTotalSize()));
                List<h.Thumbnail> listE = success.e();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listE) {
                    if (((h.Thumbnail) obj).getIsExpired()) {
                        arrayList.add(obj);
                    }
                }
                Pair pairA3 = TuplesKt.a("ep", String.valueOf(arrayList.size()));
                List<h.Thumbnail> listE2 = success.e();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listE2) {
                    if (((h.Thumbnail) obj2).getIsDeleted()) {
                        arrayList2.add(obj2);
                    }
                }
                c1927cAction.f(kotlin.collections.w.n(new Pair[]{pairA, pairA2, pairA3, TuplesKt.a("dp", String.valueOf(arrayList2.size()))})).h();
                return;
            }
            if (i2 == EnumC1809u0.FILE.ordinal()) {
                C1927c c1927cAction2 = EnumC1925a.C073.action(1);
                Pair pairA4 = TuplesKt.a("fc", String.valueOf(success.getFileTotalCount()));
                Pair pairA5 = TuplesKt.a("fs", String.valueOf(success.getFileTotalSize()));
                List<h.File> listA = success.a();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listA) {
                    if (((h.File) obj3).getIsExpired()) {
                        arrayList3.add(obj3);
                    }
                }
                Pair pairA6 = TuplesKt.a("ef", String.valueOf(arrayList3.size()));
                List<h.File> listA2 = success.a();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : listA2) {
                    if (((h.File) obj4).getIsDeleted()) {
                        arrayList4.add(obj4);
                    }
                }
                c1927cAction2.f(kotlin.collections.w.n(new Pair[]{pairA4, pairA5, pairA6, TuplesKt.a("dp", String.valueOf(arrayList4.size()))})).h();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void Z(View view, K1.v vVar, final Function0<Unit> function0) throws NoWhenBranchMatchedException {
        if (vVar != null) {
            Context context = view.getContext();
            Intrinsics.i(context, "getContext(...)");
            zr.f fVarR = new zr.f(context, null, null, null, 14, null).r(2);
            fVarR.f(2132019201, new Function0() { // from class: bu.i0
                public final Object invoke() {
                    return C1804s0.a0(function0);
                }
            });
            long jO = vVar.O(u1.g.b.c());
            long jA = vVar.a();
            fVarR.w(view, ((int) u1.g.m(jO)) - r.g(jA), ((int) u1.g.n(jO)) - r.f(jA));
        }
    }

    public static final Unit a0(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(androidx.compose.ui.d r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.l r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1804s0.t(androidx.compose.ui.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit u() {
        return Unit.a;
    }

    public static final Unit v() {
        return Unit.a;
    }

    public static final Unit w(androidx.compose.ui.d dVar, Function0 function0, Function0 function02, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        t(dVar, function0, function02, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void x(androidx.compose.ui.d dVar, final i.Success success, final Function1<? super eu.h, Unit> function1, final Function1<? super eu.h, Unit> function12, androidx.compose.runtime.l lVar, final int i2, final int i3) throws NoWhenBranchMatchedException {
        androidx.compose.ui.d dVar2;
        int i4;
        androidx.compose.ui.d dVar3;
        androidx.compose.runtime.l lVar2;
        final androidx.compose.ui.d dVar4;
        Intrinsics.j(success, "uiState");
        Intrinsics.j(function1, "onItemClick");
        Intrinsics.j(function12, "onMoveToChatLogClick");
        androidx.compose.runtime.l lVarA = lVar.A(1416845870);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            dVar2 = dVar;
        } else if ((i2 & 6) == 0) {
            dVar2 = dVar;
            i4 = (lVarA.r(dVar2) ? 4 : 2) | i2;
        } else {
            dVar2 = dVar;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= lVarA.P(success) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= lVarA.P(function1) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= lVarA.P(function12) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar4 = dVar2;
        } else {
            if (i5 != 0) {
                dVar2 = androidx.compose.ui.d.z0;
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.U(1416845870, i4, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaFilePage (ExpiringMediaScreen.kt:227)");
            }
            if (success.getFileTotalCount() > 0) {
                lVarA.s(802593907);
                androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
                I iA = androidx.compose.foundation.layout.q.a(fVar.h(), o1.c.a.k(), lVarA, 0);
                int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
                x xVarF = lVarA.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVar2);
                g.a aVar = M1.g.c0;
                Function0 function0A = aVar.a();
                if (lVarA.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A);
                } else {
                    lVarA.g();
                }
                androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
                z1.c(lVarA2, iA, aVar.c());
                z1.c(lVarA2, xVarF, aVar.e());
                Function2 function2B = aVar.b();
                if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                    lVarA2.H(Integer.valueOf(iA2));
                    lVarA2.d(Integer.valueOf(iA2), function2B);
                }
                z1.c(lVarA2, dVarE, aVar.d());
                t tVar = t.a;
                D(null, success, EnumC1809u0.FILE, lVarA, (i4 & 112) | 384, 1);
                int i6 = i4 << 9;
                z(i0.k(androidx.compose.ui.d.z0, j2.h.g(16), 0.0f, 2, (Object) null), success.a(), j2.h.g(160), fVar.o(j2.h.g(6)), fVar.o(j2.h.g(7)), function1, function12, lVarA, (458752 & i6) | 28038 | (i6 & 3670016), 0);
                lVarA.i();
                lVarA.p();
                lVar2 = lVarA;
                dVar3 = dVar2;
            } else {
                lVarA.s(803146110);
                dVar3 = dVar2;
                lVar2 = lVarA;
                C2942b0.I(y0.f(androidx.compose.ui.d.z0, 0.0f, 1, (Object) null), null, null, null, R1.i.a(2132019500, lVarA, 6), null, false, null, null, null, null, null, null, null, lVar2, 6, 0, 16366);
                lVar2.p();
            }
            if (androidx.compose.runtime.o.L()) {
                androidx.compose.runtime.o.T();
            }
            dVar4 = dVar3;
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.k0
                public final Object invoke(Object obj, Object obj2) {
                    return C1804s0.y(dVar4, success, function1, function12, i2, i3, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit y(androidx.compose.ui.d dVar, i.Success success, Function1 function1, Function1 function12, int i2, int i3, androidx.compose.runtime.l lVar, int i4) throws NoWhenBranchMatchedException {
        x(dVar, success, function1, function12, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z(androidx.compose.ui.d r22, final java.util.List<? extends eu.h> r23, final float r24, androidx.compose.foundation.layout.f.m r25, androidx.compose.foundation.layout.f.e r26, final kotlin.jvm.functions.Function1<? super eu.h, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super eu.h, kotlin.Unit> r28, androidx.compose.runtime.l r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1804s0.z(androidx.compose.ui.d, java.util.List, float, androidx.compose.foundation.layout.f$m, androidx.compose.foundation.layout.f$e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.l, int, int):void");
    }
}

package com.kakao.talk.drawer.expiring.ui;

import Gu.DrawerNavigateReferrer;
import Gu.DrawerSubscriptionReferrer;
import L00.g1;
import L3.a;
import Xd.n;
import a1.m;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.U;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity;
import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.routing.DrawerURLType;
import com.kakao.talk.util.IntentUtils;
import dagger.android.DispatchingAndroidInjector;
import du.a;
import em.t;
import eu.ExpiringMediaAlarmItemUiState;
import eu.Preview;
import iy0.r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1747F;
import ry0.C2561a;
import ry0.C3093Z;
import ry0.EnumC1925a;
import ry0.InterfaceC1740B0;
import ry0.InterfaceC1746E0;
import ry0.M;
import uy0.B;
import uy0.i;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00065²\u0006\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203018\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogFragment;", "LXd/n;", "LWv0/b;", "<init>", "()V", "", "M3", "Ldagger/android/a;", "", "u", "()Ldagger/android/a;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroy", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "J3", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Landroidx/lifecycle/l0$c;", "F", "Landroidx/lifecycle/l0$c;", "getViewModelFactory", "()Landroidx/lifecycle/l0$c;", "setViewModelFactory", "(Landroidx/lifecycle/l0$c;)V", "viewModelFactory", "Lgu/a;", "G", "Lkotlin/Lazy;", "L3", "()Lgu/a;", "viewModel", "H", "a", "Lkotlin/Pair;", "", "", "showChangeExpiringMediaAlarmConfigDialogForDebug", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaAlarmLogFragment extends n implements Wv0.b {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int I = 8;
    public static boolean J;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public l0.c viewModelFactory;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogFragment$a;", "", "<init>", "()V", "", "c", "Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogFragment;", "b", "()Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogFragment;", "", "value", "isSubscriptionInducingBottomSheetShowed", "Z", "a", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return ExpiringMediaAlarmLogFragment.J;
        }

        public final ExpiringMediaAlarmLogFragment b() {
            return new ExpiringMediaAlarmLogFragment();
        }

        public final void c() {
            ExpiringMediaAlarmLogFragment.J = true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment$observeViewModel$1$1", f = "ExpiringMediaAlarmLogFragment.kt", l = {173}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2561a D;
        public final /* synthetic */ ExpiringMediaAlarmLogFragment E;

        /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldu/a;", "it", "", "<anonymous>", "(Ldu/a;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment$observeViewModel$1$1$1", f = "ExpiringMediaAlarmLogFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<du.a, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ ExpiringMediaAlarmLogFragment E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = expiringMediaAlarmLogFragment;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(du.a aVar, Continuation<? super Unit> continuation) {
                return create(aVar, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                du.a aVar = (du.a) this.D;
                if (aVar instanceof a.ShowToast) {
                    C3093Z.g(((a.ShowToast) aVar).getMessageResId(), 0, null, 0L, 14, null);
                } else {
                    if (!(aVar instanceof a.StartMediaDetailActivity)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment = this.E;
                    ExpiringMediaDetailViewActivity.Companion aVar2 = ExpiringMediaDetailViewActivity.INSTANCE;
                    FragmentActivity fragmentActivityRequireActivity = expiringMediaAlarmLogFragment.requireActivity();
                    Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
                    expiringMediaAlarmLogFragment.startActivity(aVar2.a(fragmentActivityRequireActivity, ((a.StartMediaDetailActivity) aVar).getKey()));
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2561a c2561a, ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.D = c2561a;
            this.E = expiringMediaAlarmLogFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B<du.a> bI2 = this.D.i2();
                a aVar = new a(this.E, null);
                this.C = 1;
                if (i.l(bI2, aVar, this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function2<l, Integer, Unit> {
        public final /* synthetic */ ComposeView D;

        /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<l, Integer, Unit> {
            public final /* synthetic */ ExpiringMediaAlarmLogFragment C;
            public final /* synthetic */ ComposeView D;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0315a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[Kp.d.values().length];
                    try {
                        iArr[Kp.d.Real.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Kp.d.Cbt.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    a = iArr;
                }
            }

            public a(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, ComposeView composeView) {
                this.C = expiringMediaAlarmLogFragment;
                this.D = composeView;
            }

            public static final Unit A(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, ExpiringMediaAlarmItemUiState dVar) {
                Intrinsics.j(dVar, "it");
                EnumC1925a.C072.action(7).h();
                ExpiringMediaActivity.Companion aVar = ExpiringMediaActivity.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = expiringMediaAlarmLogFragment.requireActivity();
                Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
                expiringMediaAlarmLogFragment.startActivity(aVar.a(fragmentActivityRequireActivity, dVar.getAlarmLogId()));
                return Unit.a;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final Unit B(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, ComposeView composeView, InterfaceC1746E0 interfaceC1746E0) throws NoWhenBranchMatchedException {
                Intrinsics.j(interfaceC1746E0, "it");
                if (Intrinsics.e(interfaceC1746E0, InterfaceC1746E0.b.a)) {
                    EnumC1925a.C072.action(3).h();
                    ExpiringMediaMenuActivity.Companion aVar = ExpiringMediaMenuActivity.INSTANCE;
                    FragmentActivity fragmentActivityRequireActivity = expiringMediaAlarmLogFragment.requireActivity();
                    Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
                    expiringMediaAlarmLogFragment.startActivity(aVar.a(fragmentActivityRequireActivity));
                } else {
                    if (!Intrinsics.e(interfaceC1746E0, InterfaceC1746E0.a.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    EnumC1925a.C072.action(20).h();
                    Cs.a intent = t.a().i().getIntent();
                    Context contextRequireContext = expiringMediaAlarmLogFragment.requireContext();
                    Intrinsics.i(contextRequireContext, "requireContext(...)");
                    composeView.getContext().startActivity(intent.n(contextRequireContext, new DrawerNavigateReferrer(new DrawerSubscriptionReferrer(DrawerURLChannel.EXPIRENOTI_CHAT, DrawerURLObject.BTN, DrawerURLType.EXPIRING), Gu.a.Etc), null));
                }
                return Unit.a;
            }

            public static final Pair<Boolean, Long> p(p0<Pair<Boolean, Long>> p0Var) {
                return (Pair) p0Var.getValue();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final Unit q(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, InterfaceC1740B0 interfaceC1740B0) throws NoWhenBranchMatchedException {
                Intrinsics.j(interfaceC1740B0, "it");
                if (Intrinsics.e(interfaceC1740B0, InterfaceC1740B0.a.a)) {
                    EnumC1925a.C072.action(2).h();
                    FragmentActivity fragmentActivityRequireActivity = expiringMediaAlarmLogFragment.requireActivity();
                    Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
                    int i = C0315a.a[Kp.d.INSTANCE.a().ordinal()];
                    expiringMediaAlarmLogFragment.startActivity(IntentUtils.G(fragmentActivityRequireActivity, (i == 1 || i == 2) ? "https://cs.kakao.com/helps_html/1073210803" : "https://cs.devel.kakao.com/helps_html/1073206106", false, (String) null, 12, (Object) null));
                } else {
                    if (!Intrinsics.e(interfaceC1740B0, InterfaceC1740B0.b.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    EnumC1925a.C072.action(1).h();
                    expiringMediaAlarmLogFragment.L3().j2();
                }
                return Unit.a;
            }

            public static final Unit r(final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, final Preview aVar) {
                Intrinsics.j(aVar, "it");
                b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
                Context contextRequireContext = expiringMediaAlarmLogFragment.requireContext();
                Intrinsics.i(contextRequireContext, "requireContext(...)");
                b.Companion.d(companion, contextRequireContext, null, 2, null).F("[debug] 해당 채팅방의 모든 미디어를 삭제합니다.").T("삭제", new Function2() { // from class: au.r
                    public final Object invoke(Object obj, Object obj2) {
                        return ExpiringMediaAlarmLogFragment.c.a.s(expiringMediaAlarmLogFragment, aVar, (Dialog) obj, obj2);
                    }
                }).k0();
                return Unit.a;
            }

            public static final Unit s(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, Preview aVar, Dialog dialog, Object obj) {
                Intrinsics.j(dialog, "<unused var>");
                expiringMediaAlarmLogFragment.L3().d2(aVar);
                return Unit.a;
            }

            public static final Unit t(p0 p0Var, ExpiringMediaAlarmItemUiState dVar) {
                Intrinsics.j(dVar, "it");
                y(p0Var, new Pair(Boolean.TRUE, Long.valueOf(dVar.getAlarmLogId())));
                return Unit.a;
            }

            public static final Unit u(p0 p0Var) {
                y(p0Var, new Pair(Boolean.FALSE, -1L));
                return Unit.a;
            }

            public static final Unit w(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, p0 p0Var, String str, String str2) {
                Intrinsics.j(str, "d");
                Intrinsics.j(str2, "e");
                C2561a c2561aL3 = expiringMediaAlarmLogFragment.L3();
                long jLongValue = ((Number) p(p0Var).h()).longValue();
                Integer numU = r.u(str);
                int iIntValue = numU != null ? numU.intValue() : 0;
                Integer numU2 = r.u(str2);
                c2561aL3.c2(jLongValue, iIntValue, numU2 != null ? numU2.intValue() : 0);
                y(p0Var, new Pair(Boolean.FALSE, -1L));
                return Unit.a;
            }

            public static final void y(p0<Pair<Boolean, Long>> p0Var, Pair<Boolean, Long> pair) {
                p0Var.setValue(pair);
            }

            public static final Unit z(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment) {
                expiringMediaAlarmLogFragment.requireActivity().onBackPressed();
                return Unit.a;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                o((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void o(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(1746497658, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaAlarmLogFragment.kt:71)");
                }
                lVar.s(-387572556);
                Object objN = lVar.N();
                l.a aVar = l.a;
                if (objN == aVar.a()) {
                    objN = j1.j(new Pair(Boolean.FALSE, -1L), (i1) null, 2, (Object) null);
                    lVar.H(objN);
                }
                final p0 p0Var = (p0) objN;
                lVar.p();
                C2561a c2561aL3 = this.C.L3();
                lVar.s(-387565068);
                boolean zP = lVar.P(this.C);
                final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment = this.C;
                Object objN2 = lVar.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: au.j
                        public final Object invoke() {
                            return ExpiringMediaAlarmLogFragment.c.a.z(expiringMediaAlarmLogFragment);
                        }
                    };
                    lVar.H(objN2);
                }
                Function0 function0 = (Function0) objN2;
                lVar.p();
                lVar.s(-387560540);
                boolean zP2 = lVar.P(this.C);
                final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment2 = this.C;
                Object objN3 = lVar.N();
                if (zP2 || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: au.k
                        public final Object invoke(Object obj) {
                            return ExpiringMediaAlarmLogFragment.c.a.A(expiringMediaAlarmLogFragment2, (ExpiringMediaAlarmItemUiState) obj);
                        }
                    };
                    lVar.H(objN3);
                }
                Function1 function1 = (Function1) objN3;
                lVar.p();
                lVar.s(-387546341);
                boolean zP3 = lVar.P(this.C) | lVar.P(this.D);
                final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment3 = this.C;
                final ComposeView composeView = this.D;
                Object objN4 = lVar.N();
                if (zP3 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: au.l
                        public final Object invoke(Object obj) {
                            return ExpiringMediaAlarmLogFragment.c.a.B(expiringMediaAlarmLogFragment3, composeView, (InterfaceC1746E0) obj);
                        }
                    };
                    lVar.H(objN4);
                }
                Function1 function12 = (Function1) objN4;
                lVar.p();
                lVar.s(-387493426);
                boolean zP4 = lVar.P(this.C);
                final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment4 = this.C;
                Object objN5 = lVar.N();
                if (zP4 || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: au.m
                        public final Object invoke(Object obj) {
                            return ExpiringMediaAlarmLogFragment.c.a.q(expiringMediaAlarmLogFragment4, (InterfaceC1740B0) obj);
                        }
                    };
                    lVar.H(objN5);
                }
                Function1 function13 = (Function1) objN5;
                lVar.p();
                lVar.s(-387456704);
                boolean zP5 = lVar.P(this.C);
                final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment5 = this.C;
                Object objN6 = lVar.N();
                if (zP5 || objN6 == aVar.a()) {
                    objN6 = new Function1() { // from class: au.n
                        public final Object invoke(Object obj) {
                            return ExpiringMediaAlarmLogFragment.c.a.r(expiringMediaAlarmLogFragment5, (Preview) obj);
                        }
                    };
                    lVar.H(objN6);
                }
                Function1 function14 = (Function1) objN6;
                lVar.p();
                lVar.s(-387442305);
                Object objN7 = lVar.N();
                if (objN7 == aVar.a()) {
                    objN7 = new Function1() { // from class: au.o
                        public final Object invoke(Object obj) {
                            return ExpiringMediaAlarmLogFragment.c.a.t(p0Var, (ExpiringMediaAlarmItemUiState) obj);
                        }
                    };
                    lVar.H(objN7);
                }
                lVar.p();
                C1747F.f(c2561aL3, function0, function1, function12, function13, function14, (Function1) objN7, lVar, 1572864, 0);
                if (((Boolean) p(p0Var).g()).booleanValue()) {
                    lVar.s(-387430978);
                    Object objN8 = lVar.N();
                    if (objN8 == aVar.a()) {
                        objN8 = new Function0() { // from class: au.p
                            public final Object invoke() {
                                return ExpiringMediaAlarmLogFragment.c.a.u(p0Var);
                            }
                        };
                        lVar.H(objN8);
                    }
                    Function0 function02 = (Function0) objN8;
                    lVar.p();
                    lVar.s(-387425089);
                    boolean zP6 = lVar.P(this.C);
                    final ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment6 = this.C;
                    Object objN9 = lVar.N();
                    if (zP6 || objN9 == aVar.a()) {
                        objN9 = new Function2() { // from class: au.q
                            public final Object invoke(Object obj, Object obj2) {
                                return ExpiringMediaAlarmLogFragment.c.a.w(expiringMediaAlarmLogFragment6, p0Var, (String) obj, (String) obj2);
                            }
                        };
                        lVar.H(objN9);
                    }
                    lVar.p();
                    ry0.Function0.c(function02, 0, 0, (Function2) objN9, lVar, 6, 6);
                }
                if (o.L()) {
                    o.T();
                }
            }
        }

        public c(ComposeView composeView) {
            this.D = composeView;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(911640587, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment.onCreateView.<anonymous>.<anonymous> (ExpiringMediaAlarmLogFragment.kt:70)");
            }
            m.n(null, j1.c.e(1746497658, true, new a(ExpiringMediaAlarmLogFragment.this, this.D), lVar, 54), lVar, 48, 1);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m44invoke() {
            return this.C;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m45invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m46invoke() {
            return U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class g extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m47invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            if (function0 != null && (aVar = (L3.a) function0.invoke()) != null) {
                return aVar;
            }
            p pVarA = U.a(this.D);
            p pVar = pVarA instanceof p ? pVarA : null;
            return pVar != null ? pVar.getDefaultViewModelCreationExtras() : a.a.b;
        }
    }

    public ExpiringMediaAlarmLogFragment() {
        super(2131559415);
        Function0 function0 = new Function0() { // from class: au.i
            public final Object invoke() {
                return ExpiringMediaAlarmLogFragment.N3(this.C);
            }
        };
        Lazy lazyA = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new e(new d(this)));
        this.viewModel = U.b(this, Reflection.c(C2561a.class), new f(lazyA), new g(null, lazyA), function0);
    }

    private final void M3() {
        g1.a(this, new b(L3(), this, null));
    }

    public static final l0.c N3(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment) {
        return expiringMediaAlarmLogFragment.getViewModelFactory();
    }

    public final DispatchingAndroidInjector<Object> J3() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.B("androidInjector");
        return null;
    }

    public final C2561a L3() {
        return (C2561a) this.viewModel.getValue();
    }

    public final l0.c getViewModelFactory() {
        l0.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    public void onAttach(Context context) {
        Intrinsics.j(context, "context");
        Xv0.a.b(this);
        super.onAttach(context);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        M3();
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(j1.c.c(911640587, true, new c(composeView)));
        return composeView;
    }

    public void onDestroy() {
        super.onDestroy();
        J = false;
    }

    public dagger.android.a<Object> u() {
        return J3();
    }
}

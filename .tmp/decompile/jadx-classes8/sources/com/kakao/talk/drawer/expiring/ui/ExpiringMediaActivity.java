package com.kakao.talk.drawer.expiring.ui;

import Au.n;
import Cs.a;
import Gs.b;
import Gu.DrawerNavigateReferrer;
import Gu.DrawerSubscriptionReferrer;
import L00.g1;
import M00.b;
import a1.m;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.J0;
import androidx.compose.foundation.layout.L0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.q;
import androidx.compose.ui.d;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.l0;
import androidx.lifecycle.s;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity;
import com.kakao.talk.drawer.expiring.ui.a;
import com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader;
import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.routing.DrawerURLType;
import com.kakao.talk.util.IntentUtils;
import dagger.android.DispatchingAndroidInjector;
import du.b;
import ek.X;
import em.t;
import eu.i;
import fu.f;
import fu.j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o.e;
import ry0.C1804s0;
import ry0.C2576k;
import ry0.C3093Z;
import ry0.M;
import uy0.B;
import v1.C2986z;
import zs.a;

/* JADX INFO: compiled from: ExpiringMediaActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001HB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\f\u0012\u0006\b\u0000\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u001a8\u0016X\u0096D¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaActivity;", "Lcom/kakao/talk/activity/d;", "Lcom/kakao/talk/activity/i;", "LWv0/b;", "LM00/b;", "<init>", "()V", "", "e5", "Ldagger/android/a;", "", "u", "()Ldagger/android/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/net/Uri;", "fileUri", "", "name", "g5", "(Landroid/net/Uri;Ljava/lang/String;)V", "Lcom/kakao/talk/drawer/model/b;", "item", "", "isWarehouseChat", "f5", "(Lcom/kakao/talk/drawer/model/b;Z)V", "Lcom/kakao/talk/activity/i$a;", "L", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "Ldagger/android/DispatchingAndroidInjector;", "M", "Ldagger/android/DispatchingAndroidInjector;", "a5", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lgu/k$b;", "N", "Lgu/k$b;", "d5", "()Lgu/k$b;", "setViewModelFactory", "(Lgu/k$b;)V", "viewModelFactory", "Lgu/k;", "O", "Lkotlin/Lazy;", "c5", "()Lgu/k;", "viewModel", "Lzs/a;", "P", "Lzs/a;", "downloader", "Q", "Z", "z0", "()Z", "clearAllOnOpen", "Lcom/kakao/talk/drawer/DrawerFeature;", "b5", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "R", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaActivity extends com.kakao.talk.activity.d implements i, Wv0.b, M00.b {

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int S = 8;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public C2576k.b viewModelFactory;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final boolean clearAllOnOpen;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt__LazyJVMKt.b(new d(this, this, this));

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final zs.a downloader = t.a().i().getDrawerFileWithAudioDownloader();

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "alarmLogId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;J)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, long alarmLogId) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) ExpiringMediaActivity.class);
            intent.putExtra("alarm_log_id", alarmLogId);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity$observeViewModel$1$1", f = "ExpiringMediaActivity.kt", l = {120}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ C2576k E;
        public final /* synthetic */ ExpiringMediaActivity F;

        /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldu/b;", "it", "", "<anonymous>", "(Ldu/b;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity$observeViewModel$1$1$1", f = "ExpiringMediaActivity.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<du.b, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ ExpiringMediaActivity E;
            public final /* synthetic */ M F;
            public final /* synthetic */ C2576k G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaActivity expiringMediaActivity, M m, C2576k c2576k, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = expiringMediaActivity;
                this.F = m;
                this.G = c2576k;
            }

            public static final n o(du.b bVar) {
                return ((b.MoveToChatLog) bVar).getItem();
            }

            public static final Unit p(final ExpiringMediaActivity expiringMediaActivity, final du.b bVar) {
                expiringMediaActivity.downloader.b(expiringMediaActivity, new a.C0518a(expiringMediaActivity, ((b.OpenWithDownloadFileIfNeeded) bVar).getFileItem(), null, false, new Function2() { // from class: au.e
                    public final Object invoke(Object obj, Object obj2) {
                        return ExpiringMediaActivity.b.a.q(expiringMediaActivity, bVar, (com.kakao.talk.drawer.model.b) obj, ((Boolean) obj2).booleanValue());
                    }
                }, 12, null));
                return Unit.a;
            }

            public static final Unit q(ExpiringMediaActivity expiringMediaActivity, du.b bVar, com.kakao.talk.drawer.model.b bVar2, boolean z) {
                if (!z) {
                    expiringMediaActivity.f5(bVar2, ((b.OpenWithDownloadFileIfNeeded) bVar).getIsWarehouseChat());
                }
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static final Unit s(ExpiringMediaActivity expiringMediaActivity, Dialog dialog, Object obj) {
                expiringMediaActivity.startActivity(expiringMediaActivity.b5().getIntent().r(expiringMediaActivity));
                return Unit.a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, this.F, this.G, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object objB;
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                final du.b bVar = (du.b) this.D;
                if (bVar instanceof b.StartMediaDetailActivity) {
                    M00.b bVar2 = this.E;
                    bVar2.startActivity(ExpiringMediaDetailViewActivity.INSTANCE.a(bVar2, ((b.StartMediaDetailActivity) bVar).getKey()));
                } else if (bVar instanceof b.MoveToChatLog) {
                    new f(new Function0() { // from class: au.b
                        public final Object invoke() {
                            return ExpiringMediaActivity.b.a.o(bVar);
                        }
                    }).b(this.E);
                } else if (bVar instanceof b.OpenWithDownloadFileIfNeeded) {
                    ExpiringMediaActivity expiringMediaActivity = this.E;
                    C2576k c2576k = this.G;
                    try {
                        Result.Companion companion = Result.D;
                        objB = Result.b(expiringMediaActivity.downloader.a(((b.OpenWithDownloadFileIfNeeded) bVar).getFileItem(), c2576k.getIsPaid(), false));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.D;
                        objB = Result.b(ResultKt.a(th));
                    }
                    final ?? r1 = this.E;
                    if (Result.h(objB)) {
                        Pair pair = (Pair) objB;
                        if (pair != null) {
                            r1.g5((Uri) pair.c(), (String) pair.d());
                        } else {
                            j.a.i(r1, ((b.OpenWithDownloadFileIfNeeded) bVar).getFileItem().getSize(), new Function0() { // from class: au.c
                                public final Object invoke() {
                                    return ExpiringMediaActivity.b.a.p(r1, bVar);
                                }
                            });
                        }
                    }
                    ExpiringMediaActivity expiringMediaActivity2 = this.E;
                    Throwable thE = Result.e(objB);
                    if (thE != null) {
                        b.a.a(expiringMediaActivity2.b5().getDrawerModuleUtils(), thE, false, null, 6, null);
                    }
                    Result.a(objB);
                } else if (bVar instanceof b.ShowToast) {
                    C3093Z.g(((b.ShowToast) bVar).getMessage(), 0, null, 0L, 14, null);
                } else if (bVar instanceof b.a) {
                    this.E.finish();
                } else if (bVar instanceof b.C0354b) {
                    Intent intentN = t.a().i().getIntent().n(this.E, new DrawerNavigateReferrer(new DrawerSubscriptionReferrer(DrawerURLChannel.EXPIRENOTI_LIST, DrawerURLObject.BTN, DrawerURLType.EXPIRING), Gu.a.Etc), null);
                    if (intentN != null) {
                        this.E.startActivity(intentN);
                    }
                } else if (bVar instanceof b.g) {
                    ExpiringMediaActivity expiringMediaActivity3 = this.E;
                    expiringMediaActivity3.startActivity(a.C0010a.b(expiringMediaActivity3.b5().getIntent(), this.E, null, 2, null));
                } else if (Intrinsics.e(bVar, b.e.a)) {
                    b.a aVarF = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this.E, null, 2, null).o(false).f0(this.E.getString(2132019515)).F(this.E.getString(2132019471));
                    String string = this.E.getString(2132019472);
                    Intrinsics.i(string, "getString(...)");
                    final ExpiringMediaActivity expiringMediaActivity4 = this.E;
                    b.a.I(aVarF.T(string, new Function2() { // from class: au.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return ExpiringMediaActivity.b.a.s(expiringMediaActivity4, (Dialog) obj2, obj3);
                        }
                    }), 2132017165, null, 2, null).k0();
                } else {
                    if (!(bVar instanceof b.StartSaveAll)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    M00.b bVar3 = this.E;
                    FragmentManager supportFragmentManager = bVar3.getSupportFragmentManager();
                    Intrinsics.i(supportFragmentManager, "getSupportFragmentManager(...)");
                    new ExpiringMediaDownloader(bVar3, bVar3, supportFragmentManager, a.Companion.EnumC0320a.ViewAll, ((b.StartSaveAll) bVar).a()).I();
                }
                return Unit.a;
            }

            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(du.b bVar, Continuation<? super Unit> continuation) {
                return create(bVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2576k c2576k, ExpiringMediaActivity expiringMediaActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.E = c2576k;
            this.F = expiringMediaActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.E, this.F, continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                M m = (M) this.D;
                B<du.b> bJ2 = this.E.j2();
                a aVar = new a(this.F, m, this.E, null);
                this.C = 1;
                if (uy0.i.l(bJ2, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function2<l, Integer, Unit> {

        /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function2<l, Integer, Unit> {
            public final /* synthetic */ ExpiringMediaActivity C;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0314a implements Function2<l, Integer, Unit> {
                public final /* synthetic */ ExpiringMediaActivity C;

                public C0314a(ExpiringMediaActivity expiringMediaActivity) {
                    this.C = expiringMediaActivity;
                }

                public static final Unit c(ExpiringMediaActivity expiringMediaActivity) {
                    expiringMediaActivity.finish();
                    return Unit.a;
                }

                public final void b(l lVar, int i) {
                    if ((i & 3) == 2 && lVar.c()) {
                        lVar.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(452564734, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaActivity.kt:90)");
                    }
                    d.a aVar = androidx.compose.ui.d.z0;
                    G0 g0E = N0.e(G0.a, lVar, 6);
                    L0.a aVar2 = L0.a;
                    androidx.compose.ui.d dVarD = J0.d(aVar, I0.i(g0E, L0.l(aVar2.g(), aVar2.f())));
                    String strA = R1.i.a(2132019519, lVar, 6);
                    lVar.s(425258838);
                    boolean zP = lVar.P(this.C);
                    final ExpiringMediaActivity expiringMediaActivity = this.C;
                    Object objN = lVar.N();
                    if (zP || objN == l.a.a()) {
                        objN = new Function0() { // from class: au.f
                            public final Object invoke() {
                                return ExpiringMediaActivity.c.a.C0314a.c(expiringMediaActivity);
                            }
                        };
                        lVar.H(objN);
                    }
                    lVar.p();
                    C2986z.p(dVarD, strA, null, false, null, null, null, null, null, 0, 0L, null, (Function0) objN, null, null, false, null, lVar, 0, 0, 126972);
                    if (o.L()) {
                        o.T();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    b((l) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            }

            /* JADX INFO: compiled from: ExpiringMediaActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class b implements Function3<k0, l, Integer, Unit> {
                public final /* synthetic */ ExpiringMediaActivity C;

                public b(ExpiringMediaActivity expiringMediaActivity) {
                    this.C = expiringMediaActivity;
                }

                public final void a(k0 k0Var, l lVar, int i) {
                    Intrinsics.j(k0Var, "paddingValues");
                    if ((i & 6) == 0) {
                        i |= lVar.r(k0Var) ? 4 : 2;
                    }
                    if ((i & 19) == 18 && lVar.c()) {
                        lVar.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(1690019377, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ExpiringMediaActivity.kt:99)");
                    }
                    eu.i iVar = (eu.i) J3.a.c(this.C.c5().k2(), (androidx.lifecycle.B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7).getValue();
                    if (iVar instanceof i.Success) {
                        lVar.s(298486745);
                        C1804s0.F(i0.h(androidx.compose.ui.d.z0, k0Var), this.C.c5(), (i.Success) iVar, lVar, 0, 0);
                        lVar.p();
                    } else {
                        lVar.s(298770798);
                        X.f(lVar, 0);
                        lVar.p();
                    }
                    if (o.L()) {
                        o.T();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    a((k0) obj, (l) obj2, ((Number) obj3).intValue());
                    return Unit.a;
                }
            }

            public a(ExpiringMediaActivity expiringMediaActivity) {
                this.C = expiringMediaActivity;
            }

            public final void a(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(1354124014, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity.onCreate.<anonymous>.<anonymous> (ExpiringMediaActivity.kt:85)");
                }
                G0.a aVar = G0.a;
                G0 g0J = I0.j(N0.g(aVar, lVar, 6), N0.b(aVar, lVar, 6));
                L0.a aVar2 = L0.a;
                j2.d.b(null, j1.c.e(452564734, true, new C0314a(this.C), lVar, 54), null, null, null, 0, 0L, 0L, I0.i(g0J, L0.l(aVar2.f(), aVar2.e())), null, j1.c.e(1690019377, true, new b(this.C), lVar, 54), lVar, 48, 6, 765);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public c() {
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1038946689, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity.onCreate.<anonymous> (ExpiringMediaActivity.kt:84)");
            }
            m.n(null, j1.c.e(1354124014, true, new a(ExpiringMediaActivity.this), lVar, 54), lVar, 48, 1);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Function0<C2576k> {
        public final /* synthetic */ FragmentActivity C;
        public final /* synthetic */ FragmentActivity D;
        public final /* synthetic */ ExpiringMediaActivity E;

        /* JADX INFO: compiled from: SavedStateRegistryOwner.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/kakao/talk/drawer/expiring/ui/ExpiringMediaActivity$d$a", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/i0;", "VM", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/X;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/X;)Landroidx/lifecycle/i0;", "talkx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a extends androidx.lifecycle.a {
            public final /* synthetic */ ExpiringMediaActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(x5.f fVar, Bundle bundle, ExpiringMediaActivity expiringMediaActivity) {
                super(fVar, bundle);
                this.b = expiringMediaActivity;
            }

            public <VM extends androidx.lifecycle.i0> VM create(String key, Class<VM> modelClass, androidx.lifecycle.X handle) {
                Intrinsics.j(key, "key");
                Intrinsics.j(modelClass, "modelClass");
                Intrinsics.j(handle, "handle");
                C2576k c2576k = (C2576k) this.b.d5().a(handle);
                Intrinsics.h(c2576k, "null cannot be cast to non-null type VM of com.kakao.talkx.savedstate.SavedStateRegistryOwnerKt.createSavedStateViewModelFactory.<no name provided>.create");
                return c2576k;
            }
        }

        public d(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, ExpiringMediaActivity expiringMediaActivity) {
            this.C = fragmentActivity;
            this.D = fragmentActivity2;
            this.E = expiringMediaActivity;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [androidx.lifecycle.i0, gu.k] */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2576k invoke() {
            FragmentActivity fragmentActivity = this.D;
            FragmentActivity fragmentActivity2 = this.C;
            return new l0(fragmentActivity, new a(fragmentActivity2, fragmentActivity2.getIntent().getExtras(), this.E)).a(C2576k.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawerFeature b5() {
        return t.a().i();
    }

    private final void e5() {
        g1.f(this, new b(c5(), this, null));
    }

    public void K0(Long l) {
        b.a.b(this, l);
    }

    public final DispatchingAndroidInjector<Object> a5() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.B("androidInjector");
        return null;
    }

    public final C2576k c5() {
        return (C2576k) this.viewModel.getValue();
    }

    public final C2576k.b d5() {
        C2576k.b bVar = this.viewModelFactory;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    public final void f5(com.kakao.talk.drawer.model.b item, boolean isWarehouseChat) {
        Object objB;
        Pair pair;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(this.downloader.a(item, c5().getIsPaid(), isWarehouseChat));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.h(objB) && (pair = (Pair) objB) != null) {
            g5((Uri) pair.c(), (String) pair.d());
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            b.a.a(t.a().i().getDrawerModuleUtils(), thE, false, null, 6, null);
        }
    }

    public final void g5(Uri fileUri, String name) {
        Intent intentU = IntentUtils.a.U(fileUri, name);
        if (intentU == null) {
            C3093Z.g(2132019341, 0, null, 0L, 14, null);
            return;
        }
        try {
            startActivity(intentU);
        } catch (Exception unused) {
            C3093Z.g(2132019341, 0, null, 0L, 14, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        Wv0.a.a(this);
        super.onCreate(savedInstanceState);
        e.b(this, (q) null, j1.c.c(-1038946689, true, new c()), 1, (Object) null);
        e5();
    }

    public void onDestroy() {
        super.onDestroy();
        this.downloader.destroy();
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }

    public dagger.android.a<? super Object> u() {
        return a5();
    }

    public void u0() {
        b.a.a(this);
    }

    public void y3() {
        b.a.d(this);
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public boolean getClearAllOnOpen() {
        return this.clearAllOnOpen;
    }
}

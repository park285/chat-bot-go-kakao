package com.kakao.talk.drawer.expiring.ui;

import Au.n;
import Au.s;
import L00.Z0;
import L00.g1;
import Pj.H;
import Pj.N;
import Pj.X;
import Pj.Y;
import Pj.c0;
import Pj.j0;
import Rj.a;
import Rj.l;
import Rj.p;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C;
import androidx.lifecycle.i0;
import androidx.lifecycle.l0;
import androidx.paging.D;
import androidx.paging.K;
import androidx.paging.h0;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.theme.widget.ThemeToolBar;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.dialog.ErrorAlertDialogHelper;
import dagger.android.DispatchingAndroidInjector;
import em.t;
import es.C2425v;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.H;
import n.r;
import ry0.C2573h;
import ry0.EnumC1925a;
import ry0.J0;
import ry0.M;
import ry0.O;
import ry0.d0;

/* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u007fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0014¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105JS\u0010?\u001a\u00020\u000e2\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020-2(\u0010>\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0<\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0=\u0012\u0006\u0012\u0004\u0018\u00010\u001c0;H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bE\u0010\u0005J\u0017\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000bH\u0014¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\u0006\u0010I\u001a\u00020\u0016H\u0016¢\u0006\u0004\bJ\u0010KR\u001a\u0010Q\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010W\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR(\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001c0X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001b\u0010m\u001a\u00020h8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bo\u0010j\u001a\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bx\u0010j\u001a\u0004\by\u0010zR\u0014\u0010}\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u00101¨\u0006\u0080\u0001"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaDetailViewActivity;", "LPj/H;", "LWv0/b;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "", "LRj/l;", "items", "LPj/N;", "initialSelection", "", "H8", "(Ljava/util/List;LPj/N;)I", "", "t8", "(Ljava/util/List;)V", "J8", "item", "", "x8", "(LRj/l;)J", "", "lightOut", "I8", "(Z)V", "Q4", "Ldagger/android/a;", "", "u", "()Ldagger/android/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "B6", "y6", "LPj/Y;", "appBarVisibility", "M6", "(LPj/Y;)V", "LRj/l$b;", "viewStatus", "d7", "(LRj/l$b;)V", "", "g7", "()Ljava/lang/String;", "G6", "()Z", "Landroid/view/View;", "view", "onMoreAction", "(Landroid/view/View;)V", "LPj/c0;", "type", "Ljava/io/File;", "file", "fileName", "Lkotlin/Function2;", "Lkotlin/Result;", "Lkotlin/coroutines/Continuation;", "onComplete", "l7", "(LPj/c0;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "X6", "position", "f7", "(I)V", "isSaveAllEnabled", "b7", "(Landroid/view/View;Z)V", "Lcom/kakao/talk/activity/i$a;", "P5", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "Q5", "Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "s6", "()Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "refererChValueByExpired", "Ldagger/android/DispatchingAndroidInjector;", "R5", "Ldagger/android/DispatchingAndroidInjector;", "u8", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lgu/h$a;", "S5", "Lgu/h$a;", "z8", "()Lgu/h$a;", "setViewModelFactory", "(Lgu/h$a;)V", "viewModelFactory", "Lgu/h;", "T5", "Lkotlin/Lazy;", "y8", "()Lgu/h;", "viewModel", "LPj/X;", "U5", "w8", "()LPj/X;", "mediaViewAdapter", "Lzr/f;", "V5", "Lzr/f;", "tdlPopupWindow", "Lfu/f;", "W5", "v8", "()Lfu/f;", "jumpToChatLogHandler", "I6", "isShortFormMakerEnabled", "X5", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaDetailViewActivity extends H implements Wv0.b, com.kakao.talk.activity.i {

    /* JADX INFO: renamed from: X5, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Y5 = 8;

    /* JADX INFO: renamed from: R5, reason: from kotlin metadata */
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: S5, reason: from kotlin metadata */
    public C2573h.a viewModelFactory;

    /* JADX INFO: renamed from: V5, reason: from kotlin metadata */
    public zr.f tdlPopupWindow;

    /* JADX INFO: renamed from: P5, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    /* JADX INFO: renamed from: Q5, reason: from kotlin metadata */
    public final DrawerURLChannel refererChValueByExpired = DrawerURLChannel.MO_MEDIA_EXP_NOTICE;

    /* JADX INFO: renamed from: T5, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt__LazyJVMKt.b(new j(this, this, this));

    /* JADX INFO: renamed from: U5, reason: from kotlin metadata */
    public final Lazy mediaViewAdapter = LazyKt__LazyJVMKt.b(new Function0() { // from class: au.t
        public final Object invoke() {
            return ExpiringMediaDetailViewActivity.C8(this.C);
        }
    });

    /* JADX INFO: renamed from: W5, reason: from kotlin metadata */
    public final Lazy jumpToChatLogHandler = LazyKt__LazyJVMKt.b(new Function0() { // from class: au.u
        public final Object invoke() {
            return ExpiringMediaDetailViewActivity.A8(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaDetailViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/drawer/model/DrawerKey;", "key", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/kakao/talk/drawer/model/DrawerKey;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, DrawerKey key) {
            Intrinsics.j(context, "context");
            Intrinsics.j(key, "key");
            Intent intent = new Intent(context, (Class<?>) ExpiringMediaDetailViewActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("key", key);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$1", f = "ExpiringMediaDetailViewActivity.kt", l = {171}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/paging/h0;", "LRj/l;", "it", "", "<anonymous>", "(Landroidx/paging/h0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$1$1", f = "ExpiringMediaDetailViewActivity.kt", l = {172}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<h0<l>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ ExpiringMediaDetailViewActivity E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = expiringMediaDetailViewActivity;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h0<l> h0Var, Continuation<? super Unit> continuation) {
                return create(h0Var, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h0 h0Var = (h0) this.D;
                    X xM6 = this.E.m6();
                    this.C = 1;
                    if (xM6.l(h0Var, this) == objF) {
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
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDetailViewActivity.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.g<h0<l>> gVarC2 = ExpiringMediaDetailViewActivity.this.w6().C2();
                a aVar = new a(ExpiringMediaDetailViewActivity.this, null);
                this.C = 1;
                if (uy0.i.l(gVarC2, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$2", f = "ExpiringMediaDetailViewActivity.kt", l = {181}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ ExpiringMediaDetailViewActivity C;

            public a(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
                this.C = expiringMediaDetailViewActivity;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.paging.l lVar, Continuation<? super Unit> continuation) {
                Objects.toString(lVar.d());
                this.C.finish();
                return Unit.a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements uy0.g<androidx.paging.l> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$c$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$2$invokeSuspend$$inlined$filter$1$2", f = "ExpiringMediaDetailViewActivity.kt", l = {50}, m = "emit")
                public static final class C0316a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0316a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.c.b.a.C0316a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$c$b$a$a r0 = (com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.c.b.a.C0316a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$c$b$a$a r0 = new com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$c$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        r6 = r5
                        androidx.paging.l r6 = (androidx.paging.l) r6
                        androidx.paging.K r6 = r6.d()
                        boolean r6 = r6 instanceof androidx.paging.K.a
                        if (r6 == 0) goto L4a
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.c.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K b(androidx.paging.l lVar) {
            return lVar.d();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDetailViewActivity.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(uy0.i.x(ExpiringMediaDetailViewActivity.this.m6().A(), new Function1() { // from class: au.A
                    public final Object invoke(Object obj2) {
                        return ExpiringMediaDetailViewActivity.c.b((androidx.paging.l) obj2);
                    }
                }));
                a aVar = new a(ExpiringMediaDetailViewActivity.this);
                this.C = 1;
                if (bVar.collect(aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$3", f = "ExpiringMediaDetailViewActivity.kt", l = {192}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ ExpiringMediaDetailViewActivity C;

            public a(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
                this.C = expiringMediaDetailViewActivity;
            }

            public static final void e(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, DialogInterface dialogInterface) {
                expiringMediaDetailViewActivity.finish();
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.paging.l lVar, Continuation<? super Unit> continuation) {
                D dH = this.C.m6().H();
                if (dH.f().isEmpty()) {
                    return Unit.a;
                }
                if (dH.isEmpty()) {
                    b.a aVarU = b.a.U(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this.C, null, 2, null).E(h50.b.a.g() ? 2132019227 : 2132019360), 2132017165, null, 2, null);
                    final ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity = this.C;
                    aVarU.O(new DialogInterface.OnDismissListener() { // from class: au.C
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ExpiringMediaDetailViewActivity.d.a.e(expiringMediaDetailViewActivity, dialogInterface);
                        }
                    }).k0();
                } else {
                    this.C.t8(dH.f());
                    this.C.G7(this.C.w6().i2());
                    if (dH.size() > 1) {
                        ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity2 = this.C;
                        ViewPager2 viewPager2 = expiringMediaDetailViewActivity2.c6().o;
                        Intrinsics.i(viewPager2, "pager");
                        expiringMediaDetailViewActivity2.J7(viewPager2);
                    }
                }
                return Unit.a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements uy0.g<androidx.paging.l> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$d$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$initObserve$3$invokeSuspend$$inlined$filter$1$2", f = "ExpiringMediaDetailViewActivity.kt", l = {50}, m = "emit")
                public static final class C0317a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0317a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.d.b.a.C0317a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$d$b$a$a r0 = (com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.d.b.a.C0317a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$d$b$a$a r0 = new com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$d$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        r6 = r5
                        androidx.paging.l r6 = (androidx.paging.l) r6
                        androidx.paging.K r6 = r6.d()
                        boolean r6 = r6 instanceof androidx.paging.K.c
                        if (r6 == 0) goto L4a
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.d.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K b(androidx.paging.l lVar) {
            return lVar.d();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDetailViewActivity.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(uy0.i.x(ExpiringMediaDetailViewActivity.this.m6().A(), new Function1() { // from class: au.B
                    public final Object invoke(Object obj2) {
                        return ExpiringMediaDetailViewActivity.d.b((androidx.paging.l) obj2);
                    }
                }));
                a aVar = new a(ExpiringMediaDetailViewActivity.this);
                this.C = 1;
                if (bVar.collect(aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, ExpiringMediaDetailViewActivity.class, "onClickMute", "onClickMute()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m48invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m48invoke() {
            ((ExpiringMediaDetailViewActivity) ((CallableReference) this).receiver).U6();
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$onCreate$2", f = "ExpiringMediaDetailViewActivity.kt", l = {127}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LRj/l;", "it", "", "<anonymous>", "(LRj/l;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$onCreate$2$1", f = "ExpiringMediaDetailViewActivity.kt", l = {439, 440, 441, 442}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<l, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ ExpiringMediaDetailViewActivity E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = expiringMediaDetailViewActivity;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l lVar, Continuation<? super Unit> continuation) {
                return create(lVar, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0111  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instruction units count: 299
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDetailViewActivity.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.g gVarF = uy0.i.F(ExpiringMediaDetailViewActivity.this.w6().k2());
                a aVar = new a(ExpiringMediaDetailViewActivity.this, null);
                this.C = 1;
                if (uy0.i.l(gVarF, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/drawer/expiring/ui/ExpiringMediaDetailViewActivity$g", "Ljr/f;", "", "onClick", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends S2.f {
        public final /* synthetic */ l d;
        public final /* synthetic */ ExpiringMediaDetailViewActivity e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(l lVar, ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
            super(2132018057, 0, 2, (DefaultConstructorMarker) null);
            this.d = lVar;
            this.e = expiringMediaDetailViewActivity;
        }

        @Override // S2.d
        public void onClick() {
            EnumC1925a.A036.action(57).h();
            if (Z0.q(this.d.j())) {
                File fileJ = this.d.j();
                Intent intentX = IntentUtils.g.a.x(Uri.parse("file://" + (fileJ != null ? fileJ.getAbsoluteFile() : null)));
                if (intentX.resolveActivity(this.e.getPackageManager()) != null) {
                    this.e.startActivity(intentX);
                } else {
                    ErrorAlertDialogHelper.builderWithAppContext().setMessage(2132019375).show();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/drawer/expiring/ui/ExpiringMediaDetailViewActivity$h", "Ljr/f;", "", "onClick", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends S2.f {
        public final /* synthetic */ l d;
        public final /* synthetic */ s e;
        public final /* synthetic */ ExpiringMediaDetailViewActivity f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(l lVar, s sVar, ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
            super(2132025699, 0, 2, (DefaultConstructorMarker) null);
            this.d = lVar;
            this.e = sVar;
            this.f = expiringMediaDetailViewActivity;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context, com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity] */
        @Override // S2.d
        public void onClick() {
            String absolutePath;
            StringBuilder sb = new StringBuilder();
            File fileJ = this.d.j();
            if (fileJ == null || (absolutePath = fileJ.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            Op.c cVarI = t.a().i().getDrawerModuleUtils().i(this.e);
            ?? r4 = this.f;
            String string = sb.toString();
            Intrinsics.i(string, "toString(...)");
            r4.y1(r4.L7(r4, absolutePath, cVarI, string));
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$saveChatMedia$1", f = "ExpiringMediaDetailViewActivity.kt", l = {348}, m = "invokeSuspend")
    public static final class i extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        /* JADX INFO: compiled from: ExpiringMediaDetailViewActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity$saveChatMedia$1$1", f = "ExpiringMediaDetailViewActivity.kt", l = {368, 371}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Object D;
            public final /* synthetic */ ExpiringMediaDetailViewActivity E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = obj;
                this.E = expiringMediaDetailViewActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, this.E, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
            
                if (r8.invoke(r1, r7) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
            
                if (r8.invoke(r1, r7) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
            
                return r0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r7.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L17:
                    kotlin.ResultKt.b(r8)
                    goto L97
                L1c:
                    kotlin.ResultKt.b(r8)
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment$a r8 = com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment.INSTANCE
                    boolean r1 = r8.a()
                    if (r1 != 0) goto L82
                    java.lang.Object r1 = r7.D
                    boolean r1 = kotlin.Result.h(r1)
                    if (r1 == 0) goto L82
                    ry0.C3230H.k()
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity r1 = r7.E
                    gu.h r1 = r1.w6()
                    Rj.l r1 = r1.j2()
                    if (r1 == 0) goto L43
                    android.net.Uri r2 = r1.n()
                    goto L44
                L43:
                    r2 = 0
                L44:
                    if (r2 == 0) goto L6d
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity r0 = r7.E
                    long r0 = com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.o8(r0, r1)
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$DownloadResult r4 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$DownloadResult
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media r5 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r6 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.SUCCEED
                    r5.<init>(r6, r2)
                    r4.<init>(r0, r5, r3)
                    com.kakao.talk.drawer.expiring.ui.a$a r0 = com.kakao.talk.drawer.expiring.ui.a.INSTANCE
                    com.kakao.talk.drawer.expiring.ui.a r0 = r0.b(r4)
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity r7 = r7.E
                    androidx.fragment.app.FragmentManager r7 = r7.getSupportFragmentManager()
                    java.lang.String r1 = "expiringMediaSaveAllResultBottomSheetDialog"
                    r0.show(r7, r1)
                    r8.c()
                    goto L97
                L6d:
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity r8 = r7.E
                    kotlin.jvm.functions.Function2 r8 = com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.p8(r8)
                    java.lang.Object r1 = r7.D
                    kotlin.Result r1 = kotlin.Result.a(r1)
                    r7.C = r3
                    java.lang.Object r7 = r8.invoke(r1, r7)
                    if (r7 != r0) goto L97
                    goto L96
                L82:
                    com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity r8 = r7.E
                    kotlin.jvm.functions.Function2 r8 = com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.p8(r8)
                    java.lang.Object r1 = r7.D
                    kotlin.Result r1 = kotlin.Result.a(r1)
                    r7.C = r2
                    java.lang.Object r7 = r8.invoke(r1, r7)
                    if (r7 != r0) goto L97
                L96:
                    return r0
                L97:
                    kotlin.Unit r7 = kotlin.Unit.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity.i.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = ExpiringMediaDetailViewActivity.this.new i(continuation);
            iVar.D = obj;
            return iVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Object objJ = ((Result) this.D).j();
                J0 j0C = d0.c();
                a aVar = new a(objJ, ExpiringMediaDetailViewActivity.this, null);
                this.C = 1;
                if (ry0.i.g(j0C, aVar, this) == objF) {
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
    }

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class j implements Function0<C2573h> {
        public final /* synthetic */ FragmentActivity C;
        public final /* synthetic */ FragmentActivity D;
        public final /* synthetic */ ExpiringMediaDetailViewActivity E;

        /* JADX INFO: compiled from: SavedStateRegistryOwner.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/kakao/talk/drawer/expiring/ui/ExpiringMediaDetailViewActivity$j$a", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/i0;", "VM", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/X;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/X;)Landroidx/lifecycle/i0;", "talkx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a extends androidx.lifecycle.a {
            public final /* synthetic */ ExpiringMediaDetailViewActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(x5.f fVar, Bundle bundle, ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
                super(fVar, bundle);
                this.b = expiringMediaDetailViewActivity;
            }

            public <VM extends i0> VM create(String key, Class<VM> modelClass, androidx.lifecycle.X handle) {
                Intrinsics.j(key, "key");
                Intrinsics.j(modelClass, "modelClass");
                Intrinsics.j(handle, "handle");
                C2573h c2573hA = this.b.z8().a(handle);
                Intrinsics.h(c2573hA, "null cannot be cast to non-null type VM of com.kakao.talkx.savedstate.SavedStateRegistryOwnerKt.createSavedStateViewModelFactory.<no name provided>.create");
                return c2573hA;
            }
        }

        public j(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
            this.C = fragmentActivity;
            this.D = fragmentActivity2;
            this.E = expiringMediaDetailViewActivity;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2573h invoke() {
            FragmentActivity fragmentActivity = this.D;
            FragmentActivity fragmentActivity2 = this.C;
            return new l0(fragmentActivity, new a(fragmentActivity2, fragmentActivity2.getIntent().getExtras(), this.E)).a(C2573h.class);
        }
    }

    public static final fu.f A8(final ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
        return new fu.f(new Function0() { // from class: au.z
            public final Object invoke() {
                return ExpiringMediaDetailViewActivity.B8(this.C);
            }
        });
    }

    public static final n B8(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
        l lVarJ2 = expiringMediaDetailViewActivity.w6().j2();
        if (lVarJ2 != null) {
            return lVarJ2.h();
        }
        return null;
    }

    public static final X C8(final ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
        return new X((j0) null, new Function1() { // from class: au.y
            public final Object invoke(Object obj) {
                return ExpiringMediaDetailViewActivity.D8(this.C, (Y) obj);
            }
        }, expiringMediaDetailViewActivity.h6(), expiringMediaDetailViewActivity.w6().y1(), new e(expiringMediaDetailViewActivity), 1, (DefaultConstructorMarker) null);
    }

    public static final Unit D8(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, Y y) {
        Intrinsics.j(y, "appBarVisibility");
        expiringMediaDetailViewActivity.M6(y);
        return Unit.a;
    }

    public static final Unit E8(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, boolean z) {
        expiringMediaDetailViewActivity.Z6(z);
        return Unit.a;
    }

    public static final Unit F8(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, View view) {
        super.b7(view, false);
        return Unit.a;
    }

    public static final void G8(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity) {
        expiringMediaDetailViewActivity.O6(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B6() {
        C2425v c2425vC6 = c6();
        super.B6();
        J8();
        ThemeToolBar themeToolBar = c2425vC6.r;
        Intrinsics.i(themeToolBar, "toolbar");
        s50.h.o(themeToolBar);
        LinearLayout linearLayout = c2425vC6.b;
        Intrinsics.i(linearLayout, "bottomArea");
        s50.h.o(linearLayout);
        AppCompatCheckBox appCompatCheckBox = c2425vC6.j;
        Intrinsics.i(appCompatCheckBox, "checked");
        s50.h.e(appCompatCheckBox);
        ImageView imageView = c2425vC6.g;
        Intrinsics.i(imageView, "btnForward");
        s50.h.e(imageView);
        c2425vC6.r.setTitleRightCount((CharSequence) null);
        ImageView imageView2 = c2425vC6.e;
        Intrinsics.i(imageView2, "btnEdit");
        s50.h.f(imageView2);
        ImageView imageView3 = c2425vC6.d;
        Intrinsics.i(imageView3, "btnDelete");
        s50.h.f(imageView3);
        c2425vC6.i.setOnClickListener(this);
        c2425vC6.h.setOnClickListener(this);
    }

    public boolean G6() {
        return false;
    }

    public final int H8(List<? extends l> items, N initialSelection) {
        String strL2;
        int i2;
        if (items.isEmpty()) {
            return 0;
        }
        if (initialSelection == null || (strL2 = initialSelection.b()) == null) {
            strL2 = w6().l2();
        }
        if (strL2 != null) {
            Iterator<? extends l> it = items.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (Intrinsics.e(it.next().k(), strL2)) {
                    break;
                }
                i2++;
            }
            i2 = -1;
        } else {
            i2 = -1;
        }
        if (i2 >= 0) {
            return i2;
        }
        int iA = initialSelection != null ? initialSelection.a() : w6().i2();
        long jC = initialSelection != null ? initialSelection.c() : w6().D2().getSortKey();
        Iterator<? extends l> it2 = items.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            if (it2.next().i().getSortKey() == jC) {
                break;
            }
            i3++;
        }
        if (i3 != -1) {
            iA += i3;
        }
        return kotlin.ranges.b.r(iA, 0, items.size() - 1);
    }

    public boolean I6() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I8(boolean lightOut) {
        View decorView;
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(lightOut ? 1 : 0);
    }

    public final void J8() {
        c6().r.setTitleRightCount((CharSequence) null);
        invalidateOptionsMenu();
    }

    public void M6(Y appBarVisibility) {
        Intrinsics.j(appBarVisibility, "appBarVisibility");
        boolean zQ6 = Q6(appBarVisibility);
        if (zQ6) {
            u.a supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.D();
            }
        } else {
            u.a supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.l();
            }
        }
        ConstraintLayout constraintLayout = c6().c;
        Intrinsics.i(constraintLayout, "bottomView");
        s50.h.p(constraintLayout, zQ6);
        AppCompatCheckBox appCompatCheckBox = c6().j;
        Intrinsics.i(appCompatCheckBox, "checked");
        s50.h.e(appCompatCheckBox);
        I8(!zQ6);
        l lVarJ2 = w6().j2();
        if (lVarJ2 != null) {
            lVarJ2.b().q(zQ6 ? new a.b(R5(lVarJ2)) : a.a.a);
        }
        invalidateOptionsMenu();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = n.H.e;
        r.a(this, aVar.c(0), aVar.c(D2.b.getColor(this, 2131101519)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b7(final View view, boolean isSaveAllEnabled) {
        Intrinsics.j(view, "view");
        l lVarJ2 = w6().j2();
        if (lVarJ2 == null) {
            return;
        }
        fu.j.a.i(this, x8(lVarJ2), new Function0() { // from class: au.w
            public final Object invoke() {
                return ExpiringMediaDetailViewActivity.F8(this.C, view);
            }
        });
    }

    public void d7(l.b viewStatus) {
        Intrinsics.j(viewStatus, "viewStatus");
        super.d7(viewStatus);
        c6().b.post(new Runnable() { // from class: au.v
            @Override // java.lang.Runnable
            public final void run() {
                ExpiringMediaDetailViewActivity.G8(this.C);
            }
        });
    }

    public void f7(int position) {
        N initialSelection = w6().getInitialSelection();
        if (initialSelection != null) {
            List<? extends l> currentList = m6().getCurrentList();
            if (currentList.isEmpty() || position != H8(currentList, initialSelection)) {
                return;
            } else {
                w6().G2(null);
            }
        }
        super.f7(position);
        l lVarJ2 = w6().j2();
        if (lVarJ2 != null) {
            w6().F2(ExpiringMediaItemKey.j(w6().D2(), 0L, lVarJ2.i(), 1, null));
        }
    }

    public String g7() {
        return "";
    }

    public void l7(c0 type, File file, String fileName, Function2<? super Result<Integer>, ? super Continuation<? super Unit>, ? extends Object> onComplete) {
        Intrinsics.j(type, "type");
        Intrinsics.j(fileName, "fileName");
        Intrinsics.j(onComplete, "onComplete");
        EnumC1925a.C074.action(2).e("t", type == c0.PHOTO ? "p" : "v").e("s", String.valueOf(file != null ? file.length() : 0L)).h();
        super.l7(type, file, fileName, new i(null));
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        zr.f fVar = this.tdlPopupWindow;
        if (fVar != null) {
            fVar.p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        Wv0.a.a(this);
        super.onCreate(savedInstanceState);
        setSupportActionBar(c6().r);
        u.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.x(false);
        }
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new f(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMoreAction(View view) {
        Intrinsics.j(view, "view");
        if (s50.b.c(0L, 1, (Object) null)) {
            EnumC1925a.C074.action(3).h();
            l lVarJ2 = w6().j2();
            if (lVarJ2 != null) {
                EnumC1925a.A036.action(5).h();
                ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new S2.f[]{new h(lVarJ2, lVarJ2.h(), this)});
                if (HU.f.a.f1() && (lVarJ2 instanceof Rj.t)) {
                    arrayListArrayListOf.add(new g(lVarJ2, this));
                }
                this.tdlPopupWindow = zr.f.x(new zr.f(this, null, null, new Function1() { // from class: au.x
                    public final Object invoke(Object obj) {
                        return ExpiringMediaDetailViewActivity.E8(this.C, ((Boolean) obj).booleanValue());
                    }
                }, 6, null).s(arrayListArrayListOf), view, 0, 0, 6, null);
            }
        }
    }

    /* JADX INFO: renamed from: s6, reason: from getter */
    public DrawerURLChannel getRefererChValueByExpired() {
        return this.refererChValueByExpired;
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }

    public final void t8(List<? extends l> items) {
        int iH8;
        N initialSelection = w6().getInitialSelection();
        if (initialSelection == null || items.isEmpty() || c6().o.getCurrentItem() == (iH8 = H8(items, initialSelection))) {
            return;
        }
        c6().o.o(iH8, false);
    }

    public dagger.android.a<? super Object> u() {
        return u8();
    }

    public final DispatchingAndroidInjector<Object> u8() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.B("androidInjector");
        return null;
    }

    /* JADX INFO: renamed from: v8, reason: merged with bridge method [inline-methods] */
    public fu.f l6() {
        return (fu.f) this.jumpToChatLogHandler.getValue();
    }

    /* JADX INFO: renamed from: w8, reason: merged with bridge method [inline-methods] */
    public X m6() {
        return (X) this.mediaViewAdapter.getValue();
    }

    public final long x8(l item) {
        if (item instanceof p) {
            return ((p) item).E();
        }
        if (item instanceof Rj.t) {
            com.kakao.talk.db.model.chatlog.c cVarL = item.l();
            com.kakao.talk.db.model.chatlog.c cVar = cVarL instanceof com.kakao.talk.db.model.chatlog.c ? cVarL : null;
            if (cVar != null) {
                return cVar.T0();
            }
        }
        return 0L;
    }

    public void y6() {
        g1.f(this, new b(null));
        g1.f(this, new c(null));
        g1.f(this, new d(null));
    }

    /* JADX INFO: renamed from: y8, reason: merged with bridge method [inline-methods] */
    public C2573h w6() {
        return (C2573h) this.viewModel.getValue();
    }

    public final C2573h.a z8() {
        C2573h.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    public void X6() {
    }
}

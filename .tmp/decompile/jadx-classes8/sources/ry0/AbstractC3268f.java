package ry0;

import L3.a;
import Sg.g0;
import Zg.a;
import Zg.c;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.U;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.mini.base.HandleDraggableBottomSheetBehavior;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.tiara.data.ContentList;
import com.kakao.tiara.data.ViewImpContent;
import g00.h;
import iy0.r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.AbstractC3268f;
import ry0.C1094s;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3040c;
import ry0.C3220z;
import ry0.O;
import uy0.G;

/* JADX INFO: renamed from: tp.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J>\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020-H\u0004¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0011H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0011H\u0014¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\u0004H\u0014¢\u0006\u0004\b6\u0010\u0003JE\u0010A\u001a\u00020\u00042\u0006\u00108\u001a\u0002072\u0006\u0010\f\u001a\u0002092\u0006\u0010;\u001a\u00020:2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>H\u0004¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0011H\u0004¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\u0004H\u0007¢\u0006\u0004\bF\u0010\u0003R(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001c0G8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010U\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010Y\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR\"\u0010]\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010R\"\u0004\b\\\u0010TR$\u0010d\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010j\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u00103R\u0016\u0010l\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001b\u0010u\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010kR\"\u0010{\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bx\u0010f\u001a\u0004\by\u0010h\"\u0004\bz\u00103R\u001b\u0010\u007f\u001a\u00020)8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b|\u0010r\u001a\u0004\b}\u0010~R \u0010\u0084\u0001\u001a\u00030\u0080\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0001\u0010r\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0089\u0001\u001a\u00030\u0085\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010r\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0090\u0001R\u001a\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Ltp/f;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "", "M3", "N3", "", "percentage", "Lkotlin/Function1;", "Landroid/animation/Animator;", "Lkotlin/ParameterName;", "name", "animator", "doOnEnd", "H3", "(JLkotlin/jvm/functions/Function1;)V", "", "keyboardHeight", "G3", "(JI)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onResume", "onPause", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "orientation", "", "withBottomPadding", "L3", "(IZ)I", "", "slideOffset", "u4", "(JF)V", "topMargin", "x4", "(I)V", "bottomMargin", "w4", "k4", "LZg/c$b;", "page", "", "LZg/c$c;", "type", "LZg/c$a;", "click", "Lcom/kakao/tiara/data/ContentList;", "Lcom/kakao/tiara/data/ViewImpContent;", "viewImp", "l4", "(LZg/c$b;Ljava/lang/String;LZg/c$c;LZg/c$a;Lcom/kakao/tiara/data/ContentList;)V", "f4", "(I)Z", "y4", "canGoBack", "Lcom/kakao/talk/commerce/ui/gift/mini/base/HandleDraggableBottomSheetBehavior;", "C", "Lcom/kakao/talk/commerce/ui/gift/mini/base/HandleDraggableBottomSheetBehavior;", "P3", "()Lcom/kakao/talk/commerce/ui/gift/mini/base/HandleDraggableBottomSheetBehavior;", "n4", "(Lcom/kakao/talk/commerce/ui/gift/mini/base/HandleDraggableBottomSheetBehavior;)V", "behavior", "D", "Landroid/view/View;", "S3", "()Landroid/view/View;", "p4", "(Landroid/view/View;)V", "bottomSheet", "E", "b4", "t4", "rootView", "F", "X3", "r4", "handle", "G", "Ljava/lang/Boolean;", "W3", "()Ljava/lang/Boolean;", "q4", "(Ljava/lang/Boolean;)V", "extraMiniMode", "H", "I", "Q3", "()I", "o4", "bottomPadding", "Z", "isShowKeyboard", "J", "Ljava/lang/Long;", "storedLayoutHeight", "LSg/g0;", "K", "Lkotlin/Lazy;", "Y3", "()LSg/g0;", "keyboardDetector", "L", "restoreKeyboard", "M", "Z3", "s4", "lastState", "N", "d4", "()Z", "isFunnelShorteningEnabled", "Lpp/c;", "O", "O3", "()Lpp/c;", "activityViewModel", "Lsp/z;", "P", "c4", "()Lsp/z;", "viewModel", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "T3", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "Landroid/view/ViewGroup;", "V3", "()Landroid/view/ViewGroup;", "errorRefreshView", "a4", "nativeHeaderView", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "U3", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinateLayout", "Q", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3268f extends com.google.android.material.bottomsheet.b {
    public static final int R = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public HandleDraggableBottomSheetBehavior<View> behavior;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public View bottomSheet;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public View handle;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Boolean extraMiniMode;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int bottomPadding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public boolean isShowKeyboard;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Long storedLayoutHeight;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean restoreKeyboard;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Lazy keyboardDetector = LazyKt__LazyJVMKt.b(new Function0() { // from class: tp.b
        public final Object invoke() {
            return AbstractC3268f.g4(this.C);
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int lastState = 4;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Lazy isFunnelShorteningEnabled = LazyKt__LazyJVMKt.b(new Function0() { // from class: tp.c
        public final Object invoke() {
            return Boolean.valueOf(AbstractC3268f.e4(this.C));
        }
    });

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Lazy activityViewModel = U.b(this, Reflection.c(C3040c.class), new h(this), new i(null, this), new j(this));

    /* JADX INFO: renamed from: tp.f$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$canGoBack$1$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ BaseCommerceWebView D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(BaseCommerceWebView baseCommerceWebView, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = baseCommerceWebView;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            boolean zCanGoBack = this.D.canGoBack();
            this.D.loadUrl("javascript:window.__canGoBackResult(" + zCanGoBack + ")");
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: tp.f$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C3269d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: tp.f$d$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$1$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {231}, m = "invokeSuspend")
        public static final class C0495a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ AbstractC3268f D;

            /* JADX INFO: renamed from: tp.f$d$a$a */
            /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$1$1$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
            public static final class a extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
                public int C;
                public /* synthetic */ long D;
                public final /* synthetic */ AbstractC3268f E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AbstractC3268f abstractC3268f, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.E = abstractC3268f;
                }

                public final Object a(long j, Continuation<? super Unit> continuation) {
                    return create(Long.valueOf(j), continuation).invokeSuspend(Unit.a);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.E, continuation);
                    aVar.D = ((Number) obj).longValue();
                    return aVar;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a(((Number) obj).longValue(), (Continuation) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    this.E.c4().t2(this.D);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: tp.f$d$a$b */
            /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "height", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$1$1$2", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
            public static final class b extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
                public int C;
                public /* synthetic */ long D;
                public final /* synthetic */ AbstractC3268f E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AbstractC3268f abstractC3268f, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.E = abstractC3268f;
                }

                public static final Unit j(AbstractC3268f abstractC3268f, Animator animator) {
                    if (abstractC3268f.restoreKeyboard) {
                        C1094s.h(abstractC3268f.requireContext(), abstractC3268f.T3(), 1);
                    }
                    abstractC3268f.restoreKeyboard = false;
                    return Unit.a;
                }

                public final Object b(long j, Continuation<? super Unit> continuation) {
                    return create(Long.valueOf(j), continuation).invokeSuspend(Unit.a);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    b bVar = new b(this.E, continuation);
                    bVar.D = ((Number) obj).longValue();
                    return bVar;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return b(((Number) obj).longValue(), (Continuation) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    long j = this.D;
                    final AbstractC3268f abstractC3268f = this.E;
                    abstractC3268f.H3(j, new Function1() { // from class: tp.g
                        public final Object invoke(Object obj2) {
                            return AbstractC3268f.C3269d.C0495a.b.j(abstractC3268f, (Animator) obj2);
                        }
                    });
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0495a(AbstractC3268f abstractC3268f, Continuation<? super C0495a> continuation) {
                super(2, continuation);
                this.D = abstractC3268f;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0495a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarE0 = uy0.i.e0(this.D.c4().l2(), new a(this.D, null));
                    b bVar = new b(this.D, null);
                    this.C = 1;
                    if (uy0.i.l(gVarE0, bVar, this) == objF) {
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

        public C3269d(Continuation<? super C3269d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3268f.this.new C3269d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            AbstractC3268f abstractC3268f = AbstractC3268f.this;
            bU.i.a(abstractC3268f, new C0495a(abstractC3268f, null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: tp.f$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$2", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C3270e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: tp.f$e$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$2$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {248}, m = "invokeSuspend")
        public static final class C0496a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ AbstractC3268f D;

            /* JADX INFO: renamed from: tp.f$e$a$a */
            /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.base.BaseCommerceWebViewBottomSheetDialogFragment$collectData$2$1$1", f = "BaseCommerceWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
            public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                public int C;
                public /* synthetic */ boolean D;
                public final /* synthetic */ AbstractC3268f E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AbstractC3268f abstractC3268f, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.E = abstractC3268f;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.E, continuation);
                    aVar.D = ((Boolean) obj).booleanValue();
                    return aVar;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    boolean z = this.D;
                    int i = 3;
                    if (!Intrinsics.e(this.E.getExtraMiniMode(), Boxing.a(false))) {
                        if (!z) {
                            i = 4;
                        } else if (Intrinsics.e(this.E.getExtraMiniMode(), Boxing.a(true))) {
                            this.E.q4(Boxing.a(false));
                            AbstractC3268f.v4(this.E, 0L, 0.0f, 3, null);
                        }
                    }
                    this.E.P3().x0(i);
                    this.E.s4(i);
                    return Unit.a;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0496a(AbstractC3268f abstractC3268f, Continuation<? super C0496a> continuation) {
                super(2, continuation);
                this.D = abstractC3268f;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0496a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    G<Boolean> gN2 = this.D.c4().n2();
                    a aVar = new a(this.D, null);
                    this.C = 1;
                    if (uy0.i.l(gN2, aVar, this) == objF) {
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

        public C3270e(Continuation<? super C3270e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3268f.this.new C3270e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            AbstractC3268f abstractC3268f = AbstractC3268f.this;
            bU.i.a(abstractC3268f, new C0496a(abstractC3268f, null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: tp.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"tp/f$f", "Lcom/google/android/material/bottomsheet/a;", "", "onBackPressed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0497f extends com.google.android.material.bottomsheet.a {
        public C0497f(Context context) {
            super(context, 2132083063);
        }

        @SuppressLint({"MissingSuperCall"})
        public void onBackPressed() {
            AbstractC3268f.this.y4();
        }
    }

    /* JADX INFO: renamed from: tp.f$g */
    /* JADX INFO: compiled from: BaseCommerceWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"tp/f$g", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "c", "(Landroid/view/View;I)V", "", "slideOffset", "b", "(Landroid/view/View;F)V", "", "a", "Z", "isUserDragging", "()Z", "setUserDragging", "(Z)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends BottomSheetBehavior.g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean isUserDragging;

        public g() {
        }

        public static final void e(AbstractC3268f abstractC3268f) {
            AbstractC3268f.v4(abstractC3268f, 0L, 0.0f, 3, null);
        }

        public void b(View bottomSheet, float slideOffset) {
            Intrinsics.j(bottomSheet, "bottomSheet");
            if (AbstractC3268f.this.d4() && Intrinsics.e(AbstractC3268f.this.getExtraMiniMode(), Boolean.TRUE) && slideOffset >= 0.0f) {
                AbstractC3268f.v4(AbstractC3268f.this, 0L, slideOffset, 1, null);
            }
        }

        public void c(View bottomSheet, int newState) {
            Intrinsics.j(bottomSheet, "bottomSheet");
            if (newState == 1) {
                this.isUserDragging = true;
                return;
            }
            if (newState != 3) {
                if (newState != 4) {
                    if (newState != 5) {
                        return;
                    }
                    AbstractC3268f.this.N3();
                    return;
                } else {
                    this.isUserDragging = false;
                    if (AbstractC3268f.this.d4() && !Intrinsics.e(AbstractC3268f.this.getExtraMiniMode(), Boolean.FALSE)) {
                        AbstractC3268f.this.q4(Boolean.TRUE);
                    }
                    AbstractC3268f.this.s4(4);
                    return;
                }
            }
            AbstractC3268f.this.k4();
            AbstractC3268f.this.s4(3);
            if (this.isUserDragging && AbstractC3268f.this.d4() && Intrinsics.e(AbstractC3268f.this.getExtraMiniMode(), Boolean.TRUE)) {
                c.c cVar = c.c.EVENT;
                AbstractC3268f.m4(AbstractC3268f.this, c.b.EXTRA_MINI_GIFT, "선물하기 초미니 확장", cVar, null, null, 24, null);
            }
            this.isUserDragging = false;
            boolean zE = Intrinsics.e(AbstractC3268f.this.getExtraMiniMode(), Boolean.TRUE);
            AbstractC3268f.this.q4(Boolean.FALSE);
            if (zE && AbstractC3268f.this.d4()) {
                final AbstractC3268f abstractC3268f = AbstractC3268f.this;
                bottomSheet.post(new Runnable() { // from class: tp.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC3268f.g.e(abstractC3268f);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: tp.f$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class h extends Lambda implements Function0<m0> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m65invoke() {
            return this.C.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: tp.f$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class i extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Fragment D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function0 function0, Fragment fragment) {
            super(0);
            this.C = function0;
            this.D = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m66invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.requireActivity().getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: renamed from: tp.f$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class j extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m67invoke() {
            return this.C.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: tp.f$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class k extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m68invoke() {
            return this.C;
        }
    }

    /* JADX INFO: renamed from: tp.f$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class l extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m69invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: renamed from: tp.f$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class C3271m extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3271m(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m70invoke() {
            return U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: tp.f$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class n extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m71invoke() {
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

    /* JADX INFO: renamed from: tp.f$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class o extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ Fragment C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Fragment fragment, Lazy lazy) {
            super(0);
            this.C = fragment;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m72invoke() {
            l0.c defaultViewModelProviderFactory;
            p pVarA = U.a(this.D);
            p pVar = pVarA instanceof p ? pVarA : null;
            return (pVar == null || (defaultViewModelProviderFactory = pVar.getDefaultViewModelProviderFactory()) == null) ? this.C.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public AbstractC3268f() {
        Lazy lazyA = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new l(new k(this)));
        this.viewModel = U.b(this, Reflection.c(C3220z.class), new C3271m(lazyA), new n(null, lazyA), new o(this, lazyA));
    }

    public static final void I3(Function1<? super Animator, Unit> function1, final AbstractC3268f abstractC3268f, int i2, int i3) {
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tp.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AbstractC3268f.J3(valueAnimatorOfInt, abstractC3268f, valueAnimator);
            }
        });
        if (function1 != null) {
            Intrinsics.g(valueAnimatorOfInt);
            valueAnimatorOfInt.addListener(new b(function1));
        }
        valueAnimatorOfInt.start();
    }

    public static final void J3(ValueAnimator valueAnimator, AbstractC3268f abstractC3268f, ValueAnimator valueAnimator2) {
        Intrinsics.j(valueAnimator2, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = abstractC3268f.getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final boolean e4(AbstractC3268f abstractC3268f) {
        boolean booleanExtra = abstractC3268f.requireActivity().getIntent().getBooleanExtra("linkify_funnel_shortening", false);
        abstractC3268f.extraMiniMode = Boolean.valueOf(booleanExtra);
        return booleanExtra;
    }

    public static final g0 g4(final AbstractC3268f abstractC3268f) {
        FragmentActivity fragmentActivityRequireActivity = abstractC3268f.requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        return new g0(fragmentActivityRequireActivity, abstractC3268f.getDialog(), new Function1() { // from class: tp.d
            public final Object invoke(Object obj) {
                return AbstractC3268f.h4(this.C, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit h4(AbstractC3268f abstractC3268f, int i2) {
        boolean z = i2 > 0;
        if (z != abstractC3268f.isShowKeyboard) {
            abstractC3268f.isShowKeyboard = z;
            Long l2 = abstractC3268f.storedLayoutHeight;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                if (!i4(jLongValue)) {
                    abstractC3268f.G3(jLongValue, i2);
                } else if (abstractC3268f.d4() && Intrinsics.e(abstractC3268f.extraMiniMode, Boolean.TRUE) && z && (abstractC3268f.P3().V() == 2 || abstractC3268f.P3().V() == 3)) {
                    abstractC3268f.G3(jLongValue, i2);
                }
            }
        }
        return Unit.a;
    }

    public static final boolean i4(long j2) {
        return j2 >= 100;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m4(AbstractC3268f abstractC3268f, c.b bVar, String str, c.c cVar, c.a aVar, ContentList contentList, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendLinkifyTiara");
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        if ((i2 & 16) != 0) {
            contentList = null;
        }
        abstractC3268f.l4(bVar, str, cVar, aVar, contentList);
    }

    public static /* synthetic */ void v4(AbstractC3268f abstractC3268f, long j2, float f, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupWebLayoutHeight");
        }
        if ((i2 & 1) != 0) {
            j2 = -1;
        }
        if ((i2 & 2) != 0) {
            f = -1.0f;
        }
        abstractC3268f.u4(j2, f);
    }

    public final void G3(long percentage, int keyboardHeight) {
        int i2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        int iF = r50.i.a.f(fragmentActivityRequireActivity, true) - keyboardHeight;
        int iMin = percentage == -1 ? Math.min(getResources().getDimensionPixelSize(2131167306), iF) : (int) (((double) iF) * kotlin.ranges.b.t(percentage, 0L, 100L) * 0.01d);
        HandleDraggableBottomSheetBehavior<View> handleDraggableBottomSheetBehaviorP3 = P3();
        if (d4() && Intrinsics.e(this.extraMiniMode, Boolean.TRUE)) {
            i2 = this.lastState;
        } else {
            i2 = 3;
            this.lastState = 3;
        }
        handleDraggableBottomSheetBehaviorP3.x0(i2);
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iMin;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void H3(long percentage, Function1<? super Animator, Unit> doOnEnd) {
        long j2;
        int iT;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        int iF = r50.i.a.f(fragmentActivityRequireActivity, true);
        if (percentage == -1) {
            iT = Math.min(getResources().getDimensionPixelSize(2131167306) + this.bottomPadding, iF);
            j2 = percentage;
        } else {
            j2 = percentage;
            iT = (int) (((double) iF) * kotlin.ranges.b.t(j2, 0L, 100L) * 0.01d);
        }
        long j3 = j2;
        v4(this, j3, 0.0f, 2, null);
        if (percentage == -1 && d4() && Intrinsics.e(this.extraMiniMode, Boolean.TRUE)) {
            c4().u2(false);
        } else {
            c4().u2(true);
        }
        I3(doOnEnd, this, b4().getMeasuredHeight(), iT);
        Long l2 = this.storedLayoutHeight;
        if (l2 == null || l2 == null || l2.longValue() != j3) {
            this.storedLayoutHeight = Long.valueOf(j3);
        }
    }

    public final int L3(int orientation, boolean withBottomPadding) {
        h.a aVar = g00.h.a;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        if (aVar.c(contextRequireContext)) {
            return ((int) (264 * Resources.getSystem().getDisplayMetrics().density)) + (withBottomPadding ? this.bottomPadding : 0);
        }
        if (!f4(orientation)) {
            return ((int) (264 * Resources.getSystem().getDisplayMetrics().density)) + (withBottomPadding ? this.bottomPadding : 0);
        }
        int dimensionPixelSize = requireActivity().getResources().getDimensionPixelSize(2131165270);
        r50.i iVar = r50.i.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        return Math.min((iVar.f(fragmentActivityRequireActivity, true) - dimensionPixelSize) - ((int) (112 * Resources.getSystem().getDisplayMetrics().density)), ((int) (138 * Resources.getSystem().getDisplayMetrics().density)) + (withBottomPadding ? this.bottomPadding : 0));
    }

    public final void M3() {
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new C3269d(null), 3, (Object) null);
        B viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner2), (CoroutineContext) null, (O) null, new C3270e(null), 3, (Object) null);
    }

    public final void N3() {
        CustomWebView customWebViewT3 = T3();
        if (customWebViewT3 != null) {
            customWebViewT3.removeJavascriptInterface("webview");
        }
        dismiss();
    }

    public final C3040c O3() {
        return (C3040c) this.activityViewModel.getValue();
    }

    public final HandleDraggableBottomSheetBehavior<View> P3() {
        HandleDraggableBottomSheetBehavior<View> handleDraggableBottomSheetBehavior = this.behavior;
        if (handleDraggableBottomSheetBehavior != null) {
            return handleDraggableBottomSheetBehavior;
        }
        Intrinsics.B("behavior");
        return null;
    }

    /* JADX INFO: renamed from: Q3, reason: from getter */
    public final int getBottomPadding() {
        return this.bottomPadding;
    }

    public final View S3() {
        View view = this.bottomSheet;
        if (view != null) {
            return view;
        }
        Intrinsics.B("bottomSheet");
        return null;
    }

    public abstract BaseCommerceWebView T3();

    public final CoordinatorLayout U3() {
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(2131363017) : null;
        if (viewFindViewById instanceof CoordinatorLayout) {
            return (CoordinatorLayout) viewFindViewById;
        }
        return null;
    }

    public abstract ViewGroup V3();

    /* JADX INFO: renamed from: W3, reason: from getter */
    public final Boolean getExtraMiniMode() {
        return this.extraMiniMode;
    }

    public final View X3() {
        View view = this.handle;
        if (view != null) {
            return view;
        }
        Intrinsics.B("handle");
        return null;
    }

    public final g0 Y3() {
        return (g0) this.keyboardDetector.getValue();
    }

    /* JADX INFO: renamed from: Z3, reason: from getter */
    public final int getLastState() {
        return this.lastState;
    }

    public abstract ViewGroup a4();

    public final View b4() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.B("rootView");
        return null;
    }

    public final C3220z c4() {
        return (C3220z) this.viewModel.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.kakao.talk.commerce.base.BaseCommerceWebView] */
    @JavascriptInterface
    public final void canGoBack() {
        ?? T3 = T3();
        if (T3 == 0 || !T3.isAttachedToWindow()) {
            return;
        }
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new M(T3, null), 3, (Object) null);
    }

    public final boolean d4() {
        return ((Boolean) this.isFunnelShorteningEnabled.getValue()).booleanValue();
    }

    public final boolean f4(int orientation) {
        return orientation == 2;
    }

    public final void l4(c.b page, String name, c.c type, c.a click, ContentList<ViewImpContent> viewImp) {
        Intrinsics.j(page, "page");
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        a.a aVar = Zg.a.a;
        c cVar = new c();
        cVar.p(page);
        cVar.r(type);
        cVar.o(name);
        Intent intent = requireActivity().getIntent();
        C2730t c2730tD0 = null;
        String stringExtra = intent != null ? intent.getStringExtra("linkify_id") : null;
        Intent intent2 = requireActivity().getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("linkify_chat_id") : null;
        if (stringExtra2 != null) {
            C2603J0 c2603j0J = C2603J0.INSTANCE.j();
            Long lW = r.w(stringExtra2);
            c2730tD0 = c2603j0J.d0(lW != null ? lW.longValue() : 0L);
        }
        if (stringExtra != null && c2730tD0 != null) {
            cVar.m(new Zg.b(stringExtra, c2730tD0).c());
        }
        cVar.l(click);
        cVar.t(viewImp);
        aVar.c(cVar);
    }

    public final void n4(HandleDraggableBottomSheetBehavior<View> handleDraggableBottomSheetBehavior) {
        Intrinsics.j(handleDraggableBottomSheetBehavior, "<set-?>");
        this.behavior = handleDraggableBottomSheetBehavior;
    }

    public final void o4(int i2) {
        this.bottomPadding = i2;
    }

    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC3268f abstractC3268f;
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        P3().s0(L3(newConfig.orientation, true));
        if (newConfig.orientation == 1) {
            this.restoreKeyboard = this.isShowKeyboard;
            C1094s.d(requireContext(), T3());
            abstractC3268f = this;
            v4(abstractC3268f, 0L, 0.0f, 3, null);
            if (!Intrinsics.e(abstractC3268f.extraMiniMode, Boolean.TRUE)) {
                abstractC3268f.c4().r2();
            }
        } else {
            abstractC3268f = this;
            if (abstractC3268f.d4() && Intrinsics.e(abstractC3268f.extraMiniMode, Boolean.TRUE)) {
                abstractC3268f.c4().u2(false);
            } else {
                abstractC3268f.c4().u2(true);
            }
            if (!Intrinsics.e(abstractC3268f.extraMiniMode, Boolean.TRUE)) {
                abstractC3268f.c4().r2();
            }
        }
        abstractC3268f.w4(abstractC3268f.P3().U());
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return new C0497f(requireContext());
    }

    public void onDismiss(DialogInterface dialog) {
        AbstractC3268f abstractC3268f;
        Intrinsics.j(dialog, "dialog");
        Intent intent = requireActivity().getIntent();
        if ((intent != null ? intent.getStringExtra("linkify_id") : null) != null) {
            Boolean bool = this.extraMiniMode;
            Boolean bool2 = Boolean.TRUE;
            abstractC3268f = this;
            m4(abstractC3268f, Intrinsics.e(this.extraMiniMode, bool2) ? c.b.EXTRA_MINI_GIFT : c.b.MINI_GIFT, Intrinsics.e(bool, bool2) ? "선물하기 초미니 닫기" : "선물하기 미니 닫기", c.c.EVENT, null, null, 24, null);
        } else {
            abstractC3268f = this;
        }
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        g0.g(Y3(), 0L, 1, (Object) null);
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        g0.e(Y3(), 0L, 1, (Object) null);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        View viewFindViewById;
        Intrinsics.j(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        S2.c.d(this, false, false, 3, null);
        Dialog dialog = getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(2131363210)) == null) {
            return;
        }
        viewFindViewById.setBackgroundResource(2131102600);
        p4(viewFindViewById);
        CoordinatorLayout.f layoutParams = S3().getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        HandleDraggableBottomSheetBehavior<View> handleDraggableBottomSheetBehavior = new HandleDraggableBottomSheetBehavior<>(contextRequireContext, null, X3(), 2, null);
        handleDraggableBottomSheetBehavior.z(new g());
        if (fVar != null) {
            fVar.o(handleDraggableBottomSheetBehavior);
        }
        n4(handleDraggableBottomSheetBehavior);
        S3().setLayoutParams(fVar);
        CustomWebView customWebViewT3 = T3();
        if (customWebViewT3 != null) {
            customWebViewT3.addJavascriptInterface(this, "webview");
        }
        M3();
    }

    public final void p4(View view) {
        Intrinsics.j(view, "<set-?>");
        this.bottomSheet = view;
    }

    public final void q4(Boolean bool) {
        this.extraMiniMode = bool;
    }

    public final void r4(View view) {
        Intrinsics.j(view, "<set-?>");
        this.handle = view;
    }

    public final void s4(int i2) {
        this.lastState = i2;
    }

    public final void t4(View view) {
        Intrinsics.j(view, "<set-?>");
        this.rootView = view;
    }

    public final void u4(long percentage, float slideOffset) {
        ViewGroup viewGroupA4;
        r50.i iVar = r50.i.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        int height = 0;
        int iG = r50.i.g(iVar, fragmentActivityRequireActivity, false, 2, (Object) null);
        int measuredHeight = X3().getMeasuredHeight();
        if (measuredHeight == 0) {
            measuredHeight = requireActivity().getResources().getDimensionPixelSize(2131167302);
        }
        int iL3 = L3(getResources().getConfiguration().orientation, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(2131167306);
        ViewGroup viewGroupA42 = a4();
        if (viewGroupA42 != null && viewGroupA42.getVisibility() == 0 && (viewGroupA4 = a4()) != null) {
            height = viewGroupA4.getHeight();
        }
        float fMin = (((slideOffset == -1.0f ? percentage == -1 ? Intrinsics.e(this.extraMiniMode, Boolean.TRUE) ? Math.min(iL3, iG) : Math.min(dimensionPixelSize, iG) : (int) (((double) iG) * (kotlin.ranges.b.t(percentage, 0L, 100L) * 0.01d)) : Math.min((int) (iL3 + ((dimensionPixelSize - iL3) * slideOffset)), iG)) - measuredHeight) - height) - (6 * Resources.getSystem().getDisplayMetrics().density);
        if (fMin > 0.0f) {
            CustomWebView customWebViewT3 = T3();
            if (customWebViewT3 != null) {
                ViewGroup.LayoutParams layoutParams = customWebViewT3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = (int) fMin;
                customWebViewT3.setLayoutParams(layoutParams);
            }
            ViewGroup viewGroupV3 = V3();
            if (viewGroupV3 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroupV3.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                int i2 = (int) fMin;
                layoutParams2.height = i2;
                x4(i2 / 2);
                viewGroupV3.setLayoutParams(layoutParams2);
            }
        }
    }

    public void y4() {
        CustomWebView customWebViewT3 = T3();
        if (customWebViewT3 == null || !customWebViewT3.canGoBack()) {
            dismiss();
            return;
        }
        BaseCommerceWebView baseCommerceWebViewT3 = T3();
        if (baseCommerceWebViewT3 != null) {
            baseCommerceWebViewT3.goBack();
        }
    }

    public void k4() {
    }

    /* JADX INFO: renamed from: tp.f$b */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Animator.AnimatorListener {
        public final /* synthetic */ Function1 C;

        public b(Function1 function1) {
            this.C = function1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.C.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void w4(int bottomMargin) {
    }

    public void x4(int topMargin) {
    }
}

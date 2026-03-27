package com.kakao.talk.commerce.ui.gift.mini;

import C6.H;
import IZ.e1;
import IZ.n1;
import S2.L0;
import S2.O;
import S2.S;
import S2.i0;
import Wg.E;
import Zg.c;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.kakao.talk.activity.chatroom.linkify.data.Banners;
import com.kakao.talk.activity.chatroom.linkify.data.GiftDirectBannerView;
import com.kakao.talk.activity.chatroom.linkify.data.KeywordView;
import com.kakao.talk.activity.chatroom.linkify.data.MultilingualText;
import com.kakao.talk.activity.chatroom.linkify.data.TriggerButtonView;
import com.kakao.talk.commerce.api.AdItem;
import com.kakao.talk.commerce.api.MiniWebBannerItem;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.CommerceGiftActivity;
import com.kakao.talk.commerce.ui.gift.mini.a;
import com.kakao.talk.commerce.ui.gift.mini.base.HandleDraggableBottomSheetBehavior;
import com.kakao.talk.commerce.ui.gift.mini.sub.CommerceGiftSubMiniWebViewActivity;
import com.kakao.talk.log.noncrash.MiniWebViewNonCrashException;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.RoundConstraintLayout;
import com.kakao.tiara.data.ContentList;
import com.kakao.tiara.data.ViewImpContent;
import eA.C1938i;
import es.A8;
import es.C2180h4;
import es.C2346q9;
import es.C2381s9;
import es.C2470x8;
import es.C2488y8;
import es.C2506z8;
import fh.K;
import iy0.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kp.InterfaceC2893a;
import org.greenrobot.eventbus.ThreadMode;
import ry0.AbstractC3268f;
import ry0.C0625h;
import ry0.C0636r;
import ry0.C0710j;
import ry0.C1560c;
import ry0.C3040c;
import ry0.C3042e;
import ry0.C3220z;
import ry0.C3276k;
import ry0.CommerceData;
import ry0.EnumC1925a;
import ry0.InterfaceC1569i;
import ry0.M;
import uy0.G;

/* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ¢\u00012\u00020\u0001:\u0002£\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\"H\u0014¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0007H\u0014¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0003J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0003J\u0019\u00107\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b9\u00108J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020)H\u0002¢\u0006\u0004\b;\u0010,J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020-H\u0002¢\u0006\u0004\b=\u00100J#\u0010@\u001a\u00020\u0007*\u00020\u00152\u0006\u0010>\u001a\u00020\"2\u0006\u0010?\u001a\u00020\"H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\"2\u0006\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\"H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bJ\u0010EJ\u000f\u0010K\u001a\u00020\u0007H\u0002¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0003J\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0003J\u000f\u0010O\u001a\u00020\u0007H\u0002¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\u0007H\u0002¢\u0006\u0004\bP\u0010\u0003J\u000f\u0010Q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bQ\u0010\u0003J\u000f\u0010R\u001a\u00020\u0007H\u0002¢\u0006\u0004\bR\u0010\u0003J\u000f\u0010S\u001a\u00020\u0007H\u0002¢\u0006\u0004\bS\u0010\u0003J\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0003J\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0003J\u0017\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0007H\u0002¢\u0006\u0004\bZ\u0010\u0003J\u000f\u0010[\u001a\u00020\u0007H\u0002¢\u0006\u0004\b[\u0010\u0003J\u0017\u0010^\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010\u0003R\u001b\u0010f\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001d\u0010k\u001a\u0004\u0018\u00010\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001d\u0010n\u001a\u0004\u0018\u00010\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010jR\u0016\u0010q\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001d\u0010u\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\"\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008d\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010h\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R \u0010\u0096\u0001\u001a\u00030\u0092\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0093\u0001\u0010h\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010¡\u0001\u001a\u00020)8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001¨\u0006¤\u0001"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/a;", "Ltp/f;", "<init>", "()V", "", "adButtonParam", "homeButtonParam", "", "e6", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LeA/i;", "event", "onEvent", "(LeA/i;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "bottomMargin", "w4", "(I)V", "topMargin", "x4", "k4", "", "resetLinkifyButton", "k5", "(Z)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Q5", "g6", "(Ljava/lang/String;)V", "d6", "skipInitialization", "b6", "configuration", "j5", "top", "bottom", "a6", "(Landroid/view/View;II)V", "Lcom/kakao/talk/activity/chatroom/linkify/data/GiftDirectBannerView;", "giftDirectBanner", "F5", "(Lcom/kakao/talk/activity/chatroom/linkify/data/GiftDirectBannerView;)V", "itemCount", "itemWidth", "z5", "(II)I", "J5", "Z5", "C5", "L5", "q5", "c6", "p5", "o5", "t5", "n5", "s5", "V5", "Lcom/kakao/talk/commerce/api/MiniWebBannerItem;", "miniWebBannerItem", "m5", "(Lcom/kakao/talk/commerce/api/MiniWebBannerItem;)V", "r5", "U5", "Lcom/kakao/talk/commerce/api/AdItem;", "adItem", "y5", "(Lcom/kakao/talk/commerce/api/AdItem;)Ljava/lang/String;", "N5", "Les/h4;", "S", "Lkotlin/properties/ReadOnlyProperty;", "v5", "()Les/h4;", "binding", "T", "Lkotlin/Lazy;", "V3", "()Landroid/view/ViewGroup;", "errorRefreshView", "U", "a4", "nativeHeaderView", "V", "Z", "invokeInit", "W", "x5", "()Ljava/lang/String;", "linkifyId", "Les/z8;", "X", "Les/z8;", "floatingLayoutBinding", "Les/y8;", "Y", "Les/y8;", "floatingBtnBinding", "Les/x8;", "Les/x8;", "floatingBannerBinding", "Les/A8;", "V0", "Les/A8;", "lottieResultBinding", "Les/q9;", "i1", "Les/q9;", "linkifyTriggerButtonBinding", "Les/s9;", "x1", "Les/s9;", "linkifyMultiEffectLayoutBinding", "Lpp/e;", "y1", "A5", "()Lpp/e;", "webChromeClient", "Ltp/k;", "A1", "B5", "()Ltp/k;", "webViewClient", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "T3", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "Lcom/kakao/talk/commerce/ui/gift/mini/CommerceGiftMiniWebViewActivity;", "w5", "()Lcom/kakao/talk/commerce/ui/gift/mini/CommerceGiftMiniWebViewActivity;", "commerceGiftMiniWebViewActivity", "R5", "()Z", "isInitializedFloatingLayout", "B1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends AbstractC3268f {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean invokeInit;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public A8 lottieResultBinding;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public C2506z8 floatingLayoutBinding;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public C2488y8 floatingBtnBinding;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public C2470x8 floatingBannerBinding;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public C2346q9 linkifyTriggerButtonBinding;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public C2381s9 linkifyMultiEffectLayoutBinding;
    public static final /* synthetic */ KProperty<Object>[] C1 = {Reflection.l(new PropertyReference1Impl(a.class, "binding", "getBinding()Lcom/kakao/talk/databinding/FragmentCommerceGiftMiniWebviewForBottomSheetBinding;", 0))};

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Q1 = 8;
    public static final String V1 = C0710j.o(C0710j.Y + "/m/search-result");

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final ReadOnlyProperty binding = b50.a.a(this, b.C);

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy errorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: sp.p
        public final Object invoke() {
            return a.u5(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy nativeHeaderView = LazyKt__LazyJVMKt.b(new Function0() { // from class: sp.q
        public final Object invoke() {
            return a.T5(this.C);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy linkifyId = LazyKt__LazyJVMKt.b(new Function0() { // from class: sp.r
        public final Object invoke() {
            return a.S5(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: sp.s
        public final Object invoke() {
            return a.h6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: sp.t
        public final Object invoke() {
            return a.i6(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/a$a;", "", "<init>", "()V", "", "initHeight", "linkifyId", "Lcom/kakao/talk/commerce/ui/gift/mini/a;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/commerce/ui/gift/mini/a;", "INIT_HEIGHT", "Ljava/lang/String;", "MINI_WEB_SEARCH_RESULT", "MINI_WEB_SEARCH_RESULT_QUERY", "MINI_WEB_SEARCH_RESULT_AD", "MINI_WEB_SEARCH_RESULT_CONTENT_ID", "MINI_WEB_SEARCH_RESULT_INPUT_CHANNEL_ID", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String initHeight, String linkifyId) {
            a aVar = new a();
            aVar.setArguments(N2.c.b(new Pair[]{TuplesKt.a("INIT_HEIGHT", initHeight), TuplesKt.a("linkify_id", linkifyId)}));
            return aVar;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, C2180h4> {
        public static final b C = new b();

        public b() {
            super(1, C2180h4.class, "bind", "bind(Landroid/view/View;)Lcom/kakao/talk/databinding/FragmentCommerceGiftMiniWebviewForBottomSheetBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2180h4 invoke(View view) {
            Intrinsics.j(view, "p0");
            return C2180h4.a(view);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/a$c", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c extends RecyclerView.o {
        public final /* synthetic */ RecyclerView C;
        public final /* synthetic */ a D;

        public c(RecyclerView recyclerView, a aVar) {
            this.C = recyclerView;
            this.D = aVar;
        }

        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
            Intrinsics.j(outRect, "outRect");
            Intrinsics.j(view, "view");
            Intrinsics.j(parent, "parent");
            Intrinsics.j(state, "state");
            int iB = state.b();
            int dimensionPixelSize = this.C.getResources().getDimensionPixelSize(2131166206);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int iE = wx0.b.e(6 * Resources.getSystem().getDisplayMetrics().density);
            int iE2 = wx0.b.e(16 * Resources.getSystem().getDisplayMetrics().density);
            if (childAdapterPosition == 0) {
                outRect.left = Math.max(iE2, this.D.z5(iB, dimensionPixelSize));
                outRect.right = iE;
            } else if (childAdapterPosition == iB - 1) {
                outRect.left = iE;
                outRect.right = Math.max(iE2, this.D.z5(iB, dimensionPixelSize));
            } else {
                outRect.left = iE;
                outRect.right = iE;
            }
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$initLinkifyMultiEffectButton$2$listAdapter$1$1$2$1", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {625}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long D;
        public final /* synthetic */ String E;
        public final /* synthetic */ TriggerButtonView F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, String str, TriggerButtonView triggerButtonView, Continuation<? super d> continuation) {
            super(2, continuation);
            this.D = j;
            this.E = str;
            this.F = triggerButtonView;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Zg.d dVar = Zg.d.a;
                long j = this.D;
                String str = this.E;
                Integer numD = Boxing.d(this.F.a());
                this.C = 1;
                if (dVar.e(j, str, numD, this) == objF) {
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

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$initLinkifyTriggerButton$2$2$2$1", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {719}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long D;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.D = j;
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Zg.d dVar = Zg.d.a;
                long j = this.D;
                String str = this.E;
                this.C = 1;
                if (Zg.d.f(dVar, j, str, (Integer) null, this, 4, (Object) null) == objF) {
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

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/a$f", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements Animator.AnimatorListener {
        public f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
            a.this.dismiss();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            a.this.dismiss();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension
    public static final class g implements Runnable {
        public final /* synthetic */ View C;
        public final /* synthetic */ a D;

        public g(View view, a aVar) {
            this.C = view;
            this.D = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView;
            RecyclerView recyclerView2;
            View view = this.C;
            C2381s9 c2381s9 = this.D.linkifyMultiEffectLayoutBinding;
            if (c2381s9 != null && (recyclerView2 = c2381s9.b) != null) {
                recyclerView2.invalidateItemDecorations();
            }
            C2381s9 c2381s92 = this.D.linkifyMultiEffectLayoutBinding;
            if (c2381s92 == null || (recyclerView = c2381s92.b) == null) {
                return;
            }
            recyclerView.post(new h(view));
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h implements Runnable {
        public final /* synthetic */ View C;

        public h(View view) {
            this.C = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = true;
            if (!this.C.canScrollHorizontally(1) && !this.C.canScrollHorizontally(-1)) {
                z = false;
            }
            this.C.setHorizontalScrollBarEnabled(z);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$onViewCreated$3", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.a$j$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$onViewCreated$3$1", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {419}, m = "invokeSuspend")
        public static final class C0244a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ a E;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.a$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$onViewCreated$3$1$1", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
            public static final class C0245a extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ a D;
                public final /* synthetic */ M E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0245a(a aVar, M m, Continuation<? super C0245a> continuation) {
                    super(2, continuation);
                    this.D = aVar;
                    this.E = m;
                }

                public static final void j(M m, a aVar, String str) {
                    Object objB;
                    try {
                        Result.Companion companion = Result.D;
                        int intExtra = aVar.requireActivity().getIntent().getIntExtra("channel_id", 201);
                        Uri data = aVar.requireActivity().getIntent().getData();
                        String queryParameter = data != null ? data.getQueryParameter("receivers_info") : null;
                        Uri data2 = aVar.requireActivity().getIntent().getData();
                        String queryParameter2 = data2 != null ? data2.getQueryParameter("linkify_id") : null;
                        Uri data3 = aVar.requireActivity().getIntent().getData();
                        String queryParameter3 = data3 != null ? data3.getQueryParameter("chat_id") : null;
                        C3220z c3220zC4 = aVar.c4();
                        Intrinsics.g(str);
                        c3220zC4.p2(str, intExtra, queryParameter, queryParameter2, queryParameter3);
                        objB = Result.b(Unit.a);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.D;
                        objB = Result.b(ResultKt.a(th));
                    }
                    if (Result.e(objB) != null) {
                        aVar.dismissAllowingStateLoss();
                    }
                }

                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return create(unit, continuation).invokeSuspend(Unit.a);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0245a(this.D, this.E, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    CustomWebView customWebViewT3 = this.D.T3();
                    final M m = this.E;
                    final a aVar = this.D;
                    customWebViewT3.evaluateJavascript("webview.commerce.data", new ValueCallback() { // from class: sp.x
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj2) {
                            a.j.C0244a.C0245a.j(m, aVar, (String) obj2);
                        }
                    });
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0244a(a aVar, Continuation<? super C0244a> continuation) {
                super(2, continuation);
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0244a c0244a = new C0244a(this.E, continuation);
                c0244a.D = obj;
                return c0244a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    M m = (M) this.D;
                    G<Unit> gJ2 = this.E.c4().j2();
                    C0245a c0245a = new C0245a(this.E, m, null);
                    this.C = 1;
                    if (uy0.i.l(gJ2, c0245a, this) == objF) {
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

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            B viewLifecycleOwner = a.this.getViewLifecycleOwner();
            Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            bU.i.d(viewLifecycleOwner, new C0244a(a.this, null));
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$onViewCreated$4", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {442}, m = "invokeSuspend")
    public static final class k extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = a.this.new k(continuation);
            kVar.D = obj;
            return kVar;
        }

        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    a aVar2 = a.this;
                    Result.Companion companion = Result.D;
                    InterfaceC2893a interfaceC2893aV = sT.g.a.v();
                    this.D = aVar2;
                    this.C = 1;
                    Object objC = interfaceC2893aV.c(this);
                    if (objC == objF) {
                        return objF;
                    }
                    obj = objC;
                    aVar = aVar2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) this.D;
                    ResultKt.b(obj);
                }
                MiniWebBannerItem miniWebBannerItem = (MiniWebBannerItem) obj;
                if (miniWebBannerItem.getExists()) {
                    aVar.c4().s2(miniWebBannerItem);
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class l implements O {
        public l() {
        }

        public final L0 a(View view, L0 l0) {
            Intrinsics.j(view, "v");
            Intrinsics.j(l0, "windowInsets");
            G2.b bVarF = l0.f(L0.m.h() | L0.m.b());
            Intrinsics.i(bVarF, "getInsets(...)");
            view.setPadding(bVarF.a, bVarF.b, bVarF.c, view.getPaddingBottom());
            View viewB4 = a.this.b4();
            viewB4.setPadding(viewB4.getPaddingLeft(), viewB4.getPaddingTop(), viewB4.getPaddingRight(), bVarF.d);
            int bottomPadding = a.this.getBottomPadding();
            int i = bVarF.d;
            if (bottomPadding != i) {
                a.this.o4(i);
                HandleDraggableBottomSheetBehavior handleDraggableBottomSheetBehaviorP3 = a.this.P3();
                a aVar = a.this;
                handleDraggableBottomSheetBehaviorP3.s0(aVar.L3(aVar.requireActivity().getResources().getConfiguration().orientation, true));
                a.this.c4().x2(null);
                a aVar2 = a.this;
                aVar2.w4(aVar2.P3().U());
            }
            return L0.b;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewBottomSheetDialogFragment$showLottieResultLayout$1", f = "CommerceGiftMiniWebViewBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class m extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            FrameLayout root = a.this.v5().getRoot();
            Intrinsics.i(root, "getRoot(...)");
            root.setVisibility(8);
            a.this.t5();
            a.this.p5();
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/a$n", "Lpp/e;", "", "skipWaitingDialog", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n extends C3042e {
        /* JADX WARN: Multi-variable type inference failed */
        public n(C3040c c3040c, CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivity, ProgressBar progressBar, BaseCommerceWebView baseCommerceWebView) {
            super(c3040c, commerceGiftMiniWebViewActivity, progressBar, null, baseCommerceWebView, 8, null);
        }

        public boolean skipWaitingDialog() {
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftMiniWebViewBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/a$o", "Ltp/k;", "Landroid/net/Uri;", "uri", "", "i", "(Landroid/net/Uri;)Z", "Landroid/webkit/WebView;", "webView", "", "url", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "view", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "y", "(Landroid/net/Uri;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class o extends C3276k {
        public o(CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivity, ViewGroup viewGroup, ViewGroup viewGroup2, Function1<? super C3276k.a, Unit> function1) {
            super(commerceGiftMiniWebViewActivity, viewGroup, viewGroup2, function1);
        }

        public static final void z(o oVar, a aVar, Uri uri, String str) {
            Object objB;
            String queryParameter;
            Bundle bundle;
            Object objB2;
            a aVar2;
            Object value;
            String queryParameter2;
            try {
                Result.Companion companion = Result.D;
                int intExtra = aVar.requireActivity().getIntent().getIntExtra("channel_id", 201);
                C3220z c3220zC4 = aVar.c4();
                Intrinsics.g(str);
                c3220zC4.p2(str, intExtra, null, aVar.x5(), null);
                queryParameter = uri.getQueryParameter("url");
                bundle = new Bundle();
                for (String str2 : uri.getQueryParameterNames()) {
                    if (!Intrinsics.e(str2, "url") && (queryParameter2 = uri.getQueryParameter(str2)) != null) {
                        bundle.putString(str2, queryParameter2);
                    }
                }
                try {
                    Result.Companion companion2 = Result.D;
                    value = aVar.c4().g2().getValue();
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.D;
                    objB2 = Result.b(ResultKt.a(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.D;
                objB = Result.b(ResultKt.a(th2));
            }
            if (value == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            objB2 = Result.b((CommerceData) value);
            if (Result.e(objB2) != null) {
                InterfaceC1569i.a.a(C1560c.a.j(), new MiniWebViewNonCrashException("webdata/initialized invoke : " + aVar.invokeInit), null, 2, null);
            }
            if (Result.g(objB2)) {
                objB2 = null;
            }
            CommerceData commerceData = (CommerceData) objB2;
            if (commerceData != null) {
                IntentUtils.i.a aVar3 = IntentUtils.i.a;
                Context contextRequireContext = aVar.requireContext();
                Intrinsics.i(contextRequireContext, "requireContext(...)");
                aVar2 = aVar;
                aVar2.startActivity(aVar3.d(contextRequireContext, queryParameter, commerceData.getInputChannelId(), (String) null, commerceData.e(), commerceData.getIntickerId(), commerceData.getLinkifyId(), commerceData.getChatId(), bundle));
            } else {
                aVar2 = aVar;
            }
            aVar2.dismiss();
            objB = Result.b(Unit.a);
            Result.e(objB);
        }

        @Override // ry0.AbstractC3058u
        public boolean i(Uri uri) {
            Intrinsics.j(uri, "uri");
            return (C0625h.a.f(uri) || Intrinsics.e(uri.getHost(), C0710j.R)) ? false : true;
        }

        @Override // ry0.C3276k, rp.L, ry0.AbstractC3058u
        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            if (a.this.isAdded() && a.this.getView() != null && a.this.getViewLifecycleOwner().getLifecycle().d().isAtLeast(s.b.INITIALIZED)) {
                ProgressBar progressBar = a.this.v5().f;
                Intrinsics.i(progressBar, "progressBar");
                progressBar.setVisibility(8);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
        @Override // ry0.C3276k
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Long lW;
            if (view == null || url == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            final Uri uri = Uri.parse(url);
            String scheme = uri.getScheme();
            if (scheme == null || scheme.hashCode() != 96801 || !scheme.equals("app")) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            String host = uri.getHost();
            if (host != null && host.hashCode() == 3172656 && host.equals("gift")) {
                List<String> pathSegments = uri.getPathSegments();
                Intrinsics.i(pathSegments, "getPathSegments(...)");
                String str = (String) CollectionsKt.getOrNull(pathSegments, 0);
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1177318867:
                            if (str.equals("account")) {
                                List<String> pathSegments2 = uri.getPathSegments();
                                Intrinsics.i(pathSegments2, "getPathSegments(...)");
                                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments2, 1), "setting")) {
                                    a.this.w5().M6();
                                    return true;
                                }
                            }
                            break;
                        case -483613752:
                            if (str.equals("memberPicker")) {
                                String queryParameter = uri.getQueryParameter("schemeId");
                                String queryParameter2 = uri.getQueryParameter("chatId");
                                if (queryParameter2 != null && (lW = r.w(queryParameter2)) != null) {
                                    a aVar = a.this;
                                    long jLongValue = lW.longValue();
                                    if (queryParameter != null) {
                                        K.X1.a(jLongValue, aVar.x5(), "gift_miniwebview", queryParameter).show(aVar.w5().getSupportFragmentManager(), "LinkifyFriendPickerFragment");
                                    }
                                }
                                a.this.q4(Boolean.FALSE);
                                a.this.c4().u2(true);
                                return true;
                            }
                            break;
                        case 3351639:
                            if (str.equals("mini")) {
                                y(uri);
                            }
                            break;
                        case 3417674:
                            if (str.equals("open")) {
                                String queryParameter3 = uri.getQueryParameter("url");
                                String queryParameter4 = uri.getQueryParameter("title");
                                if (queryParameter3 != null && queryParameter3.length() != 0 && N20.c.g(queryParameter3, new String[]{".kakao.com"})) {
                                    a.this.w5().I6().b(CommerceGiftSubMiniWebViewActivity.INSTANCE.a(a.this.w5(), queryParameter3, queryParameter4));
                                }
                                return true;
                            }
                            break;
                        case 110066619:
                            if (str.equals("fullscreen")) {
                                CustomWebView customWebViewT3 = a.this.T3();
                                final a aVar2 = a.this;
                                customWebViewT3.evaluateJavascript("webview.commerce.data", new ValueCallback() { // from class: sp.y
                                    @Override // android.webkit.ValueCallback
                                    public final void onReceiveValue(Object obj) {
                                        a.o.z(this.a, aVar2, uri, (String) obj);
                                    }
                                });
                                return true;
                            }
                            break;
                        case 1223880958:
                            if (str.equals("webdata")) {
                                List<String> pathSegments3 = uri.getPathSegments();
                                Intrinsics.i(pathSegments3, "getPathSegments(...)");
                                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments3, 1), "initialized")) {
                                    a.this.invokeInit = true;
                                    a.this.c4().m2();
                                    return true;
                                }
                            }
                            break;
                        case 1743324417:
                            if (str.equals("purchase")) {
                                List<String> pathSegments4 = uri.getPathSegments();
                                Intrinsics.i(pathSegments4, "getPathSegments(...)");
                                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments4, 1), "complete")) {
                                    a.this.c6();
                                    return true;
                                }
                            }
                            break;
                    }
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }

        public final void y(Uri uri) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments, 1), "toggleButton")) {
                a.this.e6(uri.getQueryParameter("ad"), uri.getQueryParameter("home"));
            }
        }
    }

    public static final void D5(a aVar, View view) {
        aVar.V5();
    }

    public static final void E5(a aVar, View view) {
        aVar.U5();
    }

    public static final Unit G5(a aVar, C2381s9 c2381s9, TriggerButtonView triggerButtonView, int i2) {
        Intrinsics.j(triggerButtonView, "triggerButton");
        c.b bVar = c.b.EXTRA_MINI_GIFT;
        c.c cVar = c.c.CLICK;
        c.a aVar2 = new c.a();
        aVar2.b("client");
        aVar2.a("linkify");
        aVar2.c("button");
        aVar2.d("button_trigger");
        aVar2.e(String.valueOf(i2 + 1));
        Unit unit = Unit.a;
        AbstractC3268f.m4(aVar, bVar, "트리거 버튼 클릭", cVar, aVar2, null, 16, null);
        aVar.Z5();
        ConstraintLayout root = c2381s9.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        s50.h.e(root);
        String stringExtra = aVar.requireActivity().getIntent().getStringExtra("linkify_chat_id");
        Long lValueOf = stringExtra != null ? Long.valueOf(Long.parseLong(stringExtra)) : null;
        String strX5 = aVar.x5();
        if (lValueOf != null && strX5 != null) {
            long jLongValue = lValueOf.longValue();
            B viewLifecycleOwner = aVar.getViewLifecycleOwner();
            Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (ry0.O) null, new d(jLongValue, strX5, triggerButtonView, null), 3, (Object) null);
        }
        return Unit.a;
    }

    public static final void H5(final C2381s9 c2381s9) {
        c2381s9.b.post(new Runnable() { // from class: sp.f
            @Override // java.lang.Runnable
            public final void run() {
                a.I5(c2381s9);
            }
        });
    }

    public static final void I5(C2381s9 c2381s9) {
        boolean z = true;
        if (!c2381s9.b.canScrollHorizontally(1) && !c2381s9.b.canScrollHorizontally(-1)) {
            z = false;
        }
        c2381s9.b.setHorizontalScrollBarEnabled(z);
    }

    public static final Unit K5(a aVar, C2346q9 c2346q9, View view) {
        Intrinsics.j(view, "it");
        c.b bVar = c.b.EXTRA_MINI_GIFT;
        c.c cVar = c.c.CLICK;
        c.a aVar2 = new c.a();
        aVar2.b("client");
        aVar2.a("linkify");
        aVar2.c("button");
        aVar2.d("button_trigger");
        aVar2.e("1");
        Unit unit = Unit.a;
        AbstractC3268f.m4(aVar, bVar, "트리거 버튼 클릭", cVar, aVar2, null, 16, null);
        aVar.Z5();
        ConstraintLayout constraintLayout = c2346q9.d;
        Intrinsics.i(constraintLayout, "root");
        s50.h.e(constraintLayout);
        String stringExtra = aVar.requireActivity().getIntent().getStringExtra("linkify_chat_id");
        Long lValueOf = stringExtra != null ? Long.valueOf(Long.parseLong(stringExtra)) : null;
        String strX5 = aVar.x5();
        if (lValueOf != null && strX5 != null) {
            long jLongValue = lValueOf.longValue();
            B viewLifecycleOwner = aVar.getViewLifecycleOwner();
            Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (ry0.O) null, new e(jLongValue, strX5, null), 3, (Object) null);
        }
        return Unit.a;
    }

    public static final void M5(LottieAnimationView lottieAnimationView, Throwable th) {
        lottieAnimationView.setAnimation(2131951629);
    }

    public static final void O5(a aVar, View view) {
        aVar.w5().z5();
    }

    public static final void P5(a aVar, View view) {
        if (aVar.T3().canGoBack()) {
            aVar.T3().goBack();
        } else {
            aVar.w5().z5();
        }
    }

    public static final String S5(a aVar) {
        Bundle arguments = aVar.getArguments();
        if (arguments != null) {
            return arguments.getString("linkify_id");
        }
        return null;
    }

    public static final ViewGroup T5(a aVar) {
        return (ViewGroup) aVar.v5().getRoot().findViewById(2131365417);
    }

    public static final void W5(a aVar, DialogInterface dialogInterface) {
        a aVar2;
        if (Intrinsics.e(aVar.getExtraMiniMode(), Boolean.TRUE)) {
            aVar2 = aVar;
            AbstractC3268f.m4(aVar2, c.b.EXTRA_MINI_GIFT, "선물하기 초미니 노출", c.c.VIEW_IMP, null, null, 24, null);
        } else {
            aVar2 = aVar;
        }
        aVar2.P3().x0(4);
        aVar2.s4(4);
        aVar2.P3().s0(aVar2.L3(aVar2.requireActivity().getResources().getConfiguration().orientation, true));
        aVar2.b6(false);
    }

    public static final void X5(a aVar, DialogInterface dialogInterface) {
        aVar.P3().x0(3);
        aVar.s4(3);
    }

    public static final L0 Y5(View view, L0 l0) {
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "windowInsets");
        return l0;
    }

    public static final void f6(a aVar, String str, String str2) {
        aVar.Q5();
        aVar.g6(str);
        aVar.d6(str2);
    }

    public static final n h6(a aVar) {
        return new n(aVar.O3(), aVar.w5(), aVar.v5().f, aVar.v5().g);
    }

    public static final o i6(final a aVar) {
        return aVar.new o(aVar.w5(), aVar.V3(), aVar.a4(), new Function1() { // from class: sp.j
            public final Object invoke(Object obj) {
                return a.j6(this.C, (C3276k.a) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j6(final a aVar, C3276k.a aVar2) throws NoWhenBranchMatchedException {
        Intrinsics.j(aVar2, "event");
        if (Intrinsics.e(aVar2, C3276k.a.C0498a.a)) {
            aVar.dismiss();
        } else if (aVar2 instanceof C3276k.a.Refresh) {
            CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivityW5 = aVar.w5();
            Intent intent = aVar.requireActivity().getIntent();
            Intrinsics.i(intent, "getIntent(...)");
            commerceGiftMiniWebViewActivityW5.o6(intent);
        } else if (aVar2 instanceof C3276k.a.UpdateBottomSheetHeight) {
            aVar.c4().x2(((C3276k.a.UpdateBottomSheetHeight) aVar2).getHeight());
        } else if (aVar2 instanceof C3276k.a.UpdateRegExpression) {
            aVar.c4().v2(((C3276k.a.UpdateRegExpression) aVar2).getEncodedParams());
        } else if (aVar2 instanceof C3276k.a.UpdateBottomSheetHeightIfNeeded) {
            aVar.c4().A2(((C3276k.a.UpdateBottomSheetHeightIfNeeded) aVar2).getUrl());
        } else {
            if (!Intrinsics.e(aVar2, C3276k.a.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            ViewGroup viewGroupA4 = aVar.a4();
            if (viewGroupA4 != null) {
                viewGroupA4.post(new Runnable() { // from class: sp.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.k6(this.C);
                    }
                });
            }
        }
        return Unit.a;
    }

    public static final void k6(a aVar) {
        AbstractC3268f.v4(aVar, 100L, 0.0f, 2, null);
    }

    public static /* synthetic */ void l5(a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        aVar.k5(z);
    }

    public static final ViewGroup u5(a aVar) {
        return (ViewGroup) aVar.v5().getRoot().findViewById(2131363507);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String x5() {
        return (String) this.linkifyId.getValue();
    }

    public C3042e A5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    public C3276k B5() {
        return (C3276k) this.webViewClient.getValue();
    }

    public final void C5() {
        this.floatingLayoutBinding = C2506z8.c(getLayoutInflater());
        C2488y8 c2488y8C = C2488y8.c(getLayoutInflater());
        c2488y8C.b.setOnClickListener(new View.OnClickListener() { // from class: sp.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.D5(this.C, view);
            }
        });
        this.floatingBtnBinding = c2488y8C;
        C2470x8 c2470x8C = C2470x8.c(getLayoutInflater());
        c2470x8C.b.setOnClickListener(new View.OnClickListener() { // from class: sp.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.E5(this.C, view);
            }
        });
        this.floatingBannerBinding = c2470x8C;
    }

    public final void F5(GiftDirectBannerView giftDirectBanner) {
        String strA;
        this.linkifyMultiEffectLayoutBinding = C2381s9.c(getLayoutInflater());
        c.b bVar = c.b.EXTRA_MINI_GIFT;
        c.c cVar = c.c.VIEW_IMP;
        ViewImpContent viewImpContentBuild = new ViewImpContent.Builder().impProvider("client").impId("linkify").layer1("button").type("button_trigger").build();
        ContentList contentList = new ContentList();
        contentList.addContent(viewImpContentBuild);
        AbstractC3268f.m4(this, bVar, "트리거 버튼 노출", cVar, null, contentList, 8, null);
        final C2381s9 c2381s9 = this.linkifyMultiEffectLayoutBinding;
        if (c2381s9 != null) {
            TextView textView = c2381s9.d;
            MultilingualText multilingualTextF = giftDirectBanner.f();
            if (multilingualTextF == null || (strA = multilingualTextF.a()) == null) {
                strA = "채팅방에 효과를 보내보세요";
            }
            textView.setText(strA);
            RecyclerView recyclerView = c2381s9.b;
            recyclerView.setClipToPadding(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(new c(recyclerView, this));
            Configuration configuration = requireContext().getResources().getConfiguration();
            Intrinsics.i(configuration, "getConfiguration(...)");
            j5(configuration);
            E e2 = new E();
            e2.A(new Function2() { // from class: sp.w
                public final Object invoke(Object obj, Object obj2) {
                    return a.G5(this.C, c2381s9, (TriggerButtonView) obj, ((Integer) obj2).intValue());
                }
            });
            c2381s9.b.setAdapter(e2);
            List listE = giftDirectBanner.e();
            if (listE != null) {
                e2.submitList(listE, new Runnable() { // from class: sp.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.H5(c2381s9);
                    }
                });
            }
            CoordinatorLayout coordinatorLayoutU3 = U3();
            if (coordinatorLayoutU3 != null) {
                View root = c2381s9.getRoot();
                CoordinatorLayout.f fVar = new CoordinatorLayout.f(-1, -2);
                fVar.c = 80;
                ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = P3().U();
                Unit unit = Unit.a;
                coordinatorLayoutU3.addView(root, fVar);
            }
        }
    }

    public final void J5(GiftDirectBannerView giftDirectBanner) {
        TriggerButtonView triggerButtonView;
        String strB;
        this.linkifyTriggerButtonBinding = C2346q9.c(getLayoutInflater());
        c.b bVar = c.b.EXTRA_MINI_GIFT;
        c.c cVar = c.c.VIEW_IMP;
        ViewImpContent viewImpContentBuild = new ViewImpContent.Builder().impProvider("client").impId("linkify").layer1("button").type("button_trigger").build();
        ContentList contentList = new ContentList();
        contentList.addContent(viewImpContentBuild);
        AbstractC3268f.m4(this, bVar, "트리거 버튼 노출", cVar, null, contentList, 8, null);
        final C2346q9 c2346q9 = this.linkifyTriggerButtonBinding;
        if (c2346q9 != null) {
            TextView textView = c2346q9.f;
            MultilingualText multilingualTextF = giftDirectBanner.f();
            textView.setText(multilingualTextF != null ? multilingualTextF.a() : null);
            List listE = giftDirectBanner.e();
            if (listE != null && (triggerButtonView = (TriggerButtonView) CollectionsKt.firstOrNull(listE)) != null && (strB = triggerButtonView.b()) != null) {
                hC.a aVar = hC.a.a;
                ImageView imageView = c2346q9.b;
                Intrinsics.i(imageView, "icon");
                hC.a.i(aVar, imageView, strB, (Integer) null, 2131231777, (String) null, (Size) null, -1, false, (Function1) null, (Function0) null, (Function1) null, 1972, (Object) null);
            }
            ConstraintLayout constraintLayout = c2346q9.d;
            Intrinsics.i(constraintLayout, "root");
            s50.h.h(constraintLayout, (View) null, 16, 16, 16, 16, 1, (Object) null);
            ConstraintLayout constraintLayout2 = c2346q9.d;
            Intrinsics.i(constraintLayout2, "root");
            s50.h.m(constraintLayout2, 0L, new Function1() { // from class: sp.d
                public final Object invoke(Object obj) {
                    return a.K5(this.C, c2346q9, (View) obj);
                }
            }, 1, (Object) null);
            CoordinatorLayout coordinatorLayoutU3 = U3();
            if (coordinatorLayoutU3 != null) {
                View view = c2346q9.d;
                CoordinatorLayout.f fVar = new CoordinatorLayout.f(-2, -2);
                fVar.c = 8388693;
                ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = P3().U();
                Unit unit = Unit.a;
                coordinatorLayoutU3.addView(view, fVar);
            }
        }
    }

    public final void L5() {
        A8 a8C = A8.c(getLayoutInflater());
        final LottieAnimationView lottieAnimationView = a8C.b;
        lottieAnimationView.setCacheComposition(false);
        lottieAnimationView.setFailureListener(new H() { // from class: sp.i
            public final void onResult(Object obj) {
                a.M5(lottieAnimationView, (Throwable) obj);
            }
        });
        lottieAnimationView.q(new f());
        this.lottieResultBinding = a8C;
        q5();
    }

    public final void N5() {
        v5().e.c.setOnClickListener(new View.OnClickListener() { // from class: sp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.O5(this.C, view);
            }
        });
        v5().e.b.setOnClickListener(new View.OnClickListener() { // from class: sp.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.P5(this.C, view);
            }
        });
    }

    public final void Q5() {
        if (R5()) {
            return;
        }
        C5();
        o5();
    }

    public final boolean R5() {
        ConstraintLayout root;
        C2506z8 c2506z8 = this.floatingLayoutBinding;
        return (c2506z8 == null || (root = c2506z8.getRoot()) == null || !root.isAttachedToWindow()) ? false : true;
    }

    @Override // ry0.AbstractC3268f
    public BaseCommerceWebView T3() {
        BaseCommerceWebView baseCommerceWebView = v5().g;
        Intrinsics.i(baseCommerceWebView, "webview");
        return baseCommerceWebView;
    }

    public final void U5() {
        AdItem ad;
        MiniWebBannerItem miniWebBannerItem = c4().getMiniWebBannerItem();
        if (miniWebBannerItem == null || (ad = miniWebBannerItem.getAd()) == null) {
            return;
        }
        T3().loadUrl(y5(ad));
        C0636r.INSTANCE.c(C0636r.b.Event, ad.getAdContentId());
    }

    @Override // ry0.AbstractC3268f
    public ViewGroup V3() {
        return (ViewGroup) this.errorRefreshView.getValue();
    }

    public final void V5() {
        Object objB;
        Object value;
        try {
            Result.Companion companion = Result.D;
            value = c4().g2().getValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (value == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        EnumC1925a.A006.action(27).f(v.f(TuplesKt.a("t", Bi.i.j(Bi.i.a, e1.a.b(((Number) CollectionsKt.first(((CommerceData) value).e())).longValue()), false, (Integer) null, 6, (Object) null)))).h();
        objB = Result.b(Unit.a);
        Result.e(objB);
        IntentUtils.i.a aVar = IntentUtils.i.a;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        Object value2 = c4().g2().getValue();
        if (value2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int inputChannelId = ((CommerceData) value2).getInputChannelId();
        CommerceData commerceData = (CommerceData) c4().g2().getValue();
        ArrayList<Long> arrayListE = commerceData != null ? commerceData.e() : null;
        CommerceData commerceData2 = (CommerceData) c4().g2().getValue();
        startActivity(aVar.b(contextRequireContext, inputChannelId, (String) null, arrayListE, commerceData2 != null ? commerceData2.getIntickerId() : null));
        dismiss();
    }

    public final void Z5() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        window.clearFlags(2);
    }

    @Override // ry0.AbstractC3268f
    public ViewGroup a4() {
        return (ViewGroup) this.nativeHeaderView.getValue();
    }

    public final void a6(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.bottomMargin = i3;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void b6(boolean skipInitialization) {
        ConstraintLayout root;
        ConstraintLayout constraintLayout;
        Banners bannersB;
        if (getLastState() == 3) {
            return;
        }
        KeywordView keywordView = (KeywordView) n1.r().v().get(x5());
        GiftDirectBannerView giftDirectBannerViewB = (keywordView == null || (bannersB = keywordView.b()) == null) ? null : bannersB.b();
        List listE = giftDirectBannerViewB != null ? giftDirectBannerViewB.e() : null;
        if (listE != null) {
            if (listE.size() == 1) {
                if (!skipInitialization) {
                    J5(giftDirectBannerViewB);
                    return;
                }
                C2346q9 c2346q9 = this.linkifyTriggerButtonBinding;
                if (c2346q9 == null || (constraintLayout = c2346q9.d) == null) {
                    return;
                }
                s50.h.o(constraintLayout);
                return;
            }
            if (listE.size() > 1) {
                if (!skipInitialization) {
                    F5(giftDirectBannerViewB);
                    return;
                }
                C2381s9 c2381s9 = this.linkifyMultiEffectLayoutBinding;
                if (c2381s9 == null || (root = c2381s9.getRoot()) == null) {
                    return;
                }
                s50.h.o(root);
            }
        }
    }

    public final void c6() {
        if (isAdded()) {
            c4().w2(0);
            B viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (ry0.O) null, new m(null), 3, (Object) null);
        }
    }

    public final void d6(String adButtonParam) {
        boolean zIsAttachedToWindow;
        RoundConstraintLayout root;
        MiniWebBannerItem miniWebBannerItem;
        if (adButtonParam != null) {
            zIsAttachedToWindow = Intrinsics.e(adButtonParam, "true");
        } else {
            C2470x8 c2470x8 = this.floatingBannerBinding;
            zIsAttachedToWindow = (c2470x8 == null || (root = c2470x8.getRoot()) == null) ? false : root.isAttachedToWindow();
        }
        r5();
        if (!zIsAttachedToWindow || (miniWebBannerItem = c4().getMiniWebBannerItem()) == null) {
            return;
        }
        m5(miniWebBannerItem);
    }

    public final void e6(final String adButtonParam, final String homeButtonParam) {
        if (!(adButtonParam == null && homeButtonParam == null) && isAdded()) {
            v5().getRoot().post(new Runnable() { // from class: sp.l
                @Override // java.lang.Runnable
                public final void run() {
                    a.f6(this.C, homeButtonParam, adButtonParam);
                }
            });
        }
    }

    public final void g6(String homeButtonParam) {
        boolean zIsAttachedToWindow;
        ImageView root;
        if (homeButtonParam != null) {
            zIsAttachedToWindow = Intrinsics.e(homeButtonParam, "true");
        } else {
            C2488y8 c2488y8 = this.floatingBtnBinding;
            zIsAttachedToWindow = (c2488y8 == null || (root = c2488y8.getRoot()) == null) ? false : root.isAttachedToWindow();
        }
        s5();
        if (zIsAttachedToWindow) {
            n5();
        }
    }

    public final void j5(Configuration configuration) {
        RecyclerView recyclerView;
        Pair pair = configuration.orientation == 2 ? new Pair(Float.valueOf(16 * Resources.getSystem().getDisplayMetrics().density), Float.valueOf(24 * Resources.getSystem().getDisplayMetrics().density)) : new Pair(Float.valueOf(24 * Resources.getSystem().getDisplayMetrics().density), Float.valueOf(32 * Resources.getSystem().getDisplayMetrics().density));
        float fFloatValue = ((Number) pair.c()).floatValue();
        float fFloatValue2 = ((Number) pair.d()).floatValue();
        C2381s9 c2381s9 = this.linkifyMultiEffectLayoutBinding;
        if (c2381s9 == null || (recyclerView = c2381s9.b) == null) {
            return;
        }
        a6(recyclerView, wx0.b.e(fFloatValue), wx0.b.e(fFloatValue2));
    }

    @Override // ry0.AbstractC3268f
    public void k4() {
        ConstraintLayout root;
        ConstraintLayout constraintLayout;
        C2346q9 c2346q9 = this.linkifyTriggerButtonBinding;
        if (c2346q9 != null && (constraintLayout = c2346q9.d) != null) {
            s50.h.e(constraintLayout);
        }
        C2381s9 c2381s9 = this.linkifyMultiEffectLayoutBinding;
        if (c2381s9 != null && (root = c2381s9.getRoot()) != null) {
            s50.h.e(root);
        }
        l5(this, false, 1, null);
    }

    public final void k5(boolean resetLinkifyButton) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.5f;
        window.setAttributes(attributes);
        window.addFlags(2);
        if (resetLinkifyButton) {
            b6(true);
        }
    }

    public final void m5(MiniWebBannerItem miniWebBannerItem) {
        View root;
        C2488y8 c2488y8;
        ImageView root2;
        TextView textView;
        TextView textView2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        C2470x8 c2470x8 = this.floatingBannerBinding;
        if (c2470x8 == null || (root = c2470x8.getRoot()) == null || (c2488y8 = this.floatingBtnBinding) == null || (root2 = c2488y8.getRoot()) == null) {
            return;
        }
        int id = root2.getId();
        if (!isAdded() || root.isAttachedToWindow()) {
            return;
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        C2506z8 c2506z8 = this.floatingLayoutBinding;
        dVar.p(c2506z8 != null ? c2506z8.b : null);
        C2506z8 c2506z82 = this.floatingLayoutBinding;
        if (((c2506z82 == null || (constraintLayout2 = c2506z82.b) == null) ? null : (ImageView) constraintLayout2.findViewById(2131362531)) == null) {
            dVar.s(root.getId(), 7, 0, 7);
        } else {
            dVar.s(root.getId(), 7, id, 6);
        }
        dVar.s(root.getId(), 3, 0, 3);
        dVar.w(root.getId(), -2);
        dVar.v(root.getId(), -2);
        C2506z8 c2506z83 = this.floatingLayoutBinding;
        if (c2506z83 != null && (constraintLayout = c2506z83.b) != null) {
            constraintLayout.addView(root);
        }
        C2506z8 c2506z84 = this.floatingLayoutBinding;
        dVar.i(c2506z84 != null ? c2506z84.b : null);
        s50.h.k(root, (Integer) null, Integer.valueOf(wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 6.0f)), Integer.valueOf(wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 6.0f)), (Integer) null, 9, (Object) null);
        yK.e eVarF = yK.c.a.f();
        String imageUrl = miniWebBannerItem.getAd().getImageUrl();
        C2470x8 c2470x82 = this.floatingBannerBinding;
        yK.e.u(eVarF, imageUrl, c2470x82 != null ? c2470x82.c : null, (yK.d) null, 4, (Object) null);
        C2470x8 c2470x83 = this.floatingBannerBinding;
        if (c2470x83 != null && (textView2 = c2470x83.e) != null) {
            textView2.setText(miniWebBannerItem.getAd().getText());
        }
        C2470x8 c2470x84 = this.floatingBannerBinding;
        if (c2470x84 != null && (textView = c2470x84.d) != null) {
            textView.setText("#" + miniWebBannerItem.getAd().getTag());
        }
        C0636r.INSTANCE.c(C0636r.b.ViewImp, miniWebBannerItem.getAd().getAdContentId());
    }

    public final void n5() {
        ImageView root;
        ConstraintLayout constraintLayout;
        C2488y8 c2488y8 = this.floatingBtnBinding;
        if (c2488y8 == null || (root = c2488y8.getRoot()) == null || !isAdded() || root.isAttachedToWindow()) {
            return;
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        C2506z8 c2506z8 = this.floatingLayoutBinding;
        dVar.p(c2506z8 != null ? c2506z8.b : null);
        dVar.s(root.getId(), 7, 0, 7);
        dVar.s(root.getId(), 3, 0, 3);
        dVar.w(root.getId(), -2);
        dVar.v(root.getId(), -2);
        C2506z8 c2506z82 = this.floatingLayoutBinding;
        if (c2506z82 != null && (constraintLayout = c2506z82.b) != null) {
            constraintLayout.addView(root);
        }
        C2506z8 c2506z83 = this.floatingLayoutBinding;
        dVar.i(c2506z83 != null ? c2506z83.b : null);
        s50.h.k(root, (Integer) null, Integer.valueOf(wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 6.0f)), Integer.valueOf(wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 6.0f)), (Integer) null, 9, (Object) null);
    }

    public final void o5() {
        ConstraintLayout root;
        CoordinatorLayout coordinatorLayoutU3;
        C2506z8 c2506z8 = this.floatingLayoutBinding;
        if (c2506z8 == null || (root = c2506z8.getRoot()) == null || !isAdded() || root.isAttachedToWindow() || (coordinatorLayoutU3 = U3()) == null) {
            return;
        }
        coordinatorLayoutU3.addView(root, new ViewGroup.LayoutParams(-1, -2));
    }

    public void onAttach(Context context) {
        Intrinsics.j(context, "context");
        super/*androidx.fragment.app.l*/.onAttach(context);
        Tp.a.i(this);
    }

    @Override // ry0.AbstractC3268f
    public void onConfigurationChanged(Configuration newConfig) {
        RecyclerView recyclerView;
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        j5(newConfig);
        C2381s9 c2381s9 = this.linkifyMultiEffectLayoutBinding;
        if (c2381s9 == null || (recyclerView = c2381s9.b) == null) {
            return;
        }
        S.a(recyclerView, new g(recyclerView, this));
    }

    @Override // ry0.AbstractC3268f
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        String stringExtra = requireActivity().getIntent().getStringExtra("linkify_chat_id");
        Long lValueOf = stringExtra != null ? Long.valueOf(Long.parseLong(stringExtra)) : null;
        String strX5 = x5();
        if (lValueOf != null && strX5 != null) {
            if (d4() && Intrinsics.e(getExtraMiniMode(), Boolean.TRUE)) {
                dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: sp.u
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        a.W5(this.C, dialogInterface);
                    }
                });
                return dialogOnCreateDialog;
            }
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: sp.v
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    a.X5(this.C, dialogInterface);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        View viewInflate = inflater.inflate(2131559470, container, false);
        t4(viewInflate.getRootView());
        r4(viewInflate.findViewById(2131364102));
        View viewB4 = b4();
        Intrinsics.h(viewB4, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) viewB4;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        Tp.a.a.b(new C1938i(126, Boolean.FALSE));
    }

    public void onDetach() {
        super/*androidx.fragment.app.l*/.onDetach();
        Tp.a.k(this);
    }

    @Override // ry0.AbstractC3268f
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.j(dialog, "dialog");
        super.onDismiss(dialog);
        w5().z5();
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1938i event) {
        Intrinsics.j(event, "event");
        if (event.getType() == 127) {
            k5(true);
        }
    }

    @Override // ry0.AbstractC3268f
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Tp.a aVar = Tp.a.a;
        Boolean bool = Boolean.TRUE;
        aVar.b(new C1938i(126, bool));
        String stringExtra = requireActivity().getIntent().getStringExtra("linkify_chat_id");
        Long lValueOf = stringExtra != null ? Long.valueOf(Long.parseLong(stringExtra)) : null;
        String strX5 = x5();
        if (lValueOf != null && strX5 != null) {
            if (d4() && Intrinsics.e(getExtraMiniMode(), bool)) {
                P3().x0(4);
                s4(4);
            } else {
                P3().x0(3);
                s4(3);
            }
        }
        C3220z c3220zC4 = c4();
        Bundle arguments = getArguments();
        c3220zC4.x2(arguments != null ? arguments.getString("INIT_HEIGHT") : null);
        CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivityW5 = w5();
        commerceGiftMiniWebViewActivityW5.Y5("GIFT-MINI-MAIN");
        commerceGiftMiniWebViewActivityW5.P5(commerceGiftMiniWebViewActivityW5.D5());
        Intent intent = requireActivity().getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        commerceGiftMiniWebViewActivityW5.o6(intent);
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (ry0.O) null, new j(null), 3, (Object) null);
        B viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner2), (CoroutineContext) null, (ry0.O) null, new k(null), 3, (Object) null);
        L5();
        N5();
        Object parent = v5().getRoot().getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            i0.H0(view2, new O() { // from class: sp.o
                public final L0 a(View view3, L0 l0) {
                    return a.Y5(view3, l0);
                }
            });
        }
        FrameLayout root = v5().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        if (root.isAttachedToWindow()) {
            i0.H0(root.getRootView(), new l());
        } else {
            root.addOnAttachStateChangeListener(new i(root, this));
        }
    }

    public final void p5() {
        A8 a8;
        ConstraintLayout root;
        CoordinatorLayout coordinatorLayoutU3;
        if (!isAdded() || (a8 = this.lottieResultBinding) == null || (root = a8.getRoot()) == null || (coordinatorLayoutU3 = U3()) == null) {
            return;
        }
        coordinatorLayoutU3.addView(root, new ViewGroup.LayoutParams(-1, -2));
    }

    public final void q5() {
        LottieAnimationView lottieAnimationView;
        A8 a8 = this.lottieResultBinding;
        if (a8 == null || (lottieAnimationView = a8.b) == null) {
            return;
        }
        lottieAnimationView.setAnimationFromUrl(C0710j.g1);
    }

    public final void r5() {
        C2470x8 c2470x8;
        View root;
        C2506z8 c2506z8;
        ConstraintLayout constraintLayout;
        if (!isAdded() || (c2470x8 = this.floatingBannerBinding) == null || (root = c2470x8.getRoot()) == null || (c2506z8 = this.floatingLayoutBinding) == null || (constraintLayout = c2506z8.b) == null) {
            return;
        }
        constraintLayout.removeView(root);
    }

    public final void s5() {
        C2488y8 c2488y8;
        ImageView root;
        C2506z8 c2506z8;
        ConstraintLayout constraintLayout;
        if (!isAdded() || (c2488y8 = this.floatingBtnBinding) == null || (root = c2488y8.getRoot()) == null || (c2506z8 = this.floatingLayoutBinding) == null || (constraintLayout = c2506z8.b) == null) {
            return;
        }
        constraintLayout.removeView(root);
    }

    public final void t5() {
        C2506z8 c2506z8;
        ConstraintLayout root;
        CoordinatorLayout coordinatorLayoutU3;
        if (!isAdded() || (c2506z8 = this.floatingLayoutBinding) == null || (root = c2506z8.getRoot()) == null || (coordinatorLayoutU3 = U3()) == null) {
            return;
        }
        coordinatorLayoutU3.removeView(root);
    }

    public final C2180h4 v5() {
        Object value = this.binding.getValue(this, C1[0]);
        Intrinsics.i(value, "getValue(...)");
        return (C2180h4) value;
    }

    @Override // ry0.AbstractC3268f
    public void w4(int bottomMargin) {
        H5.a aVar = this.linkifyTriggerButtonBinding;
        if (aVar == null && (aVar = this.linkifyMultiEffectLayoutBinding) == null) {
            return;
        }
        CoordinatorLayout.f layoutParams = aVar.getRoot().getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
        if (fVar == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomMargin;
        aVar.getRoot().setLayoutParams(fVar);
    }

    public final CommerceGiftMiniWebViewActivity w5() {
        CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivityRequireActivity = requireActivity();
        Intrinsics.h(commerceGiftMiniWebViewActivityRequireActivity, "null cannot be cast to non-null type com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewActivity");
        return commerceGiftMiniWebViewActivityRequireActivity;
    }

    @Override // ry0.AbstractC3268f
    public void x4(int topMargin) {
        ProgressBar progressBar = v5().f;
        Intrinsics.i(progressBar, "progressBar");
        bU.K.d(progressBar, topMargin / Resources.getSystem().getDisplayMetrics().density);
    }

    public final String y5(AdItem adItem) {
        return V1 + "?query=" + adItem.getSearchKeyword() + "&ad=trending_img_ad&contents_id=" + adItem.getAdContentId() + "&input_channel_id=" + CommerceGiftActivity.INSTANCE.a();
    }

    public final int z5(int itemCount, int itemWidth) {
        int width = v5().getRoot().getWidth();
        int iE = (itemWidth * itemCount) + ((itemCount - 1) * wx0.b.e(6 * Resources.getSystem().getDisplayMetrics().density) * 2);
        if (width > iE) {
            return (width - iE) / 2;
        }
        return 0;
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/kakao/talk/commerce/ui/gift/mini/a$i", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View C;
        public final /* synthetic */ a D;

        public i(View view, a aVar) {
            this.C = view;
            this.D = aVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.C.removeOnAttachStateChangeListener(this);
            i0.H0(view.getRootView(), this.D.new l());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}

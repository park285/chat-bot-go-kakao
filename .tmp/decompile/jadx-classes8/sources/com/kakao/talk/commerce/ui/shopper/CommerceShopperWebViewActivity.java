package com.kakao.talk.commerce.ui.shopper;

import HU.f;
import N20.c;
import S2.L0;
import S2.Z0;
import S2.h;
import Sz0.t;
import Tp.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.s;
import cM.o;
import com.kakao.talk.activity.g;
import com.kakao.talk.activity.i;
import com.kakao.talk.application.App;
import com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CommonWebViewClient;
import eA.L;
import iy0.s;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.ThreadMode;
import ry0.C0623f;
import ry0.C0710j;
import ry0.M;
import ry0.O;
import ry0.f1;
import tA0.l;

/* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0017¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0019\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u0014J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005R\u001a\u00108\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R#\u0010?\u001a\n :*\u0004\u0018\u000109098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R#\u0010D\u001a\n :*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR#\u0010H\u001a\n :*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010<\u001a\u0004\bF\u0010GR#\u0010K\u001a\n :*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\bJ\u0010CR#\u0010P\u001a\n :*\u0004\u0018\u00010L0L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010<\u001a\u0004\bN\u0010OR\u001b\u0010S\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010<\u001a\u0004\bR\u0010GR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010<\u001a\u0004\bV\u0010WR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u0004\u0018\u00010_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010YR\u0014\u0010g\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebViewActivity;", "Lcom/kakao/talk/activity/g;", "Lcom/kakao/talk/activity/i;", "LTp/a$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "LeA/L;", "event", "onEvent", "(LeA/L;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "Q5", "", "url", "B5", "(Ljava/lang/String;)V", "value", "A5", "L5", "W5", "O5", "S5", "Landroid/net/Uri;", "uri", "", "V5", "(Landroid/net/Uri;)Z", "U5", "Lcom/kakao/talk/activity/i$a;", "R", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView;", "kotlin.jvm.PlatformType", "S", "Lkotlin/Lazy;", "F5", "()Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView;", "errorRefreshView", "Landroid/widget/ImageView;", "T", "E5", "()Landroid/widget/ImageView;", "closeImageView", "U", "I5", "()Landroid/view/View;", "nativeHeader", "V", "G5", "headerCloseImageView", "Landroid/widget/TextView;", "W", "H5", "()Landroid/widget/TextView;", "headerTitleTv", "X", "J5", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "Y", "K5", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "Z", "Ljava/lang/String;", "Landroid/media/AudioManager;", "V0", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager$OnModeChangedListener;", "i1", "Landroid/media/AudioManager$OnModeChangedListener;", "onModeChangedListener", "x1", "isOnModeChangedListenerRegistered", "a5", "()I", "layoutRes", "d5", "()Z", "isUseBaseLayout", "y1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceShopperWebViewActivity extends g implements i, a.b {

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public AudioManager audioManager;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final AudioManager.OnModeChangedListener onModeChangedListener;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public boolean isOnModeChangedListenerRegistered;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int A1 = 8;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Lazy errorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.A
        public final Object invoke() {
            return CommerceShopperWebViewActivity.D5(this.C);
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy closeImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.B
        public final Object invoke() {
            return CommerceShopperWebViewActivity.C5(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy nativeHeader = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.C
        public final Object invoke() {
            return CommerceShopperWebViewActivity.X5(this.C);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Lazy headerCloseImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.D
        public final Object invoke() {
            return CommerceShopperWebViewActivity.M5(this.C);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy headerTitleTv = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.E
        public final Object invoke() {
            return CommerceShopperWebViewActivity.N5(this.C);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.F
        public final Object invoke() {
            return CommerceShopperWebViewActivity.Z5(this.C);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.G
        public final Object invoke() {
            return CommerceShopperWebViewActivity.a6(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/net/Uri;", "uri", "", "b", "(Landroid/net/Uri;)Z", "URL", "Ljava/lang/String;", "", "REQUEST_ACCOUNT_SETTING", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context, String url) {
            Intrinsics.j(context, "context");
            Intrinsics.j(url, "url");
            Intent intent = new Intent(context, (Class<?>) CommerceShopperWebViewActivity.class);
            intent.putExtra("URL", url);
            return intent;
        }

        @JvmStatic
        public final boolean b(Uri uri) {
            Intrinsics.j(uri, "uri");
            if (!c.g(uri.toString(), new String[]{C0710j.b1})) {
                return false;
            }
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            return !pathSegments.isEmpty() && Intrinsics.e(uri.getPathSegments().get(0), "kctab");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/kakao/talk/commerce/ui/shopper/CommerceShopperWebViewActivity$b", "Lcom/kakao/talk/widget/CommonWebViewClient;", "", "url", "", "shouldLoadNative", "(Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "view", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "getErrorHandler", "()Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends CommonWebViewClient {

        /* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity$initWebView$2$shouldOverrideUrlLoading$2$1", f = "CommerceShopperWebViewActivity.kt", l = {403}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ CommerceShopperWebViewActivity D;
            public final /* synthetic */ String E;
            public final /* synthetic */ InputMethodManager F;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity$initWebView$2$shouldOverrideUrlLoading$2$1$1", f = "CommerceShopperWebViewActivity.kt", l = {409, 426}, m = "invokeSuspend")
            public static final class C0249a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
                public int C;
                public int D;
                public Object E;
                public Object F;
                public Object G;
                public Object H;
                public int I;
                public final /* synthetic */ CommerceShopperWebViewActivity J;
                public final /* synthetic */ String K;
                public final /* synthetic */ InputMethodManager L;

                /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CommerceShopperWebViewActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0250a<T> implements ValueCallback {
                    public final /* synthetic */ CommerceShopperWebViewActivity a;
                    public final /* synthetic */ Continuation<Boolean> b;
                    public final /* synthetic */ InputMethodManager c;

                    /* JADX WARN: Multi-variable type inference failed */
                    public C0250a(CommerceShopperWebViewActivity commerceShopperWebViewActivity, Continuation<? super Boolean> continuation, InputMethodManager inputMethodManager) {
                        this.a = commerceShopperWebViewActivity;
                        this.b = continuation;
                        this.c = inputMethodManager;
                    }

                    @Override // android.webkit.ValueCallback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void onReceiveValue(String str) {
                        if (((g) this.a).M != null) {
                            Continuation<Boolean> continuation = this.b;
                            Result.Companion companion = Result.D;
                            continuation.resumeWith(Result.b(Boolean.valueOf(this.c.showSoftInput(((g) this.a).M, 1))));
                        } else {
                            Continuation<Boolean> continuation2 = this.b;
                            Result.Companion companion2 = Result.D;
                            continuation2.resumeWith(Result.b(Boolean.FALSE));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0249a(CommerceShopperWebViewActivity commerceShopperWebViewActivity, String str, InputMethodManager inputMethodManager, Continuation<? super C0249a> continuation) {
                    super(2, continuation);
                    this.J = commerceShopperWebViewActivity;
                    this.K = str;
                    this.L = inputMethodManager;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0249a(this.J, this.K, this.L, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
                
                    if (ry0.X.b(50, r11) == r0) goto L31;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00ab, code lost:
                
                    if (r12 != r0) goto L27;
                 */
                /* JADX WARN: Path cross not found for [B:24:0x00a5, B:25:0x00a8], limit reached: 37 */
                /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    /*
                        Method dump skipped, instruction units count: 208
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity.b.a.C0249a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                public final Object invoke(M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommerceShopperWebViewActivity commerceShopperWebViewActivity, String str, InputMethodManager inputMethodManager, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = commerceShopperWebViewActivity;
                this.E = str;
                this.F = inputMethodManager;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    C0249a c0249a = new C0249a(this.D, this.E, this.F, null);
                    this.C = 1;
                    if (f1.c(1000L, c0249a, this) == objF) {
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

        public b() {
        }

        public static final void b(CommerceShopperWebViewActivity commerceShopperWebViewActivity, WebView webView, int i, String str) {
            WebView webView2 = ((g) commerceShopperWebViewActivity).M;
            if (webView2 != null) {
                webView2.loadUrl("about:blank");
            }
            WebView webView3 = ((g) commerceShopperWebViewActivity).M;
            if (webView3 != null) {
                webView3.setVisibility(8);
            }
            ConstraintLayout constraintLayoutF5 = commerceShopperWebViewActivity.F5();
            Intrinsics.i(constraintLayoutF5, "access$getErrorRefreshView(...)");
            constraintLayoutF5.setVisibility(0);
            ImageView imageViewE5 = commerceShopperWebViewActivity.E5();
            Intrinsics.i(imageViewE5, "access$getCloseImageView(...)");
            imageViewE5.setVisibility(0);
        }

        public String getBaseUrlHost() {
            return C0710j.b1;
        }

        public CommonWebViewClient.WebViewNetworkErrorHandler getErrorHandler() {
            final CommerceShopperWebViewActivity commerceShopperWebViewActivity = CommerceShopperWebViewActivity.this;
            return new CommonWebViewClient.WebViewNetworkErrorHandler() { // from class: Ap.H
                public final void handleReceivedError(WebView webView, int i, String str) {
                    CommerceShopperWebViewActivity.b.b(commerceShopperWebViewActivity, webView, i, str);
                }
            };
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Uri uri;
            super.onPageStarted(view, url, favicon);
            if (Intrinsics.e(url, "about:blank")) {
                return;
            }
            CommerceShopperWebViewActivity.this.B5(url);
            WebView webView = ((g) CommerceShopperWebViewActivity.this).M;
            if (webView != null) {
                webView.setVisibility(0);
            }
            ConstraintLayout constraintLayoutF5 = CommerceShopperWebViewActivity.this.F5();
            Intrinsics.i(constraintLayoutF5, "access$getErrorRefreshView(...)");
            constraintLayoutF5.setVisibility(8);
            ImageView imageViewE5 = CommerceShopperWebViewActivity.this.E5();
            Intrinsics.i(imageViewE5, "access$getCloseImageView(...)");
            imageViewE5.setVisibility(8);
            if (url == null || (uri = Uri.parse(url)) == null) {
                return;
            }
            CommerceShopperWebViewActivity commerceShopperWebViewActivity = CommerceShopperWebViewActivity.this;
            View viewI5 = commerceShopperWebViewActivity.I5();
            Intrinsics.i(viewI5, "access$getNativeHeader(...)");
            viewI5.setVisibility(commerceShopperWebViewActivity.V5(uri) ? 0 : 8);
        }

        public boolean shouldLoadNative(String url) {
            return (url == null || com.kakao.talk.util.i.f0.matcher(url).matches()) ? false : true;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws NoWhenBranchMatchedException {
            Uri uri;
            String str;
            String host;
            String queryParameter;
            if (url == null || (uri = Uri.parse(url)) == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C0623f c0623f = C0623f.a;
            if (c0623f.g(uri)) {
                c0623f.i(((g) CommerceShopperWebViewActivity.this).M, url);
                return true;
            }
            if (!Dr.c.c(uri)) {
                str = url;
                if (Intrinsics.e(uri.getScheme(), "app") && (host = uri.getHost()) != null) {
                    switch (host.hashCode()) {
                        case -1221270899:
                            if (host.equals("header")) {
                                String queryParameter2 = uri.getQueryParameter("visible");
                                if (queryParameter2 != null) {
                                    View viewI5 = CommerceShopperWebViewActivity.this.I5();
                                    Intrinsics.i(viewI5, "access$getNativeHeader(...)");
                                    viewI5.setVisibility(Intrinsics.e(queryParameter2, "show") ? 0 : 8);
                                }
                                String queryParameter3 = uri.getQueryParameter("title");
                                if (queryParameter3 != null) {
                                    CommerceShopperWebViewActivity.this.H5().setText(queryParameter3);
                                }
                                return true;
                            }
                            break;
                        case -1177318867:
                            if (host.equals("account")) {
                                com.kakao.talk.activity.a.a.o(CommerceShopperWebViewActivity.this, 100);
                                return true;
                            }
                            break;
                        case -942509435:
                            if (host.equals("kakaotv")) {
                                String queryParameter4 = uri.getQueryParameter("status");
                                if (queryParameter4 != null && s.J(queryParameter4, "play", true)) {
                                    o.S();
                                }
                                return true;
                            }
                            break;
                        case -132100623:
                            if (host.equals("appBaseColor") && (queryParameter = uri.getQueryParameter("color")) != null) {
                                CommerceShopperWebViewActivity.this.A5(queryParameter);
                            }
                            break;
                        case -121617663:
                            if (host.equals("closeWebView")) {
                                CommerceShopperWebViewActivity.this.finish();
                                return true;
                            }
                            break;
                        case 97604824:
                            if (host.equals("focus")) {
                                String queryParameter5 = uri.getQueryParameter("id");
                                if (queryParameter5 != null) {
                                    B b = CommerceShopperWebViewActivity.this;
                                    Object systemService = b.getSystemService("input_method");
                                    Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                                    ry0.i.d(C.a(b), (CoroutineContext) null, (O) null, new a(b, queryParameter5, (InputMethodManager) systemService, null), 3, (Object) null);
                                }
                                return true;
                            }
                            break;
                        case 542598550:
                            if (host.equals("inapp_webview")) {
                                String queryParameter6 = uri.getQueryParameter("url");
                                if (queryParameter6 != null) {
                                    g gVar = CommerceShopperWebViewActivity.this;
                                    gVar.startActivity(IntentUtils.G(gVar, queryParameter6, false, (String) null, 8, (Object) null));
                                }
                                return true;
                            }
                            break;
                    }
                }
            } else {
                if (Intrinsics.e(uri.getHost(), C0710j.c1)) {
                    g gVar2 = CommerceShopperWebViewActivity.this;
                    gVar2.startActivity(IntentUtils.G(gVar2, url, false, (String) null, 8, (Object) null));
                    return true;
                }
                str = url;
                if (CommerceShopperWebViewActivity.INSTANCE.b(uri)) {
                    return false;
                }
                Intent intentK = Dr.c.k(uri, CommerceShopperWebViewActivity.this, wm.a.a.c("talk_shopping_tab"));
                if (intentK != null) {
                    CommerceShopperWebViewActivity.this.startActivity(intentK);
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(view, str);
        }
    }

    public CommerceShopperWebViewActivity() {
        Object systemService = App.I.a().getSystemService("audio");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.onModeChangedListener = i50.b.a.c() ? new AudioManager.OnModeChangedListener() { // from class: Ap.x
            @Override // android.media.AudioManager.OnModeChangedListener
            public final void onModeChanged(int i) {
                CommerceShopperWebViewActivity.Y5(this.a, i);
            }
        } : null;
    }

    public static final ImageView C5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return (ImageView) commerceShopperWebViewActivity.findViewById(2131362859);
    }

    public static final TdEmptyView D5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return (TdEmptyView) commerceShopperWebViewActivity.findViewById(2131363507);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView E5() {
        return (ImageView) this.closeImageView.getValue();
    }

    private final ImageView G5() {
        return (ImageView) this.headerCloseImageView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView H5() {
        return (TextView) this.headerTitleTv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View I5() {
        return (View) this.nativeHeader.getValue();
    }

    private final View J5() {
        Object value = this.parentView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    private final ProtectionLayout K5() {
        Object value = this.protectionLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ProtectionLayout) value;
    }

    private final void L5(Intent intent) {
        String stringExtra = intent.getStringExtra("URL");
        this.url = stringExtra;
        if (stringExtra == null) {
            finish();
        } else {
            B5(stringExtra);
            W5();
        }
    }

    public static final ImageView M5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return (ImageView) commerceShopperWebViewActivity.findViewById(2131364115);
    }

    public static final TextView N5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return (TextView) commerceShopperWebViewActivity.findViewById(2131364126);
    }

    private final void O5() {
        E5().setOnClickListener(new View.OnClickListener() { // from class: Ap.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceShopperWebViewActivity.P5(this.C, view);
            }
        });
    }

    public static final void P5(CommerceShopperWebViewActivity commerceShopperWebViewActivity, View view) {
        commerceShopperWebViewActivity.finish();
    }

    private final void Q5() {
        G5().setOnClickListener(new View.OnClickListener() { // from class: Ap.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceShopperWebViewActivity.R5(this.C, view);
            }
        });
    }

    public static final void R5(CommerceShopperWebViewActivity commerceShopperWebViewActivity, View view) {
        commerceShopperWebViewActivity.finish();
    }

    private final void S5() {
        TdEmptyView.L(F5(), false, new Function1() { // from class: Ap.w
            public final Object invoke(Object obj) {
                return CommerceShopperWebViewActivity.T5(this.C, (View) obj);
            }
        }, 1, null);
    }

    public static final Unit T5(CommerceShopperWebViewActivity commerceShopperWebViewActivity, View view) {
        Intrinsics.j(view, "it");
        WebView webView = ((g) commerceShopperWebViewActivity).M;
        if (webView == null || !webView.canGoBack()) {
            WebView webView2 = ((g) commerceShopperWebViewActivity).M;
            if (webView2 != null) {
                webView2.reload();
            }
        } else {
            WebView webView3 = ((g) commerceShopperWebViewActivity).M;
            if (webView3 != null) {
                webView3.goBack();
            }
        }
        return Unit.a;
    }

    private final void U5() {
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        WebView webView = ((g) this).M;
        if (webView != null && (settings = webView.getSettings()) != null) {
            String userAgentString = settings.getUserAgentString();
            if (t.u(userAgentString)) {
                WebView webView2 = ((g) this).M;
                if (webView2 != null && (settings3 = webView2.getSettings()) != null) {
                    settings3.setUserAgentString(userAgentString + ";kctab");
                }
            } else {
                WebView webView3 = ((g) this).M;
                if (webView3 != null && (settings2 = webView3.getSettings()) != null) {
                    settings2.setUserAgentString("kctab");
                }
            }
            settings.setTextZoom(100);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setDomStorageEnabled(true);
        }
        C0623f.a.a(((g) this).M, new String[0]);
        WebView webView4 = ((g) this).M;
        if (webView4 != null) {
            webView4.setWebViewClient(new b());
        }
    }

    private final void W5() {
        String str = this.url;
        if (str == null || str.length() == 0) {
            return;
        }
        C0623f c0623f = C0623f.a;
        WebView webView = ((g) this).M;
        String str2 = this.url;
        Intrinsics.g(str2);
        c0623f.j(webView, str2, c0623f.f());
    }

    public static final View X5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return commerceShopperWebViewActivity.findViewById(2131365417);
    }

    public static final void Y5(CommerceShopperWebViewActivity commerceShopperWebViewActivity, int i) {
        if (i == 0) {
            C0623f.a.b(((g) commerceShopperWebViewActivity).M, f.a.g3(), commerceShopperWebViewActivity.getLifecycle().d() == s.b.RESUMED);
        } else if (i == 1 || i == 2) {
            C0623f.a.b(((g) commerceShopperWebViewActivity).M, false, commerceShopperWebViewActivity.getLifecycle().d() == s.b.RESUMED);
        }
    }

    public static final View Z5(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return commerceShopperWebViewActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout a6(CommerceShopperWebViewActivity commerceShopperWebViewActivity) {
        return commerceShopperWebViewActivity.findViewById(2131366051);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A5(String value) {
        int statusBarColor;
        Object objB;
        if (value == null || Intrinsics.e(value, "default")) {
            statusBarColor = getStatusBarColor();
        } else {
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(Integer.valueOf(Color.parseColor("#" + value)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Integer numValueOf = Integer.valueOf(getStatusBarColor());
            if (Result.g(objB)) {
                objB = numValueOf;
            }
            statusBarColor = ((Number) objB).intValue();
        }
        h.a(K5(), statusBarColor, 0);
        new Z0(getWindow(), getWindow().getDecorView()).d(Wp.a.a(statusBarColor));
    }

    public final void B5(String url) {
        if (url == null) {
            return;
        }
        A5(Uri.parse(url).getQueryParameter("appBaseColor"));
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        J5().setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    public final TdEmptyView F5() {
        return (TdEmptyView) this.errorRefreshView.getValue();
    }

    public final boolean V5(Uri uri) {
        return (INSTANCE.b(uri) || Intrinsics.e(uri.getHost(), C0710j.R) || Intrinsics.e(uri.getHost(), C0710j.T)) ? false : true;
    }

    public int a5() {
        return 2131558450;
    }

    public boolean d5() {
        return false;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        WebView webView;
        super/*com.kakao.talk.activity.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1) {
            boolean booleanExtra = false;
            if (data != null && data.hasExtra("isItemStoreSucceedSnapShot")) {
                booleanExtra = data.getBooleanExtra("isItemStoreSucceedSnapShot", false);
            }
            if (!booleanExtra || (webView = ((g) this).M) == null) {
                return;
            }
            webView.reload();
        }
    }

    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        WebView webView = ((g) this).M;
        if (webView == null || !webView.canGoBack()) {
            finish();
            return;
        }
        WebView webView2 = ((g) this).M;
        if (webView2 != null) {
            webView2.goBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        U5();
        S5();
        O5();
        Q5();
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        L5(intent);
    }

    @l(threadMode = ThreadMode.MAIN)
    public final void onEvent(L event) {
        Intrinsics.j(event, "event");
        s.b bVarD = getLifecycle().d();
        s.b bVar = s.b.RESUMED;
        if (bVarD != bVar) {
            return;
        }
        int type = event.getType();
        if (type != 4) {
            switch (type) {
                case 21:
                case 22:
                    C0623f.a.b(((g) this).M, false, getLifecycle().d() == bVar);
                    break;
            }
            return;
        }
        C0623f.a.b(((g) this).M, f.a.g3(), getLifecycle().d() == bVar);
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        L5(intent);
    }

    public void onPause() {
        super/*com.kakao.talk.activity.d*/.onPause();
        if (this.isOnModeChangedListenerRegistered && i50.b.a.c()) {
            AudioManager.OnModeChangedListener onModeChangedListener = this.onModeChangedListener;
            if (onModeChangedListener != null) {
                this.audioManager.removeOnModeChangedListener(onModeChangedListener);
            }
            this.isOnModeChangedListenerRegistered = false;
        }
        C0623f.a.b(((g) this).M, false, false);
        WebView webView = ((g) this).M;
        if (webView != null) {
            webView.onPause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*com.kakao.talk.activity.d*/.onResume();
        if (i50.b.a.c() && D2.b.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") == -1) {
            AudioManager.OnModeChangedListener onModeChangedListener = this.onModeChangedListener;
            if (onModeChangedListener != null) {
                this.audioManager.addOnModeChangedListener(D2.b.getMainExecutor(this), onModeChangedListener);
            }
            this.isOnModeChangedListenerRegistered = true;
        }
        C0623f.a.b(((g) this).M, f.a.g3(), true);
        WebView webView = ((g) this).M;
        if (webView != null) {
            webView.onResume();
        }
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }
}

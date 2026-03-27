package com.kakao.talk.commerce.ui.pcms;

import L00.J;
import O20.h;
import S2.L0;
import Sz0.t;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import cT.E;
import cT.l;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.ui.pcms.CommercePcmsWebViewActivity;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CommonWebChromeClient;
import com.kakao.talk.widget.CommonWebViewClient;
import com.kakao.talk.widget.webview.WebViewHelper;
import iy0.s;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.H;
import n.r;
import ry0.C0623f;
import ry0.C0710j;
import wm.a;

/* JADX INFO: compiled from: CommercePcmsWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J)\u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0014¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0017¢\u0006\u0004\b&\u0010\u0003J-\u0010,\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010/J-\u00103\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020(002\u0006\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104R#\u0010:\u001a\n 5*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010?\u001a\n 5*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R#\u0010D\u001a\n 5*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u0010CR#\u0010G\u001a\n 5*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bF\u0010CR#\u0010J\u001a\n 5*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00107\u001a\u0004\bI\u00109R#\u0010M\u001a\n 5*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00107\u001a\u0004\bL\u0010CR#\u0010P\u001a\n 5*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00107\u001a\u0004\bO\u0010CR#\u0010S\u001a\n 5*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bR\u0010>R#\u0010V\u001a\n 5*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bU\u00109R#\u0010[\u001a\n 5*\u0004\u0018\u00010W0W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00107\u001a\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010TR\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010TR#\u0010g\u001a\n 5*\u0004\u0018\u00010c0c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u00107\u001a\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010]R\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010w\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0014\u0010y\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010\u0011¨\u0006|"}, d2 = {"Lcom/kakao/talk/commerce/ui/pcms/CommercePcmsWebViewActivity;", "Lcom/kakao/talk/activity/g;", "<init>", "()V", "", "n6", "Landroid/content/Intent;", "intent", "g6", "(Landroid/content/Intent;)V", "u6", "q6", "l6", "s6", "z6", "", "k6", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Q4", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "onNewIntent", "onPause", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onBackPressed", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onPermissionsGranted", "(I)V", "", "deniedPermissions", "isPermanentlyDenied", "onPermissionsDenied", "(ILjava/util/List;Z)V", "kotlin.jvm.PlatformType", "R", "Lkotlin/Lazy;", "W5", "()Landroid/view/View;", "errorRefreshView", "Landroid/widget/TextView;", "S", "Y5", "()Landroid/widget/TextView;", "errorRefreshViewTextView", "Landroid/widget/ImageView;", "T", "X5", "()Landroid/widget/ImageView;", "errorRefreshViewImageView", "U", "V5", "closeImageView", "V", "d6", "nativeHeader", "W", "b6", "headerCloseImageView", "X", "a6", "headerBackImageView", "Y", "c6", "headerTitleTv", "Z", "e6", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "V0", "f6", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "i1", "Ljava/lang/String;", "url", "x1", "forceClearHistoryWhenOnPageFinished", "y1", "isVideoFullscreen", "Landroid/widget/FrameLayout;", "A1", "Z5", "()Landroid/widget/FrameLayout;", "fullScreenView", "B1", "Landroid/view/View;", "customView", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "C1", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "webChromeClient", "Q1", "billingReferrer", "LO20/h;", "V1", "LO20/h;", "webChromeFileChooserV21", "a5", "()I", "layoutRes", "d5", "isUseBaseLayout", "X1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommercePcmsWebViewActivity extends g {

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2 = 8;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public View customView;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public CommonWebChromeClient webChromeClient;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public String billingReferrer;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public h webChromeFileChooserV21;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public boolean forceClearHistoryWhenOnPageFinished;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean isVideoFullscreen;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Lazy errorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.l
        public final Object invoke() {
            return CommercePcmsWebViewActivity.T5(this.C);
        }
    });

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Lazy errorRefreshViewTextView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.n
        public final Object invoke() {
            return CommercePcmsWebViewActivity.S5(this.C);
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy errorRefreshViewImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.o
        public final Object invoke() {
            return CommercePcmsWebViewActivity.R5(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy closeImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.p
        public final Object invoke() {
            return CommercePcmsWebViewActivity.Q5(this.C);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Lazy nativeHeader = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.q
        public final Object invoke() {
            return CommercePcmsWebViewActivity.v6(this.C);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy headerCloseImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.r
        public final Object invoke() {
            return CommercePcmsWebViewActivity.i6(this.C);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final Lazy headerBackImageView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.b
        public final Object invoke() {
            return CommercePcmsWebViewActivity.h6(this.C);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Lazy headerTitleTv = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.c
        public final Object invoke() {
            return CommercePcmsWebViewActivity.j6(this.C);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.d
        public final Object invoke() {
            return CommercePcmsWebViewActivity.w6(this.C);
        }
    });

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.e
        public final Object invoke() {
            return CommercePcmsWebViewActivity.x6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: xp.m
        public final Object invoke() {
            return CommercePcmsWebViewActivity.U5(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.pcms.CommercePcmsWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommercePcmsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/talk/commerce/ui/pcms/CommercePcmsWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "extraInfoMap", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;", "URL", "Ljava/lang/String;", "", "REQUEST_ACCOUNT_SETTING", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String url, Map<String, String> extraInfoMap) {
            Intrinsics.j(context, "context");
            Intrinsics.j(url, "url");
            Intent intent = new Intent(context, (Class<?>) CommercePcmsWebViewActivity.class);
            if (extraInfoMap != null) {
                IntentUtils.a(intent, extraInfoMap);
            }
            intent.putExtra("URL", url);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommercePcmsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/kakao/talk/commerce/ui/pcms/CommercePcmsWebViewActivity$b", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "Landroid/webkit/WebView;", "window", "", "onCloseWindow", "(Landroid/webkit/WebView;)V", "", "skipWaitingDialog", "()Z", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "C", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customViewCallback", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends CommonWebChromeClient {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public WebChromeClient.CustomViewCallback customViewCallback;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProgressBar progressBar) {
            super(CommercePcmsWebViewActivity.this, progressBar);
        }

        public void onCloseWindow(WebView window) {
            CommercePcmsWebViewActivity.this.finish();
        }

        public void onHideCustomView() {
            try {
                if (CommercePcmsWebViewActivity.this.isVideoFullscreen) {
                    CommercePcmsWebViewActivity.this.isVideoFullscreen = false;
                    View view = CommercePcmsWebViewActivity.this.customView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    FrameLayout frameLayoutZ5 = CommercePcmsWebViewActivity.this.Z5();
                    if (frameLayoutZ5 != null) {
                        frameLayoutZ5.removeView(CommercePcmsWebViewActivity.this.customView);
                    }
                    CommercePcmsWebViewActivity.this.customView = null;
                    WebChromeClient.CustomViewCallback customViewCallback = this.customViewCallback;
                    if (customViewCallback != null) {
                        customViewCallback.onCustomViewHidden();
                    }
                    FrameLayout frameLayoutZ52 = CommercePcmsWebViewActivity.this.Z5();
                    if (frameLayoutZ52 != null) {
                        frameLayoutZ52.setVisibility(8);
                    }
                    this.customViewCallback = null;
                    WebView webView = ((g) CommercePcmsWebViewActivity.this).M;
                    if (webView != null) {
                        webView.clearFocus();
                    }
                }
            } catch (IllegalStateException | NullPointerException unused) {
            }
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics.j(view, "view");
            Intrinsics.j(callback, "callback");
            CommercePcmsWebViewActivity.this.isVideoFullscreen = true;
            FrameLayout frameLayoutZ5 = CommercePcmsWebViewActivity.this.Z5();
            if (frameLayoutZ5 != null) {
                frameLayoutZ5.addView(view);
            }
            CommercePcmsWebViewActivity.this.customView = view;
            CommercePcmsWebViewActivity.this.Z5().setVisibility(0);
            CommercePcmsWebViewActivity.this.Z5().bringToFront();
            this.customViewCallback = callback;
        }

        public boolean skipWaitingDialog() {
            return CommercePcmsWebViewActivity.this.g5();
        }
    }

    /* JADX INFO: compiled from: CommercePcmsWebViewActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/kakao/talk/commerce/ui/pcms/CommercePcmsWebViewActivity$c", "Lcom/kakao/talk/widget/CommonWebChromeClient$OnFileChooserListener;", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "callback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "params", "", "onOpen", "(Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements CommonWebChromeClient.OnFileChooserListener {
        public c() {
        }

        public void onOpen(ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
            h hVar;
            if (callback == null || params == null) {
                return;
            }
            CommercePcmsWebViewActivity.this.webChromeFileChooserV21 = new h(J.b.a(CommercePcmsWebViewActivity.this));
            WebView webView = ((g) CommercePcmsWebViewActivity.this).M;
            if (webView == null || (hVar = CommercePcmsWebViewActivity.this.webChromeFileChooserV21) == null) {
                return;
            }
            h.p(hVar, webView, callback, params, false, 8, (Object) null);
        }
    }

    /* JADX INFO: compiled from: CommercePcmsWebViewActivity.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/ui/pcms/CommercePcmsWebViewActivity$d", "Lcom/kakao/talk/widget/CommonWebViewClient;", "", "url", "", "shouldLoadNative", "(Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "view", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "getErrorHandler", "()Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d extends CommonWebViewClient {
        public d() {
        }

        public static final void b(CommercePcmsWebViewActivity commercePcmsWebViewActivity, d dVar, WebView webView, int i, String str) {
            WebView webView2 = ((g) commercePcmsWebViewActivity).M;
            if (webView2 == null || !webView2.canGoBack()) {
                ((CommonWebViewClient) dVar).clearHistory = true;
                WebView webView3 = ((g) commercePcmsWebViewActivity).M;
                if (webView3 != null) {
                    webView3.loadUrl("about:blank");
                }
            } else {
                WebView webView4 = ((g) commercePcmsWebViewActivity).M;
                if (webView4 != null) {
                    webView4.goBack();
                }
            }
            WebView webView5 = ((g) commercePcmsWebViewActivity).M;
            if (webView5 != null) {
                webView5.setVisibility(8);
            }
            View viewW5 = commercePcmsWebViewActivity.W5();
            Intrinsics.i(viewW5, "access$getErrorRefreshView(...)");
            viewW5.setVisibility(0);
            ImageView imageViewV5 = commercePcmsWebViewActivity.V5();
            Intrinsics.i(imageViewV5, "access$getCloseImageView(...)");
            imageViewV5.setVisibility(0);
        }

        public String getBaseUrlHost() {
            return C0710j.d1;
        }

        public CommonWebViewClient.WebViewNetworkErrorHandler getErrorHandler() {
            final CommercePcmsWebViewActivity commercePcmsWebViewActivity = CommercePcmsWebViewActivity.this;
            return new CommonWebViewClient.WebViewNetworkErrorHandler() { // from class: xp.s
                public final void handleReceivedError(WebView webView, int i, String str) {
                    CommercePcmsWebViewActivity.d.b(commercePcmsWebViewActivity, this, webView, i, str);
                }
            };
        }

        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            if (CommercePcmsWebViewActivity.this.forceClearHistoryWhenOnPageFinished) {
                if (webView != null) {
                    webView.clearHistory();
                }
                CommercePcmsWebViewActivity.this.forceClearHistoryWhenOnPageFinished = false;
            }
            View viewD6 = CommercePcmsWebViewActivity.this.d6();
            Intrinsics.i(viewD6, "access$getNativeHeader(...)");
            if (viewD6.getVisibility() == 0) {
                ImageView imageViewA6 = CommercePcmsWebViewActivity.this.a6();
                Intrinsics.i(imageViewA6, "access$getHeaderBackImageView(...)");
                imageViewA6.setVisibility(webView != null ? webView.canGoBack() : false ? 0 : 8);
            }
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Uri uri;
            super.onPageStarted(view, url, favicon);
            if (Intrinsics.e(url, "about:blank")) {
                return;
            }
            WebView webView = ((g) CommercePcmsWebViewActivity.this).M;
            if (webView != null) {
                webView.setVisibility(0);
            }
            View viewW5 = CommercePcmsWebViewActivity.this.W5();
            Intrinsics.i(viewW5, "access$getErrorRefreshView(...)");
            viewW5.setVisibility(8);
            ImageView imageViewV5 = CommercePcmsWebViewActivity.this.V5();
            Intrinsics.i(imageViewV5, "access$getCloseImageView(...)");
            imageViewV5.setVisibility(8);
            if (url == null || (uri = Uri.parse(url)) == null) {
                return;
            }
            View viewD6 = CommercePcmsWebViewActivity.this.d6();
            Intrinsics.i(viewD6, "access$getNativeHeader(...)");
            viewD6.setVisibility(!Intrinsics.e(uri.getHost(), C0710j.d1) && !Intrinsics.e(uri.getHost(), C0710j.R) ? 0 : 8);
        }

        public boolean shouldLoadNative(String url) {
            return !C0623f.a.h(url);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, com.kakao.talk.commerce.ui.pcms.CommercePcmsWebViewActivity] */
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws NoWhenBranchMatchedException {
            Uri uri;
            String host;
            if (url == null || (uri = Uri.parse(url)) == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C0623f c0623f = C0623f.a;
            if (c0623f.g(uri)) {
                c0623f.i(((g) CommercePcmsWebViewActivity.this).M, url);
                return true;
            }
            if (Dr.c.c(uri)) {
                ?? r1 = CommercePcmsWebViewActivity.this;
                Intent intentK = Dr.c.k(uri, r1, r1.billingReferrer != null ? a.a.c(CommercePcmsWebViewActivity.this.billingReferrer) : null);
                if (intentK != null) {
                    CommercePcmsWebViewActivity.this.startActivity(intentK);
                    return true;
                }
            } else if (Intrinsics.e(uri.getScheme(), "app") && (host = uri.getHost()) != null) {
                int iHashCode = host.hashCode();
                if (iHashCode != -1221270899) {
                    if (iHashCode != -1177318867) {
                        if (iHashCode == -121617663 && host.equals("closeWebView")) {
                            CommercePcmsWebViewActivity.this.finish();
                            return true;
                        }
                    } else if (host.equals("account")) {
                        com.kakao.talk.activity.a.a.o(CommercePcmsWebViewActivity.this, 100);
                        return true;
                    }
                } else if (host.equals("header")) {
                    String queryParameter = uri.getQueryParameter("visible");
                    if (queryParameter != null) {
                        View viewD6 = CommercePcmsWebViewActivity.this.d6();
                        Intrinsics.i(viewD6, "access$getNativeHeader(...)");
                        viewD6.setVisibility(Intrinsics.e(queryParameter, "show") ? 0 : 8);
                    }
                    String queryParameter2 = uri.getQueryParameter("title");
                    if (queryParameter2 != null) {
                        CommercePcmsWebViewActivity.this.c6().setText(queryParameter2);
                    }
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }
    }

    /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements Function2<String[], E, Unit> {
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;

        public e(String str, String str2, String str3) {
            this.D = str;
            this.E = str2;
            this.F = str3;
        }

        public final void a(String[] strArr, E e) {
            Intrinsics.j(strArr, "<unused var>");
            Intrinsics.j(e, "resultMap");
            if (e.l()) {
                WebViewHelper.Companion.getInstance().processDownload(CommercePcmsWebViewActivity.this, this.D, this.E, this.F);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String[]) obj, (E) obj2);
            return Unit.a;
        }
    }

    public static final void A6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, String str) {
        if (s.J(str, "false", true)) {
            commercePcmsWebViewActivity.finish();
        }
    }

    public static final ImageView Q5(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (ImageView) commercePcmsWebViewActivity.findViewById(2131362859);
    }

    public static final ImageView R5(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (ImageView) commercePcmsWebViewActivity.findViewById(2131366166);
    }

    public static final TextView S5(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (TextView) commercePcmsWebViewActivity.findViewById(2131366167);
    }

    public static final View T5(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return commercePcmsWebViewActivity.findViewById(2131363507);
    }

    public static final FrameLayout U5(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (FrameLayout) commercePcmsWebViewActivity.findViewById(2131363993);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout Z5() {
        return (FrameLayout) this.fullScreenView.getValue();
    }

    private final View e6() {
        return (View) this.parentView.getValue();
    }

    private final ProtectionLayout f6() {
        return (ProtectionLayout) this.protectionLayout.getValue();
    }

    private final void g6(Intent intent) {
        this.billingReferrer = intent.getStringExtra("BillingReferer");
        String stringExtra = intent.getStringExtra("URL");
        this.url = stringExtra;
        if (stringExtra == null) {
            finish();
        } else {
            u6();
        }
    }

    public static final ImageView h6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (ImageView) commercePcmsWebViewActivity.findViewById(2131364114);
    }

    public static final ImageView i6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (ImageView) commercePcmsWebViewActivity.findViewById(2131364115);
    }

    public static final TextView j6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return (TextView) commercePcmsWebViewActivity.findViewById(2131364126);
    }

    private final boolean k6() {
        if (!this.isVideoFullscreen) {
            return false;
        }
        CommonWebChromeClient commonWebChromeClient = this.webChromeClient;
        if (commonWebChromeClient == null) {
            return true;
        }
        commonWebChromeClient.onHideCustomView();
        return true;
    }

    public static final void m6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, View view) {
        commercePcmsWebViewActivity.finish();
    }

    public static final void o6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, View view) {
        commercePcmsWebViewActivity.finish();
    }

    public static final void p6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, View view) {
        commercePcmsWebViewActivity.z6();
    }

    private final void q6() {
        Y5().setText(2132019275);
        X5().setOnClickListener(new View.OnClickListener() { // from class: xp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommercePcmsWebViewActivity.r6(this.C, view);
            }
        });
    }

    public static final void r6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, View view) {
        commercePcmsWebViewActivity.forceClearHistoryWhenOnPageFinished = true;
        commercePcmsWebViewActivity.u6();
    }

    private final void s6() {
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        WebSettings settings4;
        WebView webView = ((g) this).M;
        if (webView != null && (settings = webView.getSettings()) != null) {
            String userAgentString = settings.getUserAgentString();
            if (t.u(userAgentString)) {
                settings.setUserAgentString(userAgentString + ";PCMS");
            } else {
                settings.setUserAgentString("PCMS");
            }
            C0623f.a.a(((g) this).M, new String[0]);
            WebView webView2 = ((g) this).M;
            if (webView2 != null && (settings4 = webView2.getSettings()) != null) {
                settings4.setTextZoom(100);
            }
            WebView webView3 = ((g) this).M;
            if (webView3 != null && (settings3 = webView3.getSettings()) != null) {
                settings3.setMediaPlaybackRequiresUserGesture(false);
            }
            WebView webView4 = ((g) this).M;
            if (webView4 != null && (settings2 = webView4.getSettings()) != null) {
                settings2.setDomStorageEnabled(true);
            }
        }
        WebView webView5 = ((g) this).M;
        if (webView5 != null) {
            webView5.setDownloadListener(new DownloadListener() { // from class: xp.j
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    CommercePcmsWebViewActivity.t6(this.C, str, str2, str3, str4, j);
                }
            });
        }
        b bVar = new b(((g) this).N);
        this.webChromeClient = bVar;
        bVar.setOnFileChooserListener(new c());
        WebView webView6 = ((g) this).M;
        if (webView6 != null) {
            webView6.setWebChromeClient(this.webChromeClient);
        }
        WebView webView7 = ((g) this).M;
        if (webView7 != null) {
            webView7.setWebViewClient(new d());
        }
    }

    public static final void t6(CommercePcmsWebViewActivity commercePcmsWebViewActivity, String str, String str2, String str3, String str4, long j) {
        l.n(commercePcmsWebViewActivity.c5(), (C2.c) null, commercePcmsWebViewActivity.new e(str, str3, str4), 1, (Object) null);
    }

    public static final View v6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return commercePcmsWebViewActivity.findViewById(2131365417);
    }

    public static final View w6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return commercePcmsWebViewActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout x6(CommercePcmsWebViewActivity commercePcmsWebViewActivity) {
        return commercePcmsWebViewActivity.findViewById(2131366051);
    }

    public static final boolean y6(Resources resources) {
        Intrinsics.j(resources, "it");
        return false;
    }

    private final void z6() {
        WebView webView = ((g) this).M;
        if (webView == null || !webView.canGoBack()) {
            WebView webView2 = ((g) this).M;
            if (webView2 != null) {
                webView2.evaluateJavascript("javascript:(function() {try { return window.pcmsClose(); } catch(e) { return false; }})()", new ValueCallback() { // from class: xp.k
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        CommercePcmsWebViewActivity.A6(this.a, (String) obj);
                    }
                });
                return;
            }
            return;
        }
        WebView webView3 = ((g) this).M;
        if (webView3 != null) {
            webView3.goBack();
        }
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        View viewE6 = e6();
        Intrinsics.i(viewE6, "<get-parentView>(...)");
        viewE6.setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.a(0, 0, new Function1() { // from class: xp.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CommercePcmsWebViewActivity.y6((Resources) obj));
            }
        }), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    public final ImageView V5() {
        return (ImageView) this.closeImageView.getValue();
    }

    public final View W5() {
        return (View) this.errorRefreshView.getValue();
    }

    public final ImageView X5() {
        return (ImageView) this.errorRefreshViewImageView.getValue();
    }

    public final TextView Y5() {
        return (TextView) this.errorRefreshViewTextView.getValue();
    }

    public int a5() {
        return 2131558449;
    }

    public final ImageView a6() {
        return (ImageView) this.headerBackImageView.getValue();
    }

    public final ImageView b6() {
        return (ImageView) this.headerCloseImageView.getValue();
    }

    public final TextView c6() {
        return (TextView) this.headerTitleTv.getValue();
    }

    public boolean d5() {
        return false;
    }

    public final View d6() {
        return (View) this.nativeHeader.getValue();
    }

    public final void l6() {
        V5().setOnClickListener(new View.OnClickListener() { // from class: xp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommercePcmsWebViewActivity.m6(this.C, view);
            }
        });
    }

    public final void n6() {
        b6().setOnClickListener(new View.OnClickListener() { // from class: xp.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommercePcmsWebViewActivity.o6(this.C, view);
            }
        });
        a6().setOnClickListener(new View.OnClickListener() { // from class: xp.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommercePcmsWebViewActivity.p6(this.C, view);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        WebView webView;
        h hVar;
        super/*com.kakao.talk.activity.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 100) {
            if (requestCode == 181 && (hVar = this.webChromeFileChooserV21) != null) {
                hVar.k(requestCode, resultCode, data);
                return;
            }
            return;
        }
        if (resultCode == -1) {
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
        if (k6()) {
            return;
        }
        z6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        s6();
        q6();
        l6();
        n6();
        ProtectionLayout protectionLayoutF6 = f6();
        Intrinsics.i(protectionLayoutF6, "<get-protectionLayout>(...)");
        S2.h.b(protectionLayoutF6, getStatusBarColor(), 0, 2, null);
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        g6(intent);
    }

    public void onDestroy() {
        try {
            h hVar = this.webChromeFileChooserV21;
            if (hVar != null) {
                hVar.j();
            }
            this.webChromeFileChooserV21 = null;
        } catch (Exception unused) {
        }
        super.onDestroy();
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        g6(intent);
    }

    public void onPause() {
        CommonWebChromeClient commonWebChromeClient;
        super/*com.kakao.talk.activity.d*/.onPause();
        if (!this.isVideoFullscreen || (commonWebChromeClient = this.webChromeClient) == null) {
            return;
        }
        commonWebChromeClient.onHideCustomView();
    }

    public void onPermissionsDenied(int requestCode, List<String> deniedPermissions, boolean isPermanentlyDenied) {
        Intrinsics.j(deniedPermissions, "deniedPermissions");
        super/*com.kakao.talk.activity.d*/.onPermissionsDenied(requestCode, deniedPermissions, isPermanentlyDenied);
        CommonWebChromeClient commonWebChromeClient = this.webChromeClient;
        if (commonWebChromeClient != null) {
            commonWebChromeClient.onPermissionsDenied(requestCode, deniedPermissions, isPermanentlyDenied);
        }
    }

    public void onPermissionsGranted(int requestCode) {
        super/*com.kakao.talk.activity.d*/.onPermissionsGranted(requestCode);
        CommonWebChromeClient commonWebChromeClient = this.webChromeClient;
        if (commonWebChromeClient != null) {
            commonWebChromeClient.onPermissionsGranted(requestCode);
        }
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.j(permissions, "permissions");
        Intrinsics.j(grantResults, "grantResults");
        super/*com.kakao.talk.activity.d*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        CommonWebChromeClient commonWebChromeClient = this.webChromeClient;
        if (commonWebChromeClient != null) {
            commonWebChromeClient.onRequestPermissionResult(requestCode, permissions, grantResults);
        }
        h hVar = this.webChromeFileChooserV21;
        if (hVar != null) {
            hVar.n(requestCode, permissions, grantResults);
        }
    }

    public final void u6() {
        String str = this.url;
        if (str != null) {
            C0623f c0623f = C0623f.a;
            c0623f.j(((g) this).M, str, c0623f.f());
        }
    }
}

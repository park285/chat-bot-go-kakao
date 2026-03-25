package com.kakao.talk.commerce.ui.gift;

import Kp.d;
import L00.A2;
import S2.L0;
import S2.Z0;
import S2.h;
import Sz0.t;
import Wp.a;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.CommerceGiftActivity;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.WebViewHelper;
import iy0.s;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import n.H;
import n.r;
import rp.L;
import ry0.AbstractC3058u;
import ry0.C0623f;
import ry0.C0625h;
import ry0.C0627j;
import ry0.C0710j;
import ry0.C1560c;
import ry0.C3042e;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: CommerceGiftActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0004\u0089\u0001\u008a\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0012*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00162\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u0019\u0010$\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003R\u001a\u0010,\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00105\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u0010.R\u0014\u00107\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u0010.R\u0014\u00109\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u0010.R\u0014\u0010;\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010.R\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010.R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010GR\u001b\u0010N\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010@\u001a\u0004\bM\u0010GR\u001b\u0010Q\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010BR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010@\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010@\u001a\u0004\b^\u0010_R\u001b\u0010e\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010@\u001a\u0004\bc\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bs\u0010@\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bx\u0010@\u001a\u0004\by\u0010zR\u001c\u0010~\u001a\u0004\u0018\u00010W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010g\u001a\u0004\b}\u0010ZR\u001e\u0010\u0081\u0001\u001a\u0004\u0018\u00010W8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010g\u001a\u0005\b\u0080\u0001\u0010ZR\u001f\u0010\u0085\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010@\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0087\u0001\u001a\u00020\u00108TX\u0094\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0084\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftActivity;", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Q4", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "", "color", "", "setStatusBarColor", "(I)Z", "onDestroy", "", "m7", "(Ljava/lang/String;)Z", "Landroid/net/Uri;", "url", "P7", "(Landroid/net/Uri;Ljava/lang/String;)Z", "Lq/c;", "Landroid/content/Intent;", "launcher", "intent", "O7", "(Ljava/lang/String;Lq/c;Landroid/content/Intent;)V", "E7", "n7", "(Ljava/lang/String;)V", "J7", "D7", "V1", "Z", "l6", "()Z", "isGiftMini", "X1", "Ljava/lang/String;", "HOOKING_ACCOUNT_SETTING", "i2", "APP_KAKAOTALK_CLOSE_SCHEME", "x2", "APP_KAKAOTALK_CONFIRM_CLOSE_SCHEME", "y2", "APP_KAKAOTALK_OPEN_SCHEME", "A2", "APP_KAKAOTALK_REAUTH_SCHEME", "B2", "APP_KAKAOTALK_OPEN_URL_SCHEME", "C2", "APP_KAKAOTALK_BACK", "P2", "APP_KAKAOTALK_COPY_COUPON", "Landroid/widget/LinearLayout;", "Q2", "Lkotlin/Lazy;", "y7", "()Landroid/widget/LinearLayout;", "navibarLayout", "Landroid/widget/ImageView;", "V2", "x7", "()Landroid/widget/ImageView;", "left", "X2", "B7", "right", "P3", "w7", "headerImage", "Q3", "t7", "errorLayout", "Landroid/widget/Button;", "V3", "u7", "()Landroid/widget/Button;", "errorRetryBtn", "Landroid/view/ViewGroup;", "X4", "z7", "()Landroid/view/ViewGroup;", "parent", "Landroid/widget/FrameLayout;", "L5", "v7", "()Landroid/widget/FrameLayout;", "fullScreenView", "Landroidx/core/view/insets/ProtectionLayout;", "M5", "A7", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "N5", "Landroid/view/ViewGroup;", "splashLayout", "O5", "Landroid/widget/ImageView;", "splashImageView", "P5", "splashLogoImageView", "LEp/j;", "Q5", "LEp/j;", "commerceGiftSplashHelper", "Lpp/e;", "R5", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "S5", "G5", "()Lpp/u;", "webViewClient", "T5", "B5", "commerceCommonErrorRefreshView", "U5", "C5", "commerceCommonNativeHeaderView", "V5", "s7", "()I", "defaultStatusBarColor", "a5", "layoutRes", "W5", "a", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceGiftActivity extends BaseCommerceGiftActivity {

    /* JADX INFO: renamed from: W5, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X5 = 8;
    public static final int Y5;
    public static final int Z5;

    /* JADX INFO: renamed from: N5, reason: from kotlin metadata */
    public ViewGroup splashLayout;

    /* JADX INFO: renamed from: O5, reason: from kotlin metadata */
    public ImageView splashImageView;

    /* JADX INFO: renamed from: P5, reason: from kotlin metadata */
    public ImageView splashLogoImageView;

    /* JADX INFO: renamed from: Q5, reason: from kotlin metadata */
    public C0627j commerceGiftSplashHelper;

    /* JADX INFO: renamed from: T5, reason: from kotlin metadata */
    public final ViewGroup commerceCommonErrorRefreshView;

    /* JADX INFO: renamed from: U5, reason: from kotlin metadata */
    public final ViewGroup commerceCommonNativeHeaderView;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final boolean isGiftMini;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public final String HOOKING_ACCOUNT_SETTING = "kakaotalk://internal/account/setting";

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_CLOSE_SCHEME = "app://kakaotalk/close";

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_CONFIRM_CLOSE_SCHEME = "app://kakaotalk/confirm_close";

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_OPEN_SCHEME = "app://kakaotalk/open";

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_REAUTH_SCHEME = "app://kakaotalk/re_auth";

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_OPEN_URL_SCHEME = "app://kakaotalk/open_url";

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_BACK = "app://kakaotalk/back";

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public final String APP_KAKAOTALK_COPY_COUPON = "app://kakaotalk/copy_coupon";

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public final Lazy navibarLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.d
        public final Object invoke() {
            return CommerceGiftActivity.K7(this.C);
        }
    });

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public final Lazy left = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.l
        public final Object invoke() {
            return CommerceGiftActivity.I7(this.C);
        }
    });

    /* JADX INFO: renamed from: X2, reason: from kotlin metadata */
    public final Lazy right = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.m
        public final Object invoke() {
            return CommerceGiftActivity.N7(this.C);
        }
    });

    /* JADX INFO: renamed from: P3, reason: from kotlin metadata */
    public final Lazy headerImage = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.n
        public final Object invoke() {
            return CommerceGiftActivity.C7(this.C);
        }
    });

    /* JADX INFO: renamed from: Q3, reason: from kotlin metadata */
    public final Lazy errorLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.o
        public final Object invoke() {
            return CommerceGiftActivity.p7(this.C);
        }
    });

    /* JADX INFO: renamed from: V3, reason: from kotlin metadata */
    public final Lazy errorRetryBtn = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.p
        public final Object invoke() {
            return CommerceGiftActivity.q7(this.C);
        }
    });

    /* JADX INFO: renamed from: X4, reason: from kotlin metadata */
    public final Lazy parent = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.q
        public final Object invoke() {
            return CommerceGiftActivity.L7(this.C);
        }
    });

    /* JADX INFO: renamed from: L5, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.r
        public final Object invoke() {
            return CommerceGiftActivity.r7(this.C);
        }
    });

    /* JADX INFO: renamed from: M5, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.e
        public final Object invoke() {
            return CommerceGiftActivity.M7(this.C);
        }
    });

    /* JADX INFO: renamed from: R5, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.f
        public final Object invoke() {
            return CommerceGiftActivity.Q7(this.C);
        }
    });

    /* JADX INFO: renamed from: S5, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.j
        public final Object invoke() {
            return CommerceGiftActivity.R7(this.C);
        }
    });

    /* JADX INFO: renamed from: V5, reason: from kotlin metadata */
    public final Lazy defaultStatusBarColor = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.k
        public final Object invoke() {
            return Integer.valueOf(CommerceGiftActivity.o7(this.C));
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.CommerceGiftActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\bL\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0006R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0006R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0006R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0006R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0006R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0006R\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0006R\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0006R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0006R\u0014\u0010.\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0006R\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0006R\u0014\u00102\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00103\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0006R\u0014\u00104\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0006R\u0014\u00105\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0006R\u0014\u00106\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0006R\u0014\u00107\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0006R\u0014\u00108\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0006R\u0014\u00109\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0006R\u0014\u0010:\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0006R\u0014\u0010<\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u0006R\u0014\u0010>\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\u0006R\u0014\u0010@\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\u0006R\u0014\u0010B\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u0006R\u0014\u0010D\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0006R\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u0006R\u0014\u0010F\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0006R\u0014\u0010G\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u0006R\u0014\u0010H\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0006R\u0014\u0010I\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u0006R\u0014\u0010J\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0006R\u0014\u0010K\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u0006R\u0014\u0010L\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u0006R\u0014\u0010N\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\u0006R\u0014\u0010P\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\u0006R\u0014\u0010R\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0006R\u0014\u0010S\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0006R\u0014\u0010T\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\u0006R\u0014\u0010U\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\u0006R\u0014\u0010V\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0006R\u0014\u0010W\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\u0006¨\u0006X"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftActivity$a;", "", "<init>", "()V", "", "INPUT_CHANNEL_MINI_WEB_BANNER", "I", "a", "()I", "REQUEST_ACCOUNT_SETTING", "RE_AUTH_RESULT_CODE", "REFRESH_RESULT_CODE", "", "INTENT_KEY_INPUT_CHANNEL_ID", "Ljava/lang/String;", "INTENT_KEY_NICKNAME", "INTENT_KEY_CHATROOM_ID", "INTENT_KEY_FRIEND_ID", "INTENT_KEY_SOURCE_URL", "INTENT_KEY_RECEIVERS_INFO", "INTENT_KEY_INTICKER_ID", "INTENT_KEY_BBADGE_CHAT_ID", "INTENT_KEY_BBADGE", "INTENT_KEY_PROFILE_FRIEND_TYPE", "INTENT_KEY_PROFILE_AB_TEST_GROUP_KEY", "INPUT_CHANNEL_PROFILE", "INPUT_CHANNEL_UNKNOWN", "INPUT_CHANNEL_CHATROOM_PROFILE", "INPUT_CHANNEL_CHATROOM_PLUS", "INPUT_CHANNEL_MORE", "INPUT_CHANNEL_CHATROOM_MESSAGE", "INPUT_CHANNEL_SETTING_GIFTBOX", "INPUT_CHANNEL_SHORT_CUT", "INPUT_CHANNEL_SHORT_CUT_HOME", "INPUT_CHANNEL_OPENCHAT_MULTI_GIFT_MESSAGE", "INPUT_CHANNEL_OPENCHAT_DIRECT_GIFT_MESSAGE", "INPUT_CHANNEL_OPENCHAT_OPEN_PROFILE", "INPUT_CHANNEL_OPENCHAT_MULTI_PROFILE", "INPUT_CHANNEL_OPENCHAT_MULTI_PLUS", "INPUT_CHANNEL_OPENCHAT_DIRECT_PROFILE", "INPUT_CHANNEL_OPENCHAT_DIRECT_TALK_PROFILE", "INPUT_CHANNEL_OPENCHAT_MULTI_TALK_PROFILE", "INPUT_CHANNEL_OPENCHAT_DIRECT_PLUS", "INPUT_CHANNEL_BIRTHDAY_FRIEND_TAB", "INPUT_CHANNEL_BIRTHDAY_FRIEND_TAB_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TODAY", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TODAY_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_MORE_PAST", "INPUT_CHANNEL_BIRTHDAY_MORE_PAST_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_MORE_YESTERDAY", "INPUT_CHANNEL_BIRTHDAY_MORE_YESTERDAY_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_MORE_TODAY", "INPUT_CHANNEL_BIRTHDAY_MORE_TODAY_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_MORE_TOMORROW", "INPUT_CHANNEL_BIRTHDAY_MORE_TOMORROW_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_MORE_FUTURE", "INPUT_CHANNEL_BIRTHDAY_MORE_FUTURE_THANKFUL", "INPUT_CHANNEL_BIRTHDAY_PROFILE_PAST_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_PAST_THANKFUL_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_YESTERDAY_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_YESTERDAY_THANKFUL_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TODAY_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TODAY_THANKFUL_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TOMORROW_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_TOMORROW_THANKFUL_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_FUTURE_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_BIRTHDAY_PROFILE_FUTURE_THANKFUL_FROM_BIRTHDAY_VIEW", "INPUT_CHANNEL_CHATLOG_TO_PROFILE", "INPUT_CHANNEL_CHATROOM_SIDE_TO_PROFILE", "INPUT_CHANNEL_CHATROOM_TO_PROFILE", "INPUT_CHANNEL_POST_TO_PROFILE", "INPUT_CHANNEL_SHORTFORM_TO_PROFILE", "INPUT_CHANNEL_FRIEND_UPDATED_LIST", "INPUT_CHANNEL_FRIEND_LIST_BIRTHDAY_THANKFUL", "INPUT_CHANNEL_FRIEND_LIST_BIRTHDAY", "INPUT_CHANNEL_FRIEND_BIRTHDAY_LIST_THANKFUL_FROM_FEED", "INPUT_CHANNEL_FRIEND_BIRTHDAY_LIST_THANKFUL_FROM_FRIEND_LIST", "INPUT_CHANNEL_FRIEND_BIRTHDAY_LIST_FROM_FEED", "INPUT_CHANNEL_FRIEND_BIRTHDAY_LIST_FROM_FRIEND_LIST", "INPUT_CHANNEL_FRIEND_LIST", "INPUT_CHANNEL_FRIEND_FEED", "INPUT_CHANNEL_FRIEND_FEED_SUGGEST_BIRTHDAY", "INPUT_CHANNEL_RANDOM_OPENCHAT_MULTI", "INPUT_CHANNEL_RANDOM_CHAT_MULTI", "INPUT_CHANNEL_CALENDAR_DAILY_EVENT", "INPUT_CHANNEL_CALENDAR_CUSTOM_BIRTHDAY_EVENT", "INPUT_CHANNEL_CALENDAR_BIRTHDAY_MANAGE", "INPUT_CHANNEL_SHAKE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return CommerceGiftActivity.Z5;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceGiftActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftActivity$b;", "Lpp/e;", "<init>", "(Lcom/kakao/talk/commerce/ui/gift/CommerceGiftActivity;)V", "", "skipWaitingDialog", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends C3042e {
        public b() {
            super(CommerceGiftActivity.this.A5(), CommerceGiftActivity.this, ((g) CommerceGiftActivity.this).N, CommerceGiftActivity.this.v7(), CommerceGiftActivity.this.z7());
        }

        public boolean skipWaitingDialog() {
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftActivity.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/kakao/talk/commerce/ui/gift/CommerceGiftActivity$c", "Lrp/L;", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "failingUrl", "p", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c extends L {

        /* JADX INFO: compiled from: CommerceGiftActivity.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kakao/talk/commerce/ui/gift/CommerceGiftActivity$c$a", "Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;", "", "targetHost", "", "ignoreClosePrams", "(Ljava/lang/String;)Z", "", "onWebviewFinish", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements WebViewHelper.UrlProcessResultListener {
            public final /* synthetic */ CommerceGiftActivity C;

            public a(CommerceGiftActivity commerceGiftActivity) {
                this.C = commerceGiftActivity;
            }

            public boolean ignoreClosePrams(String targetHost) {
                return Intrinsics.e(targetHost, C0710j.Y);
            }

            public void onWebviewFinish() {
                this.C.finish();
            }
        }

        public c() {
            super(CommerceGiftActivity.this, null, null, 6, null);
        }

        public static final Unit A(Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "dialog");
            dialog.cancel();
            return Unit.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void x(CommerceGiftActivity commerceGiftActivity, c cVar, View view) {
            ProgressBar progressBar = ((g) commerceGiftActivity).N;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            Intent intent = commerceGiftActivity.getIntent();
            Intrinsics.i(intent, "getIntent(...)");
            commerceGiftActivity.o6(intent);
            cVar.r(false);
            commerceGiftActivity.u7().setOnClickListener(null);
        }

        public static final void y(CommerceGiftActivity commerceGiftActivity) {
            ProgressBar progressBar = ((g) commerceGiftActivity).N;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }

        public static final Unit z(CommerceGiftActivity commerceGiftActivity, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "dialog");
            commerceGiftActivity.z5();
            dialog.dismiss();
            return Unit.a;
        }

        @Override // rp.L, ry0.AbstractC3058u
        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            if (CommerceGiftActivity.this.D5() == null) {
                return;
            }
            ProgressBar progressBar = ((g) CommerceGiftActivity.this).N;
            if (progressBar != null) {
                final CommerceGiftActivity commerceGiftActivity = CommerceGiftActivity.this;
                progressBar.postDelayed(new Runnable() { // from class: rp.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        CommerceGiftActivity.c.y(commerceGiftActivity);
                    }
                }, 300L);
            }
            if (getIsErrorOccurred()) {
                CommerceGiftActivity.this.J7();
                CommerceGiftActivity.this.t7().setVisibility(0);
            } else {
                if (CommerceGiftActivity.this.y7().getVisibility() != 0) {
                    CommerceGiftActivity.this.n7(url);
                }
                CommerceGiftActivity.this.t7().setVisibility(8);
            }
        }

        @Override // rp.L, ry0.AbstractC3058u
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            if (CommerceGiftActivity.this.D5() != null && CommerceGiftActivity.this.y7().getVisibility() == 0) {
                CommerceGiftActivity.this.n7(url);
            }
        }

        @Override // rp.L
        public void p(String failingUrl) {
            Intrinsics.j(failingUrl, "failingUrl");
            super.p(failingUrl);
            CommerceGiftActivity.this.J7();
            CommerceGiftActivity.this.t7().setVisibility(0);
            Button buttonU7 = CommerceGiftActivity.this.u7();
            final CommerceGiftActivity commerceGiftActivity = CommerceGiftActivity.this;
            buttonU7.setOnClickListener(new View.OnClickListener() { // from class: rp.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommerceGiftActivity.c.x(commerceGiftActivity, this, view);
                }
            });
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context, com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, com.kakao.talk.commerce.ui.gift.CommerceGiftActivity] */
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
        @Override // rp.L, ry0.AbstractC3058u
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            String host;
            String host2;
            C0627j c0627j;
            if ((request != null ? request.getUrl() : null) == null) {
                return false;
            }
            Objects.toString(request.getUrl());
            Uri url = request.getUrl();
            if (url.isHierarchical() && url.getBooleanQueryParameter("splash", false) && (host2 = url.getHost()) != null && s.I(host2, ".kakao.com", false, 2, (Object) null)) {
                String cookie = CookieManager.getInstance().getCookie(url.toString());
                Intrinsics.i(cookie, "getCookie(...)");
                List<String> listO = new Regex(";").o(cookie, 0);
                C0623f c0623f = C0623f.a;
                String strE = c0623f.e(listO, "_kcg_sp_i_");
                String strE2 = c0623f.e(listO, "_kcg_sp_d_");
                if (strE != null && (c0627j = CommerceGiftActivity.this.commerceGiftSplashHelper) != null) {
                    c0627j.f(new C0627j.GiftSplashData(strE, strE2 != null ? Long.parseLong(strE2) * ((long) 1000) : 5000L));
                }
            }
            String scheme = url.getScheme();
            if (scheme != null && scheme.hashCode() == 96801 && scheme.equals("app") && Intrinsics.e(url.getHost(), "gift")) {
                List<String> pathSegments = url.getPathSegments();
                Intrinsics.i(pathSegments, "getPathSegments(...)");
                String str = (String) CollectionsKt.getOrNull(pathSegments, 0);
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -895866265) {
                        if (iHashCode != 269546842) {
                            if (iHashCode == 1743806995 && str.equals("setBackgroundColor")) {
                                String queryParameter = url.getQueryParameter("value");
                                if (queryParameter == null) {
                                    queryParameter = "";
                                }
                                boolean zM7 = CommerceGiftActivity.this.m7("#" + queryParameter);
                                BaseCommerceWebView baseCommerceWebViewD5 = CommerceGiftActivity.this.D5();
                                if (baseCommerceWebViewD5 != null) {
                                    Intrinsics.g(url);
                                    baseCommerceWebViewD5.b(g(url), String.valueOf(zM7));
                                }
                                return true;
                            }
                        } else if (str.equals("screencapture")) {
                            List<String> pathSegments2 = url.getPathSegments();
                            Intrinsics.i(pathSegments2, "getPathSegments(...)");
                            String str2 = (String) CollectionsKt.getOrNull(pathSegments2, 1);
                            if (Intrinsics.e(str2, "lock")) {
                                CommerceGiftActivity.this.getWindow().addFlags(8192);
                            } else if (Intrinsics.e(str2, "unlock")) {
                                CommerceGiftActivity.this.getWindow().clearFlags(8192);
                            }
                            return true;
                        }
                    } else if (str.equals("splash")) {
                        List<String> pathSegments3 = url.getPathSegments();
                        Intrinsics.i(pathSegments3, "getPathSegments(...)");
                        String str3 = (String) CollectionsKt.getOrNull(pathSegments3, 1);
                        if (Intrinsics.e(str3, "show")) {
                            String queryParameter2 = url.getQueryParameter("image");
                            if (queryParameter2 == null || (host = Uri.parse(queryParameter2).getHost()) == null) {
                                return true;
                            }
                            if (!s.I(host, "gift.kakao.com", false, 2, (Object) null) && !s.I(host, "gift-talk.kakao.com", false, 2, (Object) null)) {
                                return true;
                            }
                            String queryParameter3 = url.getQueryParameter("duration");
                            if (queryParameter3 == null) {
                                queryParameter3 = "5";
                            }
                            long j = Long.parseLong(queryParameter3) * ((long) 1000);
                            C0627j c0627j2 = CommerceGiftActivity.this.commerceGiftSplashHelper;
                            if (c0627j2 != null) {
                                c0627j2.f(new C0627j.GiftSplashData(queryParameter2, j));
                            }
                            return true;
                        }
                        if (Intrinsics.e(str3, "hide")) {
                            C0627j c0627j3 = CommerceGiftActivity.this.commerceGiftSplashHelper;
                            if (c0627j3 != null) {
                                c0627j3.e();
                            }
                            return true;
                        }
                    }
                }
            }
            ?? r4 = CommerceGiftActivity.this;
            String string = url.toString();
            Intrinsics.i(string, "toString(...)");
            if (r4.t6(r4, string, new a(CommerceGiftActivity.this))) {
                return true;
            }
            CommerceGiftActivity commerceGiftActivity = CommerceGiftActivity.this;
            Intrinsics.g(url);
            if (commerceGiftActivity.P7(url, CommerceGiftActivity.this.APP_KAKAOTALK_REAUTH_SCHEME)) {
                CommerceGiftActivity.this.z6();
                return true;
            }
            CommerceGiftActivity commerceGiftActivity2 = CommerceGiftActivity.this;
            if (commerceGiftActivity2.P7(url, commerceGiftActivity2.APP_KAKAOTALK_CLOSE_SCHEME)) {
                CommerceGiftActivity.this.setResult(0);
                CommerceGiftActivity.this.z5();
                return true;
            }
            CommerceGiftActivity commerceGiftActivity3 = CommerceGiftActivity.this;
            if (commerceGiftActivity3.P7(url, commerceGiftActivity3.APP_KAKAOTALK_CONFIRM_CLOSE_SCHEME)) {
                b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, CommerceGiftActivity.this, null, 2, null);
                b.a aVarV = aVarD.E(2132021179).v(false);
                final CommerceGiftActivity commerceGiftActivity4 = CommerceGiftActivity.this;
                aVarV.S(2132017165, new Function2() { // from class: rp.t
                    public final Object invoke(Object obj, Object obj2) {
                        return CommerceGiftActivity.c.z(commerceGiftActivity4, (Dialog) obj, obj2);
                    }
                }).G(2132017156, new Function2() { // from class: rp.u
                    public final Object invoke(Object obj, Object obj2) {
                        return CommerceGiftActivity.c.A((Dialog) obj, obj2);
                    }
                });
                aVarD.k0();
                return true;
            }
            CommerceGiftActivity commerceGiftActivity5 = CommerceGiftActivity.this;
            if (commerceGiftActivity5.P7(url, commerceGiftActivity5.APP_KAKAOTALK_BACK)) {
                CommerceGiftActivity.this.j6();
                return true;
            }
            CommerceGiftActivity commerceGiftActivity6 = CommerceGiftActivity.this;
            if (commerceGiftActivity6.P7(url, commerceGiftActivity6.APP_KAKAOTALK_OPEN_SCHEME)) {
                String queryParameter4 = url.getQueryParameter("url");
                String queryParameter5 = url.getQueryParameter("title");
                String queryParameter6 = url.getQueryParameter("refresh");
                String queryParameter7 = url.getQueryParameter("useCloseCallback");
                if (queryParameter7 != null && (s.J(queryParameter7, "true", true) || s.J(queryParameter7, "false", true))) {
                    CommerceGiftActivity.this.A6(Boolean.parseBoolean(queryParameter7));
                }
                CommerceGiftActivity commerceGiftActivity7 = CommerceGiftActivity.this;
                String string2 = url.toString();
                Intrinsics.i(string2, "toString(...)");
                commerceGiftActivity7.O7(string2, CommerceGiftActivity.this.f6(), CommerceGiftSubActivity.INSTANCE.a(CommerceGiftActivity.this, queryParameter4, queryParameter5, t.m(queryParameter6, "true")));
                return true;
            }
            CommerceGiftActivity commerceGiftActivity8 = CommerceGiftActivity.this;
            if (commerceGiftActivity8.P7(url, commerceGiftActivity8.APP_KAKAOTALK_COPY_COUPON)) {
                String queryParameter8 = url.getQueryParameter("pinNumber");
                A2 a2 = A2.a;
                Context baseContext = CommerceGiftActivity.this.getBaseContext();
                Intrinsics.i(baseContext, "getBaseContext(...)");
                a2.k(baseContext, queryParameter8, 2132021236);
                return true;
            }
            CommerceGiftActivity commerceGiftActivity9 = CommerceGiftActivity.this;
            if (commerceGiftActivity9.P7(url, commerceGiftActivity9.APP_KAKAOTALK_OPEN_URL_SCHEME)) {
                CommerceGiftActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url.getQueryParameter("url"))));
                return true;
            }
            CommerceGiftActivity commerceGiftActivity10 = CommerceGiftActivity.this;
            if (!commerceGiftActivity10.P7(url, commerceGiftActivity10.HOOKING_ACCOUNT_SETTING)) {
                return super.shouldOverrideUrlLoading(view, request);
            }
            com.kakao.talk.activity.a.a.o(CommerceGiftActivity.this, 1);
            return true;
        }
    }

    static {
        d.Companion companion = d.INSTANCE;
        d dVarA = companion.a();
        d dVar = d.Sandbox;
        Y5 = dVarA == dVar ? 586 : 8195;
        Z5 = companion.a() == dVar ? 9298 : 10881;
    }

    private final ProtectionLayout A7() {
        Object value = this.protectionLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ProtectionLayout) value;
    }

    public static final ImageView C7(CommerceGiftActivity commerceGiftActivity) {
        return (ImageView) commerceGiftActivity.findViewById(2131366532);
    }

    public static final void F7(CommerceGiftActivity commerceGiftActivity, View view) {
        commerceGiftActivity.j6();
    }

    public static final void G7(CommerceGiftActivity commerceGiftActivity, View view) {
        commerceGiftActivity.z5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void H7(CommerceGiftActivity commerceGiftActivity, View view) {
        commerceGiftActivity.B6(true);
        Intent intent = commerceGiftActivity.getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        commerceGiftActivity.p6(intent);
    }

    public static final ImageView I7(CommerceGiftActivity commerceGiftActivity) {
        return (ImageView) commerceGiftActivity.findViewById(2131362140);
    }

    public static final LinearLayout K7(CommerceGiftActivity commerceGiftActivity) {
        return (LinearLayout) commerceGiftActivity.findViewById(2131365427);
    }

    public static final ViewGroup L7(CommerceGiftActivity commerceGiftActivity) {
        return (ViewGroup) commerceGiftActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout M7(CommerceGiftActivity commerceGiftActivity) {
        return commerceGiftActivity.findViewById(2131366051);
    }

    public static final ImageView N7(CommerceGiftActivity commerceGiftActivity) {
        return (ImageView) commerceGiftActivity.findViewById(2131362567);
    }

    public static final b Q7(CommerceGiftActivity commerceGiftActivity) {
        return commerceGiftActivity.new b();
    }

    public static final c R7(CommerceGiftActivity commerceGiftActivity) {
        return commerceGiftActivity.new c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int o7(CommerceGiftActivity commerceGiftActivity) {
        return commerceGiftActivity.getWindow().getStatusBarColor();
    }

    public static final LinearLayout p7(CommerceGiftActivity commerceGiftActivity) {
        return (LinearLayout) commerceGiftActivity.findViewById(2131366530);
    }

    public static final Button q7(CommerceGiftActivity commerceGiftActivity) {
        return (Button) commerceGiftActivity.findViewById(2131366531);
    }

    public static final FrameLayout r7(CommerceGiftActivity commerceGiftActivity) {
        return (FrameLayout) commerceGiftActivity.findViewById(2131363993);
    }

    private final int s7() {
        return ((Number) this.defaultStatusBarColor.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout v7() {
        Object value = this.fullScreenView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: B5, reason: from getter */
    public ViewGroup getCommerceCommonErrorRefreshView() {
        return this.commerceCommonErrorRefreshView;
    }

    public final ImageView B7() {
        Object value = this.right.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        z7().setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5, reason: from getter */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return this.commerceCommonNativeHeaderView;
    }

    public final void D7() {
        this.splashLayout = (ViewGroup) findViewById(2131362907);
        this.splashImageView = (ImageView) findViewById(2131366685);
        this.splashLogoImageView = (ImageView) findViewById(2131366686);
        this.commerceGiftSplashHelper = new C0627j(z7(), this.splashLayout, this.splashImageView, this.splashLogoImageView);
    }

    public final void E7() {
        x7().setOnClickListener(new View.OnClickListener() { // from class: rp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceGiftActivity.F7(this.C, view);
            }
        });
        B7().setOnClickListener(new View.OnClickListener() { // from class: rp.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceGiftActivity.G7(this.C, view);
            }
        });
        w7().setOnClickListener(new View.OnClickListener() { // from class: rp.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceGiftActivity.H7(this.C, view);
            }
        });
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        return (AbstractC3058u) this.webViewClient.getValue();
    }

    public final void J7() {
        y7().setVisibility(0);
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            x7().setVisibility(4);
        } else {
            x7().setVisibility(0);
        }
    }

    public final void O7(String url, q.c<Intent> launcher, Intent intent) {
        if (launcher != null) {
            try {
                launcher.b(intent);
            } catch (IllegalStateException e) {
                String stringExtra = intent.getStringExtra("url");
                InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("GiftLauncher - isAvailable:" + w4() + ", url:" + url + ", sourceUrl:" + stringExtra, e), null, 2, null);
            }
        }
    }

    public final boolean P7(Uri uri, String str) {
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        return s.Y(string, str, false, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.d(0, 0), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    public int a5() {
        return 2131561542;
    }

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity
    /* JADX INFO: renamed from: l6, reason: from getter */
    public boolean getIsGiftMini() {
        return this.isGiftMini;
    }

    public final boolean m7(String color) {
        Intrinsics.j(color, "color");
        return setStatusBarColor((Intrinsics.e(color, "default") || color.length() == 0) ? s7() : Color.parseColor(color));
    }

    public final void n7(String url) {
        Uri uri;
        if (url == null || (uri = Uri.parse(url)) == null) {
            return;
        }
        y7().setVisibility(!C0625h.a.f(uri) && !Intrinsics.e(uri.getHost(), C0710j.R) && !A5().i2(uri.getHost()) ? 0 : 8);
        if (y7().getVisibility() == 0) {
            CustomWebView customWebViewD5 = D5();
            if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
                x7().setVisibility(4);
            } else {
                x7().setVisibility(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        D7();
        P5(D5());
        E7();
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        o6(intent);
        h.b(A7(), getStatusBarColor(), 0, 2, null);
    }

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onDestroy() {
        this.commerceGiftSplashHelper = null;
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setStatusBarColor(int color) {
        h.a(A7(), color, 0);
        new Z0(getWindow(), getWindow().getDecorView()).d(a.a(color));
        return true;
    }

    public final LinearLayout t7() {
        Object value = this.errorLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final Button u7() {
        Object value = this.errorRetryBtn.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (Button) value;
    }

    public final ImageView w7() {
        Object value = this.headerImage.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView x7() {
        Object value = this.left.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }

    public final LinearLayout y7() {
        Object value = this.navibarLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ViewGroup z7() {
        Object value = this.parent.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ViewGroup) value;
    }
}

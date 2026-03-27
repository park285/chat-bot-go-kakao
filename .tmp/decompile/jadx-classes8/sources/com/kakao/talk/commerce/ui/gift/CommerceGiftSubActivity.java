package com.kakao.talk.commerce.ui.gift;

import S2.L0;
import S2.h;
import Sz0.t;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.activity.a;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.CommerceGiftSubActivity;
import com.kakao.talk.util.i;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.WebViewHelper;
import iy0.s;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.H;
import n.r;
import ry0.AbstractC3052o;
import ry0.AbstractC3058u;
import ry0.C0623f;
import ry0.C0625h;
import ry0.C0710j;
import ry0.C3040c;
import ry0.C3042e;

/* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 k2\u00020\u0001:\u0003lmnB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J)\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010(R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00100\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00100\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00100\u001a\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010'R\u001c\u0010W\u001a\u0004\u0018\u00010R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010Z\u001a\u0004\u0018\u00010R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010T\u001a\u0004\bY\u0010VR\u001b\u0010_\u001a\u00020[8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\\\u00100\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\ba\u00100\u001a\u0004\bb\u0010cR\u0014\u0010g\u001a\u00020 8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006o"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity;", "Lpp/o;", "<init>", "()V", "", "title", "", "G6", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Q4", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "result", "M6", "Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$c;", "reason", "y6", "(Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$c;)V", "finish", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "Z5", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Z", "Ljava/lang/String;", "GIFT_APP_OPEN", "V0", "GIFT_APP_CLOSE", "i1", "GIFT_APP_RE_AUTH", "Landroid/widget/ImageView;", "x1", "Lkotlin/Lazy;", "z6", "()Landroid/widget/ImageView;", "backIv", "y1", "A6", "closeIv", "Landroid/widget/TextView;", "A1", "F6", "()Landroid/widget/TextView;", "titleTv", "Landroid/widget/LinearLayout;", "B1", "B6", "()Landroid/widget/LinearLayout;", "errorLayout", "Landroid/widget/Button;", "C1", "C6", "()Landroid/widget/Button;", "errorRetryBtn", "Q1", "D6", "()Landroid/view/View;", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "V1", "E6", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "", "X1", "isRefresh", "Landroid/view/ViewGroup;", "i2", "Landroid/view/ViewGroup;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "x2", "C5", "commerceCommonNativeHeaderView", "Lpp/e;", "y2", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "A2", "G5", "()Lpp/u;", "webViewClient", "a5", "()I", "layoutRes", "d5", "()Z", "isUseBaseLayout", "B2", "a", "c", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceGiftSubActivity extends AbstractC3052o {

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int C2 = 8;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public boolean isRefresh;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final ViewGroup commerceCommonErrorRefreshView;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final ViewGroup commerceCommonNativeHeaderView;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final String GIFT_APP_OPEN = "app://kakaotalk/open";

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final String GIFT_APP_CLOSE = "app://kakaotalk/close";

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final String GIFT_APP_RE_AUTH = "app://kakaotalk/re_auth";

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy backIv = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.z
        public final Object invoke() {
            return CommerceGiftSubActivity.u6(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy closeIv = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.A
        public final Object invoke() {
            return CommerceGiftSubActivity.v6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy titleTv = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.B
        public final Object invoke() {
            return CommerceGiftSubActivity.N6(this.C);
        }
    });

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final Lazy errorLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.C
        public final Object invoke() {
            return CommerceGiftSubActivity.w6(this.C);
        }
    });

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final Lazy errorRetryBtn = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.D
        public final Object invoke() {
            return CommerceGiftSubActivity.x6(this.C);
        }
    });

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.E
        public final Object invoke() {
            return CommerceGiftSubActivity.K6(this.C);
        }
    });

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.F
        public final Object invoke() {
            return CommerceGiftSubActivity.L6(this.C);
        }
    });

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.G
        public final Object invoke() {
            return CommerceGiftSubActivity.O6(this.C);
        }
    });

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: rp.H
        public final Object invoke() {
            return CommerceGiftSubActivity.P6(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.CommerceGiftSubActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "title", "", "isRefresh", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Landroid/content/Intent;", "INTERNAL_ACCOUNT_SETTING", "Ljava/lang/String;", "", "REQUEST_ACCOUNT_SETTING", "I", "EXTRA_URL", "EXTRA_TITLE", "EXTRA_REFRESH", "EXTRA_RESULT", "CLOSE_SUB_WEB_VIEW_EVENT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String url, String title, boolean isRefresh) {
            Intent intent = new Intent(context, (Class<?>) CommerceGiftSubActivity.class);
            intent.putExtra("url", url);
            intent.putExtra("title", title);
            intent.putExtra("refresh", isRefresh);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$b;", "Lpp/e;", "Landroid/content/Context;", "context", "Landroid/widget/ProgressBar;", "progressBar", "<init>", "(Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity;Landroid/content/Context;Landroid/widget/ProgressBar;)V", "Landroid/webkit/WebView;", "view", "", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "", "progress", "", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends C3042e {
        public final /* synthetic */ CommerceGiftSubActivity N;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CommerceGiftSubActivity commerceGiftSubActivity, Context context, ProgressBar progressBar) {
            super(commerceGiftSubActivity.A5(), commerceGiftSubActivity, progressBar, null, null, 24, null);
            Intrinsics.j(context, "context");
            this.N = commerceGiftSubActivity;
        }

        @Override // ry0.C3042e
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            return false;
        }

        public void onProgressChanged(WebView view, int progress) {
            ProgressBar progressBar;
            Intrinsics.j(view, "view");
            super.onProgressChanged(view, progress);
            if (this.N.B6().getVisibility() != 0 || (progressBar = ((g) this.N).N) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$c;", "", "<init>", "(Ljava/lang/String;I)V", "RE_AUTH", "CLOSE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c RE_AUTH = new c("RE_AUTH", 0);
        public static final c CLOSE = new c("CLOSE", 1);

        private static final /* synthetic */ c[] $values() {
            return new c[]{RE_AUTH, CLOSE};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        }

        private c(String str, int i) {
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.RE_AUTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: CommerceGiftSubActivity.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\nJ-\u0010\u0012\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001c\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0006R\u0016\u0010*\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010)¨\u0006+"}, d2 = {"com/kakao/talk/commerce/ui/gift/CommerceGiftSubActivity$e", "Lpp/u;", "", "failingUrl", "", "q", "(Ljava/lang/String;)V", "url", "", "isBaseUrl", "(Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "shouldLoadNative", "Landroid/webkit/WebView;", "view", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "errorCode", "description", "onReceivedError", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "e", "Z", "isErrorOccurred", "()Z", "setErrorOccurred", "(Z)V", "f", "Ljava/lang/String;", "getPreUrl", "setPreUrl", "preUrl", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e extends AbstractC3058u {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean isErrorOccurred;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public String preUrl;

        public e(C3040c c3040c) {
            super(c3040c, null, null, null, 14, null);
            this.preUrl = "";
        }

        private final void q(final String failingUrl) {
            CommerceGiftSubActivity.this.B6().setVisibility(0);
            Button buttonC6 = CommerceGiftSubActivity.this.C6();
            final CommerceGiftSubActivity commerceGiftSubActivity = CommerceGiftSubActivity.this;
            buttonC6.setOnClickListener(new View.OnClickListener() { // from class: rp.J
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommerceGiftSubActivity.e.r(commerceGiftSubActivity, failingUrl, view);
                }
            });
            CommerceGiftSubActivity.this.F6().setVisibility(4);
        }

        public static final void r(CommerceGiftSubActivity commerceGiftSubActivity, String str, View view) {
            BaseCommerceWebView baseCommerceWebViewD5 = commerceGiftSubActivity.D5();
            if (baseCommerceWebViewD5 != null) {
                baseCommerceWebViewD5.loadUrl(str);
            }
        }

        public static final void s(CommerceGiftSubActivity commerceGiftSubActivity) {
            ProgressBar progressBar = ((g) commerceGiftSubActivity).N;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }

        @Override // ry0.AbstractC3058u
        public WebView e() {
            return CommerceGiftSubActivity.this.D5();
        }

        public String getBaseUrlHost() {
            return C0710j.X;
        }

        public boolean isBaseUrl(String url) {
            Uri uri;
            if (url == null || (uri = Uri.parse(url)) == null) {
                return false;
            }
            return C0625h.a.f(uri);
        }

        @Override // ry0.AbstractC3058u
        public void onPageFinished(WebView webView, String url) {
            View currentFocus;
            IBinder windowToken;
            super.onPageFinished(webView, url);
            this.preUrl = "";
            if (CommerceGiftSubActivity.this.D5() == null) {
                return;
            }
            CustomWebView customWebViewD5 = CommerceGiftSubActivity.this.D5();
            if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
                CommerceGiftSubActivity.this.z6().setVisibility(4);
            } else {
                CommerceGiftSubActivity.this.z6().setVisibility(0);
            }
            if (!this.isErrorOccurred) {
                CommerceGiftSubActivity.this.B6().setVisibility(8);
                CommerceGiftSubActivity.this.F6().setVisibility(0);
            }
            ProgressBar progressBar = ((g) CommerceGiftSubActivity.this).N;
            if (progressBar != null) {
                final CommerceGiftSubActivity commerceGiftSubActivity = CommerceGiftSubActivity.this;
                progressBar.postDelayed(new Runnable() { // from class: rp.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        CommerceGiftSubActivity.e.s(commerceGiftSubActivity);
                    }
                }, 500L);
            }
            Object systemService = CommerceGiftSubActivity.this.getSystemService("input_method");
            Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (!inputMethodManager.isActive() || (currentFocus = CommerceGiftSubActivity.this.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }

        @Override // ry0.AbstractC3058u
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            if (url == null) {
                return;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.i(locale, "getDefault(...)");
            String lowerCase = url.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            String str = this.preUrl;
            Locale locale2 = Locale.getDefault();
            Intrinsics.i(locale2, "getDefault(...)");
            String lowerCase2 = str.toLowerCase(locale2);
            Intrinsics.i(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.e(lowerCase, lowerCase2)) {
                return;
            }
            this.isErrorOccurred = false;
            this.preUrl = url;
        }

        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            this.isErrorOccurred = true;
            if (failingUrl != null) {
                q(failingUrl);
            }
        }

        public boolean shouldLoadNative(String url) {
            Intrinsics.j(url, "url");
            return !i.f0.matcher(url).matches();
        }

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
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url == null) {
                return false;
            }
            if (url.length() > 0) {
                C0623f c0623f = C0623f.a;
                if (c0623f.g(Uri.parse(url))) {
                    c0623f.i(CommerceGiftSubActivity.this.D5(), url);
                    return true;
                }
            }
            Uri uri = Uri.parse(url);
            String scheme = uri.getScheme();
            if (scheme != null && scheme.hashCode() == 96801 && scheme.equals("app") && Intrinsics.e(uri.getHost(), "gift")) {
                List<String> pathSegments = uri.getPathSegments();
                Intrinsics.i(pathSegments, "getPathSegments(...)");
                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments, 0), "sub")) {
                    List<String> pathSegments2 = uri.getPathSegments();
                    Intrinsics.i(pathSegments2, "getPathSegments(...)");
                    if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments2, 1), "closeWebView")) {
                        CommerceGiftSubActivity.this.M6(uri.getQueryParameter("response"));
                        return true;
                    }
                }
            }
            if (s.Y(url, CommerceGiftSubActivity.this.GIFT_APP_OPEN, false, 2, (Object) null)) {
                String queryParameter = Uri.parse(url).getQueryParameter("url");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                BaseCommerceWebView baseCommerceWebViewD5 = CommerceGiftSubActivity.this.D5();
                if (baseCommerceWebViewD5 != null) {
                    baseCommerceWebViewD5.loadUrl(queryParameter);
                }
                return true;
            }
            if (s.Y(url, CommerceGiftSubActivity.this.GIFT_APP_RE_AUTH, false, 2, (Object) null)) {
                CommerceGiftSubActivity.this.y6(c.RE_AUTH);
                return true;
            }
            if (s.Y(url, CommerceGiftSubActivity.this.GIFT_APP_CLOSE, false, 2, (Object) null)) {
                CommerceGiftSubActivity.this.y6(c.CLOSE);
                return true;
            }
            if (!s.Y(url, "kakaotalk://internal/account/setting", false, 2, (Object) null)) {
                return super.shouldOverrideUrlLoading(CommerceGiftSubActivity.this.D5(), url);
            }
            a.a.o(CommerceGiftSubActivity.this, 1500);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout B6() {
        Object value = this.errorLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (LinearLayout) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button C6() {
        Object value = this.errorRetryBtn.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (Button) value;
    }

    private final View D6() {
        Object value = this.parentView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    private final ProtectionLayout E6() {
        Object value = this.protectionLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ProtectionLayout) value;
    }

    public static final void H6(CommerceGiftSubActivity commerceGiftSubActivity, View view) {
        BaseCommerceWebView baseCommerceWebViewD5 = commerceGiftSubActivity.D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    public static final void I6(CommerceGiftSubActivity commerceGiftSubActivity, View view) {
        commerceGiftSubActivity.y6(c.CLOSE);
    }

    public static final boolean J6(View view, MotionEvent motionEvent) {
        Intrinsics.j(view, "v");
        Intrinsics.j(motionEvent, "event");
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    public static final View K6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return commerceGiftSubActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout L6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return commerceGiftSubActivity.findViewById(2131366051);
    }

    public static final TextView N6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return (TextView) commerceGiftSubActivity.findViewById(2131366539);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final b O6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return new b(commerceGiftSubActivity, commerceGiftSubActivity, ((g) commerceGiftSubActivity).N);
    }

    public static final e P6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return commerceGiftSubActivity.new e(commerceGiftSubActivity.A5());
    }

    public static final ImageView u6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return (ImageView) commerceGiftSubActivity.findViewById(2131366535);
    }

    public static final ImageView v6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return (ImageView) commerceGiftSubActivity.findViewById(2131366536);
    }

    public static final LinearLayout w6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return (LinearLayout) commerceGiftSubActivity.findViewById(2131366533);
    }

    public static final Button x6(CommerceGiftSubActivity commerceGiftSubActivity) {
        return (Button) commerceGiftSubActivity.findViewById(2131366534);
    }

    public final ImageView A6() {
        Object value = this.closeIv.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: B5, reason: from getter */
    public ViewGroup getCommerceCommonErrorRefreshView() {
        return this.commerceCommonErrorRefreshView;
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        D6().setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5, reason: from getter */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return this.commerceCommonNativeHeaderView;
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    public final TextView F6() {
        Object value = this.titleTv.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        return (AbstractC3058u) this.webViewClient.getValue();
    }

    public final void G6(String title) {
        z6().setVisibility(4);
        z6().setOnClickListener(new View.OnClickListener() { // from class: rp.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceGiftSubActivity.H6(this.C, view);
            }
        });
        B6().setVisibility(8);
        A6().setOnClickListener(new View.OnClickListener() { // from class: rp.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceGiftSubActivity.I6(this.C, view);
            }
        });
        F6().setText(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M6(String result) {
        if (result != null) {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_RESULT", result);
            setResult(-1, intent);
        }
        z5();
    }

    @Override // ry0.AbstractC3052o
    public void P5(WebView webView) {
        super.P5(webView);
        if (webView == null) {
            return;
        }
        webView.setScrollBarStyle(33554432);
        WebSettings settings = webView.getSettings();
        Intrinsics.i(settings, "getSettings(...)");
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(false);
        settings.setCacheMode(2);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setMixedContentMode(0);
        Y5("Gift-Sub-WebView");
        WebViewHelper.Companion.getInstance().setMixedContentModeToAlwaysAllow(settings);
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: rp.w
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CommerceGiftSubActivity.J6(view, motionEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.d(0, 0), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    @Override // ry0.AbstractC3052o
    public void Z5() {
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            y6(c.CLOSE);
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    public int a5() {
        return 2131561693;
    }

    @Override // ry0.AbstractC3052o
    public boolean d5() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.kakao.talk.activity.d*/.finish();
        overridePendingTransition(2130771980, 2130772131);
    }

    @Override // ry0.AbstractC3052o
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            F5().requestGPSFromLocationSettingResult();
            return;
        }
        if (requestCode != 1500) {
            return;
        }
        if (resultCode != -1) {
            Z5();
            return;
        }
        boolean booleanExtra = false;
        if (data != null && data.hasExtra("isItemStoreSucceedSnapShot")) {
            booleanExtra = data.getBooleanExtra("isItemStoreSucceedSnapShot", false);
        }
        if (!booleanExtra) {
            Z5();
            return;
        }
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 != null) {
            customWebViewD5.reload();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(2130772120, 2130771980);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.isRefresh = getIntent().getBooleanExtra("refresh", false);
        G6(t.s(stringExtra2) ? "" : stringExtra2);
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.loadUrl(stringExtra);
        }
        h.b(E6(), getStatusBarColor(), 0, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y6(c reason) {
        int i = reason == null ? -1 : d.a[reason.ordinal()];
        if (i == 1) {
            setResult(700);
        } else if (i == 2 && this.isRefresh) {
            setResult(701);
        }
        finish();
    }

    public final ImageView z6() {
        Object value = this.backIv.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }
}

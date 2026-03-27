package com.kakao.talk.commerce.ui.makers;

import IZ.a0;
import K20.S0;
import K20.U0;
import K20.W;
import K20.X;
import K20.j;
import K20.k;
import K20.m0;
import K20.v0;
import L00.M;
import S2.Z0;
import Sz0.t;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.insets.ProtectionLayout;
import androidx.lifecycle.N;
import cT.E;
import cT.e0;
import cT.f0;
import cT.l;
import cT.m;
import com.kakao.talk.activity.a;
import com.kakao.talk.commerce.ui.makers.CommerceMakersActivity;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.web.EasyWebActivity;
import com.kakao.talk.web.EasyWebViewLoadBypassBehavior;
import com.kakao.talk.web.h;
import com.kakao.talk.widget.webview.DefaultJavascriptInjector;
import com.kakao.talk.widget.webview.Injectable;
import com.kakao.talk.widget.webview.JavascriptInjector;
import com.kakao.talk.widget.webview.WebViewHelper;
import com.kakao.talk.widget.webview.script.WebViewPromiseScript;
import com.kakao.talk.widget.webview.script.WebViewSignedLocationScript;
import iy0.s;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import n.H;
import n.r;
import ry0.C0710j;
import ry0.C1560c;
import ry0.C3230H;

/* JADX INFO: compiled from: CommerceMakersActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0005UY]ae\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J \u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050#¢\u0006\u0002\b%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020 H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u000200H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0005H\u0014¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0005H\u0014¢\u0006\u0004\b5\u0010\u0003J\u0017\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0014¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b>\u0010\u0013J\u000f\u0010?\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010\u0003J)\u0010C\u001a\u00020\u00052\u0006\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020 2\b\u0010B\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\bC\u0010DR\"\u0010J\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0007R\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006o"}, d2 = {"Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity;", "Lcom/kakao/talk/web/EasyWebActivity;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/TdAppBar;", "", "z7", "(Lcom/kakao/talk/core/ui/widget/TdAppBar;)V", "n7", "x7", "Landroid/content/Intent;", "intent", "", "p7", "(Landroid/content/Intent;)Ljava/lang/String;", "url", "o7", "(Ljava/lang/String;)Ljava/lang/String;", "v7", "(Landroid/content/Intent;)V", "r7", "action", "s7", "Lcom/kakao/talk/widget/webview/JavascriptInjector;", "q7", "()Lcom/kakao/talk/widget/webview/JavascriptInjector;", "Q4", "Landroid/webkit/WebView;", "webView", "failingUrl", "u7", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "getStatusBarColor", "()I", "Lkotlin/Function1;", "Lcom/kakao/talk/web/e;", "Lkotlin/ExtensionFunctionType;", "O6", "()Lkotlin/jvm/functions/Function1;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "color", "", "setStatusBarColor", "(I)Z", "Lcom/kakao/talk/web/k;", "F6", "()Lcom/kakao/talk/web/k;", "H6", "x6", "onDestroy", "Landroid/view/ViewStub;", "headerViewStub", "v6", "(Landroid/view/ViewStub;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onBackPressed", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Y", "Lcom/kakao/talk/core/ui/widget/TdAppBar;", "t7", "()Lcom/kakao/talk/core/ui/widget/TdAppBar;", "B7", "toolbar", "Z", "Ljava/lang/String;", "billingReferer", "V0", "Lcom/kakao/talk/widget/webview/JavascriptInjector;", "javascriptInjector", "LcT/e0;", "i1", "LcT/e0;", "writeExternalMediaPermissionRequestLauncher", "com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$c", "x1", "Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity$c;", "easyWebJavascriptInterface", "com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$f", "y1", "Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity$f;", "easyWebPromiseJavascriptInterface", "com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$b", "A1", "Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity$b;", "commerceMakersJavascriptInterface", "com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$e", "B1", "Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity$e;", "easyWebPageStateDelegate", "com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$d", "C1", "Lcom/kakao/talk/commerce/ui/makers/CommerceMakersActivity$d;", "easyWebPageErrorStateDelegate", "LO20/h;", "Q1", "LO20/h;", "webChromeFileChooserV21", "V1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceMakersActivity extends EasyWebActivity {
    public static final int X1 = 8;
    public static final String i2;
    public static final Pattern x2;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public O20.h webChromeFileChooserV21;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public TdAppBar toolbar;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public String billingReferer = "talk_etc";

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public JavascriptInjector javascriptInjector = q7();

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final e0 writeExternalMediaPermissionRequestLauncher = f0.d(this, (m) null, (eT.e) null, 3, (Object) null);

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final c easyWebJavascriptInterface = new c();

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final f easyWebPromiseJavascriptInterface = new f();

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final b commerceMakersJavascriptInterface = new b();

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final e easyWebPageStateDelegate = new e();

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final d easyWebPageErrorStateDelegate = new d();

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$b", "LK20/g;", "", "close", "()V", "openAccountSetting", "openMakersShortcut", "", "url", "openExternalUrl", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends K20.g {

        /* JADX INFO: compiled from: CommerceMakersActivity.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$b$a", "LIZ/a0$b;", "", "b", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends a0.b<Boolean> {
            public final /* synthetic */ CommerceMakersActivity C;

            public a(CommerceMakersActivity commerceMakersActivity) {
                this.C = commerceMakersActivity;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                Context applicationContext = this.C.getApplicationContext();
                Intrinsics.i(applicationContext, "getApplicationContext(...)");
                jm.e.h(applicationContext, new Intent("android.intent.action.VIEW", Uri.parse("kakaotalk://makers?f=shortcut")), "makers", "카카오메이커스", new jm.c(2131232687));
                return Boolean.TRUE;
            }
        }

        public b() {
            super("kakaoTalk", (K20.c) null, 2, (DefaultConstructorMarker) null);
        }

        public static final void m(CommerceMakersActivity commerceMakersActivity) {
            commerceMakersActivity.r7();
        }

        public static final void n(CommerceMakersActivity commerceMakersActivity, String str) {
            commerceMakersActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.kakao.talk.commerce.ui.makers.CommerceMakersActivity] */
        @JavascriptInterface
        public final void close() {
            CommerceMakersActivity.this.setResult(-1);
            final ?? r2 = CommerceMakersActivity.this;
            r2.runOnUiThread(new Runnable() { // from class: wp.i
                @Override // java.lang.Runnable
                public final void run() {
                    CommerceMakersActivity.b.m(r2);
                }
            });
        }

        @JavascriptInterface
        public final void openAccountSetting() {
            com.kakao.talk.activity.a.a.o(CommerceMakersActivity.this, 100);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Activity, com.kakao.talk.commerce.ui.makers.CommerceMakersActivity] */
        @JavascriptInterface
        public final void openExternalUrl(final String url) {
            final ?? r1 = CommerceMakersActivity.this;
            r1.runOnUiThread(new Runnable() { // from class: wp.j
                @Override // java.lang.Runnable
                public final void run() {
                    CommerceMakersActivity.b.n(r1, url);
                }
            });
        }

        @JavascriptInterface
        public final void openMakersShortcut() {
            a0.a.o(new a(CommerceMakersActivity.this));
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$c", "LK20/g;", "", "canGoBack", "()V", "", "imageUrl", "saveImage", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c extends K20.g {

        /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<String[], E, Unit> {
            public final /* synthetic */ String C;

            public a(String str) {
                this.C = str;
            }

            public final void a(String[] strArr, E e) {
                Intrinsics.j(strArr, "<unused var>");
                Intrinsics.j(e, "resultMap");
                if (e.l()) {
                    try {
                        WebViewHelper companion = WebViewHelper.Companion.getInstance();
                        String strDecode = URLDecoder.decode(this.C, "UTF-8");
                        Intrinsics.i(strDecode, "decode(...)");
                        WebViewHelper.downloadImagesToSdCard$default(companion, strDecode, (String) null, 2, (Object) null);
                    } catch (UnsupportedEncodingException e2) {
                        e2.printStackTrace();
                    }
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((String[]) obj, (E) obj2);
                return Unit.a;
            }
        }

        public c() {
            super("webview", (K20.c) null, 2, (DefaultConstructorMarker) null);
        }

        public static final Unit m(CommerceMakersActivity commerceMakersActivity) {
            WebView webViewA = commerceMakersActivity.b6().g.getTopWindow().a();
            if (commerceMakersActivity.w4() && webViewA.isAttachedToWindow()) {
                webViewA.loadUrl("javascript:window.__canGoBackResult(" + webViewA.canGoBack() + ")");
            }
            return Unit.a;
        }

        public static final void n(CommerceMakersActivity commerceMakersActivity, String str) {
            l.n(commerceMakersActivity.writeExternalMediaPermissionRequestLauncher, (C2.c) null, new a(str), 1, (Object) null);
        }

        @JavascriptInterface
        public final void canGoBack() {
            if (CommerceMakersActivity.this.w4() && CommerceMakersActivity.this.b6().g.getTopWindow().a().isAttachedToWindow()) {
                final CommerceMakersActivity commerceMakersActivity = CommerceMakersActivity.this;
                g(new Function0() { // from class: wp.l
                    public final Object invoke() {
                        return CommerceMakersActivity.c.m(commerceMakersActivity);
                    }
                });
            }
        }

        @JavascriptInterface
        public final void saveImage(final String imageUrl) {
            Intrinsics.j(imageUrl, "imageUrl");
            if (imageUrl.length() == 0) {
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            final CommerceMakersActivity commerceMakersActivity = CommerceMakersActivity.this;
            handler.post(new Runnable() { // from class: wp.k
                @Override // java.lang.Runnable
                public final void run() {
                    CommerceMakersActivity.c.n(commerceMakersActivity, imageUrl);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$d", "Lcom/kakao/talk/web/h;", "Lcom/kakao/talk/web/h$a;", "errorState", "", "E1", "(Lcom/kakao/talk/web/h$a;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements com.kakao.talk.web.h {
        public d() {
        }

        public void E1(h.a errorState) {
            Intrinsics.j(errorState, "errorState");
            errorState.b();
            errorState.a();
            errorState.c();
            WebView webViewA = CommerceMakersActivity.this.b6().g.getTopWindow().a();
            try {
                if (errorState.b() == -10) {
                    try {
                        webViewA.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(errorState.c())));
                        String strC = errorState.c();
                        if (strC != null) {
                            CommerceMakersActivity.this.u7(webViewA, strC);
                            return;
                        }
                        return;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                if (t.b(errorState.c(), "open-bot")) {
                    C1560c.a.j().a(new NonCrashLogException("[bot_network_error]\n" + errorState.b() + " " + errorState.a() + " " + errorState.c()), null);
                }
            } catch (Exception unused2) {
            }
            String strC2 = errorState.c();
            if (strC2 != null) {
                CommerceMakersActivity.this.u7(webViewA, strC2);
            }
            C3230H.k();
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$e", "LK20/v0;", "", "url", "", "onPageStarted", "(Ljava/lang/String;)V", "onPageFinished", "C1", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements v0 {
        public e() {
        }

        public void C1() {
            CommerceMakersActivity.this.k6().C1();
        }

        public void onPageFinished(String url) {
            CommerceMakersActivity.this.k6().onPageFinished(url);
            Object systemService = CommerceMakersActivity.this.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return;
            }
            View currentFocus = CommerceMakersActivity.this.getCurrentFocus();
            if (inputMethodManager.isActive() && currentFocus != null && currentFocus.getWindowToken() != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
            C3230H.k();
            WebViewHelper.Companion.getInstance().syncCookie();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onPageStarted(java.lang.String r3) {
            /*
                r2 = this;
                com.kakao.talk.commerce.ui.makers.CommerceMakersActivity r0 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.this
                com.kakao.talk.web.l r0 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.l7(r0)
                r0.onPageStarted(r3)
                if (r3 == 0) goto L29
                N20.d r0 = N20.d.a
                android.net.Uri r3 = android.net.Uri.parse(r3)
                java.lang.String r1 = "parse(...)"
                kotlin.jvm.internal.Intrinsics.i(r3, r1)
                java.lang.String r1 = "idv.kakao.com/web/account-agreements"
                boolean r3 = r0.e(r3, r1)
                if (r3 == 0) goto L29
                com.kakao.talk.commerce.ui.makers.CommerceMakersActivity r3 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.this
                com.kakao.talk.core.ui.widget.TdAppBar r3 = r3.t7()
                r0 = 0
                r3.setVisibility(r0)
                goto L34
            L29:
                com.kakao.talk.commerce.ui.makers.CommerceMakersActivity r3 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.this
                com.kakao.talk.core.ui.widget.TdAppBar r3 = r3.t7()
                r0 = 8
                r3.setVisibility(r0)
            L34:
                com.kakao.talk.commerce.ui.makers.CommerceMakersActivity r3 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.this
                com.kakao.talk.widget.webview.JavascriptInjector r3 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.k7(r3)
                com.kakao.talk.commerce.ui.makers.CommerceMakersActivity r2 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.this
                es.U r2 = com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.j7(r2)
                com.kakao.talk.web.EasyWebLayout r2 = r2.g
                K20.a1 r2 = r2.getTopWindow()
                android.webkit.WebView r2 = r2.a()
                r3.preInject(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.e.onPageStarted(java.lang.String):void");
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$f", "LK20/l;", "", "id", "", "canGoBack", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends K20.l {
        public f() {
            super("webviewAsync", (K20.c) null, 2, (DefaultConstructorMarker) null);
        }

        public static final Unit l(CommerceMakersActivity commerceMakersActivity, U0 u0, String str) {
            try {
                WebView webViewA = commerceMakersActivity.b6().g.getTopWindow().a();
                if (commerceMakersActivity.w4() && webViewA.isAttachedToWindow()) {
                    M20.h.a.h(u0, str, Boolean.valueOf(webViewA.canGoBack()));
                } else {
                    M20.h.a.g(u0, str, "Failed");
                }
            } catch (Throwable unused) {
                M20.h.a.g(u0, str, "Failed");
            }
            return Unit.a;
        }

        @JavascriptInterface
        @j
        public final void canGoBack(@k final String id) {
            final U0 u0;
            Intrinsics.j(id, "id");
            WeakReference weakReferenceD = d();
            if (weakReferenceD == null || (u0 = (U0) weakReferenceD.get()) == null) {
                return;
            }
            final CommerceMakersActivity commerceMakersActivity = CommerceMakersActivity.this;
            g(new Function0() { // from class: wp.m
                public final Object invoke() {
                    return CommerceMakersActivity.f.l(commerceMakersActivity, u0, id);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$g", "Lcom/kakao/talk/web/k;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "x", "(Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g extends com.kakao.talk.web.k {
        public g(e eVar, d dVar) {
            super(eVar, dVar, (X) null, 4, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r11, java.lang.String r12) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.g.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }

        public final boolean x(String url) {
            if (!s.Y(url, CommerceMakersActivity.this.s7("account_setting"), false, 2, (Object) null)) {
                return false;
            }
            a.a.o(CommerceMakersActivity.this, 200);
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/commerce/ui/makers/CommerceMakersActivity$h", "Lcom/kakao/talk/web/k;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends com.kakao.talk.web.k {
        public h(e eVar, d dVar) {
            super(eVar, dVar, (X) null, 4, (DefaultConstructorMarker) null);
        }

        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url != null) {
                EasyWebActivity easyWebActivity = CommerceMakersActivity.this;
                easyWebActivity.startActivity(WebViewModuleFacade.b.f(yM.t.Q(), easyWebActivity, url, true, true, (String) null, 0, false, vN.f.SCREEN_PORTRAIT, false, 368, (Object) null));
            }
            CommerceMakersActivity.this.b6().g.z();
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceMakersActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i implements N, FunctionAdapter {
        public final /* synthetic */ Function1 C;

        public i(Function1 function1) {
            Intrinsics.j(function1, "function");
            this.C = function1;
        }

        public final Function<?> b() {
            return this.C;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof N) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.e(b(), ((FunctionAdapter) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.C.invoke(obj);
        }
    }

    static {
        String str = "\\b(?:(?:http|https):\\/\\/)?" + s.S(C0710j.z, ".", "\\.", false, 4, (Object) null) + "[\\S]*(?:\\b|\\b\\/)";
        i2 = str;
        x2 = Pattern.compile(str, 10);
    }

    public static final void A7(CommerceMakersActivity commerceMakersActivity, View view) {
        if (commerceMakersActivity.j6().canGoBack()) {
            commerceMakersActivity.k6().g2();
        } else {
            commerceMakersActivity.k6().close();
        }
    }

    public static final Unit C7(com.kakao.talk.web.e eVar) {
        Intrinsics.j(eVar, "<this>");
        eVar.e(new Function1() { // from class: wp.f
            public final Object invoke(Object obj) {
                return CommerceMakersActivity.D7((m0) obj);
            }
        });
        Pattern pattern = x2;
        Intrinsics.i(pattern, "COMMERCE_MAKERS_URL_PATTERN");
        eVar.b(new EasyWebViewLoadBypassBehavior.PatternUrlLoadBypassBehavior(pattern), new Function1() { // from class: wp.g
            public final Object invoke(Object obj) {
                return CommerceMakersActivity.E7((com.kakao.talk.web.f) obj);
            }
        });
        eVar.d(new Function1() { // from class: wp.h
            public final Object invoke(Object obj) {
                return CommerceMakersActivity.F7((com.kakao.talk.web.g) obj);
            }
        });
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D7(m0 m0Var) {
        Intrinsics.j(m0Var, "$this$loadOptions");
        m0Var.b(false);
        m0Var.c(true);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E7(com.kakao.talk.web.f fVar) {
        Intrinsics.j(fVar, "$this$features");
        fVar.f("MAKERS");
        fVar.j(S0.STACK_WITH_ISOLATED);
        fVar.g(W.ONLY_AUTHORIZATION_HEADER);
        fVar.c(false);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F7(com.kakao.talk.web.g gVar) {
        Intrinsics.j(gVar, "$this$layoutScaffold");
        gVar.g(2131560279);
        return Unit.a;
    }

    public static final boolean G7(Resources resources) {
        Intrinsics.j(resources, "it");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void r7() {
        IntentUtils.e(this, false, 2, (Object) null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String s7(String action) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%s://%s/%s/%s", Arrays.copyOf(new Object[]{"app", "kakaotalk", "makers", action}, 4));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public static final Unit w7(CommerceMakersActivity commerceMakersActivity, String str) {
        TdAppBar.v(commerceMakersActivity.t7(), str, null, null, false, 14, null);
        return Unit.a;
    }

    public static final boolean y7(CommerceMakersActivity commerceMakersActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            return false;
        }
        commerceMakersActivity.k6().close();
        return true;
    }

    public final void B7(TdAppBar tdAppBar) {
        Intrinsics.j(tdAppBar, "<set-?>");
        this.toolbar = tdAppBar;
    }

    public com.kakao.talk.web.k F6() {
        return new g(this.easyWebPageStateDelegate, this.easyWebPageErrorStateDelegate);
    }

    public com.kakao.talk.web.k H6() {
        return new h(this.easyWebPageStateDelegate, this.easyWebPageErrorStateDelegate);
    }

    public Function1<com.kakao.talk.web.e, Unit> O6() {
        return new Function1() { // from class: wp.d
            public final Object invoke(Object obj) {
                return CommerceMakersActivity.C7((com.kakao.talk.web.e) obj);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.a(Color.parseColor("#313131"), 0, new Function1() { // from class: wp.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CommerceMakersActivity.G7((Resources) obj));
            }
        }), H.a.b(aVar, getResources().getColor(2131100239), getResources().getColor(2131101592), (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    public int getStatusBarColor() {
        return Color.parseColor("#313131");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n7(TdAppBar tdAppBar) {
        tdAppBar.getMenu().add(0, 1, 1, 2132025528).setIcon(M.g(this, 2131231063, true)).setShowAsActionFlags(2);
    }

    public final String o7(String url) {
        String string = Uri.parse(url).buildUpon().appendQueryParameter("referer", this.billingReferer).build().toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 181) {
            O20.h hVar = this.webChromeFileChooserV21;
            if (hVar != null) {
                hVar.k(requestCode, resultCode, data);
                return;
            }
            return;
        }
        if (requestCode == 200 && data != null && data.getBooleanExtra("isItemStoreSucceedSnapShot", false)) {
            b6().g.getTopWindow().b().reload();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (b6().g.getTopWindow().b().canGoBack()) {
            b6().g.getTopWindow().b().goBack();
        } else {
            IntentUtils.e(this, false, 2, (Object) null);
            super.onBackPressed();
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super/*com.kakao.talk.activity.d*/.onConfigurationChanged(newConfig);
        setStatusBarColor(getStatusBarColor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebViewHelper.Companion companion = WebViewHelper.Companion;
        companion.getInstance().updateCookies();
        companion.getInstance().getCookieManagerInstance().setAcceptCookie(true);
        companion.getInstance().showAccessibilityScriptInjectionDialog(this);
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        v7(intent);
    }

    public void onDestroy() {
        super.onDestroy();
        Y6(new K20.g[]{this.easyWebJavascriptInterface});
        Y6(new K20.g[]{this.easyWebPromiseJavascriptInterface});
        Y6(new K20.g[]{this.commerceMakersJavascriptInterface});
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super.onNewIntent(intent);
        v7(intent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String p7(android.content.Intent r5) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.makers.CommerceMakersActivity.p7(android.content.Intent):java.lang.String");
    }

    public final JavascriptInjector q7() {
        DefaultJavascriptInjector defaultJavascriptInjector = new DefaultJavascriptInjector();
        List preInjectable = defaultJavascriptInjector.getPreInjectable();
        preInjectable.add(new Injectable.RawStringInjectable(WebViewPromiseScript.supportPromiseBridge));
        preInjectable.add(new Injectable.RawStringInjectable(WebViewSignedLocationScript.supportSignedLocation));
        return defaultJavascriptInjector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setStatusBarColor(int color) {
        int color2 = getResources().getColor(2131100157);
        ProtectionLayout protectionLayout = b6().j;
        Intrinsics.i(protectionLayout, "protectionLayout");
        S2.h.a(protectionLayout, color, color2);
        Z0 z0 = new Z0(getWindow(), getWindow().getDecorView());
        z0.d(Wp.a.a(color));
        z0.c(Wp.a.a(color2));
        return true;
    }

    public final TdAppBar t7() {
        TdAppBar tdAppBar = this.toolbar;
        if (tdAppBar != null) {
            return tdAppBar;
        }
        Intrinsics.B("toolbar");
        return null;
    }

    public final void u7(WebView webView, String failingUrl) {
        Intrinsics.j(webView, "webView");
        Intrinsics.j(failingUrl, "failingUrl");
        WebViewHelper companion = WebViewHelper.Companion.getInstance();
        String string = getResources().getString(2132019061);
        Intrinsics.i(string, "getString(...)");
        webView.loadDataWithBaseURL(failingUrl, companion.getErrorPageStr(string), "text/html", "UTF-8", failingUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, com.kakao.talk.core.ui.widget.TdAppBar, java.lang.Object] */
    public void v6(ViewStub headerViewStub) {
        Intrinsics.j(headerViewStub, "headerViewStub");
        ?? r3 = (TdAppBar) headerViewStub.inflate().findViewById(2131367184);
        Intrinsics.g((Object) r3);
        z7(r3);
        n7(r3);
        x7(r3);
        r3.setVisibility(8);
        B7(r3);
        k6().p2().j(this, new i(new Function1() { // from class: wp.a
            public final Object invoke(Object obj) {
                return CommerceMakersActivity.w7(this.C, (String) obj);
            }
        }));
    }

    public final void v7(Intent intent) {
        String strP7 = p7(intent);
        if (strP7 != null) {
            if (N20.c.g(strP7, new String[]{C0710j.z})) {
                b6().g.getTopWindow().b().n(strP7, yP.d.a.f());
            } else {
                b6().g.getTopWindow().b().load(strP7);
            }
        }
    }

    public void x6() {
        super.x6();
        setStatusBarColor(getStatusBarColor());
        A5(new K20.g[]{this.easyWebJavascriptInterface});
        A5(new K20.g[]{this.easyWebPromiseJavascriptInterface});
        A5(new K20.g[]{this.commerceMakersJavascriptInterface});
    }

    public final void x7(TdAppBar tdAppBar) {
        s50.e.e(tdAppBar, new Toolbar.h() { // from class: wp.e
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return CommerceMakersActivity.y7(this.a, menuItem);
            }
        });
    }

    public final void z7(TdAppBar tdAppBar) {
        tdAppBar.setNavigationOnClickListener(new View.OnClickListener() { // from class: wp.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceMakersActivity.A7(this.C, view);
            }
        });
    }
}

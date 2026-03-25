package ry0;

import IZ.V;
import IZ.W1;
import K20.W;
import K20.X;
import K20.v0;
import K20.w0;
import K20.x0;
import L00.J;
import L00.b3;
import L3.a;
import S2.L0;
import S2.O;
import S2.i0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.U;
import androidx.lifecycle.C;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p;
import cT.E;
import cT.e0;
import cT.f0;
import cT.m;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyUploadMimeType;
import com.kakao.talk.web.EasyWebLayout;
import com.kakao.talk.web.EasyWebViewLoadBypassBehavior;
import com.kakao.talk.web.a;
import com.kakao.talk.web.h;
import com.kakao.talk.web.l;
import com.kakao.talk.widget.webview.WebViewHelper;
import es.I2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import n.B;
import n.q;
import rx0.a;
import ry0.C0710j;
import ry0.C1055o;
import ry0.C3174n;
import ry0.C3247k;
import sP.v;

/* JADX INFO: renamed from: To.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TalkBotWebFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\n*\u00047CGK\b\u0007\u0018\u0000 e2\u00020\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0003R\u001b\u0010.\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010>\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010+\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0017\u0010T\u001a\u00020O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010+\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\t0]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020U8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\ba\u0010XR\u0014\u0010d\u001a\u00020U8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bc\u0010X¨\u0006g"}, d2 = {"LTo/o;", "Lrr/n;", "<init>", "()V", "Landroid/webkit/WebView;", "view", "", "o6", "(Landroid/webkit/WebView;)Z", "", "url", "", "n6", "(Ljava/lang/String;)V", "T5", "Lcom/kakao/talk/web/l$d;", "runJavascriptEvent", "m6", "(Lcom/kakao/talk/web/l$d;)V", "l6", "S5", "p6", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "LTo/b;", "V0", "Lkotlin/Lazy;", "a6", "()LTo/b;", "viewModel", "Les/I2;", "i1", "Les/I2;", "_binding", "Lcom/kakao/talk/widget/webview/WebViewHelper;", "x1", "Lcom/kakao/talk/widget/webview/WebViewHelper;", "webViewHelper", "To/o$e", "y1", "LTo/o$e;", "miniGameWebJavascriptInterface", "A1", "Y5", "()Ljava/lang/String;", "initialUrl", "LcT/e0;", "B1", "LcT/e0;", "writeExternalMediaPermissionRequestLauncher", "To/o$c", "C1", "LTo/o$c;", "easyWebPageStateDelegate", "To/o$b", "Q1", "LTo/o$b;", "easyWebPageErrorStateDelegate", "To/o$d", "V1", "LTo/o$d;", "easyWebProgressChangedDelegate", "Lcom/kakao/talk/web/EasyWebViewLoadBypassBehavior$UrlWithPathLoadBypassBehavior;", "X1", "Lcom/kakao/talk/web/EasyWebViewLoadBypassBehavior$UrlWithPathLoadBypassBehavior;", "getBypassBehavior", "()Lcom/kakao/talk/web/EasyWebViewLoadBypassBehavior$UrlWithPathLoadBypassBehavior;", "bypassBehavior", "", "i2", "X5", "()I", "bottomSheetHandlerHeight", "W5", "()Les/I2;", "binding", "", "Z5", "()Ljava/util/List;", "talkBotAllowHost", "g4", "bottomSheetPeekHeight", "f4", "bottomSheetMaxHeight", "x2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1055o extends C3174n {

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y2 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy initialUrl;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final e0 writeExternalMediaPermissionRequestLauncher;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final c easyWebPageStateDelegate;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public final b easyWebPageErrorStateDelegate;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final d easyWebProgressChangedDelegate;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public final EasyWebViewLoadBypassBehavior.UrlWithPathLoadBypassBehavior bypassBehavior;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public I2 _binding;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final Lazy bottomSheetHandlerHeight;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public WebViewHelper webViewHelper;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final e miniGameWebJavascriptInterface;

    /* JADX INFO: renamed from: To.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LTo/o$a;", "", "<init>", "()V", "", "url", "LTo/o;", "a", "(Ljava/lang/String;)LTo/o;", "TAG", "Ljava/lang/String;", "INITIAL_URL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1055o a(String url) {
            C1055o c1055o = new C1055o();
            Bundle bundle = new Bundle();
            bundle.putString("initial_url", url);
            c1055o.setArguments(bundle);
            return c1055o;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: To.o$b */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"To/o$b", "Lcom/kakao/talk/web/h;", "Lcom/kakao/talk/web/h$a;", "errorState", "", "E1", "(Lcom/kakao/talk/web/h$a;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements h {
        public b() {
        }

        public void E1(h.a errorState) {
            Intrinsics.j(errorState, "errorState");
            C1055o.this.a6().f2();
            C1055o.this.a6().g2(errorState);
            EasyWebLayout easyWebLayout = C1055o.this.W5().c;
            Intrinsics.i(easyWebLayout, "talkBotWeb");
            s50.h.e(easyWebLayout);
        }
    }

    /* JADX INFO: renamed from: To.o$c */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"To/o$c", "LK20/v0;", "", "url", "", "onPageStarted", "(Ljava/lang/String;)V", "onPageFinished", "C1", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements v0 {
        public c() {
        }

        public void C1() {
            C1055o.this.l6();
        }

        public void onPageFinished(String url) {
            C1055o.this.W5().c.p();
        }

        public void onPageStarted(String url) {
            C1055o.this.a6().g2(null);
            EasyWebLayout easyWebLayout = C1055o.this.W5().c;
            Intrinsics.i(easyWebLayout, "talkBotWeb");
            s50.h.o(easyWebLayout);
            C1055o.this.W5().c.H();
        }
    }

    /* JADX INFO: renamed from: To.o$d */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"To/o$d", "LK20/w0;", "", "newProgress", "", "onProgressChanged", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements w0 {
        public d() {
        }

        public void onProgressChanged(int newProgress) {
            if (newProgress > 90) {
                C1055o.this.W5().c.p();
            }
        }
    }

    /* JADX INFO: renamed from: To.o$e */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"To/o$e", "LK20/g;", "", "talkBotInit", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e extends K20.g {
        public e() {
            super("talkBot", (K20.c) null, 2, (DefaultConstructorMarker) null);
        }

        public static final void m(final C1055o c1055o) {
            if (c1055o._binding == null) {
                return;
            }
            String strValueOf = String.valueOf(c1055o.W5().c.getTopWindow().a().getUrl());
            String[] strArr = (String[]) c1055o.Z5().toArray(new String[0]);
            if (N20.c.g(strValueOf, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                final String str = "\n                    window.dispatchEvent(\n                        new CustomEvent('talkBotInitResponse', {\n                            detail: {\n                                agent: \"android/26.2.1\",\n                                language: \"" + r50.h.a.a() + "\",\n                                device: \"" + V.a.u() + "\",\n                                role: \"" + (W1.a.a() ? "sub" : "main") + "\"\n                            }\n                        })\n                    );\n                ";
                c1055o.W5().c.getTopWindow().a().post(new Runnable() { // from class: To.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1055o.e.n(c1055o, str);
                    }
                });
            }
        }

        public static final void n(C1055o c1055o, String str) {
            c1055o.W5().c.getTopWindow().a().evaluateJavascript(str, null);
        }

        @JavascriptInterface
        public final void talkBotInit() {
            FragmentActivity fragmentActivityRequireActivity = C1055o.this.requireActivity();
            final C1055o c1055o = C1055o.this;
            fragmentActivityRequireActivity.runOnUiThread(new Runnable() { // from class: To.p
                @Override // java.lang.Runnable
                public final void run() {
                    C1055o.e.m(c1055o);
                }
            });
        }
    }

    /* JADX INFO: renamed from: To.o$f */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"To/o$f", "Ln/B;", "", "handleOnBackPressed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends B {
        public f() {
            super(true);
        }

        public void handleOnBackPressed() {
            if (C1055o.this.W5().c.getTopWindow().b().canGoBack()) {
                C1055o.this.W5().c.getTopWindow().b().goBack();
            } else {
                C1055o.this.l6();
            }
        }
    }

    /* JADX INFO: renamed from: To.o$g */
    /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements Function2<String[], E, Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ C1055o E;
        public final /* synthetic */ String F;

        public g(String str, String str2, C1055o c1055o, String str3) {
            this.C = str;
            this.D = str2;
            this.E = c1055o;
            this.F = str3;
        }

        public final void a(String[] strArr, E e) {
            Intrinsics.j(strArr, "<unused var>");
            Intrinsics.j(e, "resultMap");
            if (e.l()) {
                WebViewHelper webViewHelper = null;
                if (!TextUtils.isEmpty(this.C) || !TextUtils.isEmpty(this.D)) {
                    WebViewHelper webViewHelper2 = this.E.webViewHelper;
                    if (webViewHelper2 == null) {
                        Intrinsics.B("webViewHelper");
                    } else {
                        webViewHelper = webViewHelper2;
                    }
                    Context contextRequireContext = this.E.requireContext();
                    Intrinsics.i(contextRequireContext, "requireContext(...)");
                    webViewHelper.processDownload(contextRequireContext, this.F, this.C, this.D);
                    return;
                }
                WebViewHelper webViewHelper3 = this.E.webViewHelper;
                if (webViewHelper3 == null) {
                    Intrinsics.B("webViewHelper");
                } else {
                    webViewHelper = webViewHelper3;
                }
                Context contextRequireContext2 = this.E.requireContext();
                Intrinsics.i(contextRequireContext2, "requireContext(...)");
                Intrinsics.g(this.F);
                webViewHelper.checkContentDispositionAndMimeTypeAndDownload(contextRequireContext2, this.F);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String[]) obj, (E) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: To.o$h, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.webview.TalkBotWebFragment$processRunJavascriptEvent$1", f = "TalkBotWebFragment.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ l.d D;
        public final /* synthetic */ C1055o E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(l.d dVar, C1055o c1055o, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = dVar;
            this.E = c1055o;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            l.d.b bVar = this.D;
            this.E.W5().c.D(new com.kakao.talk.web.a(this.D.toString(), bVar instanceof l.d.b ? bVar.a() : "console.log('run url java script event');", (a.a) null, (ValueCallback) null, 12, (DefaultConstructorMarker) null));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: To.o$i */
    /* JADX INFO: compiled from: TalkBotWebFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"To/o$i", "Lsr/k;", "", "onClick", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i extends C3247k {
        public final /* synthetic */ String a;
        public final /* synthetic */ C1055o b;

        /* JADX INFO: renamed from: To.o$i$a */
        /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<String[], E, Unit> {
            public final /* synthetic */ C1055o C;
            public final /* synthetic */ String D;
            public final /* synthetic */ String E;

            public a(C1055o c1055o, String str, String str2) {
                this.C = c1055o;
                this.D = str;
                this.E = str2;
            }

            public final void a(String[] strArr, E e) {
                Intrinsics.j(strArr, "<unused var>");
                Intrinsics.j(e, "resultMap");
                if (e.l()) {
                    WebViewHelper webViewHelper = this.C.webViewHelper;
                    if (webViewHelper == null) {
                        Intrinsics.B("webViewHelper");
                        webViewHelper = null;
                    }
                    webViewHelper.downloadImagesToSdCard(this.D, this.E);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((String[]) obj, (E) obj2);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, C1055o c1055o) {
            super(2132020755, null, 2, null);
            this.a = str;
            this.b = c1055o;
        }

        @Override // ry0.C3247k, S2.d
        public void onClick() {
            cT.l.n(this.b.writeExternalMediaPermissionRequestLauncher, (C2.c) null, new a(this.b, this.a, CookieManager.getInstance().getCookie(this.a)), 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: To.o$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class j extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m10invoke() {
            return this.C;
        }
    }

    /* JADX INFO: renamed from: To.o$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class k extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m11invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: renamed from: To.o$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class l extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m12invoke() {
            return U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: To.o$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class C1056m extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1056m(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m13invoke() {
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

    /* JADX INFO: renamed from: To.o$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class n extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ Fragment C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Fragment fragment, Lazy lazy) {
            super(0);
            this.C = fragment;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m14invoke() {
            l0.c defaultViewModelProviderFactory;
            p pVarA = U.a(this.D);
            p pVar = pVarA instanceof p ? pVarA : null;
            return (pVar == null || (defaultViewModelProviderFactory = pVar.getDefaultViewModelProviderFactory()) == null) ? this.C.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C1055o() {
        Lazy lazyA = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new k(new j(this)));
        this.viewModel = U.b(this, Reflection.c(C1042b.class), new l(lazyA), new C1056m(null, lazyA), new n(this, lazyA));
        this.miniGameWebJavascriptInterface = new e();
        this.initialUrl = LazyKt__LazyJVMKt.b(new Function0() { // from class: To.f
            public final Object invoke() {
                return C1055o.b6(this.C);
            }
        });
        this.writeExternalMediaPermissionRequestLauncher = f0.c(this, (m) null, (eT.e) null, 3, (Object) null);
        this.easyWebPageStateDelegate = new c();
        this.easyWebPageErrorStateDelegate = new b();
        this.easyWebProgressChangedDelegate = new d();
        this.bypassBehavior = new EasyWebViewLoadBypassBehavior.UrlWithPathLoadBypassBehavior(C0710j.l(), new String[0]);
        this.bottomSheetHandlerHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: To.g
            public final Object invoke() {
                return Integer.valueOf(C1055o.V5(this.C));
            }
        });
    }

    public static final Unit U5(C1055o c1055o, List list) {
        Intrinsics.j(list, "it");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1055o.m6((l.d) it.next());
        }
        return Unit.a;
    }

    public static final int V5(C1055o c1055o) {
        return c1055o.getResources().getDimensionPixelSize(2131167302);
    }

    public static final String b6(C1055o c1055o) {
        String string = c1055o.requireArguments().getString("initial_url");
        return string == null ? v.a.y(C0710j.l(), new Object[0]) : string;
    }

    public static final Unit c6(final C1055o c1055o) {
        View viewFindViewById;
        ConstraintLayout root = c1055o.W5().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        c1055o.S3(root);
        final int paddingBottom = c1055o.W5().getRoot().getPaddingBottom();
        i0.H0(c1055o.W5().getRoot(), new O() { // from class: To.h
            public final L0 a(View view, L0 l0) {
                return C1055o.j6(this.C, paddingBottom, view, l0);
            }
        });
        EasyWebLayout easyWebLayout = c1055o.W5().c;
        com.kakao.talk.web.f fVar = new com.kakao.talk.web.f(c1055o.bypassBehavior);
        fVar.g(W.SSO);
        fVar.f("TALKBOT");
        EasyWebLayout.s(easyWebLayout, fVar.a(), c1055o.writeExternalMediaPermissionRequestLauncher, new com.kakao.talk.web.k(c1055o.easyWebPageStateDelegate, c1055o.easyWebPageErrorStateDelegate, (X) null, 4, (DefaultConstructorMarker) null), new com.kakao.talk.web.d(J.b.b(c1055o), (x0) null, (EasyUploadMimeType) null, c1055o.easyWebProgressChangedDelegate, 6, (DefaultConstructorMarker) null), (com.kakao.talk.web.k) null, (com.kakao.talk.web.d) null, (Function1) null, 112, (Object) null);
        TdEmptyView.L(c1055o.W5().b, false, new Function1() { // from class: To.i
            public final Object invoke(Object obj) {
                return C1055o.k6(this.C, (View) obj);
            }
        }, 1, null);
        c1055o.T5();
        c1055o.S5();
        c1055o.webViewHelper = WebViewHelper.Companion.getInstance();
        WebView webViewA = c1055o.W5().c.getTopWindow().a();
        webViewA.setOnLongClickListener(new View.OnLongClickListener() { // from class: To.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C1055o.g6(this.C, view);
            }
        });
        webViewA.setDownloadListener(new DownloadListener() { // from class: To.k
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                C1055o.d6(this.C, str, str2, str3, str4, j2);
            }
        });
        c1055o.W5().d.setOnTouchDown(new Function0() { // from class: To.l
            public final Object invoke() {
                return C1055o.h6(this.C);
            }
        });
        com.google.android.material.bottomsheet.a dialog = c1055o.getDialog();
        com.google.android.material.bottomsheet.a aVar = dialog instanceof com.google.android.material.bottomsheet.a ? dialog : null;
        if (aVar != null && (viewFindViewById = aVar.findViewById(2131363210)) != null) {
            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: To.m
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return C1055o.i6(this.C, view, motionEvent);
                }
            });
        }
        c1055o.W5().c.getMainWindow().b().load(c1055o.Y5());
        return Unit.a;
    }

    public static final void d6(final C1055o c1055o, final String str, String str2, final String str3, final String str4, long j2) {
        b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
        Context contextRequireContext = c1055o.requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        b.a.I(b.Companion.d(companion, contextRequireContext, null, 2, null).E(2132021138).S(2132020615, new Function2() { // from class: To.n
            public final Object invoke(Object obj, Object obj2) {
                return C1055o.e6(this.C, str3, str4, str, (Dialog) obj, obj2);
            }
        }), 2132017156, null, 2, null).O(new DialogInterface.OnDismissListener() { // from class: To.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C1055o.f6(dialogInterface);
            }
        }).k0();
    }

    public static final Unit e6(C1055o c1055o, String str, String str2, String str3, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        cT.l.n(c1055o.writeExternalMediaPermissionRequestLauncher, (C2.c) null, new g(str, str2, c1055o, str3), 1, (Object) null);
        return Unit.a;
    }

    public static final boolean g6(C1055o c1055o, View view) {
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView == null) {
            return false;
        }
        return c1055o.o6(webView);
    }

    public static final Unit h6(C1055o c1055o) {
        BottomSheetBehavior<?> bottomSheetBehaviorE4 = c1055o.e4();
        if (bottomSheetBehaviorE4 != null) {
            bottomSheetBehaviorE4.p0(false);
        }
        return Unit.a;
    }

    public static final boolean i6(C1055o c1055o, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            boolean z = motionEvent.getY() <= ((float) c1055o.X5());
            BottomSheetBehavior<?> bottomSheetBehaviorE4 = c1055o.e4();
            if (bottomSheetBehaviorE4 != null) {
                bottomSheetBehaviorE4.p0(z);
            }
        }
        return true;
    }

    public static final L0 j6(C1055o c1055o, int i2, View view, L0 l0) {
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "insets");
        G2.b bVarF = l0.f(L0.m.h());
        Intrinsics.i(bVarF, "getInsets(...)");
        ConstraintLayout root = c1055o.W5().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        root.setPadding(root.getPaddingLeft(), root.getPaddingTop(), root.getPaddingRight(), i2 + bVarF.d);
        return l0;
    }

    public static final Unit k6(C1055o c1055o, View view) {
        String strY5;
        Intrinsics.j(view, "it");
        h.a errorState = c1055o.a6().getErrorState();
        if (errorState == null || (strY5 = errorState.c()) == null) {
            strY5 = c1055o.Y5();
        }
        c1055o.W5().c.getTopWindow().b().load(strY5);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l6() {
        if (W5().c.u()) {
            dismissAllowingStateLoss();
        } else {
            W5().c.z();
        }
    }

    public final void S5() {
        W5().c.j(new K20.g[]{this.miniGameWebJavascriptInterface});
    }

    public final void T5() {
        a6().e2().j(this, new f50.b(new Function1() { // from class: To.e
            public final Object invoke(Object obj) {
                return C1055o.U5(this.C, (List) obj);
            }
        }));
    }

    public final I2 W5() {
        I2 i2 = this._binding;
        if (i2 != null) {
            return i2;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final int X5() {
        return ((Number) this.bottomSheetHandlerHeight.getValue()).intValue();
    }

    public final String Y5() {
        return (String) this.initialUrl.getValue();
    }

    public final List<String> Z5() {
        List listCreateListBuilder = kotlin.collections.i.createListBuilder();
        listCreateListBuilder.add(C0710j.l());
        return kotlin.collections.i.build(listCreateListBuilder);
    }

    public final C1042b a6() {
        return (C1042b) this.viewModel.getValue();
    }

    @Override // ry0.C3174n
    /* JADX INFO: renamed from: f4 */
    public int getBottomSheetMaxHeight() {
        return g4();
    }

    @Override // ry0.C3174n
    public int g4() {
        r50.i iVar = r50.i.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        return r50.i.g(iVar, fragmentActivityRequireActivity, false, 2, (Object) null) - getResources().getDimensionPixelSize(2131165270);
    }

    public final void m6(l.d runJavascriptEvent) {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new M(runJavascriptEvent, this, null), 3, (Object) null);
    }

    public final void n6(String url) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new i(url, this));
        b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        b.a.A(b.Companion.d(companion, contextRequireContext, null, 2, null), arrayList, 0, null, null, 14, null).k0();
    }

    public final boolean o6(WebView view) {
        if (!b3.c(view)) {
            return false;
        }
        WebView.HitTestResult hitTestResult = view.getHitTestResult();
        Intrinsics.i(hitTestResult, "getHitTestResult(...)");
        String extra = hitTestResult.getExtra();
        if (extra == null || Intrinsics.e(Uri.parse(extra).getScheme(), "file") || hitTestResult.getType() != 5) {
            return false;
        }
        n6(extra);
        return true;
    }

    @Override // ry0.C3174n
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        x5(g4());
        w5(g4());
    }

    @Override // ry0.C3174n
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        n.C onBackPressedDispatcher;
        q qVarOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Window window = qVarOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        BottomSheetBehavior<?> bottomSheetBehaviorE4 = e4();
        if (bottomSheetBehaviorE4 != null) {
            bottomSheetBehaviorE4.w0(true);
            bottomSheetBehaviorE4.x0(3);
            bottomSheetBehaviorE4.p0(false);
        }
        q qVar = qVarOnCreateDialog instanceof q ? qVarOnCreateDialog : null;
        if (qVar != null && (onBackPressedDispatcher = qVar.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.h(this, new f());
        }
        return qVarOnCreateDialog;
    }

    @Override // ry0.C3174n
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        this._binding = I2.c(getLayoutInflater());
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        p6();
        W5().c.w();
        this._binding = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.C3174n
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        W4(new Function0() { // from class: To.c
            public final Object invoke() {
                return C1055o.c6(this.C);
            }
        });
    }

    public final void p6() {
        W5().c.I(new K20.g[]{this.miniGameWebJavascriptInterface});
    }

    public static final void f6(DialogInterface dialogInterface) {
    }
}
